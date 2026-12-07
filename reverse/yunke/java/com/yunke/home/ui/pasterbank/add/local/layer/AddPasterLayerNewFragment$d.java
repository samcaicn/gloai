package com.yunke.home.ui.pasterbank.add.local.layer;
public final class AddPasterLayerNewFragment$d implements com.yunke.home.ui.dialog.ChangeNameDialog$a {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment a;
    public final synthetic boolean b;
    public final synthetic java.util.List c;

    public AddPasterLayerNewFragment$d(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1, boolean p2, java.util.List p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public void a(String p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "name");
        if (!kotlin.text.StringsKt__StringsKt.W(p20)) {
            int v1_3 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.getWidth();
            int v8_0 = ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.a.getVb()).touchView.getHeight();
            if (!this.b) {
                com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.M(this.a).q(p20, com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.J(this.a), this.c, v1_3, v8_0, com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.L(this.a));
                return;
            } else {
                com.yunke.home.ui.pasterbank.add.local.layer.PasterViewModel v2_8 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.I(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v2_8);
                com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.M(this.a).r(com.yunke.home.model.db.table.PasterLayerConfigEntity.copy$default(v2_8, 0, p20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2045, 0), this.c, v1_3, v8_0);
                return;
            }
        } else {
            com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment v0_4 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v0_4, "请输入贴片名称");
            return;
        }
    }
}
