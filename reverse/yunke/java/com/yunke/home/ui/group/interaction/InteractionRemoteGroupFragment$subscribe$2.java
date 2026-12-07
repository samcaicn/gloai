package com.yunke.home.ui.group.interaction;
final class InteractionRemoteGroupFragment$subscribe$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment this$0;

    public InteractionRemoteGroupFragment$subscribe$2(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p1)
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
        if (!(p3 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) {
                if (!(p3 instanceof p.a)) {
                    if ((p3 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                    }
                } else {
                    this.this$0.dismissLoadingDialog();
                    this.this$0.c();
                    com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment v2_3 = com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.N(this.this$0);
                    if (v2_3 != null) {
                        v2_3.p();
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
            com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment v2_6 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_6, "requireContext(...)");
            boolean v3_5 = ((p.b) p3).a().getMessage();
            if (!v3_5) {
                v3_5 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v2_6, v3_5);
            return;
        }
    }
}
