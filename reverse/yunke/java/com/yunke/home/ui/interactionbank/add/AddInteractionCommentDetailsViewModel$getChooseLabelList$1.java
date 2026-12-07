package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$getChooseLabelList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic java.util.List $selectedList;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$getChooseLabelList$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, java.util.List p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$selectedList = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1(this.this$0, this.$selectedList, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        java.util.List v1_2;
        com.android.lib.base.data.Resource$Companion v0_1;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        java.util.List v1_0 = this.label;
        try {
            if (v1_0 == null) {
                kotlin.e.b(p10);
                v1_2 = kotlin.collections.o.j();
                com.android.lib.base.data.Resource v10_7 = new java.util.ArrayList();
                String v3_0 = kotlinx.coroutines.x0.b();
                int v4_1 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$getChooseLabelList$1$1(this.$selectedList, v10_7, 0);
                this.L$0 = v1_2;
                this.L$1 = v10_7;
                this.label = 1;
                if (kotlinx.coroutines.g.e(v3_0, v4_1, this) != v0_0) {
                    v0_1 = v10_7;
                    v0_1.add(new com.yunke.home.model.vo.ChooseLabelVO("添加", 0, 1, 0, 10, 0));
                    com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(v1_2, v0_1)));
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    kotlin.l v9_1 = new IllegalStateException;
                    v9_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v9_1;
                } else {
                    v0_1 = ((java.util.List) this.L$1);
                    v1_2 = ((java.util.List) this.L$0);
                    kotlin.e.b(p10);
                }
            }
        } catch (com.android.lib.base.data.Resource$Companion v0_3) {
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.f(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(v0_3));
        }
        return kotlin.l.a;
    }
}
