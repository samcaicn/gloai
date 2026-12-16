package com.android.internal.telephony.util;

import android.os.Binder;
import com.android.net.module.annotation.NonNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public class BinderUtils {

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ThrowingRunnable<T extends Exception> {
        void run() throws Exception;
    }

    @FunctionalInterface
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
    public interface ThrowingSupplier<T, E extends Exception> {
        T get() throws Exception;
    }

    public static final <T extends Exception> void withCleanCallingIdentity(@NonNull ThrowingRunnable<T> throwingRunnable) throws Exception {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            throwingRunnable.run();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }

    public static final <T, E extends Exception> T withCleanCallingIdentity(@NonNull ThrowingSupplier<T, E> throwingSupplier) throws Exception {
        long clearCallingIdentity = Binder.clearCallingIdentity();
        try {
            return throwingSupplier.get();
        } finally {
            Binder.restoreCallingIdentity(clearCallingIdentity);
        }
    }
}
