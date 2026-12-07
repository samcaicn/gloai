package com.yunke.aioutbound.view.main.mine;
public final class AboutUsViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public kotlinx.coroutines.Job e;
    public String f;

    public AboutUsViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(android.content.Context p10, String p11)
    {
        p10.getClass();
        p11.getClass();
        kotlinx.coroutines.Job v0 = this.e;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.e = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new w4(this, p10, p11, 0), 2, 0);
        return;
    }

    public final void loadData(android.content.Context p10)
    {
        p10.getClass();
        super.loadData(p10);
        android.content.Context v0_2 = this.getContext();
        v0_2.getClass();
        Object[] v10_6 = com.yunke.lib_common.util.AppUtil.INSTANCE.getVersionName(v0_2);
        android.content.Context v0_8 = v2.b;
        String v2 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.AIocAuthEnum.AIOC_BASIC.getValue())) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.AIocAuthEnum.AIOC_STANDARD.getValue())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.AIocAuthEnum.AIOC_ADVANCED.getValue())) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.AIocAuthEnum.AIOC_PRO.getValue())) {
                        android.content.Context v0_1 = this.getContext();
                        if (v0_1 != null) {
                            v2 = v0_1.getString(com.yunke.lib_common.R$string.aioc_unknown_version, new Object[] {v10_6}));
                        }
                    } else {
                        android.content.Context v0_3 = this.getContext();
                        if (v0_3 != null) {
                            v2 = v0_3.getString(com.yunke.lib_common.R$string.aioc_pro_version, new Object[] {v10_6}));
                        }
                    }
                } else {
                    android.content.Context v0_4 = this.getContext();
                    if (v0_4 != null) {
                        v2 = v0_4.getString(com.yunke.lib_common.R$string.aioc_advanced_version, new Object[] {v10_6}));
                    }
                }
            } else {
                android.content.Context v0_5 = this.getContext();
                if (v0_5 != null) {
                    v2 = v0_5.getString(com.yunke.lib_common.R$string.aioc_standard_version, new Object[] {v10_6}));
                }
            }
        } else {
            android.content.Context v0_6 = this.getContext();
            if (v0_6 != null) {
                v2 = v0_6.getString(com.yunke.lib_common.R$string.aioc_basic_version, new Object[] {v10_6}));
            }
        }
        android.content.Context v0_9;
        Object[] v10_9 = new java.util.ArrayList();
        android.content.Context v0_7 = this.getContext();
        if (v0_7 == null) {
            v0_9 = "";
        } else {
            v0_9 = v0_7.getString(com.yunke.lib_common.R$string.version_code);
            if (v0_9 == null) {
            }
        }
        v10_9.add(new u34(v0_9, "", String.valueOf(v2), 1, 0));
        this.a.postValue(v10_9);
        return;
    }
}
