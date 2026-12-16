package com.android.internal.protolog.common;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IProtoLog {
    boolean isEnabled(IProtoLogGroup iProtoLogGroup, LogLevel logLevel);

    boolean isProtoEnabled();

    void log(LogLevel logLevel, IProtoLogGroup iProtoLogGroup, long j, int i, String str, Object[] objArr);

    int startLoggingToLogcat(String[] strArr, ILogger iLogger);

    int stopLoggingToLogcat(String[] strArr, ILogger iLogger);
}
