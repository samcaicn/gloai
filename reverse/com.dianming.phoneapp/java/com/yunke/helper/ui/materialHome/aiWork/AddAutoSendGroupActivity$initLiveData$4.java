package com.yunke.helper.ui.materialHome.aiWork;
final class AddAutoSendGroupActivity$initLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity a;

    AddAutoSendGroupActivity$initLiveData$4(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p4, "it");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            Object v1_0 = v4_1.next();
            int v2_1 = ((String) v1_0);
            if ((v2_1 != 0) && (v2_1.length() != 0)) {
                v0_2.add(v1_0);
            }
        }
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.W(this.a, v0_2);
        return;
    }
}
