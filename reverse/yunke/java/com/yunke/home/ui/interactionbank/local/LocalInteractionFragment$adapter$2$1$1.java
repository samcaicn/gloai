package com.yunke.home.ui.interactionbank.local;
final class LocalInteractionFragment$adapter$2$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.home.model.vo.InteractionDetailVO $item;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.local.LocalInteractionFragment this$0;

    public LocalInteractionFragment$adapter$2$1$1(com.yunke.home.ui.interactionbank.local.LocalInteractionFragment p1, com.yunke.home.model.vo.InteractionDetailVO p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$item = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$adapter$2$1$1(this.this$0, this.$item, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.local.LocalInteractionFragment$adapter$2$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        int v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p11);
            String v11_4 = com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.P(this.this$0);
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity$Companion v1_1 = this.$item.getInteractionMaterialEntity().getGroupId();
            this.label = 1;
            p11 = v11_4.e(v1_1, this);
            if (p11 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v10_1 = new IllegalStateException;
                v10_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_1;
            } else {
                kotlin.e.b(p11);
            }
        }
        String v11_2 = ((String) p11);
        int v0_2 = com.yunke.home.ui.interactionbank.local.LocalInteractionFragment.N(this.this$0);
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v0_2 = 0;
        }
        android.content.Context v2_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.model.db.table.InteractionMaterialEntity v3_2 = this.$item.getInteractionMaterialEntity();
        if (((String) p11) == null) {
            v11_2 = "";
        }
        v0_2.launch(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsActivity.Companion.build(v2_2, v3_2, new com.yunke.home.model.vo.GroupVO(v11_2, String.valueOf(this.$item.getInteractionMaterialEntity().getGroupId()), 0, 4, 0)));
        return kotlin.l.a;
    }
}
