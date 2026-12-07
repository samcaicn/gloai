package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudListFragment$observeData$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment this$0;

    public LiveScriptCloudListFragment$observeData$4(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment p1)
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
                    android.content.Context v2_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "requireContext(...)");
                    String v4_3 = ((p.b) p4).a().getMessage();
                    if (v4_3 == null) {
                        v4_3 = "保存失败";
                    }
                    com.android.lib.base.utils.l.a.d(v2_1, v4_3);
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.T(this.this$0).j();
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_5, "保存成功");
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudListFragment.T(this.this$0).j();
                return;
            }
        } else {
            this.this$0.showLoadingDialog("保存中...", 0);
            return;
        }
    }
}
