package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$updateGroup$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.VideoMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $newList;
    final synthetic com.yunke.home.model.db.dao.VideoMaterialDao $videoMaterialDao;
    final synthetic java.util.List $videoMaterialEntities;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$updateGroup$1$1(com.yunke.home.model.db.table.VideoMaterialGroupEntity p1, java.util.List p2, com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p3, com.yunke.home.model.db.dao.VideoMaterialDao p4, java.util.List p5, kotlin.coroutines.c p6)
    {
        this.$groupEntity = p1;
        this.$videoMaterialEntities = p2;
        this.this$0 = p3;
        this.$videoMaterialDao = p4;
        this.$newList = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$updateGroup$1$1 v0_1 = new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$updateGroup$1$1(this.$groupEntity, this.$videoMaterialEntities, this.this$0, this.$videoMaterialDao, this.$newList, p9);
        v0_1.L$0 = p8;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$updateGroup$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v9_1 = new IllegalStateException;
            v9_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v9_1;
        } else {
            kotlin.e.b(p10);
            int v10_2 = this.$groupEntity.getFileCount();
            long v0_2 = this.$groupEntity.getAllVideoDuration();
            android.app.Application v3_0 = this.$videoMaterialDao;
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel v4 = this.this$0;
            java.util.List v5 = this.$newList;
            com.yunke.home.model.db.dao.VideoMaterialGroupDao v2_1 = this.$videoMaterialEntities.iterator();
            while (v2_1.hasNext()) {
                boolean v6_2 = ((com.yunke.home.model.db.table.VideoMaterialEntity) v2_1.next());
                if (v3_0.isExist(v6_2.getId()) == null) {
                    v10_2++;
                    v0_2 += v6_2.getVideoDuration();
                    d4.a.a(v5.add(v6_2));
                } else {
                    com.yunke.home.model.db.MaterialDatabase.Companion.get(v4.getApplication()).videoMaterialDao().updateOrder(v6_2.getId(), v6_2.getOrder());
                }
            }
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialGroupDao().updateGroup(this.$groupEntity.getId(), v10_2, v0_2);
            return kotlin.l.a;
        }
    }
}
