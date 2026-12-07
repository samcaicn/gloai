package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailFragment$observeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment this$0;

    public ScriptLibraryDetailFragment$observeData$2(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p6)
    {
        if (!(p6 instanceof com.android.lib.base.data.a)) {
            if (!(p6 instanceof p.a)) {
                if (!(p6 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    String v3_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext(...)");
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment v6_5 = ((p.b) p6).a().getMessage();
                    if (v6_5 == null) {
                        v6_5 = "保存失败";
                    }
                    com.android.lib.base.utils.l.a.d(v3_1, v6_5);
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.I(this.this$0, 0);
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.E(this.this$0).f();
                    return;
                }
            } else {
                android.os.Bundle v0_11;
                this.this$0.dismissLoadingDialog();
                android.os.Bundle v0_5 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v0_5, "保存成功");
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment v6_9 = this.this$0;
                android.os.Bundle v0_9 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) v6_9.getVb()).etTitle.getText();
                if (v0_9 == null) {
                    v0_11 = 0;
                } else {
                    android.os.Bundle v0_10 = v0_9.toString();
                    if (v0_10 == null) {
                    } else {
                        v0_11 = kotlin.text.StringsKt__StringsKt.T0(v0_10).toString();
                    }
                }
                String v3_2 = "";
                if (v0_11 == null) {
                    v0_11 = "";
                }
                android.os.Bundle v0_19;
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.H(v6_9, v0_11);
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment v6_10 = this.this$0;
                android.os.Bundle v0_17 = ((com.yunke.home.databinding.FragmentScriptLibraryDetailBinding) v6_10.getVb()).etContent.getText();
                if (v0_17 == null) {
                    v0_19 = 0;
                } else {
                    android.os.Bundle v0_18 = v0_17.toString();
                    if (v0_18 == null) {
                    } else {
                        v0_19 = kotlin.text.StringsKt__StringsKt.T0(v0_18).toString();
                    }
                }
                if (v0_19 != null) {
                    v3_2 = v0_19;
                }
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.G(v6_10, v3_2);
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment v6_12 = this.this$0.getParentFragmentManager();
                android.os.Bundle v0_22 = new android.os.Bundle();
                v0_22.putBoolean("script_saved", 1);
                v6_12.setFragmentResult("request_key_cloud_script_library_saved", v0_22);
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.E(this.this$0).f();
                if (com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.C(this.this$0)) {
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.I(this.this$0, 0);
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                }
                return;
            }
        } else {
            this.this$0.showLoadingDialog("保存中...", 0);
            return;
        }
    }
}
