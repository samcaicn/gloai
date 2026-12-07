package com.yunke.home.ui.remotescript.cloud;
final class LiveScriptCloudPickFragment$observeData$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment this$0;

    public LiveScriptCloudPickFragment$observeData$5(com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment p1)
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
        if (p4 != null) {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.O(this.this$0, 0);
            if (!(p4 instanceof p.a)) {
                if (!(p4 instanceof p.b)) {
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.M(this.this$0).l();
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.P(this.this$0);
                    return;
                } else {
                    android.content.Context v1_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v4_5 = ((p.b) p4).a().getMessage();
                    if (v4_5 == null) {
                        v4_5 = "导入失败";
                    }
                    com.android.lib.base.utils.l.a.d(v1_1, v4_5);
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.M(this.this$0).l();
                    com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickFragment.P(this.this$0);
                    return;
                }
            } else {
                com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel v4_10 = ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a) ((p.a) p4).c());
                com.android.lib.base.utils.l v0_4 = new android.content.Intent();
                v0_4.putExtra("script_id", v4_10.b());
                v0_4.putExtra("script_first_sentence", v4_10.a());
                this.this$0.requireActivity().setResult(-1, v0_4);
                this.this$0.requireActivity().finish();
                return;
            }
        } else {
            return;
        }
    }
}
