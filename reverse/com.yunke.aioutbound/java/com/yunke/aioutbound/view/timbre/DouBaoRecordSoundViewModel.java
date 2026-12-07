package com.yunke.aioutbound.view.timbre;
public final class DouBaoRecordSoundViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public dt2 d;
    public com.yunke.lib_call.window.CloneWindow e;
    public int f;

    public DouBaoRecordSoundViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.timbre.DouBaoRecordSoundViewModel p4, kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        com.yunke.aioutbound.view.timbre.a v0_1;
        p4.getClass();
        if (!(p5 instanceof com.yunke.aioutbound.view.timbre.a)) {
            v0_1 = new com.yunke.aioutbound.view.timbre.a(p4, p5);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.timbre.a) p5);
            Object v1_2 = ((com.yunke.aioutbound.view.timbre.a) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.timbre.a) p5).label = (v1_2 - -2147483648);
            }
        }
        Boolean v4_1;
        Object v5_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            if (p4.d == null) {
                p4.d = new dt2();
            }
            Object v5_5 = p4.d;
            if (v5_5 == null) {
                v4_1 = 0;
            } else {
                Boolean v4_2 = p4.getContext();
                v4_2.getClass();
                v0_1.label = 1;
                v5_1 = v5_5.b(v4_2, v0_1);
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
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new b71(this, 0), 2, 0);
        return;
    }

    public final void onCleared()
    {
        super.onCleared();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getMain(), 0, new y61(this, 0), 2, 0);
        return;
    }
}
