package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$saveInteraction$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.db.table.InteractionMaterialEntity $interactionMaterialEntity;
    final synthetic java.util.List $interactionMaterialVoiceEntities;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$saveInteraction$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, java.util.List p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$interactionMaterialEntity = p2;
        this.$interactionMaterialVoiceEntities = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$saveInteraction$1(this.this$0, this.$interactionMaterialEntity, this.$interactionMaterialVoiceEntities, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$saveInteraction$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p10);
            com.yunke.home.data.InteractionMaterialRepository v10_11 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.b(this.this$0);
            java.util.List v1_0 = this.$interactionMaterialEntity;
            this.label = 1;
            p10 = v10_11.n(v1_0, this);
            if (p10 != v0) {
                long v3_0 = ((Number) p10).longValue();
                if (this.$interactionMaterialEntity.getId() != 0) {
                    v3_0 = this.$interactionMaterialEntity.getId();
                }
                java.util.List v1_2 = this.$interactionMaterialEntity;
                com.yunke.home.data.InteractionMaterialRepository v10_6 = this.$interactionMaterialVoiceEntities.iterator();
                while (v10_6.hasNext()) {
                    com.yunke.home.model.db.table.InteractionMaterialVoiceEntity v5_3 = ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v10_6.next());
                    v5_3.setInteractionMid(v3_0);
                    v5_3.setGroupId(v1_2.getGroupId());
                }
                com.yunke.home.data.InteractionMaterialRepository v10_8 = com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.b(this.this$0);
                java.util.List v1_3 = this.$interactionMaterialVoiceEntities;
                this.label = 2;
                if (v10_8.o(v1_3, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p10);
            } else {
                if (v1_1 != 2) {
                    Object v9_2 = new IllegalStateException;
                    v9_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_2;
                } else {
                    kotlin.e.b(p10);
                }
            }
        }
        return kotlin.l.a;
    }
}
