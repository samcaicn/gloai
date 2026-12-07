package com.yunke.home.data;
final class PasterLayerConfigRepository$updateLayerConfig$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterLayerConfigEntity $config;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$updateLayerConfig$2(com.yunke.home.model.db.table.PasterLayerConfigEntity p1, com.yunke.home.data.PasterLayerConfigRepository p2, kotlin.coroutines.c p3)
    {
        this.$config = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$updateLayerConfig$2(this.$config, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$updateLayerConfig$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            this.$config.setUpdateTime(new java.util.Date());
            com.yunke.home.data.PasterLayerConfigRepository.a(this.this$0).update(this.$config);
            return kotlin.l.a;
        }
    }
}
