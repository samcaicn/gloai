package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$saveNewGroup$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.VideoMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $videoMaterialEntities;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$saveNewGroup$1(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p1, com.yunke.home.model.db.table.VideoMaterialGroupEntity p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupEntity = p2;
        this.$videoMaterialEntities = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1(this.this$0, this.$groupEntity, this.$videoMaterialEntities, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        IllegalArgumentException v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p8);
            kotlinx.coroutines.h0 v8_6 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1 v1_1 = new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$id$1(this.this$0, this.$groupEntity, 0);
            this.label = 1;
            p8 = kotlinx.coroutines.g.e(v8_6, v1_1, this);
            if (p8 != v0_0) {
                if (((Integer) p8) == null) {
                    kotlinx.coroutines.h0 v8_2 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1 v1_4 = new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1(this.this$0, this.$groupEntity, this.$videoMaterialEntities, 0);
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v8_2, v1_4, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("分组名称重复")));
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_2 == 1) {
                kotlin.e.b(p8);
            } else {
                if (v1_2 != 2) {
                    kotlin.l v7_5 = new IllegalStateException;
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
