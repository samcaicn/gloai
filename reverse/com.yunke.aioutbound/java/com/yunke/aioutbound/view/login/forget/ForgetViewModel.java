package com.yunke.aioutbound.view.login.forget;
public final class ForgetViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public ForgetViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p11, String p12)
    {
        p11.getClass();
        androidx.lifecycle.MutableLiveData v0_0 = this.getContext();
        v0_0.getClass();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v0_0)) {
            if (!kotlin.text.StringsKt.isBlank(p11)) {
                lm1 v1_1 = new lm1(p11, p12, 0);
                jm1 v2_2 = new jm1(this, v0_0, 2);
                q81 v3_1 = new q81(7);
                String v5 = v0_0.getString(com.yunke.lib_common.R$string.login_sending);
                v5.getClass();
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_1, v2_2, v3_1, 1, v5, 0, 0, 96, 0);
                return;
            } else {
                this.getToastLd().postValue(v0_0.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                return;
            }
        } else {
            this.getToastLd().postValue(v0_0.getString(com.yunke.lib_common.R$string.login_network_error));
            return;
        }
    }
}
