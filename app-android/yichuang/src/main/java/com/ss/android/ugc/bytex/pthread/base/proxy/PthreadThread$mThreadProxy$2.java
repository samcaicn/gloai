package com.ss.android.ugc.bytex.pthread.base.proxy;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadProxy;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadProxy;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class PthreadThread$mThreadProxy$2 extends Lambda implements Function0<ThreadProxy> {
    final /* synthetic */ PthreadThread this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PthreadThread$mThreadProxy$2(PthreadThread pthreadThread) {
        super(0);
        this.this$0 = pthreadThread;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final ThreadProxy invoke() {
        if (SuperThreadPool.INSTANCE.isEnable(1)) {
            return new ThreadProxy((Thread) ZeusTransformUtils.preCheckCast(this.this$0, Thread.class, "com.byted.broadcast.lite"), false, 2, null);
        }
        return null;
    }
}
