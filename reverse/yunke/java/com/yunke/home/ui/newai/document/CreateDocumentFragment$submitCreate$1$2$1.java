package com.yunke.home.ui.newai.document;
final class CreateDocumentFragment$submitCreate$1$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $path;
    int label;

    public CreateDocumentFragment$submitCreate$1$2$1(String p1, kotlin.coroutines.c p2)
    {
        this.$path = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1(this.$path, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.newai.document.CreateDocumentFragment$submitCreate$1$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Boolean v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            int v2_1 = new java.io.File(this.$path);
            if (!v2_1.exists()) {
                v2_1 = 0;
            }
            if (v2_1 == 0) {
                return 0;
            } else {
                return d4.a.a(v2_1.delete());
            }
        }
    }
}
