package com.yunke.home.ui.newai.dataset;
final class DatasetFragment$subscribeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.newai.dataset.DatasetFragment this$0;

    public DatasetFragment$subscribeData$2(com.yunke.home.ui.newai.dataset.DatasetFragment p1)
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
                        v3_3 = "操作失败";
                    }
                    com.android.lib.base.utils.l.a.d(v2_2, v3_3);
                }
                return;
            } else {
                this.this$0.dismissLoadingDialog();
                android.content.Context v2_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v2_4, "操作成功");
                return;
            }
        } else {
            this.this$0.showLoadingDialog("处理中...", 1);
            return;
        }
    }
}
