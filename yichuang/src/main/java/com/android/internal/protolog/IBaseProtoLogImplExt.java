package com.android.internal.protolog;

import com.android.internal.protolog.common.ILogger;
import com.android.internal.protolog.common.IProtoLogGroup;
import com.android.internal.protolog.common.LogLevel;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IBaseProtoLogImplExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public interface LogMonitor {
        void log(LogLevel logLevel, IProtoLogGroup iProtoLogGroup, int i, int i2, String str, Object[] objArr);
    }

    default void setLogMonitor(LogMonitor monitor) {
    }

    default void log(LogLevel level, IProtoLogGroup group, int messageHash, int paramsMask, String messageString, Object[] args) {
    }

    default boolean isProtoEnabled() {
        return false;
    }

    default int setLogging(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
        return -1;
    }

    default void setLogListener(IProtoLogChangeListener listener) {
    }

    default void onLogStateChanged(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
    }
}
