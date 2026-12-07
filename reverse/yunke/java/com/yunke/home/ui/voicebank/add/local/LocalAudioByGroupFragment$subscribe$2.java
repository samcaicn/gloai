package com.yunke.home.ui.voicebank.add.local;
final class LocalAudioByGroupFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment this$0;

    public LocalAudioByGroupFragment$subscribe$2(com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment p1)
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
                        com.lxj.xpopup.core.BasePopupView v4_2 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.O(this.this$0);
                        if (v4_2 != null) {
                            v4_2.p();
                        }
                    }
                } else {
                    com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter v0_2 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.O(this.this$0);
                    if (v0_2 != null) {
                        v0_2.p();
                    }
                    com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.M(this.this$0).add(((p.a) p5).c());
                    this.this$0.r();
                    return;
                }
            } else {
                Object v5_4 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.O(this.this$0);
                if (v5_4 != null) {
                    v5_4.p();
                }
                Object v5_5 = this.this$0;
                android.content.Context v3_0 = Boolean.FALSE;
                com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter v0_12 = new y1.a$a(v5_5.requireContext()).m(1).j(v3_0).n(1).l(v3_0);
                android.content.Context v3_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.Q(v5_5, v0_12.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v3_2, "正在检查音频")));
                com.lxj.xpopup.core.BasePopupView v4_5 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.O(this.this$0);
                if (v4_5 != null) {
                    v4_5.J();
                    return;
                }
            }
            return;
        } else {
            com.yunke.home.ui.voicebank.add.local.LocalAudioAdapter v0_16 = com.yunke.home.ui.voicebank.add.local.LocalAudioByGroupFragment.O(this.this$0);
            if (v0_16 != null) {
                v0_16.p();
            }
            com.lxj.xpopup.core.BasePopupView v4_7 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
            Object v5_8 = ((p.b) p5).a().getMessage();
            if (v5_8 == null) {
                v5_8 = "音频文件格式不符合";
            }
            com.android.lib.base.utils.l.a.b(v4_7, v5_8);
            return;
        }
    }
}
