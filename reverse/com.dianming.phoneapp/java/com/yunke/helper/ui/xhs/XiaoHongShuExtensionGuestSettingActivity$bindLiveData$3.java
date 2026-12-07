package com.yunke.helper.ui.xhs;
final class XiaoHongShuExtensionGuestSettingActivity$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity a;

    XiaoHongShuExtensionGuestSettingActivity$bindLiveData$3(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p4)
    {
        com.yunke.util.LogUtils.a.c("----errorMessage---2222");
        if (!android.text.TextUtils.isEmpty(p4)) {
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity v1_1 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p4, "it");
            com.yunke.helper.utils.AiDialogUtil.a.a(v1_1, p4);
        }
        return;
    }
}
