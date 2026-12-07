package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$addKeyWord$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$addKeyWord$1(String p1, com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p2, kotlin.coroutines.c p3)
    {
        this.$name = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1(this.$name, this.this$0, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1$1 v1_0 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$addKeyWord$1$1(this.$name, this.this$0, 0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v7_2, v1_0, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.l.a;
    }
}
