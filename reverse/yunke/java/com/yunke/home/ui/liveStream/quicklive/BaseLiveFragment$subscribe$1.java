package com.yunke.home.ui.liveStream.quicklive;
final class BaseLiveFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment this$0;

    public BaseLiveFragment$subscribe$1(com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    int v0_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v0_2, "发布成功");
                    int v3_4 = com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment.B(this.this$0);
                    if (v3_4 != 0) {
                        v3_4.p();
                    }
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.liveStream.quicklive.BaseLiveFragment v2_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext(...)");
            int v3_8 = ((p.b) p3).a().getMessage();
            if (v3_8 == 0) {
                v3_8 = "发布失败";
            }
            com.android.lib.base.utils.l.a.d(v2_5, v3_8);
            return;
        }
    }
}
