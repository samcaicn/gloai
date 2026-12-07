package com.yunke.home.ui.videobank.add.local;
final class LocalVideoViewModel$renameVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    final synthetic int $videoId;
    int label;
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoViewModel this$0;

    public LocalVideoViewModel$renameVideo$1(com.yunke.home.ui.videobank.add.local.LocalVideoViewModel p1, String p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$videoId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$renameVideo$1(this.this$0, this.$name, this.$videoId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.videobank.add.local.LocalVideoViewModel$renameVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_3 = new IllegalStateException;
            v1_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_3;
        } else {
            kotlin.e.b(p2);
            com.yunke.home.model.db.MaterialDatabase.Companion.get(this.this$0.getApplication()).videoMaterialDao().changeVideoMaterialName(this.$name, this.$videoId);
            return kotlin.l.a;
        }
    }
}
