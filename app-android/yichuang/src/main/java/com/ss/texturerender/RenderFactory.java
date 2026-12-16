package com.ss.texturerender;

import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.overlay.OverlayVideoTextureRenderer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class RenderFactory {
    RenderFactory() {
    }

    public static TextureRenderer createRender(EffectConfig effectConfig, int i) {
        if ((i & 4) > 0) {
            return new OverlayVideoTextureRenderer(effectConfig, i);
        }
        return new VideoTextureRenderer(effectConfig, i);
    }
}
