package com.ss.videoarch.a.d_;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* compiled from: LiveDataFetcher.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class c {
    private final ExecutorService a;
    private final com.ss.videoarch.a.d b;
    private Future c;

    public c(ExecutorService executorService, com.ss.videoarch.a.d dVar) {
        ExecutorService executorService2 = (ExecutorService) ZeusTransformUtils.wrapperContextForParams(executorService, ExecutorService.class, "com.byted.broadcast.lite");
        com.ss.videoarch.a.d dVar2 = (com.ss.videoarch.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.ss.videoarch.a.d_.class, "com.byted.broadcast.lite");
        this.a = executorService2;
        this.b = dVar2;
    }

    public void a() {
        Future future = this.c;
        if (future == null || future.isDone()) {
            return;
        }
        this.c.cancel(true);
        this.c = null;
    }
}
