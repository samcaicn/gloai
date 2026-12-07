package com.yunke.enterprise.service.common;
 class SharedUtil$1 extends com.yunke.enterprise.service.common.Singleton {

    SharedUtil$1()
    {
        return;
    }

    protected android.content.SharedPreferences create()
    {
        return com.yunke.enterprise.service.common.SharedUtil.createSharedPreferences("name_product_open_config");
    }

    protected bridge synthetic Object create()
    {
        return this.create();
    }
}
