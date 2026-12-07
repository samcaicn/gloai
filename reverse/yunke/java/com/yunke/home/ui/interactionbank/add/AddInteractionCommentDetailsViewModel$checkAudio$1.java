package com.yunke.home.ui.interactionbank.add;
final class AddInteractionCommentDetailsViewModel$checkAudio$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    final synthetic int $type;
    int label;
    final synthetic com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel this$0;

    public AddInteractionCommentDetailsViewModel$checkAudio$1(com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, int p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        this.$type = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1(this.this$0, this.$localMedia, this.$type, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.luck.picture.lib.entity.LocalMedia v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            com.android.lib.base.utils.common.SingleLiveData v7_8 = kotlinx.coroutines.x0.b();
            com.luck.picture.lib.entity.LocalMedia v1_0 = new com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel$checkAudio$1$success$1(this.this$0, this.$localMedia, 0);
            this.label = 1;
            p7 = kotlinx.coroutines.g.e(v7_8, v1_0, this);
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
        if (((Boolean) p7).booleanValue()) {
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(kotlin.f.a(this.$localMedia, d4.a.c(this.$type))));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.interactionbank.add.AddInteractionCommentDetailsViewModel.e(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("文件保存失败")));
            return kotlin.l.a;
        }
    }
}
