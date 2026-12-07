package com.yunke.helper.autoTask;
final class AiOpenUtil$g extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    Object a;
    int b;
    final synthetic boolean c;
    final synthetic android.content.Context d;

    AiOpenUtil$g(boolean p1, android.content.Context p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p3, kotlin.coroutines.Continuation p4)
    {
        return new com.yunke.helper.autoTask.AiOpenUtil$g(this.c, this.d, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.autoTask.AiOpenUtil$g) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p8)
    {
        long v1_2;
        android.content.Context v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        long v1_1 = this.b;
        if (v1_1 == 0) {
            kotlin.ResultKt.throwOnFailure(p8);
            com.yunke.util.j.a("锁屏解锁", "---亮屏操作111");
            if (com.yunke.helper.utils.k.d(com.yunke.helper.UiApp.mContext)) {
                com.yunke.util.j.a("锁屏解锁", "---亮屏操作222");
                if (this.c) {
                    v1_2 = new com.yunke.rpa.api.Device(com.yunke.helper.UiApp.mContext);
                    this.a = v1_2;
                    this.b = 1;
                    if (kotlinx.coroutines.DelayKt.delay(500, this) != v0_0) {
                        if (!v1_2.g()) {
                            v1_2.l();
                            this.a = 0;
                            this.b = 2;
                            if (kotlinx.coroutines.DelayKt.delay(2000, this) != v0_0) {
                                com.yunke.util.j.a("锁屏解锁", "---亮屏操作");
                            } else {
                                return v0_0;
                            }
                        } else {
                            com.yunke.util.j.a("锁屏解锁", "---亮屏操作是打开状态");
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                }
            } else {
                com.yunke.util.j.d("---非工作机，不走页面解锁---");
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v1_1 == 1) {
                v1_2 = ((com.yunke.rpa.api.Device) this.a);
                kotlin.ResultKt.throwOnFailure(p8);
            } else {
                if (v1_1 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p8);
                }
            }
        }
        com.yunke.helper.autoTask.AiOpenUtil.a.n(this.d);
        return kotlin.Unit.INSTANCE;
    }
}
