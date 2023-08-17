package com.example.hairbackend.infrastructure.editer;

import com.example.hairbackend.common.CustomMultipartFile;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Slf4j
public class ControlNetArgs {
    public String[] input_image;
    public final String module="canny";
    public final String model="control_v11p_sd15_canny [d14c016b]";
    public double weight;
    public final String resize_mode="Crop and Resize";
    public final boolean pixel_perfect=true;
    public final boolean enable=true;
    public int threshold_a;
    public int threshold_b;
    public final int guidance=1;
    public final int guidance_start=0;
    public final int guidance_end=1;
    public final String control_mode="ControlNet is more important";

    public void setCannyImage(String[] cannyImg, Long imgSize){
        this.input_image = cannyImg;
        setThreshold(imgSize);
    }

    private void setThreshold(Long imgSize){
        this.weight = 1.3;
        this.threshold_a = 80;
        this.threshold_b = 120;

        if(imgSize == 1){// 큼
            this.weight = 1.3;
            this.threshold_a = 70;
            this.threshold_b = 110;
        } else if (imgSize == 2) { // 보통
            this.weight = 1.3;
            this.threshold_a = 60;
            this.threshold_b = 100;
        } else if (imgSize == 3) { // 작을때
            this.weight = 1.3;
            this.threshold_a = 50;
            this.threshold_b = 90;
        }
    }
}
