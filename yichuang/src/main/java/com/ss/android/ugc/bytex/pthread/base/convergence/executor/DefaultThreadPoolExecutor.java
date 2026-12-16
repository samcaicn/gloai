package com.ss.android.ugc.bytex.pthread.base.convergence.executor;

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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/DefaultThreadPoolExecutor;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/IExecutor;", "()V", "mExecutor", "Ljava/util/concurrent/ThreadPoolExecutor;", "getMExecutor", "()Ljava/util/concurrent/ThreadPoolExecutor;", "mExecutor$delegate", "Lkotlin/Lazy;", "execute", "", "runnable", "Ljava/lang/Runnable;", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DefaultThreadPoolExecutor implements IExecutor {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(DefaultThreadPoolExecutor.class), "mExecutor", "getMExecutor()Ljava/util/concurrent/ThreadPoolExecutor;")), KProperty.class, "com.byted.broadcast.lite")};
    private final Lazy mExecutor$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(DefaultThreadPoolExecutor$mExecutor$2.INSTANCE, Function0.class, "com.byted.broadcast.lite"));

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
    }
}
