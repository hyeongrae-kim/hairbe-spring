package com.example.hairbackend.infrastructure.messaging.editor;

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
    public String input_image;
    public String module;
    public String model;
    public double weight;
    public String resize_mode;
    public boolean pixel_perfect;
    public boolean enable;
    public int threshold_a;
    public int threshold_b;
    public int guidance;
    public int guidance_start;
    public int guidance_end;
    public String control_mode;

    public void setCannyImage(String cannyImg, Long imgSize){
        this.input_image = cannyImg;
        this.module="canny";
        this.model="control_v11p_sd15_canny [d14c016b]";
        this.resize_mode="Crop and Resize";
        this.pixel_perfect=true;
        this.enable=true;
        this.guidance=1;
        this.guidance_start=0;
        this.guidance_end=1;
        this.control_mode="ControlNet is more important";
        setThreshold(imgSize);
    }

    private void setThreshold(Long imgSize){
        this.weight = 1.3;
        this.threshold_a = 80;
        this.threshold_b = 120;

//        if(imgSize == 1){// 큼
//            this.weight = 1.3;
//            this.threshold_a = 70;
//            this.threshold_b = 110;
//        } else if (imgSize == 2) { // 보통
//            this.weight = 1.3;
//            this.threshold_a = 60;
//            this.threshold_b = 100;
//        } else if (imgSize == 3) { // 작을때
//            this.weight = 1.3;
//            this.threshold_a = 50;
//            this.threshold_b = 90;
//        }

    }
}
