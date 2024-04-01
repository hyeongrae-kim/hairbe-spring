package com.example.hairbackend.infrastructure.editor;

import com.example.hairbackend.domain.editor.Gender;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class EditToolBaldRequest extends BaseEditToolRequest {
    private static final String women_prompt = "backgroud, one young asian bald woman in front of the background, young asian bald woman, firm skin, flat forehead, bright skin, smooth forehead, RAW photo, subject, 8k uhd, dslr, soft lighting, high quality, film grain, Fujifilm XT3";
    private static final String men_prompt = "backgroud, one young asian bald guy in front of the background, young asian bald guy, firm skin, flat forehead, bright skin, smooth forehead, RAW photo, subject, 8k uhd, dslr, soft lighting, high quality, film grain, Fujifilm XT3";
    public static EditToolBaldRequest create(String imgName, Gender gender) {
        ControlNetScript script = new ControlNetScript();
        script.addControlNetArg(ControlNetArgs.setBaldCanny());
        script.addControlNetArg(ControlNetArgs.setBaldOpenposeFull());

        AlwaysonScripts alwaysonScripts = AlwaysonScripts.setControlnet(script);


        return EditToolBaldRequest.builder()
                .sd_model_checkpoint("realisticVisionV51_v51VAE")
                .prompt(gender.equals(Gender.MAN) ? men_prompt:women_prompt)
                .negative_prompt("forehead wrinkles, old, crease, wrinkles, forehead lines, corn head, big head, fabric, eyebrows, hair, fur, turban, clothing, hat, nude, hands, hand, arm, hair band, (deformed iris, deformed pupils, semi-realistic, cgi, 3d, render, sketch, cartoon, drawing, anime), unnatural arms, unnatural hands, text, cropped, out of frame, worst quality, low quality, jpeg artifacts, ugly, duplicate, morbid, mutilated, extra fingers, mutated hands, poorly drawn hands, poorly drawn face, mutation, deformed, blurry, dehydrated, bad anatomy, bad proportions, extra limbs, cloned face, disfigured, gross proportions, malformed limbs, missing arms, missing legs, extra arms, extra legs, fused fingers, too many fingers, long neck")
                .init_images(new String[]{imgName})
                .mask("")
                .resize_mode(1)
                .mask_blur(5)
                .inpainting_mask_invert(0)
                .inpainting_fill(1)
                .inpaint_full_res(0)
                .inpaint_full_res_padding(32)
                .sampler_index("DPM++ SDE Karras")
                .steps(10)
                .width(512)
                .height(512)
                .batch_count(1)
                .batch_size(1)
                .cfg_scale(4.0)
                .denoising_strength(0.6)
                .seed(-1)
                .alwayson_scripts(alwaysonScripts)
                .build();
    }
}