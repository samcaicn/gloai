package com.yunke.aioutbound.view.task.create;
public final class CreateTaskViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public long A;
    public long B;
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public volatile String g;
    public String h;
    public final java.util.ArrayList i;
    public final java.util.ArrayList j;
    public final java.util.ArrayList k;
    public final java.util.ArrayList l;
    public final java.util.ArrayList m;
    public final java.util.ArrayList n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public long u;
    public long v;
    public final androidx.lifecycle.MutableLiveData w;
    public final androidx.lifecycle.MutableLiveData x;
    public java.util.List y;
    public java.util.List z;

    public CreateTaskViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new tq0(this, 0), 2, 0);
        this.h = "";
        this.i = new java.util.ArrayList();
        this.j = new java.util.ArrayList();
        this.k = new java.util.ArrayList();
        this.l = new java.util.ArrayList();
        this.m = new java.util.ArrayList();
        this.n = new java.util.ArrayList();
        this.o = "";
        this.p = "";
        this.w = new androidx.lifecycle.MutableLiveData();
        this.x = new androidx.lifecycle.MutableLiveData();
        this.y = kotlin.collections.CollectionsKt.emptyList();
        this.z = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public static final java.util.ArrayList b(com.yunke.aioutbound.view.task.create.CreateTaskViewModel p2)
    {
        if (p2.r) {
            java.util.ArrayList v0_2 = new java.util.ArrayList();
            v0_2.addAll(p2.i);
            v0_2.addAll(p2.j);
            v0_2.addAll(p2.k);
            v0_2.addAll(p2.l);
            v0_2.addAll(p2.m);
            v0_2.addAll(p2.n);
            return v0_2;
        } else {
            return new java.util.ArrayList();
        }
    }

    public static final Object c(com.yunke.aioutbound.view.task.create.CreateTaskViewModel p8, android.content.Context p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        com.yunke.aioutbound.view.task.create.d v0_1;
        p8.getClass();
        if (!(p10 instanceof com.yunke.aioutbound.view.task.create.d)) {
            v0_1 = new com.yunke.aioutbound.view.task.create.d(p8, p10);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.task.create.d) p10);
            com.yunke.module_api.bean.CheckBalanceBean v1_3 = ((com.yunke.aioutbound.view.task.create.d) p10).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.create.d) p10).label = (v1_3 - -2147483648);
            }
        }
        String v8_1 = v0_1.result;
        Object v10_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.module_api.bean.CheckBalanceBean v1_1 = v0_1.label;
        if (v1_1 == null) {
            kotlin.ResultKt.throwOnFailure(v8_1);
            if (!tm2.y0(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType())) {
                String v8_6 = new wq0(2, 0);
                v0_1.L$0 = p9;
                v0_1.label = 1;
                v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(5000, v8_6, v0_1);
                if (v8_1 != v10_1) {
                    String v8_7 = ((com.yunke.lib_http.bean.ResultBean) v8_1);
                    if (v8_7 != null) {
                        com.yunke.module_api.bean.CheckBalanceBean v1_2 = gj0.a(v8_7);
                        if (!v1_2.isCall()) {
                            xq0 v7_2 = new xq0(2, 0);
                            v0_1.L$0 = p9;
                            v0_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_7);
                            v0_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_2);
                            v0_1.label = 2;
                            v8_1 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(5000, v7_2, v0_1);
                            if (v8_1 == v10_1) {
                                return v10_1;
                            }
                        } else {
                            return 0;
                        }
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                p9 = ((android.content.Context) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v8_1);
            } else {
                if (v1_1 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    p9 = ((com.yunke.lib_http.bean.ResultBean) v0_1.L$1);
                    p9 = ((android.content.Context) v0_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v8_1);
                }
            }
        }
        String v8_12;
        String v8_11 = ((Integer) v8_1);
        if (v8_11 == null) {
            v8_12 = 0;
        } else {
            v8_12 = v8_11.intValue();
        }
        String v8_13;
        if (v8_12 != 1) {
            v8_13 = com.yunke.lib_common.R$string.company_balance_insufficient_exec_tip;
        } else {
            v8_13 = com.yunke.lib_common.R$string.personal_balance_insufficient_exec_tip;
        }
        return p9.getString(v8_13);
    }

    public final void d(android.content.Context p9, String p10, java.util.List p11, com.yunke.aioutbound.bean.CustomerSourceEnum p12, java.util.List p13, int p14)
    {
        p9.getClass();
        p11.getClass();
        p12.getClass();
        if (p10.length() != 0) {
            this.e(p9, p10, 0, p11, p12, p13, p14);
            return;
        } else {
            this.getToastLd().postValue(p9.getString(com.yunke.lib_common.R$string.please_enter_the_task_name));
            return;
        }
    }

    public final void e(android.content.Context p15, String p16, java.util.List p17, java.util.List p18, com.yunke.aioutbound.bean.CustomerSourceEnum p19, java.util.List p20, int p21)
    {
        p15.getClass();
        p19.getClass();
        if (p16.length() != 0) {
            java.util.ArrayList v5_1 = new java.util.ArrayList();
            java.util.ArrayList v4_1 = new java.util.ArrayList();
            if (p17 != null) {
                int v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p17)));
                cr0 v0_2 = ((Iterable) p17).iterator();
                while (v0_2.hasNext()) {
                    Boolean v2_4 = ((com.yunke.module_api.bean.CustomersBean) v0_2.next());
                    java.util.List v3_1 = v2_4.getCellPhone();
                    String v6_1 = "";
                    if (v3_1 == null) {
                        v3_1 = "";
                    }
                    v5_1.add(v3_1);
                    Boolean v2_5 = v2_4.getId();
                    if (v2_5 != null) {
                        v6_1 = v2_5;
                    }
                    v1_1.add(Boolean.valueOf(v4_1.add(v6_1)));
                }
            }
            com.yunke.aioutbound.bean.CustomerSourceEnum v7;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                v7 = p19;
            } else {
                v7 = com.yunke.aioutbound.bean.CustomerSourceEnum.BAIRONG_TASK;
            }
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new cr0(this, p15, p16, v4_1, v5_1, p18, v7, p21, p17, p20, 0), 2, 0);
            return;
        } else {
            this.getToastLd().postValue(p15.getString(com.yunke.lib_common.R$string.please_enter_the_task_name));
            return;
        }
    }

    public final void f(int p6, java.util.ArrayList p7, com.yunke.aioutbound.bean.SeasTypeEnum p8)
    {
        java.util.ArrayList v5_1;
        p7.getClass();
        p8.getClass();
        if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.HIGH_INTENTION.getType()) {
            if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.MEDIUM_INTENTION.getType()) {
                if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.LOW_INTENTION.getType()) {
                    if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.UNCLEAR_INTENTION.getType()) {
                        if (p6 != com.yunke.aioutbound.bean.ClueTypeEnum.NO_INTENTIONAL_CLUE.getType()) {
                            if (p6 == com.yunke.aioutbound.bean.ClueTypeEnum.OTHER_CLUES.getType()) {
                                v5_1 = this.n;
                                v5_1.clear();
                                int v0_9 = p7.size();
                                int v1 = 0;
                                while (v1 < v0_9) {
                                    String v2_0 = p7.get(v1);
                                    v1++;
                                    v5_1.add(new com.yunke.module_api.bean.CallTaskClueAllocatesBean(((String) v2_0), p8.getType(), p6));
                                }
                            }
                        } else {
                            v5_1 = this.m;
                        }
                    } else {
                        v5_1 = this.l;
                    }
                } else {
                    v5_1 = this.k;
                }
            } else {
                v5_1 = this.j;
            }
        } else {
            v5_1 = this.i;
        }
        return;
    }
}
