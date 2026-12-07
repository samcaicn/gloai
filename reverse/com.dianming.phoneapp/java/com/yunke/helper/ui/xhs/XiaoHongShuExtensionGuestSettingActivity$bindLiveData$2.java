package com.yunke.helper.ui.xhs;
final class XiaoHongShuExtensionGuestSettingActivity$bindLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity a;

    XiaoHongShuExtensionGuestSettingActivity$bindLiveData$2(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(Boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        if (!p3.booleanValue()) {
            com.yunke.helper.utils.AiDialogUtil.a.a(this.a, "保存失败");
            return;
        } else {
            this.a.finish();
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Boolean) p1));
        return kotlin.Unit.INSTANCE;
    }
}
