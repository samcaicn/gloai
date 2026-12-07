package com.yunke.material;
public final synthetic class m1 implements androidx.lifecycle.Observer {
    public final synthetic kotlin.jvm.functions.Function1 a;

    public synthetic m1(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.WindowQuickReplySearchActivity.J(this.a, p2);
        return;
    }
}
