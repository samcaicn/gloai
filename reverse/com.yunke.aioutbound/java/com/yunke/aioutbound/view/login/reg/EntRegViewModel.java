package com.yunke.aioutbound.view.login.reg;
public final class EntRegViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public EntRegViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p18, String p19, String p20, String p21, String p22)
    {
        p18.getClass();
        p19.getClass();
        p20.getClass();
        p21.getClass();
        android.content.Context v6 = this.getContext();
        v6.getClass();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v6)) {
            String v12 = v6.getString(com.yunke.lib_common.R$string.login_logging_in);
            v12.getClass();
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new bg1(p22, p20, p18, p21, p19, v6, 0), new bv0(com.yunke.aioutbound.view.login.reg.EntRegViewModel v7_1, 7), new q81(4), 1, v12, 1, 0, 64, 0);
            return;
        } else {
            this.getToastLd().postValue(v6.getString(com.yunke.lib_common.R$string.login_network_error));
            return;
        }
    }
}
