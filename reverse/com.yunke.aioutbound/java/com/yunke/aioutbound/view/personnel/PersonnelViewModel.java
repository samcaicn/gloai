package com.yunke.aioutbound.view.personnel;
public final class PersonnelViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public PersonnelViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(android.content.Context p11, String p12)
    {
        p11.getClass();
        p12.getClass();
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new gb3(p12, 0), new fb3(this, 1), 0, 1, 0, 0, 0, 116, 0);
        return;
    }
}
