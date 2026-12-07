package com.yunke.home.ui.remotescript.detail;
final class LiveScriptDetailFragment$observeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment this$0;

    public LiveScriptDetailFragment$observeData$1(com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment p1)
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
                    StringBuilder v1_2 = new StringBuilder();
                    v1_2.append("加载失败: ");
                    v1_2.append(v4_3);
                    com.android.lib.base.utils.l.a.d(v3_2, v1_2.toString());
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.remotescript.detail.LiveScriptDetailFragment.z(this.this$0, ((com.yunke.home.model.response.LiveScriptResponse) ((p.a) p4).c()));
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
