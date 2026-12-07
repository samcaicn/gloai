package com.yunke.home.data;
final class InteractionMaterialRepository$newGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    int label;

    public InteractionMaterialRepository$newGroup$2(String p1, kotlin.coroutines.c p2)
    {
        this.$name = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$newGroup$2(this.$name, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$newGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v8_5 = new IllegalStateException;
            v8_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_5;
        } else {
            kotlin.e.b(p9);
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialGroupDao().upsertGroup(new com.yunke.home.model.db.table.InteractionMaterialGroupEntity(0, this.$name, new java.util.Date(), new java.util.Date(), 1, 0));
            return kotlin.l.a;
        }
    }
}
