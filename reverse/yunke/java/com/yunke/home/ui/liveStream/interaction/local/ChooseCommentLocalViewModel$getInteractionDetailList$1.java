package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseCommentLocalViewModel$getInteractionDetailList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $groupId;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $pageNo;
    final synthetic com.yunke.api.live.model.RoomType $roomType;
    final synthetic java.util.List $selectedList;
    final synthetic int $type;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel this$0;

    public ChooseCommentLocalViewModel$getInteractionDetailList$1(com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel p1, com.yunke.api.live.model.LivePlatform p2, int p3, int p4, int p5, com.yunke.api.live.model.RoomType p6, java.util.List p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$livePlatform = p2;
        this.$groupId = p3;
        this.$type = p4;
        this.$pageNo = p5;
        this.$roomType = p6;
        this.$selectedList = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel$getInteractionDetailList$1(this.this$0, this.$livePlatform, this.$groupId, this.$type, this.$pageNo, this.$roomType, this.$selectedList, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel$getInteractionDetailList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p15)
    {
        java.util.List v1_5;
        com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel v8_1;
        java.util.Iterator v5_3;
        int v4_1;
        java.util.List v7_1;
        com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel v11;
        java.util.List v6_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p15);
            int v4_5 = com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.a(this.this$0);
            java.util.Iterator v5_0 = this.$livePlatform.getValue();
            java.util.List v6_0 = this.$groupId;
            java.util.List v7_0 = this.$type;
            com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel v8_0 = (this.$pageNo * com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.b(this.this$0));
            String v9_1 = com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.b(this.this$0);
            boolean v10_0 = this.$roomType;
            this.label = 1;
            v11 = this;
            p15 = v4_5.f(v5_0, v6_0, v7_0, v8_0, v9_1, v10_0, this);
            if (p15 != v0) {
                v8_1 = v11.this$0;
                v5_3 = ((Iterable) p15).iterator();
                v7_1 = v11.$selectedList;
                v1_5 = new java.util.ArrayList(kotlin.collections.p.t(((Iterable) p15), 10));
                if (!v5_3.hasNext()) {
                    com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.c(v11.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) v1_5)));
                    return kotlin.l.a;
                } else {
                    v4_1 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) v5_3.next());
                    int v14_6 = com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.a(v8_1);
                    String v9_0 = v4_1.getId();
                    v11.L$0 = v8_1;
                    v11.L$1 = v7_1;
                    v11.L$2 = v1_5;
                    v11.L$3 = v5_3;
                    v11.L$4 = v4_1;
                    v11.L$5 = v1_5;
                    v11.label = 2;
                    p15 = v14_6.h(v9_0, v11);
                    if (p15 != v0) {
                        v6_1 = v1_5;
                        int v14_9 = 0;
                        if ((v7_1 == null) || (!v7_1.isEmpty())) {
                            String v9_3 = v7_1.iterator();
                            while (v9_3.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.InteractionAction) v9_3.next()).getId(), String.valueOf(v4_1.getId()))) {
                                    v14_9 = 1;
                                    break;
                                }
                            }
                        }
                        v1_5.add(new com.yunke.home.model.vo.ChooseInteractionVO(v14_9, v4_1.getName(), v4_1.getType(), com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel.d(v8_1, v4_1, ((java.util.List) p15))));
                        v1_5 = v6_1;
                    }
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.e.b(p15);
                v11 = this;
            } else {
                if (v1_3 != 2) {
                    int v14_8 = new IllegalStateException;
                    v14_8("call to \'resume\' before \'invoke\' with coroutine");
                    throw v14_8;
                } else {
                    v1_5 = ((java.util.Collection) this.L$5);
                    v4_1 = ((com.yunke.home.model.db.table.InteractionMaterialEntity) this.L$4);
                    v5_3 = ((java.util.Iterator) this.L$3);
                    v6_1 = ((java.util.Collection) this.L$2);
                    v7_1 = ((java.util.List) this.L$1);
                    v8_1 = ((com.yunke.home.ui.liveStream.interaction.local.ChooseCommentLocalViewModel) this.L$0);
                    kotlin.e.b(p15);
                    v11 = this;
                }
            }
        }
        return v0;
    }
}
