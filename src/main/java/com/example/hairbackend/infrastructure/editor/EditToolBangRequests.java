package com.example.hairbackend.infrastructure.editor;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;

// BaseEditToolRequest

@Getter
@SuperBuilder
@ToString
public class EditToolBangRequests extends BaseEditToolRequest{
    public static EditToolBangRequests create(String originalImg, String maskImg, String cannyImg, Long imgSize) {
        ControlNetScript script = new ControlNetScript();
        script.addControlNetArg(ControlNetArgs.setBangCanny(cannyImg, imgSize));

        AlwaysonScripts alwaysonScripts = AlwaysonScripts.setControlnet(script);

        return EditToolBangRequests.builder()
                .sd_model_checkpoint("realisticVisionV51_v51VAE")
                .prompt("natural hair hyper realistic, RAW photo, subject, 8k uhd, dslr, soft lighting, high quality, film grain, Fujifilm XT3")
                .negative_prompt("hands, eyes, (deformed iris, deformed pupils, semi-realistic, cgi, 3d, render, sketch, cartoon, drawing, anime), text, cropped, out of frame, worst quality, low quality, jpeg artifacts, ugly, duplicate, morbid, mutilated, extra fingers, mutated hands, poorly drawn hands, poorly drawn face, mutation, deformed, blurry, dehydrated, bad anatomy, bad proportions, extra limbs, cloned face, disfigured, gross proportions, malformed limbs, missing arms, missing legs, extra arms, extra legs, fused fingers, too many fingers, long neck")
                .init_images(new String[]{originalImg})
                .mask(maskImg)
                .resize_mode(1)
                .mask_blur(5)
                .inpainting_mask_invert(0)
                .inpainting_fill(1)
                .inpaint_full_res(0)
                .inpaint_full_res_padding(38)
                .sampler_index("DDIM")
                .steps(12)
                .width(512)
                .height(512)
                .batch_count(1)
                .batch_size(1)
                .cfg_scale(4.0)
                .denoising_strength(0.79)
                .seed(-1)
                .alwayson_scripts(alwaysonScripts)
                .build();
    }
}
