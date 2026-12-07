package com.yunke.aioutbound.view.record.list;
public final class RecordListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public int i;
    public dt2 j;

    public RecordListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final void b(com.yunke.aioutbound.view.record.list.RecordListViewModel p8, v04 p9, o p10, boolean p11, boolean p12)
    {
        p8.getClass();
        p10.z(p11);
        int v5_0 = (p12 ^ 1);
        if (p12) {
            kotlinx.coroutines.CoroutineDispatcher v2_0;
            kotlinx.coroutines.CoroutineScope v1_2 = p8.getToastLd();
            kotlinx.coroutines.CoroutineDispatcher v2_3 = p8.getContext();
            if (v2_3 == null) {
                v2_0 = 0;
            } else {
                v2_0 = v2_3.getString(com.yunke.lib_common.R$string.update_success);
            }
            v1_2.postValue(v2_0);
        }
        if (p11 == null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(p8), kotlinx.coroutines.Dispatchers.getIO(), 0, new ps3(p10, p9, p12, p8, v5_0, 0), 2, 0);
            return;
        } else {
            if (p12) {
                p8.c.postValue(p10);
            } else {
                p8.b.postValue(p10);
            }
            p8.getDismissLoading().postValue(0);
            return;
        }
    }

    public static final Object c(com.yunke.aioutbound.view.record.list.RecordListViewModel p11, v04 p12, o p13, boolean p14, kotlin.coroutines.jvm.internal.ContinuationImpl p15)
    {
        ss3 v0_1;
        p11.getClass();
        if (!(p15 instanceof com.yunke.aioutbound.view.record.list.a)) {
            v0_1 = new com.yunke.aioutbound.view.record.list.a(p11, p15);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.record.list.a) p15);
            Object v1_2 = ((com.yunke.aioutbound.view.record.list.a) p15).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.record.list.a) p15).label = (v1_2 - -2147483648);
            }
        }
        dt2 v15_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        String v3_0 = 0;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v15_1);
            v0_1.L$0 = p12;
            v0_1.L$1 = p13;
            v0_1.Z$0 = p14;
            v0_1.label = 1;
            v15_1 = p11.d(v0_1);
            if (v15_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p14 = v0_1.Z$0;
                p13 = ((o) v0_1.L$1);
                p12 = ((v04) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v15_1);
            }
        }
        if (((Boolean) v15_1).booleanValue()) {
            dt2 v15_4 = p11.j;
            if (v15_4 != null) {
                v15_4.c(p13.f());
                v15_4.e = new ss3(p13, p11, p12, p14);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            p11.getDismissLoading().postValue(0);
            androidx.lifecycle.MutableLiveData v12_4 = p11.getTipMsgLd();
            kotlin.Unit v11_3 = p11.getContext();
            if (v11_3 != null) {
                v3_0 = v11_3.getString(com.yunke.lib_common.R$string.voice_clone_asr_failed_retry);
            }
            v12_4.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v3_0, 0, 0, 13, 0));
            return kotlin.Unit.INSTANCE;
        }
    }

    public final Object d(kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        com.yunke.aioutbound.view.record.list.b v0_2;
        if (!(p5 instanceof com.yunke.aioutbound.view.record.list.b)) {
            v0_2 = new com.yunke.aioutbound.view.record.list.b(this, p5);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.record.list.b) p5);
            Object v1_2 = ((com.yunke.aioutbound.view.record.list.b) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.record.list.b) p5).label = (v1_2 - -2147483648);
            }
        }
        Boolean v4_1;
        Object v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (this.j == null) {
                this.j = new dt2();
            }
            Object v5_5 = this.j;
            if (v5_5 == null) {
                v4_1 = 0;
            } else {
                Boolean v4_2 = this.getContext();
                v4_2.getClass();
                v0_2.label = 1;
                v5_1 = v5_5.b(v4_2, v0_2);
                if (v5_1 != v1_1) {
                    v4_1 = ((Boolean) v5_1).booleanValue();
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_1);
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ts3(this, 0), 2, 0);
        return;
    }
}
