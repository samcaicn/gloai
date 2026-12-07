package com.yunke.helper.ui.inputAdd;
final class InputAddMainActivity$addData$1$1$delList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic java.util.Set a;

    InputAddMainActivity$addData$1$1$delList$1(java.util.Set p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.repository.db.table.InputAddPersonModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "model");
        return Boolean.valueOf(this.a.contains(p2.getFriendKey()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.db.table.InputAddPersonModel) p1));
    }
}
