package com.kilig.sba_assignment.service;

import com.kilig.sba_assignment.dto.request.OptionDTO;
import com.kilig.sba_assignment.model.Options;
import java.util.List;
import java.util.Optional;

public interface OptionsService {
    List<Options> findAll();
    Optional<Options> findById(int id);
    Options save(Options options);
    void deleteById(int id);
    Options updateOption(int optionId, OptionDTO optionDTO);
    Options createOption(OptionDTO optionDTO);
//    Options setOptionToQuestion(int optionId, int questionId);
}

