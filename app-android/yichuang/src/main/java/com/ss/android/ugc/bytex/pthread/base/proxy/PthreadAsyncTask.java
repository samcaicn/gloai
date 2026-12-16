package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.AsyncTask;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class PthreadAsyncTask<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static Executor THREAD_POOL_EXECUTOR = new PThreadPoolExecutor(0, 20, 3, TimeUnit.MILLISECONDS, new SynchronousQueue(), new DefaultThreadFactory("PthreadAsyncTask"));

    public static void execute(Runnable runnable) {
        THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
    }

    public final AsyncTask<Params, Progress, Result> execute1(Params... paramsArr) {
        return executeOnExecutor(THREAD_POOL_EXECUTOR, paramsArr);
    }
}
