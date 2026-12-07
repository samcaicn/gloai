package com.yunke.home.ui.interactionbank.comment;
final class ShowCommentViewModel$getInteractionList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $pageNo;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel this$0;

    public ShowCommentViewModel$getInteractionList$1(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p1, int p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$pageNo = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$getInteractionList$1(this.this$0, this.$pageNo, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$getInteractionList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p5);
            com.android.lib.base.data.Resource v5_5 = com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.a(this.this$0);
            int v1_0 = (this.$pageNo * com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.b(this.this$0));
            int v3_3 = com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.b(this.this$0);
            this.label = 1;
            p5 = v5_5.b(v1_0, v3_3, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5)));
        return kotlin.l.a;
    }
}
