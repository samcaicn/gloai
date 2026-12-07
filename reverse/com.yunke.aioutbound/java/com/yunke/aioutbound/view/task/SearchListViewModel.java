package com.yunke.aioutbound.view.task;
public final class SearchListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public String a;
    public String b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;

    public SearchListViewModel()
    {
        this.a = "";
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(String p12, String p13, boolean p14)
    {
        p12.getClass();
        this.a = p12;
        this.b = p13;
        if ((p13 != null) && (!kotlin.jvm.internal.Intrinsics.areEqual(p13, ""))) {
            if (p14) {
                this.getShowLoading().postValue(0);
                this.setPageNum(1);
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new v14(p12, this, p13, p14, 0), 2, 0);
            return;
        } else {
            this.c.postValue(0);
            this.setPageNum(1);
            return;
        }
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.b(this.a, this.b, 0);
        return;
    }
}
