package com.yunke.helper.script;
public final synthetic class e implements java.util.concurrent.Callable {
    public final synthetic String a;
    public final synthetic kotlin.jvm.functions.Function0 b;

    public synthetic e(String p1, kotlin.jvm.functions.Function0 p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object call()
    {
        return com.yunke.helper.script.TaskScript.a(this.a, this.b);
    }
}
