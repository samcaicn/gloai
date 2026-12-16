package com.oplus.telephony;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public enum QmsApplicationType {
    UNSPECIFIED(0),
    CONV_AUDIO(1),
    CONV_VIDEO(2),
    STREAMING_AUDIO(3),
    STREAMING_VIDEO(4),
    TYPE_GAMING(5),
    WEB_BROWSING(6),
    FILE_TRANSFER(7);

    private final int value;

    QmsApplicationType(int value) {
        this.value = value;
    }
}
