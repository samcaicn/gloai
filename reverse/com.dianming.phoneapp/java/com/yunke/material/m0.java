package com.yunke.material;
public final synthetic class m0 implements androidx.lifecycle.Observer {
    public final synthetic com.yunke.material.MyMarketingMaterialListActivity a;

    public synthetic m0(com.yunke.material.MyMarketingMaterialListActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.MyMarketingMaterialListActivity.M(this.a, ((com.yunke.material.MaterialLiveDataStatus) p2));
        return;
    }
}
