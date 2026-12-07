package com.yunke.helper.utils;
public final class AiDialogUtil {
    public static final com.yunke.helper.utils.AiDialogUtil a;
    public static final int b;

    static AiDialogUtil()
    {
        com.yunke.helper.utils.AiDialogUtil.a = new com.yunke.helper.utils.AiDialogUtil();
        return;
    }

    private AiDialogUtil()
    {
        return;
    }

    public final void a(android.content.Context p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "message");
        new com.lxj.xpopup.XPopup$Builder(p3).r(new com.yunke.helper.dialog.AiToastDialog(p3, p4)).P();
        return;
    }
}
