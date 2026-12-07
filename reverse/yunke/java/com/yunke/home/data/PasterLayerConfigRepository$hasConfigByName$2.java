package com.yunke.home.data;
final class PasterLayerConfigRepository$hasConfigByName$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $pasterName;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$hasConfigByName$2(com.yunke.home.data.PasterLayerConfigRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$pasterName = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$hasConfigByName$2(this.this$0, this.$pasterName, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$hasConfigByName$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v1_5 = new IllegalStateException;
            v1_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_5;
        } else {
            Boolean v1_3;
            kotlin.e.b(p2);
            if (com.yunke.home.data.PasterLayerConfigRepository.a(this.this$0).hasConfigByName(this.$pasterName) <= 0) {
                v1_3 = 0;
            } else {
                v1_3 = 1;
            }
            return d4.a.a(v1_3);
        }
    }
}
