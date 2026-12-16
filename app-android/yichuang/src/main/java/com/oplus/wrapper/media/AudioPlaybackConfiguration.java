package com.oplus.wrapper.media;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AudioPlaybackConfiguration {
    private final android.media.AudioPlaybackConfiguration mAudioPlaybackConfiguration;

    public AudioPlaybackConfiguration(android.media.AudioPlaybackConfiguration audioPlaybackConfiguration) {
        this.mAudioPlaybackConfiguration = audioPlaybackConfiguration;
    }

    public boolean isActive() {
        return this.mAudioPlaybackConfiguration.isActive();
    }
}
