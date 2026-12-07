package com.yunke.aioutbound.view.main.customer.assist;
public final class CustomerTagViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public volatile boolean c;
    public final java.util.Map d;
    public final java.util.LinkedHashMap e;
    public boolean f;
    public int g;
    public int h;
    public volatile boolean i;
    public volatile boolean j;

    public CustomerTagViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = 1;
        java.util.LinkedHashMap v1_1 = java.util.Collections.synchronizedMap(new java.util.LinkedHashMap());
        v1_1.getClass();
        this.d = v1_1;
        this.e = new java.util.LinkedHashMap();
        this.g = 1;
        this.j = 1;
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.main.customer.assist.CustomerTagViewModel p7, kotlin.coroutines.jvm.internal.ContinuationImpl p8)
    {
        com.yunke.aioutbound.view.main.customer.assist.b v0_1;
        p7.getClass();
        if (!(p8 instanceof com.yunke.aioutbound.view.main.customer.assist.b)) {
            v0_1 = new com.yunke.aioutbound.view.main.customer.assist.b(p7, p8);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.main.customer.assist.b) p8);
            Object v1_2 = ((com.yunke.aioutbound.view.main.customer.assist.b) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.assist.b) p8).label = (v1_2 - -2147483648);
            }
        }
        int v8_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_1.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (p7.f) {
                p7.e.clear();
                p7.g = 1;
                p7.h = 0;
                p7.j = 1;
                v0_1.label = 2;
                if (p7.c(1, v0_1) == v1_1) {
                    return v1_1;
                }
            } else {
                v0_1.label = 1;
                v8_1 = us0.a.b("/yunkeCellPhone/portaluser/checkMenuPermission?menuId=1007520401", 0, v0_1);
                if (v8_1 != v1_1) {
                    int v8_4 = ((pg) v8_1);
                    if (v8_4.c) {
                        int v8_8;
                        int v8_5 = v8_4.a;
                        if ((v8_5 == 0) || (kotlin.text.StringsKt.v(af2.t0(v8_5, "data"), "true") != 1)) {
                            v8_8 = 0;
                        } else {
                            v8_8 = 1;
                        }
                        p7.c = v8_8;
                    }
                    p7.f = 1;
                }
            }
        } else {
            if (v2_0 == 1) {
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v2_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object c(int p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        String v0_8;
        if (!(p10 instanceof com.yunke.aioutbound.view.main.customer.assist.a)) {
            v0_8 = new com.yunke.aioutbound.view.main.customer.assist.a(this, p10);
        } else {
            v0_8 = ((com.yunke.aioutbound.view.main.customer.assist.a) p10);
            String v1_6 = ((com.yunke.aioutbound.view.main.customer.assist.a) p10).label;
            if ((v1_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.customer.assist.a) p10).label = (v1_6 - -2147483648);
            }
        }
        StringBuilder v10_4 = v0_8.result;
        String v1_3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.List v2_2 = v0_8.label;
        hh4 v3_4 = 0;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v10_4);
            StringBuilder v10_11 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("companyCode", com.yunke.lib_http.account.AccountManage.INSTANCE.getCompany()), kotlin.TuplesKt.to("pageNum", kotlin.coroutines.jvm.internal.Boxing.boxInt(p9)), kotlin.TuplesKt.to("pageSize", kotlin.coroutines.jvm.internal.Boxing.boxInt(500)), kotlin.TuplesKt.to("keyword", "")}));
            v0_8.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v10_11);
            v0_8.I$0 = p9;
            v0_8.label = 1;
            v10_4 = us0.a.b("/yunkeCellPhone/customer-label/query", v10_11, v0_8);
            if (v10_4 == v1_3) {
                return v1_3;
            }
        } else {
            if (v2_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p9 = v0_8.I$0;
                kotlin.ResultKt.throwOnFailure(v10_4);
            }
        }
        StringBuilder v10_12 = ((pg) v10_4);
        String v1_7 = 0;
        if (v10_12.c) {
            String v0_11 = v10_12.b();
            if (!v0_11.isEmpty()) {
                StringBuilder v10_15;
                this.h = (v0_11.size() + this.h);
                StringBuilder v10_13 = v10_12.d;
                if (v10_13 == null) {
                    v10_15 = 0;
                } else {
                    if (v10_13.isJsonObject()) {
                        v3_4 = v10_13;
                    }
                    if (v3_4 == null) {
                    } else {
                        StringBuilder v10_14 = v3_4.getAsJsonObject();
                        if (v10_14 == null) {
                        } else {
                            v10_15 = af2.O(v10_14, "total");
                        }
                    }
                }
                if (this.h < v10_15) {
                    v1_7 = 1;
                }
                this.j = v1_7;
                StringBuilder v10_16 = ((Iterable) v0_11).iterator();
                while (v10_16.hasNext()) {
                    String v0_4 = ((com.google.gson.JsonObject) v10_16.next());
                    String v1_2 = af2.t0(v0_4, "labelGroupId");
                    if (v1_2 == null) {
                        v1_2 = "";
                    }
                    java.util.List v2_0 = this.e;
                    hh4 v3_0 = v2_0.get(v1_2);
                    if (v3_0 == null) {
                        hh4 v3_2 = af2.t0(v0_4, "labelGroupName");
                        if (v3_2 == null) {
                            v3_2 = "";
                        }
                        v3_0 = kotlin.TuplesKt.to(v3_2, new java.util.ArrayList());
                        v2_0.put(v1_2, v3_0);
                    }
                    hh4 v3_3 = ((kotlin.Pair) v3_0);
                    String v1_5 = af2.t0(v0_4, "labelId");
                    if (v1_5 != null) {
                        String v0_5 = af2.t0(v0_4, "labelName");
                        if (v0_5 != null) {
                            java.util.List v2_4 = ((Iterable) v3_3.getSecond());
                            if ((!(v2_4 instanceof java.util.Collection)) || (!((java.util.Collection) v2_4).isEmpty())) {
                                java.util.List v2_5 = v2_4.iterator();
                                while (v2_5.hasNext()) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(((hh4) v2_5.next()).a, v1_5)) {
                                    }
                                }
                            }
                            ((java.util.List) v3_3.getSecond()).add(new hh4(v1_5, v0_5, this.d.containsKey(v1_5)));
                        }
                    }
                }
                this.d();
                if ((!this.j) && (p9 > 1)) {
                    androidx.lifecycle.MutableLiveData v9_1 = this.getToastLd();
                    String v8_1 = this.h;
                    StringBuilder v10_3 = new StringBuilder("已加载全部标签（共");
                    v10_3.append(v8_1);
                    v10_3.append("条）");
                    v9_1.postValue(v10_3.toString());
                }
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            } else {
                androidx.lifecycle.MutableLiveData v9_2;
                this.j = 0;
                StringBuilder v10_5 = this.getToastLd();
                if (p9 != 1) {
                    v9_2 = "已加载全部标签";
                } else {
                    v9_2 = "暂无标签数据";
                }
                v10_5.postValue(v9_2);
                this.d();
                return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
            }
        } else {
            this.getToastLd().postValue(v10_12.a("加载标签失败"));
            if (p9 == 1) {
                this.d();
            }
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        }
    }

    public final void d()
    {
        java.util.Iterator v1_0 = this.e;
        java.util.ArrayList v0_1 = new java.util.ArrayList(v1_0.size());
        java.util.Iterator v1_2 = v1_0.entrySet().iterator();
        while (v1_2.hasNext()) {
            java.util.List v2_2 = ((java.util.Map$Entry) v1_2.next());
            java.util.List v2_4 = ((kotlin.Pair) v2_2.getValue());
            v0_1.add(new eh4(((String) v2_2.getKey()), ((String) v2_4.getFirst()), kotlin.collections.CollectionsKt.toList(((Iterable) v2_4.getSecond()))));
        }
        this.a.postValue(v0_1);
        return;
    }
}
