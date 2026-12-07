package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$addMessage$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic boolean a;
    final synthetic String b;
    final synthetic com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel c;

    WeworkMessageUploadManager$addMessage$1(boolean p1, String p2, com.yunke.repository.model.TiktokGetPrivateMsgHistoryItemModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(2);
        return;
    }

    public final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages a(String p9, com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "<anonymous parameter 0>");
        if (p10 == null) {
            p10 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages(this.a, 0, 0, 0, 14, 0);
        }
        if ((p10.g().length() == 0) && (this.b.length() > 0)) {
            p10.k(this.b);
        }
        p10.h().add(this.c);
        return p10;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((String) p1), ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p2));
    }
}
