package com.yunke.lib_call.ble;
public final class OtaUpgradeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public volatile boolean c;

    public OtaUpgradeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final void b(com.yunke.lib_call.ble.OtaUpgradeViewModel p14, String p15)
    {
        com.yunke.module_api.bean.WHBAppVersionBean v0_0 = p14.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "getWhbFirewareLastVersion 使用兼容版本: 服务端未返回固件下载地址");
        p14.a.postValue(new com.yunke.module_api.bean.WHBAppVersionBean(Boolean.TRUE, 0, 0, 0, 0, 0, 0, "服务端未返回固件下载地址", 0, 0, p15, 0, 0));
        return;
    }

    public static final String c(com.yunke.lib_call.ble.OtaUpgradeViewModel p1)
    {
        p1.getClass();
        int v1_1 = a75.f(com.yunke.lib_call.CallApp.INSTANCE.getContext());
        if (v1_1.length() == 0) {
            v1_1 = x6.g();
            v1_1.getClass();
        }
        if (v1_1.length() <= 0) {
            return 0;
        } else {
            return v1_1;
        }
    }
}
