package com.example.hairbackend.infrastructure.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class EditToolBangRequests {
    private final String sd_model_checkpoint = "realisticVisionV51_v51VAE";
    private String prompt;
    private String negative_prompt;
    private String[] init_images;
    private String mask;
    private final int resize_mode = 1;
    private int mask_blur;
    private final int inpainting_mask_invert = 0;
    private final int inpainting_fill = 1;
    private final int inpaint_full_res = 0;
    private int inpaint_full_res_padding;
    private String sampler_index;
    private int steps;
    private int width;
    private int height;
    private final int batch_count = 1;
    private final int batch_size = 1;
    private double cfg_scale;
    private double denoising_strength;
    private final int seed = -1;
    @JsonProperty("alwayson_scripts")
    private AlwaysonScripts alwayson_scripts;

    public static EditToolBangRequests create(String[] originalImg, String maskImg, String cannyImg, Long imgSize){
        EditToolBangRequests req = new EditToolBangRequests();
        ControlNetArgs arg = new ControlNetArgs();
        arg.setCannyImage(cannyImg, imgSize);

        ControlNetScript script = new ControlNetScript();
        script.setControlNetArg(new ControlNetArgs[]{arg});

        AlwaysonScripts alwaysonScripts = new AlwaysonScripts();
        alwaysonScripts.setControlnet(script);
        req.alwayson_scripts = alwaysonScripts;
        req.init_images = originalImg;
        req.mask = maskImg;
        req.setLowImgParam(imgSize);
        return req;
    }

    private void setLowImgParam(Long imgSize){
        this.prompt = "natural hair hyper realistic, RAW photo, subject, 8k uhd, dslr, soft lighting, high quality, film grain, Fujifilm XT3";
        this.negative_prompt = "hands, eyes, (deformed iris, deformed pupils, semi-realistic, cgi, 3d, render, sketch, cartoon, drawing, anime), text, cropped, out of frame, worst quality, low quality, jpeg artifacts, ugly, duplicate, morbid, mutilated, extra fingers, mutated hands, poorly drawn hands, poorly drawn face, mutation, deformed, blurry, dehydrated, bad anatomy, bad proportions, extra limbs, cloned face, disfigured, gross proportions, malformed limbs, missing arms, missing legs, extra arms, extra legs, fused fingers, too many fingers, long neck";
        this.sampler_index="DDIM";
        this.steps=12;
        this.width=512;
        this.height=512;
        this.cfg_scale=4.0;
        this.denoising_strength=0.79;
        if (imgSize > 3){
            // 추후 이미지의 크기의 따라 변경될 값 넣기 mask_blur 나 inpaint_full_res_padding
        }
        this.mask_blur = 5;
        this.inpaint_full_res_padding =38;
    }
//
//    public void setImage(String[] originalImg, String maskImg){
//        this.init_images = originalImg;
//        this.mask = maskImg;
//    }
//
//    public void setAlwaysonScripts(AlwaysonScripts alwayson_scripts){
//        this.alwayson_scripts = alwayson_scripts;
//    }
}
