package com.yunke.home.ui.voicebank.add.local.detail;
final class AddVoiceDetailsViewModel$checkVideo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.luck.picture.lib.entity.LocalMedia $localMedia;
    int label;
    final synthetic com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel this$0;

    public AddVoiceDetailsViewModel$checkVideo$1(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel p1, com.luck.picture.lib.entity.LocalMedia p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$localMedia = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1(this.this$0, this.$localMedia, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            com.android.lib.base.utils.common.SingleLiveData v6_8 = kotlinx.coroutines.x0.b();
            Object[] v1_0 = new com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel$checkVideo$1$sampleRate$1(this.$localMedia, 0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_8, v1_0, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        if (((Integer) p6) != null) {
            Object[] v1_3 = new StringBuilder();
            v1_3.append("音频采样率：");
            v1_3.append(((Integer) p6));
            Object[] v1_5 = new Object[0];
            timber.log.Timber.a.a(v1_3.toString(), v1_5);
            com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(this.$localMedia));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel.a(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.error(new com.yunke.home.model.exception.CheckVideoErrorException("音频文件获取失败")));
            return kotlin.l.a;
        }
    }
}
