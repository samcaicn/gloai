package com.yunke.home.ui.videobank.add.local;
final class LocalVideoByGroupFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment this$0;

    public LocalVideoByGroupFragment$subscribe$2(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p1)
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
                        com.lxj.xpopup.core.BasePopupView v4_2 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.N(this.this$0);
                        if (v4_2 != null) {
                            v4_2.p();
                        }
                    }
                } else {
                    com.yunke.home.ui.videobank.add.local.LocalVideoAdapter v0_2 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.N(this.this$0);
                    if (v0_2 != null) {
                        v0_2.p();
                    }
                    com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.this$0).a(((java.util.List) ((p.a) p5).c()));
                    this.this$0.r();
                    return;
                }
            } else {
                java.util.List v5_5 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.N(this.this$0);
                if (v5_5 != null) {
                    v5_5.p();
                }
                java.util.List v5_6 = this.this$0;
                android.content.Context v3_0 = Boolean.FALSE;
                com.yunke.home.ui.videobank.add.local.LocalVideoAdapter v0_12 = new y1.a$a(v5_6.requireContext()).m(1).j(v3_0).n(1).l(v3_0);
                android.content.Context v3_2 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.P(v5_6, v0_12.d(new com.yunke.home.ui.dialog.PushLoadingDialog(v3_2, "正在检查视频")));
                com.lxj.xpopup.core.BasePopupView v4_5 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.N(this.this$0);
                if (v4_5 != null) {
                    v4_5.J();
                    return;
                }
            }
            return;
        } else {
            com.yunke.home.ui.videobank.add.local.LocalVideoAdapter v0_16 = com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.N(this.this$0);
            if (v0_16 != null) {
                v0_16.p();
            }
            com.lxj.xpopup.core.BasePopupView v4_7 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "requireContext(...)");
            java.util.List v5_9 = ((p.b) p5).a().getMessage();
            if (v5_9 == null) {
                v5_9 = "视频文件格式不符合";
            }
            com.android.lib.base.utils.l.a.b(v4_7, v5_9);
            return;
        }
    }
}
