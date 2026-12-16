package com.motion.core.video.transcoder.export;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ITranscodeListener {
    void onError(int i, String str);

    void onFinish(String str);

    void onProgress(int i);
}
