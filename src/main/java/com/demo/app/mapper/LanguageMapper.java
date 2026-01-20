package com.demo.app.mapper;


import com.demo.app.dto.request.language.LanguageCreationReq;
import com.demo.app.dto.response.language.LanguageRes;
import com.demo.app.entity.Language;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LanguageMapper {

    @Mapping(target = "name", source = "id")
    LanguageRes languageToLanguageRes(Language language);

    @Mapping(target = "id", source = "name")
    Language languageCreationReqToLanguage(LanguageCreationReq languageCreationReq);

}
