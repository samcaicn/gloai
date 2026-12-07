package com.yunke.home.data.checker;
final class NetworkEnvChecker$processChecker$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.data.checker.NetworkEnvChecker this$0;

    public NetworkEnvChecker$processChecker$2(com.yunke.home.data.checker.NetworkEnvChecker p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.data.checker.NetworkEnvChecker$processChecker$2 v0_1 = new com.yunke.home.data.checker.NetworkEnvChecker$processChecker$2(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.checker.NetworkEnvChecker$processChecker$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.vo.LiveCheckVO v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p11);
            String v11_3 = ((kotlinx.coroutines.flow.d) this.L$0);
            if (com.android.sdk.net.NetContext.Companion.get().isConnected()) {
                com.yunke.home.model.vo.LiveCheckVO v1_4 = com.yunke.home.model.vo.LiveCheckVO.Companion.success(this.this$0.c(), "网络环境准备就绪");
                this.label = 2;
                if (v11_3.emit(v1_4, this) != v0) {
                    return kotlin.l.a;
                }
            } else {
                com.yunke.home.model.vo.LiveCheckVO v1_6 = com.yunke.home.model.vo.LiveCheckVO$Companion.error$default(com.yunke.home.model.vo.LiveCheckVO.Companion, this.this$0.c(), "网络未连接", 0, 4, 0);
                this.label = 1;
                if (v11_3.emit(v1_6, this) != v0) {
                    return kotlin.l.a;
                }
            }
            return v0;
        } else {
            if (v1_3 == 1) {
                kotlin.e.b(p11);
                return kotlin.l.a;
            } else {
                if (v1_3 != 2) {
                    kotlin.l v10_4 = new IllegalStateException;
                    v10_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_4;
                } else {
                    kotlin.e.b(p11);
                }
            }
        }
        return kotlin.l.a;
    }
}
