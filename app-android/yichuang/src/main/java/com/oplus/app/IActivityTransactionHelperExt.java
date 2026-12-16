package com.oplus.app;

import android.app.ActivityThread;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IActivityTransactionHelperExt {
    default boolean needHelperThread(ActivityThread.ActivityClientRecord activityClientRecord) {
        return false;
    }

    default void execute(Runnable runnable) {
        runnable.run();
    }
}
