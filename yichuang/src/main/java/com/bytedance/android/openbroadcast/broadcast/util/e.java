package com.bytedance.android.openbroadcast.broadcast.util;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.geckox.Constants;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ThreadUtils.kt */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b\u001a\u0006\u0010\n\u001a\u00020\u000b\u001a\u001c\u0010\f\u001a\u00020\u00062\u000e\b\u0004\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0086\bø\u0001\u0000\u001a\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000f\u001a\u0016\u0010\f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\u000f\u001a\u001c\u0010\u0012\u001a\u00020\u00062\u000e\b\u0004\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0086\bø\u0001\u0000\u001a\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000f\u001a\u001c\u0010\u0013\u001a\u00020\u00062\u000e\b\u0004\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000eH\u0086\bø\u0001\u0000\u001a\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000f\u001a$\u0010\u0012\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u00020\u00060\u000e*\u0002H\u0014H\u0087\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0012\u0010\u0012\u001a\u00020\u0006*\u00020\u000fH\u0087\b¢\u0006\u0002\b\u0015\u001a$\u0010\u0013\u001a\u00020\u0006\"\u000e\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u00020\u00060\u000e*\u0002H\u0014H\u0087\b¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0012\u0010\u0013\u001a\u00020\u0006*\u00020\u000fH\u0087\b¢\u0006\u0002\b\u0017\"\u0016\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0018"}, d2 = {"executor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "mainHandler", "Landroid/os/Handler;", "assertCallInMainThread", "", "funcName", "", "assertNotCallInMainThread", "isMainThread", "", "postRunInMainThread", "task", "Lkotlin/Function0;", "Ljava/lang/Runnable;", "delayMillis", "", "runInBackground", "runInMainThread", "T", "runInBackgroundThread", "(Lkotlin/jvm/functions/Function0;)V", "runInUIThread", "ds_broadcast_plugin_release"}, k = 2, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class e {
    private static final ExecutorService a = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("ThreadUtilsKt"));
    private static final Handler b = new Handler(Looper.getMainLooper());

    public static final void a(Runnable runnable) {
        l.e(runnable, "task");
        a.execute(runnable);
    }

    public static final void b(Runnable runnable) {
        l.e(runnable, "task");
        b.post(runnable);
    }

    public static final void a(long j, Runnable runnable) {
        l.e(runnable, "task");
        b.postDelayed(runnable, j);
    }

    public static final boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static final void a(String str) {
        l.e(str, "funcName");
        if (a()) {
            return;
        }
        throw new IllegalStateException(('[' + str + "] most be called in main thread").toString());
    }
}
