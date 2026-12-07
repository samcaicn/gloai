package com.yunke.aioutbound.view.task.select;
public final class SelectCustomerViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public String b;

    public SelectCustomerViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = "";
        return;
    }

    public final void b()
    {
        int v1_1;
        boolean v0_0 = this.b;
        int v1_0 = this.getContext();
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getString(com.yunke.lib_common.R$string.select_customer);
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, v1_1)) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new b24(this, 0), 2, 0);
            return;
        } else {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new a24(this, 0), 2, 0);
            return;
        }
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.b();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.b();
        return;
    }
}
