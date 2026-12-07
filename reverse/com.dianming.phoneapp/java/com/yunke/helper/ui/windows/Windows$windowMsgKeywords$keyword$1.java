package com.yunke.helper.ui.windows;
final class Windows$windowMsgKeywords$keyword$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.windows.Windows$windowMsgKeywords$keyword$1 a;

    static Windows$windowMsgKeywords$keyword$1()
    {
        com.yunke.helper.ui.windows.Windows$windowMsgKeywords$keyword$1.a = new com.yunke.helper.ui.windows.Windows$windowMsgKeywords$keyword$1();
        return;
    }

    Windows$windowMsgKeywords$keyword$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.repository.db.table.MsgKeywordModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return p2.getKeyword();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.MsgKeywordModel) p1));
    }
}
