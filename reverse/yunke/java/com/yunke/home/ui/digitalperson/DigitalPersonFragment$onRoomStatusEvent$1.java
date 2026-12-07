package com.yunke.home.ui.digitalperson;
final class DigitalPersonFragment$onRoomStatusEvent$1 extends kotlin.jvm.internal.Lambda implements j4.q {
    final synthetic com.yunke.home.model.response.HBScriptInfo $merging;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment this$0;

    public DigitalPersonFragment$onRoomStatusEvent$1(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1, com.yunke.home.model.response.HBScriptInfo p2)
    {
        this.this$0 = p1;
        this.$merging = p2;
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        this.invoke(((Number) p1).intValue(), ((String) p2), ((Boolean) p3).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p1, String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<anonymous parameter 1>");
        int v1_3 = com.yunke.home.ui.digitalperson.DigitalPersonFragment.m0(this.this$0);
        if (v1_3 != 0) {
            v1_3.R(this.$merging);
        }
        if (p3) {
            com.yunke.home.ui.digitalperson.DigitalPersonFragment.o0(this.this$0, 0);
        }
        return;
    }
}
