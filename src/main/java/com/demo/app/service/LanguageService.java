package com.demo.app.service;

import com.demo.app.dto.request.language.LanguageCreationReq;
import com.demo.app.dto.response.language.LanguageRes;
import com.demo.app.entity.Language;
import com.demo.app.mapper.LanguageMapper;
import com.demo.app.repository.LanguageRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class LanguageService {

    LanguageRepository languageRepository;
    LanguageMapper languageMapper;

    public List<LanguageRes> getAll() {
        return languageRepository.findAll().stream().map(languageMapper::languageToLanguageRes).toList();
    }

    public List<LanguageRes> createList(List<LanguageCreationReq> languageCreationReq) {
        List<Language> languages = languageCreationReq.stream().map(languageMapper::languageCreationReqToLanguage).toList();

        languageRepository.saveAll(languages);
        return languages.stream().map(languageMapper::languageToLanguageRes).toList();
    }

    public List<String> deleteList(List<String> languageIds) {
        languageRepository.deleteAllById(languageIds);
        return languageIds;
    }
}
