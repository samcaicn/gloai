package com.lynx.tasm.image;

import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: ImageProcessorThreadPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class f {
    private static volatile Executor a;

    private f() {
    }

    public static Executor a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = a("lynx-image-thread", 5, 3);
                }
            }
        }
        return a;
    }

    private static ExecutorService a(final String str, final int i, int i2) {
        return new PThreadPoolExecutor(i2, i2, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.lynx.tasm.image.f.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
                thread.setName(str);
                thread.setPriority(i);
                return thread;
            }
        });
    }
}
