package com.yunke.home.ui.voicebank.add.local.detail;
final class AddVoiceDetailsFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment this$0;

    public AddVoiceDetailsFragment$subscribeData$1(com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        com.lxj.xpopup.core.BasePopupView v4_2 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.E(this.this$0);
                        if (v4_2 != null) {
                            v4_2.p();
                        }
                    }
                } else {
                    com.lxj.xpopup.core.BasePopupView v0_2 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.E(this.this$0);
                    if (v0_2 != null) {
                        v0_2.p();
                    }
                    com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.H(this.this$0, ((com.luck.picture.lib.entity.LocalMedia) ((p.a) p5).c()));
                    return;
                }
            } else {
                com.luck.picture.lib.entity.LocalMedia v5_5 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.E(this.this$0);
                if (v5_5 != null) {
                    v5_5.p();
                }
                com.luck.picture.lib.entity.LocalMedia v5_6 = this.this$0;
                android.content.Context v3_0 = Boolean.FALSE;
                com.lxj.xpopup.core.BasePopupView v0_9 = new y1.a$a(v5_6.requireContext()).m(1).j(v3_0).n(1).l(v3_0);
                android.content.Context v3_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.J(v5_6, v0_9.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v3_2, "正在检查音频")));
                com.lxj.xpopup.core.BasePopupView v4_5 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.E(this.this$0);
                if (v4_5 != null) {
                    v4_5.J();
                    return;
                }
            }
            return;
        } else {
            com.lxj.xpopup.core.BasePopupView v0_13 = com.yunke.home.ui.voicebank.add.local.detail.AddVoiceDetailsFragment.E(this.this$0);
            if (v0_13 != null) {
                v0_13.p();
            }
            com.lxj.xpopup.core.BasePopupView v4_7 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
            com.luck.picture.lib.entity.LocalMedia v5_9 = ((p.b) p5).a().getMessage();
            if (v5_9 == null) {
                v5_9 = "音频文件格式不符合";
            }
            com.android.lib.base.utils.l.a.b(v4_7, v5_9);
            return;
        }
    }
}
