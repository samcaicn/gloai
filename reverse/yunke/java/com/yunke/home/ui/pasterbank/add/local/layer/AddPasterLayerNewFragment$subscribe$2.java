package com.yunke.home.ui.pasterbank.add.local.layer;
final class AddPasterLayerNewFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment this$0;

    public AddPasterLayerNewFragment$subscribe$2(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1)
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
        if (!(p6 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p6, com.android.lib.base.data.a.a)) {
                if (!(p6 instanceof p.a)) {
                    if ((p6 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    int v0_4;
                    this.this$0.dismissLoadingDialog();
                    if (com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.I(this.this$0) == null) {
                        v0_4 = "保存成功";
                    } else {
                        v0_4 = "更新成功";
                    }
                    android.content.Context v4_1 = this.this$0.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_1, v0_4);
                    int v0_7 = this.this$0.requireActivity();
                    android.content.Intent v1_2 = new android.content.Intent();
                    v1_2.putExtra("DATA", ((android.os.Parcelable) ((p.a) p6).c()));
                    v0_7.setResult(-1, v1_2);
                    com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
                    return;
                }
            } else {
                this.this$0.showLoadingDialog("正在保存贴片配置...", 0);
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment v5_5 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "requireContext(...)");
            int v6_10 = ((p.b) p6).a().getMessage();
            android.content.Intent v1_4 = new StringBuilder();
            v1_4.append("保存失败: ");
            v1_4.append(v6_10);
            com.android.lib.base.utils.l.a.d(v5_5, v1_4.toString());
            return;
        }
    }
}
