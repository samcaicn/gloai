package com.yunke.helper.ui.newMain.aiHosting.model;
final class HostingLogModelsKt$sendContentList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$sendContentList$1 a;

    static HostingLogModelsKt$sendContentList$1()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$sendContentList$1.a = new com.yunke.helper.ui.newMain.aiHosting.model.HostingLogModelsKt$sendContentList$1();
        return;
    }

    HostingLogModelsKt$sendContentList$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.repository.db.model.MsgContent p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3.getAnswerType(), "1")) {
            return "视频或者图片";
        } else {
            String v3_1 = p3.getAnswer();
            if (v3_1 == null) {
                v3_1 = "";
            }
            return v3_1;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.model.MsgContent) p1));
    }
}
