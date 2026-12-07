package com.yunke.home.ui.newai.dataset;
final class CreateDatasetFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.dataset.CreateDatasetFragment this$0;

    public CreateDatasetFragment$subscribeData$1(com.yunke.home.ui.newai.dataset.CreateDatasetFragment p1)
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
        if (!(p3 instanceof com.android.lib.base.data.a)) {
            if (!(p3 instanceof p.a)) {
                if ((p3 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    android.content.Context v2_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                    String v3_3 = ((p.b) p3).a().getMessage();
                    if (v3_3 == null) {
                        v3_3 = "保存失败";
                    }
                    com.android.lib.base.utils.l.a.d(v2_2, v3_3);
                }
                return;
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_3 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_3, "保存成功");
                this.this$0.requireActivity().finish();
                return;
            }
        } else {
            this.this$0.showLoadingDialog("保存中...", 1);
            return;
        }
    }
}
