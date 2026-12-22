package com.android.internal.os;

import java.lang.Thread;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IRuntimeInitExt {
    default void uncaughtExceptionExt(Thread t, Throwable e, Thread.UncaughtExceptionHandler eh) {
    }

    default void collectHeapdump(Throwable e) {
    }
}
