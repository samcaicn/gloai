package org.chromium.base.task;

import WV.C0912de;
import WV.FT;
import WV.InterfaceC1025fO;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.base.ThreadUtils;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PostTask {
    public static final Object a = new Object();
    public static ArrayList b = new ArrayList();
    public static volatile boolean c;
    public static final C0912de d;
    public static final FT[] e;

    /* JADX WARN: Type inference failed for: r1v0, types: [WV.de, java.util.concurrent.ThreadPoolExecutor] */
    static {
        ?? threadPoolExecutor = new ThreadPoolExecutor(C0912de.a, C0912de.b, 30L, TimeUnit.SECONDS, C0912de.d, C0912de.c);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        d = threadPoolExecutor;
        e = new FT[9];
        for (int i = 0; i <= 5; i++) {
            FT[] ftArr = e;
            TaskRunnerImpl taskRunnerImpl = new TaskRunnerImpl(i, 0, "TaskRunnerImpl");
            TaskRunnerImpl.a();
            ftArr[i] = taskRunnerImpl;
        }
        for (int i2 = 6; i2 <= 8; i2++) {
            e[i2] = new TaskRunnerImpl(i2, 2, "UiThreadTaskRunner");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [org.chromium.base.task.TaskRunnerImpl, WV.gO, WV.fO] */
    public static InterfaceC1025fO a(int i) {
        if (i >= 6) {
            return (InterfaceC1025fO) e[i];
        }
        ?? taskRunnerImpl = new TaskRunnerImpl(i, 1, "SequencedTaskRunnerImpl");
        taskRunnerImpl.p = new AtomicInteger();
        return taskRunnerImpl;
    }

    public static void b(int i, Runnable runnable, long j) {
        ((TaskRunnerImpl) e[i]).d(runnable, j);
    }

    public static void c(int i, Runnable runnable) {
        b(i, runnable, 0L);
    }

    public static void d(int i, Runnable runnable) {
        boolean z;
        if (i >= 6) {
            z = ThreadUtils.f();
        } else {
            z = false;
        }
        if (z) {
            runnable.run();
        } else {
            c(i, runnable);
        }
    }

    public static void onNativeSchedulerReady() {
        ArrayList arrayList;
        if (!c) {
            c = true;
            synchronized (a) {
                arrayList = b;
                b = null;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((TaskRunnerImpl) obj).b();
            }
        }
    }
}
