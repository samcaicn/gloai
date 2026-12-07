package com.yunke.aioutbound.view.login.reg;
public final class PersonalRegViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public PersonalRegViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p17, String p18, String p19, String p20)
    {
        p17.getClass();
        p18.getClass();
        android.content.Context v5 = this.getContext();
        v5.getClass();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v5)) {
            if (!kotlin.text.StringsKt.isBlank(p17)) {
                if (!kotlin.text.StringsKt.isBlank(p18)) {
                    String v11 = v5.getString(com.yunke.lib_common.R$string.login_logging_in);
                    v11.getClass();
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new ya3(p20, p17, p19, p18, v5, 0), new bv0(this, 29), new m63(1), 1, v11, 1, 0, 64, 0);
                    return;
                } else {
                    this.getToastLd().postValue(v5.getString(com.yunke.lib_common.R$string.login_input_code_error));
                    return;
                }
            } else {
                this.getToastLd().postValue(v5.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                return;
            }
        } else {
            this.getToastLd().postValue(v5.getString(com.yunke.lib_common.R$string.login_network_error));
            return;
        }
    }
}
