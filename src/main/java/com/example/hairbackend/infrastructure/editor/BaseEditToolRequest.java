package com.example.hairbackend.infrastructure.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@SuperBuilder
public class BaseEditToolRequest {
    private String sd_model_checkpoint;
    private String prompt;
    private String negative_prompt;
    private String[] init_images;
    private String mask;
    private int resize_mode;
    private int mask_blur;
    private int inpainting_mask_invert;
    private int inpainting_fill;
    private int inpaint_full_res;
    private int inpaint_full_res_padding;
    private String sampler_index;
    private int steps;
    private int width;
    private int height;
    private int batch_count;
    private int batch_size;
    private double cfg_scale;
    private double denoising_strength;
    private int seed;
    @JsonProperty("alwayson_scripts")
    private AlwaysonScripts alwayson_scripts;
}
