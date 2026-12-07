package com.yunke.home.ui.remotescript.detail;
final class LiveScriptDetailFragment$observeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment this$0;

    public LiveScriptDetailFragment$observeData$2(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p1)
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
                if (!(p4 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment v3_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "requireContext(...)");
                    String v4_3 = ((p.b) p4).a().getMessage();
                    StringBuilder v1_1 = new StringBuilder();
                    v1_1.append("删除成功: ");
                    v1_1.append(v4_3);
                    com.android.lib.base.utils.l.a.d(v3_2, v1_1.toString());
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_5, "删除成功");
                com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
