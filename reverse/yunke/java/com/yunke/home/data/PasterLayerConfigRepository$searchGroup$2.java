package com.yunke.home.data;
final class PasterLayerConfigRepository$searchGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $keyword;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$searchGroup$2(com.yunke.home.data.PasterLayerConfigRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$keyword = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$searchGroup$2(this.this$0, this.$keyword, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$searchGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            String v3_1 = com.yunke.home.data.PasterLayerConfigRepository.b(this.this$0);
            IllegalStateException v2_1 = this.$keyword;
            int v0_2 = new StringBuilder();
            v0_2.append("%");
            v0_2.append(v2_1);
            v0_2.append("%");
            return v3_1.searchMaterialGroup(v0_2.toString(), 100, 0);
        }
    }
}
