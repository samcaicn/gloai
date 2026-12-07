package com.yunke.home.ui.pasterbank.add.local.layer;
public final class AddPasterLayerNewFragment$b implements p1.l {
    public final synthetic com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment a;

    public AddPasterLayerNewFragment$b(com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            com.luck.picture.lib.entity.LocalMedia v2_2 = ((com.luck.picture.lib.entity.LocalMedia) p2.get(0));
            if (v2_2 != null) {
                com.yunke.home.ui.pasterbank.add.local.layer.AddPasterLayerNewFragment.M(this.a).g(v2_2, 1);
            } else {
                return;
            }
        }
        return;
    }

    public void onCancel()
    {
        return;
    }
}
