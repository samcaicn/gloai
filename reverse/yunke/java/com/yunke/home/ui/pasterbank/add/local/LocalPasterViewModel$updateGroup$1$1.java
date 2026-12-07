package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$updateGroup$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $newList;
    final synthetic com.yunke.home.model.db.dao.PasterMaterialDao $videoMaterialDao;
    final synthetic java.util.List $videoMaterialEntities;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$updateGroup$1$1(java.util.List p1, com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p2, com.yunke.home.model.db.table.PasterMaterialGroupEntity p3, com.yunke.home.model.db.dao.PasterMaterialDao p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        this.$videoMaterialEntities = p1;
        this.this$0 = p2;
        this.$groupEntity = p3;
        this.$videoMaterialDao = p4;
        this.$newList = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1$1 v0_1 = new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1$1(this.$videoMaterialEntities, this.this$0, this.$groupEntity, this.$videoMaterialDao, this.$newList, p9);
        v0_1.L$0 = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v8_1 = new IllegalStateException;
            v8_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v8_1;
        } else {
            int v9_2;
            kotlin.e.b(p9);
            int v9_1 = this.$videoMaterialEntities;
            int v0_1 = 0;
            if (v9_1 == 0) {
                v9_2 = 0;
            } else {
                v9_2 = v9_1.size();
            }
            long v2_0 = this.$videoMaterialDao;
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v3 = this.this$0;
            java.util.List v4 = this.$newList;
            com.yunke.home.model.db.dao.PasterMaterialGroupDao v1_1 = this.$videoMaterialEntities.iterator();
            while (v1_1.hasNext()) {
                int v5_2 = ((com.yunke.home.model.db.table.PasterMaterialEntity) v1_1.next());
                if (v2_0.isExist(v5_2.getId()) == null) {
                    d4.a.a(v4.add(v5_2));
                } else {
                    d4.a.d(com.yunke.home.model.db.MaterialDatabase.Companion.get(v3.getApplication()).pasterMaterialDao().addVoiceMaterial(v5_2));
                }
                v0_1 += v5_2.getMaterialPasterCount();
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialGroupDao().updateGroup(this.$groupEntity.getId(), v9_2, v0_1);
            return kotlin.l.a;
        }
    }
}
