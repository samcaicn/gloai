package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$updateGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $videoMaterialEntities;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$updateGroup$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p1, com.yunke.home.model.db.table.PasterMaterialGroupEntity p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupEntity = p2;
        this.$videoMaterialEntities = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1(this.this$0, this.$groupEntity, this.$videoMaterialEntities, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        java.util.ArrayList v0_1;
        java.util.ArrayList v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p11);
            com.yunke.home.model.db.dao.PasterMaterialDao v7 = com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).pasterMaterialDao();
            java.util.ArrayList v8_1 = new java.util.ArrayList();
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel v11_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1$1 v3_1 = new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$updateGroup$1$1(this.$videoMaterialEntities, this.this$0, this.$groupEntity, v7, v8_1, 0);
            this.L$0 = v8_1;
            this.label = 1;
            if (kotlinx.coroutines.g.e(v11_2, v3_1, this) != v0_0) {
                v0_1 = v8_1;
            } else {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                v0_1 = ((java.util.List) this.L$0);
                kotlin.e.b(p11);
            }
        }
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.a(this.this$0, v0_1, d4.a.d(this.$groupEntity.getId()));
        return kotlin.l.a;
    }
}
