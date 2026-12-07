package com.yunke.home.data;
final class PasterMaterialRepository$newGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $groupName;
    int label;

    public PasterMaterialRepository$newGroup$2(String p1, kotlin.coroutines.c p2)
    {
        this.$groupName = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.data.PasterMaterialRepository$newGroup$2(this.$groupName, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.PasterMaterialRepository$newGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v10_3 = new IllegalStateException;
            v10_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v10_3;
        } else {
            kotlin.e.b(p11);
            com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().pasterMaterialGroupDao().upsertVoiceMaterialGroup(new com.yunke.home.model.db.table.PasterMaterialGroupEntity(0, this.$groupName, new java.util.Date(), new java.util.Date(), 0, 0, 49, 0));
            return d4.a.a(1);
        }
    }
}
