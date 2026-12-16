package com.iflytek.sparkchain.media.record;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface b {
    void onBuffer(byte[] bArr, int i, int i2);

    void onDecibel(int i);

    void onError(SpeechError speechError);

    void onRelease();

    void onStart(boolean z);
}
