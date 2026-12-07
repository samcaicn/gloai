package com.yunke.material.frag;
public final synthetic class o implements androidx.lifecycle.Observer {
    public final synthetic com.yunke.material.frag.MarketingMaterialFragment a;

    public synthetic o(com.yunke.material.frag.MarketingMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.frag.MarketingMaterialFragment.q(this.a, ((com.yunke.material.MaterialLiveDataStatus) p2));
        return;
    }
}
