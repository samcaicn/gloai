package com.yunke.helper.ui.login;
public final class SwitchEnterpriseActivity$getVipInfo$1 extends com.yunke.net.a {

    SwitchEnterpriseActivity$getVipInfo$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        String v2_1;
        String v0_1 = new com.google.gson.Gson();
        if (p2 == null) {
            v2_1 = 0;
        } else {
            v2_1 = ((com.yunke.common.net.entity.VipInfoEntity) p2.getData());
        }
        com.yunke.common.utils.b0.s("key_vip_info", v0_1.toJson(v2_1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
