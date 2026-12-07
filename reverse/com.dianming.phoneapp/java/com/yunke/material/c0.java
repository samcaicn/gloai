package com.yunke.material;
public final synthetic class c0 implements androidx.lifecycle.Observer {
    public final synthetic com.yunke.material.MarketingMaterialSearchActivity a;

    public synthetic c0(com.yunke.material.MarketingMaterialSearchActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.MarketingMaterialSearchActivity.N(this.a, ((com.yunke.material.MaterialLiveDataStatus) p2));
        return;
    }
}
