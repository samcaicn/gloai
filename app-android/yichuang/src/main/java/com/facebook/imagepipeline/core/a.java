package com.facebook.imagepipeline.core;

import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import java.util.concurrent.Executor;

/* compiled from: DefaultExecutorSupplier.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements e {
    private final Executor b;
    private final Executor c;
    private final Executor a = PThreadExecutorsUtils.newFixedThreadPool(2, new m(10, "FrescoIoBoundExecutor", true));
    private final Executor d = PThreadExecutorsUtils.newFixedThreadPool(1, new m(10, "FrescoLightWeightBackgroundExecutor", true));

    public a(int i) {
        this.b = PThreadExecutorsUtils.newFixedThreadPool(i, new m(10, "FrescoDecodeExecutor", true));
        this.c = PThreadExecutorsUtils.newFixedThreadPool(i, new m(10, "FrescoBackgroundExecutor", true));
    }

    @Override // com.facebook.imagepipeline.core.e
    public Executor a() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.core.e
    public Executor b() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.core.e
    public Executor c() {
        return this.b;
    }

    @Override // com.facebook.imagepipeline.core.e
    public Executor d() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.core.e
    public Executor e() {
        return this.d;
    }
}
