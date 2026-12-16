package com.tencent.liteav.base.util;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class CustomHandler extends Handler {
    private static final long b = TimeUnit.SECONDS.toMillis(30);
    private final String a;
    private final Handler c;
    private Runnable d;

    public CustomHandler(Looper looper) {
        this(looper, null);
    }

    public final boolean a(Runnable runnable) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean post = post(b.a(runnable, countDownLatch));
        if (post) {
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return post;
    }

    public CustomHandler(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.c = new Handler(Looper.getMainLooper());
        this.d = new Runnable() { // from class: com.tencent.liteav.base.util.CustomHandler.1
            @Override // java.lang.Runnable
            public final void run() {
                LiteavLog.e(CustomHandler.this.a, "quit looper failed.");
            }
        };
        String str = "TXCHandler_" + hashCode();
        this.a = str;
        LiteavLog.i(str, "[" + Thread.currentThread().getName() + "]");
    }

    public static /* synthetic */ void b(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    public final boolean a(Runnable runnable, long j) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        boolean post = post(c.a(runnable, countDownLatch));
        if (post) {
            try {
                countDownLatch.await(j, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
        return post;
    }

    public static /* synthetic */ void a(Runnable runnable, CountDownLatch countDownLatch) {
        runnable.run();
        countDownLatch.countDown();
    }

    @SuppressLint({"NewApi"})
    public final void a() {
        post(e.a(this, d.a(this)));
        this.c.postDelayed(this.d, b);
    }

    public static /* synthetic */ boolean a(CustomHandler customHandler) {
        LiteavLog.i(customHandler.a, "queue idle handle.");
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
            customHandler.getLooper().quitSafely();
        } else {
            customHandler.getLooper().quit();
        }
        customHandler.c.removeCallbacks(customHandler.d);
        return false;
    }

    public static /* synthetic */ void a(CustomHandler customHandler, MessageQueue.IdleHandler idleHandler) {
        if (customHandler.getLooper() == Looper.getMainLooper()) {
            LiteavLog.e(customHandler.a, "try to quitLooper main looper!");
        } else {
            LiteavLog.i(customHandler.a, "add idle handle.");
            Looper.myQueue().addIdleHandler(idleHandler);
        }
    }
}
