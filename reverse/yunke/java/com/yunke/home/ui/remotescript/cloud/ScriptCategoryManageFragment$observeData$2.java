package com.yunke.home.ui.remotescript.cloud;
final class ScriptCategoryManageFragment$observeData$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment this$0;

    public ScriptCategoryManageFragment$observeData$2(com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment p1)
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
                    android.content.Context v1_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
                    String v4_3 = ((p.b) p4).a().getMessage();
                    if (v4_3 == null) {
                        v4_3 = "操作失败";
                    }
                    com.android.lib.base.utils.l.a.d(v1_1, v4_3);
                    com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.J(this.this$0).d();
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.L(this.this$0, 1);
                com.yunke.home.ui.remotescript.cloud.ScriptCategoryManageFragment.J(this.this$0).d();
                return;
            }
        } else {
            this.this$0.showLoadingDialog("处理中...", 0);
            return;
        }
    }
}
