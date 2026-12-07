package com.yunke.home.data;
final class InteractionMaterialRepository$isGroupExist$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    int label;

    public InteractionMaterialRepository$isGroupExist$2(String p1, kotlin.coroutines.c p2)
    {
        this.$name = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$isGroupExist$2(this.$name, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$isGroupExist$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            if (com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialGroupDao().getGroupByName(this.$name) == null) {
                v1_3 = 0;
            } else {
                v1_3 = 1;
            }
            return d4.a.a(v1_3);
        }
    }
}
