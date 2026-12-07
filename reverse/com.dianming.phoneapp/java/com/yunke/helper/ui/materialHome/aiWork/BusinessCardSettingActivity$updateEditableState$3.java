package com.yunke.helper.ui.materialHome.aiWork;
final class BusinessCardSettingActivity$updateEditableState$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity a;

    BusinessCardSettingActivity$updateEditableState$3(com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final void a(int p2, com.yunke.common.net.WecomModel p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wecom");
        com.yunke.helper.ui.materialHome.aiWork.BusinessCardSettingActivity.L(this.a, p2, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((Number) p1).intValue(), ((com.yunke.common.net.WecomModel) p2));
        return kotlin.Unit.INSTANCE;
    }
}
