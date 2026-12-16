package android.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IAsyncTaskSchedulers {
    ScheduledExecutorService computeScheduler();

    ExecutorService ioScheduler();

    ScheduledExecutorService singleScheduler();
}
