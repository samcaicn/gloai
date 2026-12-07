package com.yunke.home.ui.group.interaction;
final class InteractionRemoteGroupFragment$subscribe$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment this$0;

    public InteractionRemoteGroupFragment$subscribe$3(com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment p1)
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
                    this.this$0.dismissLoadingDialog();
                    int v1_0 = ((p.a) p5).c();
                    Object[] v2_1 = new StringBuilder();
                    v2_1.append("删除：");
                    v2_1.append(v1_0);
                    Object[] v2_3 = new Object[0];
                    timber.log.Timber.a.a(v2_1.toString(), v2_3);
                    if (com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.M(this.this$0).f() != 1) {
                        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.M(this.this$0).removeAt(((Number) ((p.a) p5).c()).intValue());
                        return;
                    } else {
                        com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment.M(this.this$0).clear();
                        return;
                    }
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            com.yunke.home.ui.group.interaction.InteractionRemoteGroupFragment v4_8 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_8, "requireContext(...)");
            int v5_7 = ((p.b) p5).a().getMessage();
            if (v5_7 == 0) {
                v5_7 = "操作失败";
            }
            com.android.lib.base.utils.l.a.d(v4_8, v5_7);
            return;
        }
    }
}
