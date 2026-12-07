package com.yunke.home.ui.pasterbank.add.remote;
final class RemotePasterByGroupFragment$adapter$2$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment this$0;

    public RemotePasterByGroupFragment$adapter$2$1(com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p4)
    {
        int v4_4 = ((com.yunke.home.model.response.PasterMaterial) com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment.J(this.this$0).getItem(p4));
        if ((v4_4 != 0) && (v4_4.getUrl() != null)) {
            String v1_2;
            com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment v0_2 = this.this$0.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity(...)");
            if (!(v0_2 instanceof com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity)) {
                v1_2 = 0;
            } else {
                v1_2 = ((com.yunke.home.ui.pasterbank.add.ShowPasterBankActivity) v0_2);
            }
            if ((v1_2 == null) || (v1_2.n() != 1)) {
                com.yunke.home.ui.pasterbank.add.remote.RemotePasterByGroupFragment v0_4 = this.this$0;
                String v1_6 = new android.content.Intent();
                v1_6.setClass(this.this$0.requireContext(), com.yunke.home.ui.pasterbank.add.local.detail.RemotePasterPreviewDetailsActivity);
                v1_6.putExtra("data", v4_4.getUrl());
                v0_4.startActivity(v1_6);
                return;
            } else {
                android.content.Intent v3_4 = new android.content.Intent;
                v3_4();
                v3_4.putExtra("paster_material", v4_4);
                v0_2.setResult(-1, v3_4);
                v0_2.finish();
                return;
            }
        } else {
            return;
        }
    }
}
