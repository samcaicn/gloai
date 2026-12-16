package com.android.internal.protolog;

import com.android.internal.protolog.common.ILogger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IProtoLogChangeListener {
    default void onLogStateChanged(boolean setTextLogging, boolean value, ILogger logger, String... groups) {
    }
}
