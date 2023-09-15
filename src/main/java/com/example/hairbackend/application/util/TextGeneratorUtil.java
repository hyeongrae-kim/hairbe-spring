package com.example.hairbackend.application.util;

public class TextGeneratorUtil {
    private TextGeneratorUtil(){
        throw new IllegalStateException("Utility class");
    }

    public static String generateEffectedByText(String effectedBy){
        if (effectedBy.equals("")){
            return "";
        }
        return effectedBy + "(이)가 영향을 미쳤어요.";
    }

    public static String generateWrittenAboutText(String effectedBy){
        if (effectedBy.equals("")){
            return "";
        }
        return "다양한 추천 이유 중, " + effectedBy + "의 특징을 반영해서 작성하였어요.";
    }

    public static String generateReasonTitle(String hairStyle, Boolean isRecommended){
        if (Boolean.TRUE.equals(isRecommended))
            return "헤어비가 " + hairStyle + "을(를) 추천드리는 이유";
        return "헤어비가 " + hairStyle + "을(를) 비추하는 이유";
    }

    public static String generatePreferredStylingTitle(String hairStyle, Boolean isRecommended){
        if (Boolean.TRUE.equals(isRecommended))
            return "이렇게 하면 " + hairStyle + " 더 어울릴 수 있어요";
        return hairStyle + " 대신 할 수 있는 스타일";
    }

}
