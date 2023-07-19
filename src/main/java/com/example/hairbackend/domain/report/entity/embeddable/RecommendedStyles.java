package com.example.hairbackend.domain.report.entity.embeddable;

import com.example.hairbackend.domain.hair.entity.Enum.Category;
import com.example.hairbackend.domain.hair.entity.Enum.HairStyle;
import lombok.*;

import javax.persistence.Embeddable;

@Embeddable
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RecommendedStyles {
    private HairStyle length;
    private String lengthWasEffectedBy;

    private HairStyle bang;
    private String bangWasEffectedBy;

    private HairStyle layered;
    private String layeredWasEffectedBy;

    private HairStyle perm;
    private String permWasEffectedBy;

    public HairStyle getRecommendedHair(Category category){
        if(category.equals(Category.LENGTH)){
            return this.getLength();
        }
        else if(category.equals(Category.BANG)){
            return this.getBang();
        }
        else if(category.equals(Category.LAYERED)){
            return this.getLayered();
        }
        return this.getPerm();
    }

    public String getRecommendedEffectedBy(Category category){
        if(category.equals(Category.LENGTH)){
            return this.getLengthWasEffectedBy();
        }
        else if(category.equals(Category.BANG)){
            return this.getBangWasEffectedBy();
        }
        else if(category.equals(Category.LAYERED)){
            return this.getLayeredWasEffectedBy();
        }
        return this.getPermWasEffectedBy();
    }
}
