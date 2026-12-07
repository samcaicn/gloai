package com.yunke.home.ui.timbre;
final class RecordSoundActivity$handlePictureSelectorAudio$1$path$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $realPath;
    int label;
    final synthetic com.yunke.home.ui.timbre.RecordSoundActivity this$0;

    public RecordSoundActivity$handlePictureSelectorAudio$1$path$1(com.yunke.home.ui.timbre.RecordSoundActivity p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$realPath = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1$path$1(this.this$0, this.$realPath, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1$path$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        java.io.File v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v5_2 = this.this$0;
            java.io.File v1_2 = new java.io.File(this.$realPath);
            this.label = 1;
            IllegalStateException v4_1 = com.yunke.home.ui.timbre.RecordSoundActivity.v(v5_2, v1_2, this);
            if (v4_1 != v0) {
                return v4_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v4_2 = new IllegalStateException;
                v4_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_2;
            } else {
                kotlin.e.b(p5);
                return p5;
            }
        }
    }
}
