package com.yunke.helper.ui.home;
final class MainActivity$bindLiveData$6 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.MainActivity a;

    MainActivity$bindLiveData$6(com.yunke.helper.ui.home.MainActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p8, "it");
        if (p8.isEmpty()) {
            com.yunke.util.LogUtils.a.c("当前配置清单有问题");
            return;
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getIoScope(), 0, 0, new com.yunke.helper.ui.home.MainActivity$bindLiveData$6$1(this.a, p8, 0), 3, 0);
            return;
        }
    }
}
