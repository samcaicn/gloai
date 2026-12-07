package com.yunke.aioutbound.view.main.mine;
public final class HelpCenterViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public HelpCenterViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void loadData(android.content.Context p14)
    {
        int v1_0;
        p14.getClass();
        super.loadData(p14);
        java.util.ArrayList v14_2 = new java.util.ArrayList();
        int v1_2 = this.getContext();
        if (v1_2 == 0) {
            v1_0 = "";
        } else {
            v1_0 = v1_2.getString(com.yunke.lib_common.R$string.how_to_create_ai_tasks);
            if (v1_0 == 0) {
            }
        }
        String v8;
        v14_2.add(new u34(v1_0, "", "", 1, 0));
        String v0_1 = this.getContext();
        if (v0_1 == null) {
            v8 = "";
        } else {
            String v0_2 = v0_1.getString(com.yunke.lib_common.R$string.how_to_add_ai_call_scripts);
            if (v0_2 != null) {
                v8 = v0_2;
            }
        }
        v14_2.add(new u34(v8, "", "", 1, 0));
        this.a.postValue(v14_2);
        return;
    }
}
