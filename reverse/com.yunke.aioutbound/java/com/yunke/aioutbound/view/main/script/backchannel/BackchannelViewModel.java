package com.yunke.aioutbound.view.main.script.backchannel;
public final class BackchannelViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public int d;
    public volatile rj1 e;

    public BackchannelViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public final void b()
    {
        this.a.postValue(sk.d(this.d, this.getContext()));
        return;
    }

    public final void c()
    {
        android.content.Context v0 = this.getContext();
        if (v0 != null) {
            if (sk.d(this.d, v0).a != qk.b) {
                ik.b.incrementAndGet();
                ik.b();
                this.c.postValue(0);
                this.getShowLoading().postValue(v0.getString(com.yunke.lib_common.R$string.backchannel_source_generating));
                sk.c(this.d, v0, new u(4, this, v0));
                return;
            } else {
                this.b();
                return;
            }
        } else {
            return;
        }
    }

    public final void loadData(android.content.Context p2)
    {
        p2.getClass();
        super.loadData(p2);
        this.b.postValue(Boolean.valueOf(tm2.i(this.d).getListenResponseEnabled()));
        this.b();
        return;
    }

    public final void onCleared()
    {
        super.onCleared();
        ik.b.incrementAndGet();
        ik.b();
        return;
    }
}
