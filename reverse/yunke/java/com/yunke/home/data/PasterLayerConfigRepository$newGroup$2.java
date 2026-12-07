package com.yunke.home.data;
final class PasterLayerConfigRepository$newGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupName;
    int label;
    final synthetic com.yunke.home.data.PasterLayerConfigRepository this$0;

    public PasterLayerConfigRepository$newGroup$2(String p1, com.yunke.home.data.PasterLayerConfigRepository p2, kotlin.coroutines.c p3)
    {
        this.$groupName = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.PasterLayerConfigRepository$newGroup$2(this.$groupName, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterLayerConfigRepository$newGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v9_5 = new IllegalStateException;
            v9_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v9_5;
        } else {
            kotlin.e.b(p10);
            return d4.a.d(com.yunke.home.data.PasterLayerConfigRepository.b(this.this$0).upsertGroup(new com.yunke.home.model.db.table.PasterLayerGroupEntity(0, this.$groupName, new java.util.Date(), new java.util.Date(), 1, 0)));
        }
    }
}
