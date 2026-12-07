package com.yunke.helper.ui.function.fragment;
final class FunctionInviteFriendIntoGroupFragment$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment a;

    FunctionInviteFriendIntoGroupFragment$initLiveData$2(com.yunke.helper.ui.function.fragment.FunctionInviteFriendIntoGroupFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TabItem p4)
    {
        int v0_2;
        int v0_1 = this.a.getActivity();
        if (!(v0_1 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_2 = 0;
        } else {
            v0_2 = ((com.yunke.helper.ui.function.FunctionActivity) v0_1);
        }
        if (v0_2 != 0) {
            String v2;
            String v1_0 = "";
            if (p4 == null) {
                v2 = "";
            } else {
                v2 = p4.getTopText();
                if (v2 == null) {
                }
            }
            if (p4 != null) {
                String v4_1 = p4.getTopTextHint();
                if (v4_1 != null) {
                    v1_0 = v4_1;
                }
            }
            v0_2.M(v2, v1_0);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TabItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
