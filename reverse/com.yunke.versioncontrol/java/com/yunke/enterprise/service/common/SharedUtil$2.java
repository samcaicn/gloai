package com.yunke.enterprise.service.common;
 class SharedUtil$2 extends com.yunke.enterprise.service.common.Singleton {

    public SharedUtil$2()
    {
        return;
    }

    public android.content.SharedPreferences create()
    {
        return com.yunke.enterprise.service.common.SharedUtil.createSharedPreferences("name_mdm_share_config");
    }

    public bridge synthetic Object create()
    {
        return this.create();
    }
}
