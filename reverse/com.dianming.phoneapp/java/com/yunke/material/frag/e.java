package com.yunke.material.frag;
public final synthetic class e implements androidx.lifecycle.Observer {
    public final synthetic com.yunke.material.frag.IndividualMaterialFragment a;

    public synthetic e(com.yunke.material.frag.IndividualMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void onChanged(Object p2)
    {
        com.yunke.material.frag.IndividualMaterialFragment.v(this.a, ((com.yunke.material.MaterialLiveDataStatus) p2));
        return;
    }
}
