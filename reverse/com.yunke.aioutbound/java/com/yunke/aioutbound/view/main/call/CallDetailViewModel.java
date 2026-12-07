package com.yunke.aioutbound.view.main.call;
public final class CallDetailViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public CallDetailViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(int p9, String p10, String p11)
    {
        p10.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new k30(p10, p9, p11, this, 0), 2, 0);
        return;
    }
}
