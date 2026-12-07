package com.yunke.home.ui.interactionbank.comment;
final class ShowCommentViewModel$rename$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic int $id;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel this$0;

    public ShowCommentViewModel$rename$1(com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel p1, int p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$name = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$rename$1(this.this$0, this.$id, this.$name, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel$rename$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1_0 = this.label;
        if (v1_0 == 0) {
            kotlin.e.b(p5);
            String v5_3 = com.yunke.home.ui.interactionbank.comment.ShowCommentViewModel.a(this.this$0);
            int v1_1 = this.$id;
            String v3 = this.$name;
            this.label = 1;
            if (v5_3.c(v1_1, v3, this) == v0) {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                kotlin.l v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
            }
        }
        return kotlin.l.a;
    }
}
