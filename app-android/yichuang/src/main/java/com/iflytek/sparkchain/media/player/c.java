package com.iflytek.sparkchain.media.player;

import com.iflytek.sparkchain.media.speech.SpeechError;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface c {
    void onError(SpeechError speechError);

    void onPause();

    void onPercent(int i, int i2, int i3);

    void onResume();

    void onStop();
}
