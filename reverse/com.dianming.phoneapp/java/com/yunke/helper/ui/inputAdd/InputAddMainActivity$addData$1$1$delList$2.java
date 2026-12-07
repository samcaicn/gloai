package com.yunke.helper.ui.inputAdd;
final class InputAddMainActivity$addData$1$1$delList$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.inputAdd.InputAddMainActivity$addData$1$1$delList$2 a;

    static InputAddMainActivity$addData$1$1$delList$2()
    {
        com.yunke.helper.ui.inputAdd.InputAddMainActivity$addData$1$1$delList$2.a = new com.yunke.helper.ui.inputAdd.InputAddMainActivity$addData$1$1$delList$2();
        return;
    }

    InputAddMainActivity$addData$1$1$delList$2()
    {
        super(1);
        return;
    }

    public final String a(com.yunke.repository.db.table.InputAddPersonModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return p2.getFriendKey();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.InputAddPersonModel) p1));
    }
}
