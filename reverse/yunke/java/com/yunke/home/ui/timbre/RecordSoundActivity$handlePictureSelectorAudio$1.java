package com.yunke.home.ui.timbre;
final class RecordSoundActivity$handlePictureSelectorAudio$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $realPath;
    int label;
    final synthetic com.yunke.home.ui.timbre.RecordSoundActivity this$0;

    public RecordSoundActivity$handlePictureSelectorAudio$1(com.yunke.home.ui.timbre.RecordSoundActivity p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$realPath = p2;
        super(2, p3);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1.invokeSuspend$lambda$1(p0);
        return;
    }

    public static synthetic void b(com.yunke.home.ui.timbre.RecordSoundActivity p0)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1.invokeSuspend$lambda$0(p0);
        return;
    }

    private static final void invokeSuspend$lambda$0(com.yunke.home.ui.timbre.RecordSoundActivity p3)
    {
        String v1_1 = p3.getString(com.yunke.home.R$string.upload_audio_selected);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
        com.android.lib.base.utils.l.a.d(p3, v1_1);
        return;
    }

    private static final void invokeSuspend$lambda$1(com.yunke.home.ui.timbre.RecordSoundActivity p3)
    {
        String v1_1 = p3.getString(com.yunke.home.R$string.upload_audio_read_fail);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getString(...)");
        com.android.lib.base.utils.l.a.d(p3, v1_1);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1(this.this$0, this.$realPath, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.yunke.home.ui.timbre.RecordSoundActivity v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1$path$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            com.yunke.home.ui.timbre.y v7_7 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1$path$1 v1_0 = new com.yunke.home.ui.timbre.RecordSoundActivity$handlePictureSelectorAudio$1$path$1(this.this$0, this.$realPath, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_7, v1_0, this);
            if (p7 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v6_1 = new IllegalStateException;
                v6_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_1;
            } else {
                kotlin.e.b(p7);
            }
        }
        if (((String) p7) == null) {
            kotlin.l v6_2 = this.this$0;
            v6_2.runOnUiThread(new com.yunke.home.ui.timbre.y(v6_2));
        } else {
            com.yunke.home.ui.timbre.RecordSoundActivity.D(this.this$0, ((String) p7));
            kotlin.l v6_3 = this.this$0;
            v6_3.runOnUiThread(new com.yunke.home.ui.timbre.x(v6_3));
        }
        return kotlin.l.a;
    }
}
