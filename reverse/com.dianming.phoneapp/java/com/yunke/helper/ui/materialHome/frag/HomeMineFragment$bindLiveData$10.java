package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$10 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$10(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        if (!android.text.TextUtils.isEmpty(p3)) {
            com.yunke.helper.ui.materialHome.frag.HomeMineFragment v0_1 = this.a;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
            v0_1.R(p3);
        }
        return;
    }
}
