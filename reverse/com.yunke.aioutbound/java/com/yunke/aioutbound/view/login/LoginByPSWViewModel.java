package com.yunke.aioutbound.view.login;
public final class LoginByPSWViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;

    public LoginByPSWViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p13, String p14)
    {
        p13.getClass();
        p14.getClass();
        android.content.Context v5 = this.getContext();
        v5.getClass();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v5)) {
            if (!kotlin.text.StringsKt.isBlank(p13)) {
                if (!kotlin.text.StringsKt.isBlank(p14)) {
                    String v2 = v5.getString(com.yunke.lib_common.R$string.login_logging_in);
                    v2.getClass();
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ag2(this, v2, p13, p14, v5, 0), 2, 0);
                    return;
                } else {
                    this.getToastLd().postValue(v5.getString(com.yunke.lib_common.R$string.login_input_psw_hint));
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

    public final void c(String p11, String p12, String p13)
    {
        p11.getClass();
        p12.getClass();
        int v4_0 = this.getContext();
        v4_0.getClass();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v4_0)) {
            if (!kotlin.text.StringsKt.isBlank(p11)) {
                if (!kotlin.text.StringsKt.isBlank(p12)) {
                    androidx.lifecycle.MutableLiveData v0_3 = new bg2(p11, p12, p13, v4_0, 0);
                    xf2 v2_2 = new xf2(this, 1);
                    q81 v3_2 = new q81(20);
                    String v5_1 = v4_0.getString(com.yunke.lib_common.R$string.login_logging_in);
                    v5_1.getClass();
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v0_3, v2_2, v3_2, 1, v5_1, 0, 0, 96, 0);
                    return;
                } else {
                    this.getToastLd().postValue(v4_0.getString(com.yunke.lib_common.R$string.login_input_psw_hint));
                    return;
                }
            } else {
                this.getToastLd().postValue(v4_0.getString(com.yunke.lib_common.R$string.login_input_phone_error));
                return;
            }
        } else {
            this.getToastLd().postValue(v4_0.getString(com.yunke.lib_common.R$string.login_network_error));
            return;
        }
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        return;
    }
}
