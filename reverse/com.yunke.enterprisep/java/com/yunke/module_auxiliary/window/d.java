package com.yunke.module_auxiliary.window;
public final synthetic class d implements kotlin.jvm.functions.Function0 {
    public final synthetic int a;
    public final synthetic Object b;

    public synthetic d(Object p1, int p2)
    {
        this.a = p2;
        this.b = p1;
        return;
    }

    public final Object invoke()
    {
        kotlin.time.AbstractLongTimeSource v1_0 = this.b;
        switch (this.a) {
            case 0:
                return com.yunke.module_auxiliary.window.MessageWindow.a(((com.yunke.module_auxiliary.window.MessageWindow) v1_0));
            case 1:
                return com.yunke.module_auxiliary.window.MessageWindow.b(((com.yunke.module_auxiliary.window.MessageWindow) v1_0));
            default:
                return Long.valueOf(kotlin.time.AbstractLongTimeSource.a(((kotlin.time.AbstractLongTimeSource) v1_0)));
        }
    }
}
