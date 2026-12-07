package com.yunke.home.ui.interactionbank.add.remote;
final class AddInteractionDetailsFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment this$0;

    public AddInteractionDetailsFragment$subscribeData$1(com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p7)
    {
        if (!(p7 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, com.android.lib.base.data.a.a)) {
                if (!(p7 instanceof p.a)) {
                    if ((p7 instanceof p.c)) {
                        com.lxj.xpopup.core.BasePopupView v6_4 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.L(this.this$0);
                        if (v6_4 != null) {
                            v6_4.p();
                        }
                    }
                } else {
                    String v0_4 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.L(this.this$0);
                    if (v0_4 != null) {
                        v0_4.p();
                    }
                    com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.I(this.this$0).add(new com.yunke.api.live.model.InteractionReplyDetail(((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p7).c()).getFirst()).getRealPath(), "voice", Integer.valueOf(((int) (((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p7).c()).getFirst()).getDuration() / ((long) 1000)))), ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p7).c()).getFirst()).getFileName()));
                    com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.Q(this.this$0);
                    return;
                }
            } else {
                com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v7_15 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.L(this.this$0);
                if (v7_15 != null) {
                    v7_15.p();
                }
                com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v7_16 = this.this$0;
                String v3_1 = Boolean.FALSE;
                String v0_18 = new y1.a$a(v7_16.requireContext()).m(1).j(v3_1).n(1).l(v3_1);
                String v3_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "requireContext(...)");
                com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.U(v7_16, v0_18.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v3_3, "正在上传音频")));
                com.lxj.xpopup.core.BasePopupView v6_7 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.L(this.this$0);
                if (v6_7 != null) {
                    v6_7.J();
                    return;
                }
            }
            return;
        } else {
            String v0_1 = com.yunke.home.ui.interactionbank.add.remote.AddInteractionDetailsFragment.L(this.this$0);
            if (v0_1 != null) {
                v0_1.p();
            }
            com.lxj.xpopup.core.BasePopupView v6_2 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
            com.yunke.home.ui.interactionbank.add.remote.AddInteractionVoiceAdapter v7_3 = ((p.b) p7).a().getMessage();
            if (v7_3 == null) {
                v7_3 = "音频文件格式不符合";
            }
            com.android.lib.base.utils.l.a.b(v6_2, v7_3);
            return;
        }
    }
}
