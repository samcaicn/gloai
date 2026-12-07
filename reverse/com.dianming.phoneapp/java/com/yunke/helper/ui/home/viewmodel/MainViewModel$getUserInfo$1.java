package com.yunke.helper.ui.home.viewmodel;
public final class MainViewModel$getUserInfo$1 extends com.yunke.net.a {

    MainViewModel$getUserInfo$1()
    {
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "user_modelYunkeDataEntity");
        com.yunke.util.GsonUtils.a.d(p3);
        com.yunke.common.net.entity.APPUser v0_2 = com.yunke.login.l0.D();
        if (v0_2 != null) {
            String v3_5 = ((com.yunke.common.net.entity.ViewUserEntity) p3.getData());
            v0_2.setHeadUrl(v3_5.getUserHeaderImgUrl());
            v0_2.setName(v3_5.getUserRealname());
            v0_2.setPhone(v3_5.getUserCellphone());
            v0_2.setCompanyCode(v3_5.getUserCompanyId());
            v0_2.setCompany(v3_5.getCompanyName());
            v0_2.userType = String.valueOf(Integer.valueOf(v3_5.getUserType()));
            com.yunke.login.l0.I(v0_2);
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
