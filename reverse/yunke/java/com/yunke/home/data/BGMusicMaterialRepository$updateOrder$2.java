package com.yunke.home.data;
final class BGMusicMaterialRepository$updateOrder$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $id;
    final synthetic int $order;
    int label;

    public BGMusicMaterialRepository$updateOrder$2(long p1, int p3, kotlin.coroutines.c p4)
    {
        this.$id = p1;
        this.$order = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.BGMusicMaterialRepository$updateOrder$2(this.$id, this.$order, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.BGMusicMaterialRepository$updateOrder$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().bgMusicMaterialDao().updateOrder(this.$id, this.$order);
            return kotlin.l.a;
        }
    }
}
