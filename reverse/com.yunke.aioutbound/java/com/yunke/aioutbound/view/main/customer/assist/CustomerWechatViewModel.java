package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerWechatViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public java.util.List j;
    public boolean k;
    public oy0 l;
    public q05 m;
    public boolean n;
    public android.content.SharedPreferences o;
    public b05 p;
    public java.util.List q;
    public java.util.List r;
    public java.util.List s;
    public int t;
    public volatile boolean u;

    public CustomerWechatViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = kotlin.collections.CollectionsKt.emptyList();
        this.m = new q05(0);
        this.q = kotlin.collections.CollectionsKt.emptyList();
        this.r = kotlin.collections.CollectionsKt.emptyList();
        this.s = kotlin.collections.CollectionsKt.emptyList();
        this.t = 1;
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.main.customer.assist.CustomerWechatViewModel p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        String v1_1;
        Object v0_0 = p12.c;
        if (!(p13 instanceof com.yunke.aioutbound.view.main.customer.assist.d)) {
            v1_1 = new com.yunke.aioutbound.view.main.customer.assist.d(p12, p13);
        } else {
            v1_1 = ((com.yunke.aioutbound.view.main.customer.assist.d) p13);
            Object v2_2 = ((com.yunke.aioutbound.view.main.customer.assist.d) p13).label;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.assist.d) p13).label = (v2_2 - -2147483648);
            }
        }
        oy0 v3_1;
        Object v13_5 = v1_1.result;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        oy0 v3_0 = v1_1.label;
        b05 v6_0 = 0;
        if (v3_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_5);
            v3_1 = p12.l;
            if (v3_1 != null) {
                v1_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_1);
                v1_1.label = 1;
                v13_5 = v3_1.a(v1_1);
                if (v13_5 != v2_1) {
                    Object v13_7 = ((kotlin.Pair) v13_5);
                    pg v7_1 = ((pg) v13_7.component1());
                    Object v13_9 = ((java.util.List) v13_7.component2());
                    p12.j = v13_9;
                    if (!v13_9.isEmpty()) {
                        String v8_2;
                        String v8_1 = p12.o;
                        if (v8_1 == null) {
                            v8_2 = 0;
                        } else {
                            java.util.Iterator v9_1;
                            if (!p12.n) {
                                v9_1 = "selectedWeChat";
                            } else {
                                v9_1 = "selectedQyWeChat";
                            }
                            v8_2 = v8_1.getString(v9_1, 0);
                        }
                        java.util.Iterator v9_4 = ((Iterable) v13_9).iterator();
                        while (v9_4.hasNext()) {
                            Object v10_1 = v9_4.next();
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((b05) v10_1).a, v8_2)) {
                                v6_0 = v10_1;
                                break;
                            }
                        }
                        b05 v6_1 = ((b05) v6_0);
                        if (v6_1 == null) {
                            v6_1 = ((b05) kotlin.collections.CollectionsKt.first(v13_9));
                        }
                        p12.p = v6_1;
                        v0_0.postValue(v6_1);
                        v1_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_1);
                        v1_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_1);
                        v1_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v13_9);
                        v1_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_2);
                        v1_1.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_1);
                        v1_1.label = 2;
                        if (p12.d(1, v1_1) == v2_1) {
                            return v2_1;
                        }
                    } else {
                        if (!v7_1.c) {
                            p12.getToastLd().postValue(v7_1.a("获取数据失败"));
                        }
                        p12.p = 0;
                        p12.r = kotlin.collections.CollectionsKt.emptyList();
                        v0_0.postValue(0);
                        p12.d.postValue(kotlin.collections.CollectionsKt.emptyList());
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                return kotlin.Unit.INSTANCE;
            }
        } else {
            if (v3_0 == 1) {
                v3_1 = ((oy0) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v13_5);
            } else {
                if (v3_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p12 = ((String) v1_1.L$3);
                    p12 = ((pg) v1_1.L$1);
                    kotlin.ResultKt.throwOnFailure(v13_5);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void c()
    {
        androidx.lifecycle.MutableLiveData v0_0 = this.l;
        if (v0_0 != null) {
            int v1_7 = ((Iterable) this.r);
            kotlinx.coroutines.CoroutineScope v2_3 = new java.util.ArrayList();
            int v1_15 = v1_7.iterator();
            while (v1_15.hasNext()) {
                kotlinx.coroutines.CoroutineScope v3_0 = v1_15.next();
                if (((n05) v3_0).h) {
                    v2_3.add(v3_0);
                }
            }
            int v1_1 = ((Iterable) this.s);
            kotlinx.coroutines.CoroutineScope v3_2 = new java.util.ArrayList();
            int v1_2 = v1_1.iterator();
            while (v1_2.hasNext()) {
                Object v4_9 = v1_2.next();
                if (((n05) v4_9).h) {
                    v3_2.add(v4_9);
                }
            }
            if ((!v2_3.isEmpty()) || (!v3_2.isEmpty())) {
                if ((v2_3.size() <= this.e()) && (v3_2.size() <= this.e())) {
                    if (!this.u) {
                        this.u = 1;
                        if (!this.n) {
                            int v1_13 = ((Iterable) kotlin.collections.CollectionsKt.plus(v2_3, v3_2));
                            kotlinx.coroutines.CoroutineScope v2_2 = new java.util.HashSet();
                            kotlinx.coroutines.CoroutineScope v3_4 = new java.util.ArrayList();
                            int v1_14 = v1_13.iterator();
                            while (v1_14.hasNext()) {
                                Object v4_7 = v1_14.next();
                                boolean v5_1 = ((n05) v4_7);
                                String v6_0 = v5_1.b;
                                if (v6_0.length() != 0) {
                                    v5_1 = v6_0;
                                }
                                if (v2_2.add(v5_1)) {
                                    v3_4.add(v4_7);
                                }
                            }
                            v2_3 = v3_4;
                        }
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new xy0(this, v2_3, v0_0, 0), 2, 0);
                        return;
                    }
                } else {
                    String v9_3;
                    androidx.lifecycle.MutableLiveData v0_1 = this.getToastLd();
                    if (!this.m.a) {
                        v9_3 = "最多可以关联3个微信号";
                    } else {
                        v9_3 = "绑定企业微信不能超过3个";
                    }
                    v0_1.postValue(v9_3);
                    return;
                }
            } else {
                this.getToastLd().postValue(this.m.m);
                return;
            }
        }
        return;
    }

    public final Object d(int p11, kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        java.util.List v0_3;
        if (!(p12 instanceof com.yunke.aioutbound.view.main.customer.assist.e)) {
            v0_3 = new com.yunke.aioutbound.view.main.customer.assist.e(this, p12);
        } else {
            v0_3 = ((com.yunke.aioutbound.view.main.customer.assist.e) p12);
            Object v1_3 = ((com.yunke.aioutbound.view.main.customer.assist.e) p12).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.assist.e) p12).label = (v1_3 - -2147483648);
            }
        }
        java.util.Collection v12_1 = v0_3.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        androidx.lifecycle.MutableLiveData v2_0 = v0_3.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v12_1);
            java.util.Collection v12_3 = this.l;
            if (v12_3 != null) {
                androidx.lifecycle.MutableLiveData v2_1 = this.p;
                if (v2_1 != null) {
                    v0_3.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_3);
                    v0_3.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_1);
                    v0_3.I$0 = p11;
                    v0_3.label = 1;
                    v12_1 = v12_3.i(v2_1, "", p11, v0_3);
                    if (v12_1 == v1_1) {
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
                p11 = v0_3.I$0;
                java.util.List v0 = ((oy0) v0_3.L$0);
                kotlin.ResultKt.throwOnFailure(v12_1);
            }
        }
        java.util.Collection v12_4 = ((kotlin.Pair) v12_1);
        java.util.List v0_6 = ((pg) v12_4.component1());
        java.util.Collection v12_6 = ((java.util.List) v12_4.component2());
        androidx.lifecycle.MutableLiveData v2_3 = this.h;
        String v4_3 = this.e;
        androidx.lifecycle.MutableLiveData v5 = this.d;
        if (v0_6.c) {
            this.t = p11;
            java.util.Collection v12_7 = ((Iterable) v12_6);
            java.util.List v0_8 = new java.util.ArrayList();
            java.util.Collection v12_8 = v12_7.iterator();
            while (v12_8.hasNext()) {
                Object v1_7 = v12_8.next();
                String v6_1 = ((n05) v1_7);
                if (!this.n) {
                    String v6_3 = af2.t0(v6_1.a, "bdId");
                    if (v6_3 != null) {
                        boolean v8_0 = ((Iterable) this.q);
                        if ((!(v8_0 instanceof java.util.Collection)) || (!((java.util.Collection) v8_0).isEmpty())) {
                            boolean v8_1 = v8_0.iterator();
                            while (v8_1.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(af2.t0(((l05) v8_1.next()).a, "bdId"), v6_3)) {
                                }
                            }
                        }
                    }
                } else {
                    if (v6_1.b.length() > 0) {
                        java.util.Iterator v7_3 = ((Iterable) this.q);
                        if ((!(v7_3 instanceof java.util.Collection)) || (!((java.util.Collection) v7_3).isEmpty())) {
                            java.util.Iterator v7_4 = v7_3.iterator();
                            while (v7_4.hasNext()) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(af2.t0(((l05) v7_4.next()).a, "qwCustomerId"), v6_1.b)) {
                                }
                            }
                        }
                    }
                }
                v0_8.add(v1_7);
            }
            if (p11 != 1) {
                v0_8 = kotlin.collections.CollectionsKt.plus(((java.util.Collection) this.r), v0_8);
            }
            this.r = v0_8;
            v5.postValue(v0_8);
            if (p11 == 1) {
                v4_3.postValue(kotlin.collections.CollectionsKt.emptyList());
            }
            v2_3.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
            return kotlin.Unit.INSTANCE;
        } else {
            this.getToastLd().postValue(v0_6.a("获取数据失败"));
            if (p11 == 1) {
                this.r = kotlin.collections.CollectionsKt.emptyList();
                v5.postValue(kotlin.collections.CollectionsKt.emptyList());
                v4_3.postValue(kotlin.collections.CollectionsKt.emptyList());
            }
            v2_3.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
            return kotlin.Unit.INSTANCE;
        }
    }

    public final int e()
    {
        return kotlin.ranges.RangesKt.coerceAtLeast((3 - this.q.size()), 0);
    }
}
