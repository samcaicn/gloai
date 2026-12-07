package com.yunke.home.ui.remotescript.cloud;
final class ScriptLibraryDetailFragment$observeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment this$0;

    public ScriptLibraryDetailFragment$observeData$1(com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment p1)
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
                if (!(p3 instanceof p.b)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment v2_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
                    String v3_3 = ((p.b) p3).a().getMessage();
                    if (v3_3 == null) {
                        v3_3 = "加载失败";
                    }
                    com.android.lib.base.utils.l.a.d(v2_2, v3_3);
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.remotescript.cloud.ScriptLibraryDetailFragment.B(this.this$0, ((com.yunke.home.model.response.ScriptLibrary) ((p.a) p3).c()));
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
