package com.yunke.enterprise.service.common;
 class SharedUtil$2 extends com.yunke.enterprise.service.common.Singleton {

    SharedUtil$2()
    {
        return;
    }

    protected android.content.SharedPreferences create()
    {
        return com.yunke.enterprise.service.common.SharedUtil.createSharedPreferences("name_mdm_share_config");
    }

    protected bridge synthetic Object create()
    {
        return this.create();
    }
}
