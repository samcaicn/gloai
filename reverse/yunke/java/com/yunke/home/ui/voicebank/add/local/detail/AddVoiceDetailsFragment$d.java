package com.yunke.home.ui.voicebank.add.local.detail;
public final class AddVoiceDetailsFragment$d implements p1.l {
    public final synthetic com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment a;

    public AddVoiceDetailsFragment$d(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsViewModel v1_2 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.F(this.a);
            com.luck.picture.lib.entity.LocalMedia v2_2 = kotlin.collections.CollectionsKt___CollectionsKt.c0(p2);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
            v1_2.b(((com.luck.picture.lib.entity.LocalMedia) v2_2));
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
