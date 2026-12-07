package com.yunke.home.ui.interactionbank.add.remote;
final class AddRemoteInteractionViewModel$checkAudio$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    final synthetic kotlin.jvm.internal.Ref$ObjectRef $remoteUrl;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel this$0;

    public AddRemoteInteractionViewModel$checkAudio$1$1(kotlin.jvm.internal.Ref$ObjectRef p1, com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p2, com.luck.picture.lib.entity.LocalMedia p3, kotlin.coroutines.c p4)
    {
        this.$remoteUrl = p1;
        this.this$0 = p2;
        this.$localMedia = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1(this.$remoteUrl, this.this$0, this.$localMedia, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.LocalTaskFileRepository v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            String v6_1 = com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), ((String) this.$remoteUrl.element));
            if (!w.b.a(new java.io.File(v6_1))) {
                com.yunke.home.data.LocalTaskFileRepository v1_5 = com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.b(this.this$0);
                String v3_4 = this.$localMedia.getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_4, "getRealPath(...)");
                this.label = 1;
                if (v1_5.a(v3_4, v6_1, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
