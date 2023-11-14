package com.example.hairbackend.infrastructure.editor;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// control_mode는 추후 enum 변환 추천
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Slf4j
public class ControlNetArgs {
    private String input_image;
    private String module;
    private String model;
    private double weight;
    private String resize_mode;
    private boolean pixel_perfect;
    private boolean enable;
    private int threshold_a;
    private int threshold_b;
    public int guidance;
    private int guidance_start;
    private int guidance_end;
    private String control_mode;

    public static ControlNetArgs setBangCanny(String cannyImg, Long imgSize){
        ControlNetArgs arg = new ControlNetArgs();
        setCanny(arg);
        arg.input_image = cannyImg;
        arg.control_mode="ControlNet is more important";
        arg.weight = 1.3;
        arg.threshold_a = 80;
        arg.threshold_b = 120;
        return arg;
    }
    public static ControlNetArgs setBaldCanny(){
        ControlNetArgs arg = new ControlNetArgs();
        setCanny(arg);
        // AI서버에서 재설정
        arg.input_image = "";
        arg.control_mode="Balanced";
        arg.weight = 0.5;
        arg.threshold_a = 100;
        arg.threshold_b = 200;
        return arg;
    }

    public static ControlNetArgs setFullHairCanny(String cannyImg){
        ControlNetArgs arg = new ControlNetArgs();
        setCanny(arg);
        arg.input_image = cannyImg;
        arg.control_mode="ControlNet is more important";
        arg.weight = 1.3;
        arg.threshold_a = 80;
        arg.threshold_b = 121;
        return arg;
    }

    public static ControlNetArgs setBaldOpenposeFull(){
        ControlNetArgs arg = new ControlNetArgs();
        setOpenposeFull(arg);
        // AI서버에서 재설정
        arg.input_image = "null";
        arg.control_mode="Balanced";
        arg.weight = 1;
        return arg;
    }

    private static void setOpenposeFull(ControlNetArgs arg){
        // openpose 기본설정
        arg.module="openpose_full";
        arg.model="control_v11p_sd15_openpose [cab727d4]";
        arg.resize_mode="Crop and Resize";
        arg.pixel_perfect=true;
        arg.enable=true;
        arg.guidance=1;
        arg.guidance_start=0;
        arg.guidance_end=1;
    }


    private static void setCanny(ControlNetArgs arg){
        // canny 기본설정
        arg.module="canny";
        arg.model="control_v11p_sd15_canny [d14c016b]";
        arg.resize_mode="Crop and Resize";
        arg.pixel_perfect=true;
        arg.enable=true;
        arg.guidance=1;
        arg.guidance_start=0;
        arg.guidance_end=1;
    }

}
