package com.motion.core.video.transcoder.internal.processor.video;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface VideoProcessor {
    void initInputFrameTexture(int i, float[] fArr);

    void processFrame(int i);

    void release();
}
