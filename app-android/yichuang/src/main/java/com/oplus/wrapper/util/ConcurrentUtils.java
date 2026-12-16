package com.oplus.wrapper.util;

import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class ConcurrentUtils {
    public static final Executor DIRECT_EXECUTOR = getDirectExecutor();

    private ConcurrentUtils() {
    }

    private static Executor getDirectExecutor() {
        return com.android.internal.util.ConcurrentUtils.DIRECT_EXECUTOR;
    }
}
