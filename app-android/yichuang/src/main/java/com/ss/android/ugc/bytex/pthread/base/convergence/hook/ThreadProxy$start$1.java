package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Ljava/lang/Thread;", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class ThreadProxy$start$1 extends Lambda implements Function1<Thread, ab> {
    final /* synthetic */ ThreadProxy this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadProxy$start$1(ThreadProxy threadProxy) {
        super(1);
        this.this$0 = threadProxy;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ ab invoke(Thread thread) {
        invoke2((Thread) ZeusTransformUtils.preCheckCast(thread, Thread.class, "com.byted.broadcast.lite"));
        return ab.a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Thread it) {
        AtomicInteger atomicInteger;
        AtomicInteger atomicInteger2;
        Thread thread;
        l.d(it, "it");
        atomicInteger = this.this$0.mRunState;
        atomicInteger.set(2);
        this.this$0.mAttachThread = it;
        try {
            thread = this.this$0.mDelegate;
            thread.run();
        } finally {
            this.this$0.mAttachThread = (Thread) ZeusTransformUtils.preCheckCast(null, Thread.class, "com.byted.broadcast.lite");
            atomicInteger2 = this.this$0.mRunState;
            atomicInteger2.set(-1);
        }
    }
}
