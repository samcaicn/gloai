package com.yunke.helper.compose.components.pullrefresh;
final class PullRefreshState$e$a$c$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.compose.components.pullrefresh.PullRefreshState a;

    PullRefreshState$e$a$c$a(com.yunke.helper.compose.components.pullrefresh.PullRefreshState p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        Boolean v0_3;
        Boolean v0_2 = this.a.r();
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = ((Boolean) v0_2.getValue()).booleanValue();
        }
        return Boolean.valueOf(v0_3);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
