package com.yunke.home.ui.pasterbank.add.local;
final class LocalPasterViewModel$saveNewGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.PasterMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $videoMaterialEntities;
    int label;
    final synthetic com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel this$0;

    public LocalPasterViewModel$saveNewGroup$1(com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel p1, java.util.List p2, com.yunke.home.model.db.table.PasterMaterialGroupEntity p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$videoMaterialEntities = p2;
        this.$groupEntity = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1(this.this$0, this.$videoMaterialEntities, this.$groupEntity, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        IllegalArgumentException v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$2 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p8);
            kotlinx.coroutines.h0 v8_9 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$2 v1_1 = new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$id$1(this.this$0, this.$groupEntity, 0);
            this.label = 1;
            p8 = kotlinx.coroutines.g.e(v8_9, v1_1, this);
            if (p8 != v0_0) {
                if (((Integer) p8) == null) {
                    kotlinx.coroutines.h0 v8_3 = new kotlin.jvm.internal.Ref$IntRef();
                    com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$2 v1_4 = this.$videoMaterialEntities.iterator();
                    while (v1_4.hasNext()) {
                        v8_3.element = (v8_3.element + ((com.yunke.home.model.db.table.PasterMaterialEntity) v1_4.next()).getMaterialPasterCount());
                    }
                    this.$groupEntity.setMaterialPasterCount(v8_3.element);
                    kotlinx.coroutines.h0 v8_5 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$2 v1_7 = new com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel$saveNewGroup$1$2(this.this$0, this.$groupEntity, this.$videoMaterialEntities, 0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v8_5, v1_7, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    com.yunke.home.ui.pasterbank.add.local.LocalPasterViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("分组名称重复")));
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_2 != 2) {
                    Object v7_5 = new IllegalStateException;
                    v7_5("call to \'resume\' before \'invoke\' with coroutine");
                    throw v7_5;
                } else {
                    kotlin.e.b(p8);
                }
            }
        }
        return kotlin.l.a;
    }
}
