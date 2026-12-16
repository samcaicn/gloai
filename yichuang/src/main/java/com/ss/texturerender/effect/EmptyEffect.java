package com.ss.texturerender.effect;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EmptyEffect extends AbsEffect {
    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return null;
    }

    public EmptyEffect() {
        super(6);
        this.mOrder = 101;
    }
}
