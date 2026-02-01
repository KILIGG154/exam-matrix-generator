package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.OptionDTO;
import com.kilig.sba_assignment.model.Options;
import com.kilig.sba_assignment.model.Question;
import com.kilig.sba_assignment.repository.OptionsRepository;
import com.kilig.sba_assignment.repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OptionsServiceImpl implements OptionsService {
    private final OptionsRepository optionsRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    public OptionsServiceImpl(OptionsRepository optionsRepository) {
        this.optionsRepository = optionsRepository;
    }

    @Override
    public List<Options> findAll() {
        return optionsRepository.findAll();
    }

    @Override
    public Optional<Options> findById(int id) {
        return optionsRepository.findByOptionId(id);
    }

    @Override
    public Options save(Options options) {
        return optionsRepository.save(options);
    }

    @Override
    public void deleteById(int id) {
        optionsRepository.deleteById(id);
    }

    @Override
    public Options createOption(OptionDTO optionDTO) {
        Options options = new Options();
        Options exOptions = optionsRepository.findById(options.getOptionId()).orElse(null);
        if (exOptions == null) {
            options.setOptionText(optionDTO.getOptionText());
            options.setCorrect(optionDTO.isCorrect());
            options.setContent(optionDTO.getContent());
            options.setCreatedAt(LocalDateTime.now());
            return optionsRepository.save(options);
        }
        return null;
    }

//    @Override
//    public Options setOptionToQuestion(int optionId, int questionId) {
//            Question exitedQuestion = questionRepository.findByQuestionId(questionId);
//            Options exitedOption = optionsRepository.findByOptionId(optionId);
//            if (exitedQuestion != null && exitedOption != null) {
//                exitedOption.setQuestion(exitedQuestion);
//                return optionsRepository.save(exitedOption);
//            }
//            return null;
//    }

    @Override
    public Options updateOption(int optionId, OptionDTO optionDTO) {
        Optional<Options> existingOption = optionsRepository.findById(optionId);
        if (existingOption.isPresent()) {
            Options optionToUpdate = existingOption.get();
            optionToUpdate.setOptionText(optionDTO.getOptionText());
            optionToUpdate.setCorrect(optionDTO.isCorrect());
            return optionsRepository.save(optionToUpdate);
        }
        return null;
    }
}

