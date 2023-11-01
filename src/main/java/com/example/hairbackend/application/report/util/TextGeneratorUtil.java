package com.example.hairbackend.application.report.util;

import com.example.hairbackend.domain.user.entity.Language;


public class TextGeneratorUtil {

    public static String generateEffectedByText(String effectedBy, Language language){
        if (effectedBy.equals("")){
            return "";
        }
        return PartReportTitle.EFFECTED_BY_TEXT.getMessage(language, effectedBy);
    }

    public static String generateWrittenAboutText(String effectedBy, Language language){
        if (effectedBy.equals("")){
            return "";
        }
        return PartReportTitle.WRITTEN_ABOUT_TEXT.getMessage(language,effectedBy);
    }

    public static String generateReasonTitle(String hairStyle, Boolean isRecommended, Language language){
        if (Boolean.TRUE.equals(isRecommended))
            return PartReportTitle.REASON_TITLE_RECOMMENDED.getMessage(language,hairStyle);
        return PartReportTitle.REASON_TITLE_NOT_RECOMMENDED.getMessage(language,hairStyle);
    }

    public static String generatePreferredStylingTitle(String hairStyle, Boolean isRecommended, Language language){
        if (Boolean.TRUE.equals(isRecommended))
            return PartReportTitle.PREFERRED_STYLING_RECOMMENDED.getMessage(language,hairStyle);
        return PartReportTitle.PREFERRED_STYLING_NOT_RECOMMENDED.getMessage(language,hairStyle);
    }
}