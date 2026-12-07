package com.yunke.home.ui.interactionbank.add.remote;
final class AddRemoteInteractionViewModel$checkAudio$1$remoteUrl$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;

    public AddRemoteInteractionViewModel$checkAudio$1$remoteUrl$1(com.luck.picture.lib.entity.LocalMedia p1, kotlin.coroutines.c p2)
    {
        this.$localMedia = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$remoteUrl$1(this.$localMedia, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$remoteUrl$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p5);
            String v1_2 = this.$localMedia.getRealPath();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getRealPath(...)");
            this.label = 1;
            IllegalStateException v4_1 = com.yunke.base.model.OssUploadManager.INSTANCE.uploadAudioFile(v1_2, this);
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
