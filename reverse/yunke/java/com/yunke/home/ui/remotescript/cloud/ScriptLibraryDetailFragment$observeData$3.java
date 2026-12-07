package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailFragment$observeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment this$0;

    public ScriptLibraryDetailFragment$observeData$3(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p1)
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
        if (!(p5 instanceof com.android.lib.base.data.a)) {
            if (!(p5 instanceof p.a)) {
                if (!(p5 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    android.content.Context v1_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                    String v5_3 = ((p.b) p5).a().getMessage();
                    if (v5_3 == null) {
                        v5_3 = "删除失败";
                    }
                    com.android.lib.base.utils.l.a.d(v1_2, v5_3);
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.E(this.this$0).e();
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.android.lib.base.utils.l v0_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_5, "删除成功");
                String v5_7 = this.this$0.getParentFragmentManager();
                com.android.lib.base.utils.l v0_7 = new android.os.Bundle();
                v0_7.putBoolean("script_deleted", 1);
                v5_7.setFragmentResult("request_key_cloud_script_library_deleted", v0_7);
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.E(this.this$0).e();
                com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                return;
            }
        } else {
            this.this$0.showLoadingDialog("删除中...", 0);
            return;
        }
    }
}
