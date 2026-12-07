package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$deleteFile$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $filePath;
    int label;

    public AddInteractionCommentDetailsViewModel$deleteFile$1(String p1, kotlin.coroutines.c p2)
    {
        this.$filePath = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$deleteFile$1(this.$filePath, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$deleteFile$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            try {
                timber.log.Timber$a v2_1 = new java.io.File(this.$filePath);
            } catch (kotlin.l v1_2) {
                timber.log.Timber.a.s(v1_2);
                return kotlin.l.a;
            }
            if (!v2_1.exists()) {
                return kotlin.l.a;
            } else {
                v2_1.delete();
                return kotlin.l.a;
            }
        }
    }
}
