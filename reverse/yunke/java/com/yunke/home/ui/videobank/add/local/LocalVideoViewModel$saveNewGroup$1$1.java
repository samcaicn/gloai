package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$saveNewGroup$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.VideoMaterialGroupEntity $groupEntity;
    final synthetic java.util.List $videoMaterialEntities;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$saveNewGroup$1$1(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p1, com.yunke.home.model.db.table.VideoMaterialGroupEntity p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$groupEntity = p2;
        this.$videoMaterialEntities = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1(this.this$0, this.$groupEntity, this.$videoMaterialEntities, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$saveNewGroup$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_3 = new IllegalStateException;
            v2_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_3;
        } else {
            kotlin.e.b(p3);
            com.yunke.home.ui.videobank.add.local.LocalVideoViewModel.a(this.this$0, this.$videoMaterialEntities, d4.a.c(((int) com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialGroupDao().addVideoMaterialGroup(this.$groupEntity))));
            return kotlin.l.a;
        }
    }
}
