package com.yunke.helper.ui.materialHome.frag;
public final synthetic class d implements com.youth.banner.listener.OnBannerListener {
    public final synthetic com.yunke.repository.model.AppADSettingModel a;
    public final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment b;

    public synthetic d(com.yunke.repository.model.AppADSettingModel p1, com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void OnBannerClick(Object p3, int p4)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.n(this.a, this.b, p3, p4);
        return;
    }
}
