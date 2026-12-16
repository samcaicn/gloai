package com.oplus.wrapper.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioPortConfig {
    private android.media.AudioPortConfig mAudioPortConfig;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AudioPortConfig(android.media.AudioPortConfig audioPortConfig) {
        this.mAudioPortConfig = audioPortConfig;
    }

    public AudioPort port() {
        return new AudioPort(this.mAudioPortConfig.port());
    }

    public android.media.AudioPortConfig get() {
        return this.mAudioPortConfig;
    }
}
