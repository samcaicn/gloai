package com.yunke.helper.ui.windows;
public final class Windows$windowToOpenActivity$1$1 implements com.hjq.window.n$d {
    final synthetic android.content.Context a;
    final synthetic android.content.Intent b;

    Windows$windowToOpenActivity$1$1(android.content.Context p1, android.content.Intent p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void d(com.hjq.window.n p7)
    {
        super.d(p7);
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.windows.Windows$windowToOpenActivity$1$1$onWindowShow$1(p7, this.a, this.b, 0), 3, 0);
        return;
    }
}
