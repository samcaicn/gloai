package com.yunke.helper.ui.home.frag;
final class FunctionMenuNewFragment$onToolClick$tabItemsInfo$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$onToolClick$tabItemsInfo$1 a;

    static FunctionMenuNewFragment$onToolClick$tabItemsInfo$1()
    {
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$onToolClick$tabItemsInfo$1.a = new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$onToolClick$tabItemsInfo$1();
        return;
    }

    FunctionMenuNewFragment$onToolClick$tabItemsInfo$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.repository.model.TabItem p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        String v0_1 = p3.getTabText();
        String v3_2 = p3.getId();
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(v0_1);
        v1_1.append("--");
        v1_1.append(v3_2);
        return v1_1.toString();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.repository.model.TabItem) p1));
    }
}
