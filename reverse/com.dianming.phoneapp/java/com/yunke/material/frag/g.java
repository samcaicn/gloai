package com.yunke.material.frag;
public final synthetic class g implements androidx.lifecycle.Observer {
    public final synthetic kotlin.jvm.functions.Function1 a;

    public synthetic g(kotlin.jvm.functions.Function1 p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.frag.IndividualMaterialFragment.w(this.a, p2);
        return;
    }
}
