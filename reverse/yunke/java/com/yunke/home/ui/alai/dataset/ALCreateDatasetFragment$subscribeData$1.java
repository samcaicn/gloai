package com.yunke.home.ui.alai.dataset;
final class ALCreateDatasetFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment this$0;

    public ALCreateDatasetFragment$subscribeData$1(com.yunke.home.ui.alai.dataset.ALCreateDatasetFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        if (!(p4 instanceof com.android.lib.base.data.a)) {
            if (!(p4 instanceof p.a)) {
                if ((p4 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    android.content.Context v3_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                    String v4_3 = ((p.b) p4).a().getMessage();
                    if (v4_3 == null) {
                        v4_3 = "保存失败";
                    }
                    com.android.lib.base.utils.l.a.d(v3_2, v4_3);
                }
                return;
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_3, "保存成功");
                com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog("保存中...", 1);
            return;
        }
    }
}
