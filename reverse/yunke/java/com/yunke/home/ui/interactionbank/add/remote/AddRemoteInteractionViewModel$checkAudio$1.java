package com.yunke.home.ui.interactionbank.add.remote;
final class AddRemoteInteractionViewModel$checkAudio$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    final synthetic int $type;
    Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel this$0;

    public AddRemoteInteractionViewModel$checkAudio$1(com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        this.$type = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1(this.this$0, this.$localMedia, this.$type, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p9)
    {
        String v1_3;
        com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1 v3_0;
        String v0_1;
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p9);
            v1_3 = new kotlin.jvm.internal.Ref$ObjectRef();
            Object v9_1 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel v5_1 = new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$remoteUrl$1(this.$localMedia, 0);
            this.L$0 = v1_3;
            this.L$1 = v1_3;
            this.label = 1;
            p9 = kotlinx.coroutines.g.e(v9_1, v5_1, this);
            if (p9 != v0_0) {
                v3_0 = v1_3;
                v3_0.element = p9;
                Object v9_3 = ((CharSequence) v1_3.element);
                if ((v9_3 != null) && (v9_3.length() != 0)) {
                    Object v9_5 = v1_3.element;
                    com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1 v3_5 = new StringBuilder();
                    v3_5.append("https://yk-livem-cdn.yunkecn.com/");
                    v3_5.append(v9_5);
                    v1_3.element = v3_5.toString();
                    Object v9_7 = kotlinx.coroutines.x0.b();
                    com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1 v3_7 = new com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1(v1_3, this.this$0, this.$localMedia, 0);
                    this.L$0 = v1_3;
                    this.L$1 = 0;
                    this.label = 2;
                    if (kotlinx.coroutines.g.e(v9_7, v3_7, this) != v0_0) {
                        v0_1 = v1_3;
                    } else {
                        return v0_0;
                    }
                } else {
                    com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("音频上传失败")));
                    return kotlin.l.a;
                }
            }
        } else {
            if (v1_0 == 1) {
                String v1_2 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$1);
                com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel$checkAudio$1$1 v3_2 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$0);
                kotlin.e.b(p9);
                v3_0 = v1_2;
                v1_3 = v3_2;
            } else {
                if (v1_0 != 2) {
                    kotlin.l v8_4 = new IllegalStateException;
                    v8_4("call to \'resume\' before \'invoke\' with coroutine");
                    throw v8_4;
                } else {
                    v0_1 = ((kotlin.jvm.internal.Ref$ObjectRef) this.L$0);
                    kotlin.e.b(p9);
                }
            }
        }
        this.$localMedia.setRealPath(((String) v0_1.element));
        com.yunke.home.ui.interactionbank.add.remote.AddRemoteInteractionViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(this.$localMedia, d4.a.c(this.$type))));
        return kotlin.l.a;
    }
}
