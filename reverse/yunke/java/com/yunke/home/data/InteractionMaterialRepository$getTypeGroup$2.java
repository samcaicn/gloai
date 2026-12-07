package com.yunke.home.data;
final class InteractionMaterialRepository$getTypeGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    int label;

    public InteractionMaterialRepository$getTypeGroup$2(int p1, kotlin.coroutines.c p2)
    {
        this.$groupId = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$getTypeGroup$2(this.$groupId, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$getTypeGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.List v1_7 = new IllegalStateException;
            v1_7("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_7;
        } else {
            kotlin.e.b(p2);
            if (this.$groupId != -1) {
                return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getTypeGroup(this.$groupId);
            } else {
                return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getTypeGroup();
            }
        }
    }
}
