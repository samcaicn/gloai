package com.yunke.home.ui.pasterbank.add.local.layer;
final class AddPasterLayerNewFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment this$0;

    public AddPasterLayerNewFragment$subscribe$3(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p8)
    {
        if (!(p8 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, com.android.lib.base.data.a.a)) {
                if (!(p8 instanceof p.a)) {
                    if ((p8 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    com.luck.picture.lib.entity.LocalMedia v0_6 = ((com.luck.picture.lib.entity.LocalMedia) ((kotlin.Pair) ((p.a) p8).c()).getFirst());
                    boolean v6 = ((Boolean) ((kotlin.Pair) ((p.a) p8).c()).getSecond()).booleanValue();
                    com.yunke.home.ui.pasterbank.add.local.layer.PasterLayerHelper v1 = com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.K(this.this$0);
                    if (v1 != null) {
                        String v2 = v0_6.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "getRealPath(...)");
                        v1.m(v2, v0_6.getWidth(), v0_6.getHeight(), v0_6.getMimeType().equals("image/gif"), v6);
                        return;
                    }
                }
                return;
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}
