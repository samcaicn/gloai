package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$showStreamOperationDialog$dialog$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.response.HBScriptInfo $scriptInfo;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$showStreamOperationDialog$dialog$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2)
    {
        this.this$0 = p1;
        this.$scriptInfo = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.home.model.response.DigitalPersonAction) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.response.DigitalPersonAction p4)
    {
        com.yunke.home.model.response.HBScriptInfo v0_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "action");
        com.yunke.home.model.response.HBScriptInfo v0_2 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
        if (v0_2 == null) {
            v0_3 = this.$scriptInfo;
        } else {
            v0_3 = v0_2.getCurrentInfo();
            if (v0_3 == null) {
            }
        }
        com.yunke.home.ui.digitalperson.DigitalPersonFragment v4_2 = com.yunke.home.ui.digitalperson.DigitalPersonFragment$showStreamOperationDialog$dialog$1$a.a[p4.ordinal()];
        if (v4_2 == 1) {
            com.yunke.home.ui.digitalperson.DigitalPersonFragment.q0(this.this$0, v0_3);
            return;
        } else {
            if (v4_2 == 2) {
                com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
                this.this$0.showLoadingDialog();
                this.this$0.U().P(v0_3);
                return;
            } else {
                if (v4_2 == 3) {
                    com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
                    this.this$0.showLoadingDialog();
                    this.this$0.U().Q(v0_3);
                    return;
                } else {
                    if (v4_2 == 4) {
                        com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
                        this.this$0.showLoadingDialog();
                        this.this$0.U().N(v0_3);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }
}
