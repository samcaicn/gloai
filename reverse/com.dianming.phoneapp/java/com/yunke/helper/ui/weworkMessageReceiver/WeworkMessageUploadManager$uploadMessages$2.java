package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$uploadMessages$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$2 a;

    static WeworkMessageUploadManager$uploadMessages$2()
    {
        com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$2.a = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$uploadMessages$2();
        return;
    }

    WeworkMessageUploadManager$uploadMessages$2()
    {
        super(1);
        return;
    }

    public final Boolean a(java.util.Map$Entry p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p2.getValue()).h().isEmpty());
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((java.util.Map$Entry) p1));
    }
}
