package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

import com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\u0003J\u0006\u0010\u0013\u001a\u00020\u0003J\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0003R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/AdaptiveThreadPoolExecutor;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/IExecutor;", "corePoolSize", "", "maxPoolSize", "mDredgeHandler", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler;", "(IILcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler;)V", "mExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "getMExecutor", "()Ljava/util/concurrent/ThreadPoolExecutor;", "mExecutor$delegate", "Lkotlin/Lazy;", "execute", "", "runnable", "Ljava/lang/Runnable;", "getCorePoolSize", "getMaxPoolSize", "setCorePoolSize", "setMaxPoolSize", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AdaptiveThreadPoolExecutor implements IExecutor {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(AdaptiveThreadPoolExecutor.class), "mExecutor", "getMExecutor()Ljava/util/concurrent/ThreadPoolExecutor;")), KProperty.class, "com.byted.broadcast.lite")};
    private final DredgeHandler mDredgeHandler;
    private final Lazy mExecutor$delegate;

    public AdaptiveThreadPoolExecutor(int i, int i2, DredgeHandler mDredgeHandler) {
        l.d(mDredgeHandler, "mDredgeHandler");
        this.mDredgeHandler = mDredgeHandler;
        this.mExecutor$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new AdaptiveThreadPoolExecutor$mExecutor$2(this, i, i2), Function0.class, "com.byted.broadcast.lite"));
    }

    private final ThreadPoolExecutor getMExecutor() {
        Lazy lazy = this.mExecutor$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (ThreadPoolExecutor) ZeusTransformUtils.preCheckCast(lazy.a(), ThreadPoolExecutor.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.executor.IExecutor
    public void execute(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "runnable");
        getMExecutor().execute(runnable2);
        this.mDredgeHandler.requestDredgePrepare();
    }

    public final int getCorePoolSize() {
        return getMExecutor().getCorePoolSize();
    }

    public final int getMaxPoolSize() {
        return getMExecutor().getMaximumPoolSize();
    }

    public final void setCorePoolSize(int corePoolSize) {
        getMExecutor().setCorePoolSize(corePoolSize);
    }

    public final void setMaxPoolSize(int maxPoolSize) {
        getMExecutor().setMaximumPoolSize(maxPoolSize);
    }
}
