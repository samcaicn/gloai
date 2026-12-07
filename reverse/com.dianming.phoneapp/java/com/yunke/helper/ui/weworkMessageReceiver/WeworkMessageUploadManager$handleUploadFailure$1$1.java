package com.yunke.helper.ui.weworkMessageReceiver;
final class WeworkMessageUploadManager$handleUploadFailure$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages a;

    WeworkMessageUploadManager$handleUploadFailure$1$1(com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages p1)
    {
        this.a = p1;
        super(2);
        return;
    }

    public final com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages a(String p9, com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "<anonymous parameter 0>");
        if (p10 == null) {
            p10 = new com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages(this.a.j(), this.a.g(), 0, 0, 12, 0);
        }
        if ((p10.g().length() == 0) && (this.a.g().length() > 0)) {
            p10.k(this.a.g());
        }
        p10.h().addAll(0, this.a.h());
        p10.l(this.a.i());
        return p10;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.a(((String) p1), ((com.yunke.helper.ui.weworkMessageReceiver.WeworkMessageUploadManager$ConversationMessages) p2));
    }
}
