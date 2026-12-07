package com.yunke.home.ui.voicebank.add.local.detail;
final class AddVoiceDetailsViewModel$checkVideo$1$sampleRate$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;

    public AddVoiceDetailsViewModel$checkVideo$1$sampleRate$1(com.luck.picture.lib.entity.LocalMedia p1, kotlin.coroutines.c p2)
    {
        this.$localMedia = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1$sampleRate$1(this.$localMedia, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1$sampleRate$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
            IllegalStateException v1_1 = this.$localMedia.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getRealPath(...)");
            return a3.l.a.b(v1_1);
        }
    }
}
