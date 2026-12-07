package com.yunke.home.ui.liveStream.quicklive.studio;
public final class StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1 implements com.yunke.home.ui.dialog.ChooseTwoItemDialog$a {
    public final synthetic com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment a;
    public final synthetic com.yunke.home.ui.dialog.ChooseTwoItemDialog b;

    public StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment p1, com.yunke.home.ui.dialog.ChooseTwoItemDialog p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(int p3)
    {
        if (p3 == null) {
            com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.E0(this.a, 0);
            this.a.T1().x0(com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.b0(this.a));
            return;
        } else {
            if (p3 == 1) {
                j1.f.c(this.a).e(k1.d.c()).h(1).c(0).a(0).d(1).g(l2.a.g()).forResult(new com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment$showChooseBackground$chooseLabelPopView$1$1$onSave$1(this.b, this.a));
                return;
            } else {
                if (p3 == 2) {
                    com.yunke.home.ui.liveStream.quicklive.studio.StudioLiveFragment.M0(this.a, 1);
                    androidx.activity.result.ActivityResultLauncher v3_13 = this.a.Y1();
                    android.content.Intent v2_3 = this.a.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "requireContext(...)");
                    v3_13.launch(com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity.Companion.pickIntent(v2_3));
                    return;
                } else {
                    return;
                }
            }
        }
    }
}
