package com.yunke.aioutbound.view.login;
public final class LoginByCodeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public kotlinx.coroutines.Job i;
    public String j;

    public LoginByCodeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p13, String p14)
    {
        p13.getClass();
        p14.getClass();
        android.content.Context v5 = this.e();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v5)) {
            if (!kotlin.text.StringsKt.isBlank(p13)) {
                if (!kotlin.text.StringsKt.isBlank(p14)) {
                    String v2 = v5.getString(com.yunke.lib_common.R$string.login_logging_in);
                    v2.getClass();
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new mf2(this, v2, p13, p14, v5, 0), 2, 0);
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

    public final void c(android.content.Context p10, String p11)
    {
        p10.getClass();
        p11.getClass();
        kotlinx.coroutines.Job v0 = this.i;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.i = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new pf2(this, p10, p11, 0), 2, 0);
        return;
    }

    public final void d(String p11, String p12, String p13)
    {
        p11.getClass();
        p12.getClass();
        int v4_0 = this.e();
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(v4_0)) {
            if (!kotlin.text.StringsKt.isBlank(p11)) {
                if (!kotlin.text.StringsKt.isBlank(p12)) {
                    androidx.lifecycle.MutableLiveData v0_2 = new rf2(p11, p12, p13, v4_0, 0);
                    jf2 v2_2 = new jf2(this, 3);
                    q81 v3_2 = new q81(19);
                    String v5_1 = v4_0.getString(com.yunke.lib_common.R$string.login_logging_in);
                    v5_1.getClass();
                    com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v0_2, v2_2, v3_2, 1, v5_1, 0, 0, 96, 0);
                    return;
                } else {
                    this.getToastLd().postValue(v4_0.getString(com.yunke.lib_common.R$string.login_input_code_error));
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

    public final android.content.Context e()
    {
        android.content.Context v0_1 = this.getContext();
        v0_1.getClass();
        return v0_1;
    }

    public final void loadData(android.content.Context p8)
    {
        p8.getClass();
        super.loadData(p8);
        if (com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(p8)) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new nf2(p8, this, 0), 2, 0);
        }
        return;
    }
}
