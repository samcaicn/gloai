package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerWechatSearchViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public oy0 e;
    public q05 f;
    public b05 g;
    public int h;
    public java.util.List i;
    public String j;
    public int k;
    public volatile int l;
    public volatile boolean m;

    public CustomerWechatSearchViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.f = new q05(0);
        this.i = kotlin.collections.CollectionsKt.emptyList();
        this.j = "";
        this.k = 1;
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatSearchViewModel p6, int p7, int p8, kotlin.coroutines.jvm.internal.ContinuationImpl p9)
    {
        pg v0_1;
        p6.getClass();
        if (!(p9 instanceof com.yunke.aioutbound.view.main.customer.assist.c)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.assist.c(p6, p9);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.c) p9);
            Boolean v1_3 = ((com.yunke.aioutbound.view.main.customer.assist.c) p9).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.assist.c) p9).label = (v1_3 - -2147483648);
            }
        }
        java.util.List v9_1 = v0_1.result;
        Boolean v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        b05 v2_0 = v0_1.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v9_1);
            java.util.List v9_2 = p6.e;
            if (v9_2 != null) {
                b05 v2_1 = p6.g;
                if (v2_1 != null) {
                    String v4 = p6.j;
                    v0_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_2);
                    v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                    v0_1.I$0 = p7;
                    v0_1.I$1 = p8;
                    v0_1.label = 1;
                    v9_1 = v9_2.i(v2_1, v4, p7, v0_1);
                    if (v9_1 == v1_1) {
                        return v1_1;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p8 = v0_1.I$1;
                p7 = v0_1.I$0;
                pg v0 = ((oy0) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v9_1);
            }
        }
        java.util.List v9_3 = ((kotlin.Pair) v9_1);
        pg v0_5 = ((pg) v9_3.component1());
        java.util.List v9_5 = ((java.util.List) v9_3.component2());
        if (p8 == p6.l) {
            p6.c.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v0_5.c));
            if (v0_5.c) {
                p6.k = p7;
                if (p7 != 1) {
                    v9_5 = kotlin.collections.CollectionsKt.plus(((java.util.Collection) p6.i), ((Iterable) v9_5));
                }
                p6.i = v9_5;
                p6.a.postValue(v9_5);
                if (p7 == 1) {
                    p6.b.postValue(kotlin.collections.CollectionsKt.emptyList());
                }
                return kotlin.Unit.INSTANCE;
            } else {
                p6.getToastLd().postValue(v0_5.a("获取数据失败"));
                return kotlin.Unit.INSTANCE;
            }
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    public final void c(String p7, boolean p8)
    {
        p7.getClass();
        this.j = p7;
        this.l = (this.l + 1);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new wy0(p8, this, this.l, 0), 2, 0);
        return;
    }
}
