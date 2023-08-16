package com.example.hairbackend.infrastructure.editer;

import lombok.Getter;
import org.springframework.web.multipart.MultipartFile;

@Getter
public class EditToolBangRequests {
    public final String sd_model_checkpoint = "realisticVisionV51_v51VAE";
    public String prompt;
    public String negative_prompt;
    public MultipartFile init_images;
    public MultipartFile mask;
    public final int resize_mode = 1;
    public int mask_blur;
    public final int inpainting_mask_invert = 0;
    public final int inpainting_fill = 1;
    public final int inpaint_full_res = 0;
    public int inpaint_full_res_padding;
    public String sampler_index;
    public int steps;
    public int width;
    public int height;
    public final int batch_count = 0;
    public final int batch_size = 0;
    public double cfg_scale;
    public double denoising_strength;
    public final int seed = -1;
    public AlwaysonScripts alwayson_scripts;

    public void setLowImgParam(int imgSize){
        this.prompt = "hair";
        this.negative_prompt = "hand";
        this.sampler_index="DDIM";
        this.steps=12;
        this.width=512;
        this.height=512;
        this.cfg_scale=4.0;
        this.denoising_strength=0.79;
        if (imgSize > 3){
            // mask_blur 나 inpaint_full_res_padding 코드 넣기
        }
        this.mask_blur = 5;
        this.inpaint_full_res_padding =38;
    }

    public void setImage(MultipartFile originalImg, MultipartFile maskImg){
        this.init_images = originalImg;
        this.mask = maskImg;
    }

    public void setAlwaysonScripts(AlwaysonScripts alwayson_scripts){
        this.alwayson_scripts = alwayson_scripts;
    }
}
