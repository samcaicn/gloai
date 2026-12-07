package com.yunke.helper.autoTask;
public final synthetic class g implements java.util.concurrent.Callable {
    public final synthetic android.content.Context a;
    public final synthetic String b;

    public synthetic g(android.content.Context p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object call()
    {
        return com.yunke.helper.autoTask.EnterpriseAppChecker.a(this.a, this.b);
    }
}
