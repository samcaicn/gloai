package com.android.internal.protolog.common;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public enum LogLevel {
    DEBUG("d"),
    VERBOSE("v"),
    INFO("i"),
    WARN("w"),
    ERROR("e"),
    WTF("wtf");

    public final String shortCode;

    LogLevel(String shortCode) {
        this.shortCode = shortCode;
    }
}
