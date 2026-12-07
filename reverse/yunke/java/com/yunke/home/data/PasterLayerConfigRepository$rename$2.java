package com.yunke.home.data;
final class PasterLayerConfigRepository$rename$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $id;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$rename$2(com.yunke.home.data.PasterLayerConfigRepository p1, long p2, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$name = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$rename$2(this.this$0, this.$id, this.$name, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$rename$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            return d4.a.c(com.yunke.home.data.PasterLayerConfigRepository.a(this.this$0).rename(this.$id, this.$name));
        }
    }
}
