package com.yunke.home.data;
final class InteractionMaterialRepository$getInteractionDetailList$4 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic int $livePlatform;
    final synthetic int $offset;
    final synthetic int $pageSize;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic int $type;
    int label;
    final synthetic com.yunke.home.data.InteractionMaterialRepository this$0;

    public InteractionMaterialRepository$getInteractionDetailList$4(com.yunke.api.live.model.RoomType p1, com.yunke.home.data.InteractionMaterialRepository p2, int p3, int p4, int p5, int p6, int p7, kotlin.coroutines.c p8)
    {
        this.$roomType = p1;
        this.this$0 = p2;
        this.$type = p3;
        this.$groupId = p4;
        this.$livePlatform = p5;
        this.$pageSize = p6;
        this.$offset = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$4(this.$roomType, this.this$0, this.$type, this.$groupId, this.$livePlatform, this.$pageSize, this.$offset, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.InteractionMaterialRepository$getInteractionDetailList$4) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            java.util.List v6_1 = new IllegalStateException;
            v6_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_1;
        } else {
            com.yunke.home.model.db.MaterialDatabase v7_3;
            kotlin.e.b(p7);
            if ((this.$roomType != com.yunke.api.live.model.RoomType.CAMERA_SCENE) && (!com.yunke.home.data.InteractionMaterialRepository.a(this.this$0))) {
                v7_3 = 0;
            } else {
                v7_3 = 1;
            }
            int v5_0 = v7_3;
            if (this.$type != -1) {
                if (this.$groupId != -1) {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getByTypeAndGroupId(this.$livePlatform, this.$groupId, this.$type, this.$pageSize, this.$offset);
                } else {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getByType(this.$livePlatform, this.$type, this.$pageSize, this.$offset);
                }
            } else {
                if (this.$groupId != -1) {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getListByGroupId(this.$livePlatform, this.$groupId, this.$pageSize, this.$offset, v5_0);
                } else {
                    return com.yunke.home.model.db.MaterialDatabase.Companion.getInstance().interactionMaterialDao().getList(this.$livePlatform, this.$pageSize, this.$offset, v5_0);
                }
            }
        }
    }
}
