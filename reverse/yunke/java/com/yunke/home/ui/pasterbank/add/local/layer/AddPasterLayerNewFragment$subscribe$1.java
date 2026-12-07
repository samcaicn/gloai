package com.yunke.home.ui.pasterbank.add.local.layer;
final class AddPasterLayerNewFragment$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment this$0;

    public AddPasterLayerNewFragment$subscribe$1(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p0)
    {
        com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment$subscribe$1.invoke$lambda$1(p0);
        return;
    }

    private static final void invoke$lambda$1(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_1 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.K(p1);
        if (v0_1 != null) {
            v0_1.x();
        }
        com.yunke.home.model.db.table.PasterLayerConfigEntity v0_2 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.I(p1);
        if (v0_2 != null) {
            com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.O(p1, v0_2);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                    return;
                } else {
                    ((com.yunke.home.databinding.FragmentAddPasterLayerDetailsBinding) this.this$0.getVb()).touchView.post(new com.yunke.home.ui.pasterbank.add.local.layer.j(this.this$0));
                    this.this$0.dismissLoadingDialog();
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.pasterbank.add.local.layer.j v1_3 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            boolean v5_7 = ((p.b) p5).a().getMessage();
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append("图层授权失败: ");
            v2_2.append(v5_7);
            com.android.lib.base.utils.l.a.d(v1_3, v2_2.toString());
            com.android.lib.base.fragment.tools.b.c(this.this$0, 0, 1, 0);
            return;
        }
    }
}
