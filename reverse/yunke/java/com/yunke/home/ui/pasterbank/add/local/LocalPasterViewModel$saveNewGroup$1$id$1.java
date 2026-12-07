package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$saveNewGroup$1$id$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity $groupEntity;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$saveNewGroup$1$id$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p1, com.yunke.home.model.db.table.PasterMaterialGroupEntity p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$groupEntity = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$id$1(this.this$0, this.$groupEntity, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$id$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            return com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialGroupDao().getVoiceMaterialGroupFromName(this.$groupEntity.getGroupName());
        }
    }
}
