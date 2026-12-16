package com.iflytek.sparkchain.core;

@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public enum AudioType {
    MP3("mp3"),
    WAV("wav"),
    AAC("aac"),
    PCM("pcm");

    private final String a;

    AudioType(String str) {
        this.a = str;
    }

    public String getValue() {
        return this.a;
    }
}
