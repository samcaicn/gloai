package com.android.internal.telephony.uicc.euicc.async;

import androidx.annotation.Nullable;
import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final class AsyncResultHelper {
    public static <T> void returnResult(final T t, final AsyncResultCallback<T> asyncResultCallback, @Nullable Handler handler) {
        if (handler == null) {
            asyncResultCallback.onResult(t);
        } else {
            handler.post(new Runnable() { // from class: com.android.internal.telephony.uicc.euicc.async.AsyncResultHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    AsyncResultCallback.this.onResult(t);
                }
            });
        }
    }

    public static void throwException(final Throwable th, final AsyncResultCallback<?> asyncResultCallback, @Nullable Handler handler) {
        if (handler == null) {
            asyncResultCallback.onException(th);
        } else {
            handler.post(new Runnable() { // from class: com.android.internal.telephony.uicc.euicc.async.AsyncResultHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    AsyncResultCallback.this.onException(th);
                }
            });
        }
    }

    private AsyncResultHelper() {
    }
}
