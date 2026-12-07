package com.yunke.home.ui.videobank.add.local;
final class LocalVideoTabViewModel$saveVideo$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $entities;
    final synthetic int $groupId;
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    final synthetic kotlin.jvm.internal.Ref$IntRef $order;
    final synthetic kotlin.Triple $videoTriple;
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel this$0;

    public LocalVideoTabViewModel$saveVideo$1$1(com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, kotlin.jvm.internal.Ref$IntRef p3, int p4, java.util.List p5, kotlin.Triple p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        this.$order = p3;
        this.$groupId = p4;
        this.$entities = p5;
        this.$videoTriple = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1(this.this$0, this.$localMedia, this.$order, this.$groupId, this.$entities, this.$videoTriple, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel$saveVideo$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p19)
    {
        Number v2_9;
        com.yunke.home.model.db.table.VideoMaterialEntity v1_2;
        Number v2_1;
        com.yunke.home.model.db.table.VideoMaterialEntity v1_1 = kotlin.coroutines.intrinsics.a.e();
        Number v2_3 = this.label;
        try {
            if (v2_3 == null) {
                kotlin.e.b(p19);
                Number v2_0 = com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.a(this.this$0);
                int v6_3 = this.$localMedia.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "getRealPath(...)");
                this.label = 1;
                v2_1 = v2_0.b("videos", v6_3, this);
                if (v2_1 != v1_1) {
                    int v9_2 = ((String) v2_1);
                    int v8_1 = this.$localMedia.getFileName();
                    int v10_2 = new java.util.Date();
                    int v11_2 = new java.util.Date();
                    Number v2_4 = this.$order;
                    int v15 = (v2_4.element + 1);
                    v2_4.element = v15;
                    int v12_1 = this.$localMedia.getDuration();
                    int v14_1 = this.$localMedia.getFileName();
                    com.yunke.home.model.response.VideoLibrary v7_2 = this.$groupId;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1);
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v14_1);
                    com.yunke.home.model.vo.ChooseVideoLibraryVO v5_4 = new com.yunke.home.model.db.table.VideoMaterialEntity(0, v7_2, v8_1, v9_2, v10_2, v11_2, v12_1, v14_1, v15, 1, 0);
                    Number v2_8 = com.yunke.home.ui.videobank.add.local.LocalVideoTabViewModel.b(this.this$0);
                    this.L$0 = v5_4;
                    this.label = 2;
                    v2_9 = v2_8.h(v5_4, this);
                    if (v2_9 != v1_1) {
                        v1_2 = v5_4;
                    } else {
                        return v1_1;
                    }
                } else {
                    return v1_1;
                }
            } else {
                if (v2_3 == 1) {
                    kotlin.e.b(p19);
                    v2_1 = p19;
                } else {
                    if (v2_3 != 2) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    } else {
                        v1_2 = ((com.yunke.home.model.db.table.VideoMaterialEntity) this.L$0);
                        kotlin.e.b(p19);
                        v2_9 = p19;
                    }
                }
            }
        } catch (Boolean v0_2) {
            timber.log.Timber.a.s(v0_2);
            return kotlin.l.a;
        }
        Boolean v0_1;
        java.util.List v4_1 = this.$entities;
        com.yunke.home.model.response.VideoLibrary v7_3 = String.valueOf(((Number) v2_9).longValue());
        int v8_2 = v1_2.getFileAliasing();
        int v9_3 = v1_2.getFilePath();
        int v10_3 = v1_2.getVideoDuration();
        int v12_2 = ((Number) this.$videoTriple.getSecond()).intValue();
        int v13_1 = ((Number) this.$videoTriple.getThird()).intValue();
        Boolean v0_11 = v1_2.getCreateTime();
        if (v0_11 == null) {
            v0_1 = 0;
        } else {
            v0_1 = a3.k.e(v0_11);
        }
        return d4.a.a(v4_1.add(new com.yunke.home.model.vo.ChooseVideoLibraryVO(0, new com.yunke.home.model.response.VideoLibrary(v7_3, v8_2, v9_3, v10_3, v12_2, v13_1, v0_1), v1_2.getOrder(), 0, 0, 0, 57, 0)));
    }
}
