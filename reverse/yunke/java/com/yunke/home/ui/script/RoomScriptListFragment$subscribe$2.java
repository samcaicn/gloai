package com.yunke.home.ui.script;
final class RoomScriptListFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.RoomScriptListFragment this$0;

    public RoomScriptListFragment$subscribe$2(com.yunke.home.ui.script.RoomScriptListFragment p1)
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
            if (!(p3 instanceof p.b)) {
                if (!(p3 instanceof p.a)) {
                    this.this$0.dismissLoadingDialog();
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    android.content.Context v0_2 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
                    com.yunke.home.ui.script.RoomScriptListFragment v2_2 = this.this$0.getString(com.yunke.home.R$string.delete_success);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "getString(...)");
                    com.android.lib.base.utils.l.a.d(v0_2, v2_2);
                    return;
                }
            } else {
                this.this$0.dismissLoadingDialog();
                com.yunke.home.ui.script.RoomScriptListFragment v2_4 = this.this$0.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireContext(...)");
                com.android.lib.base.utils.l v3_5 = ((p.b) p3).a().getMessage();
                if (v3_5 == null) {
                    v3_5 = "删除失败";
                }
                com.android.lib.base.utils.l.a.d(v2_4, v3_5);
                return;
            }
        } else {
            this.this$0.showLoadingDialog();
            return;
        }
    }
}
