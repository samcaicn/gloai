package com.yunke.home.ui.interactionbank.comment;
final class ShowCommentViewModel$searchInteractionList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $pageNo;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel this$0;

    public ShowCommentViewModel$searchInteractionList$1(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$pageNo = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$searchInteractionList$1(this.this$0, this.$name, this.$pageNo, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$searchInteractionList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.data.Resource v6_5 = com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.a(this.this$0);
            String v1_1 = this.$name;
            int v3_1 = (this.$pageNo * com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.b(this.this$0));
            int v4_3 = com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.b(this.this$0);
            this.label = 1;
            p6 = v6_5.e(v1_1, v3_1, v4_3, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p6)));
        return kotlin.l.a;
    }
}
