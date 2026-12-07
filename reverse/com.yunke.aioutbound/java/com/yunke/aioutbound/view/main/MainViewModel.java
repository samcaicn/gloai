package com.yunke.aioutbound.view.main;
public class MainViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public kotlinx.coroutines.Job d;
    public String e;

    public MainViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static Object d(com.yunke.aioutbound.view.main.MainViewModel p16, String p17, java.util.ArrayList p18, kotlin.coroutines.jvm.internal.ContinuationImpl p19)
    {
        com.yunke.aioutbound.view.main.a v3_1;
        String v1_0 = p16;
        com.yunke.lib_http.bean.ResultBean v0_0 = p17;
        if (!(p19 instanceof com.yunke.aioutbound.view.main.a)) {
            v3_1 = new com.yunke.aioutbound.view.main.a(p16, p19);
        } else {
            v3_1 = ((com.yunke.aioutbound.view.main.a) p19);
            Object v4_2 = ((com.yunke.aioutbound.view.main.a) p19).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.a) p19).label = (v4_2 - -2147483648);
            }
        }
        com.yunke.aioutbound.view.main.MainViewModel v11_0;
        com.yunke.lib_http.bean.ResultBean v0_2;
        com.yunke.lib_http.bean.ResultBean v5_2;
        String v2_5;
        String v2_0 = v3_1.result;
        Object v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_http.bean.ResultBean v5_0 = v3_1.label;
        Object v6_0 = 0;
        try {
            if (v5_0 == null) {
                kotlin.ResultKt.throwOnFailure(v2_0);
                com.yunke.lib_http.bean.ResultBean v5_1 = p16.getPageNum();
                int v10_3 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
                v3_1.L$0 = p16;
                v3_1.L$1 = p17;
                v11_0 = p18;
                v3_1.L$2 = p18;
                v3_1.I$0 = 0;
                v3_1.label = 1;
                String v2_4 = qe.a.A(v5_1, v10_3, p17, v3_1);
                if (v2_4 != v4_1) {
                    v5_2 = v2_4;
                    v2_5 = 0;
                    com.yunke.lib_http.bean.ResultBean v5_5 = ((com.yunke.lib_http.bean.ResultBean) v5_2);
                    if (v5_5 == null) {
                        com.yunke.lib_http.bean.ResultBean v0_8 = kotlin.Result.constructor-impl(v6_0);
                    } else {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v5_5.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType())) {
                            int v10_9 = ((java.util.List) v5_5.getData());
                            if ((v10_9 != 0) && ((((java.util.Collection) v10_9).isEmpty() ^ 1) == 1)) {
                                int v10_14 = ((java.util.List) v5_5.getData());
                                if (v10_14 != 0) {
                                    int v10_15 = ((Iterable) v10_14);
                                    Integer v12_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v10_15));
                                    int v10_16 = v10_15.iterator();
                                    while (v10_16.hasNext()) {
                                        Object v13_1 = ((com.yunke.module_api.bean.CustomerListBean) v10_16.next());
                                        com.yunke.module_db.manage.CustomerDbManage v14_0 = v13_1.getCustomerName();
                                        if (v14_0 != null) {
                                            com.yunke.module_db.manage.CustomerDbManage v14_3;
                                            com.yunke.module_db.manage.CustomerDbManage v14_2 = af2.w0(kotlin.text.StringsKt.first(v14_0));
                                            v14_2.getClass();
                                            if (v14_2.length() <= 0) {
                                                v14_3 = "#";
                                            } else {
                                                v14_3 = String.valueOf(kotlin.text.StringsKt.first(v14_2)).toUpperCase(java.util.Locale.ROOT);
                                                v14_3.getClass();
                                            }
                                            v13_1.setFirstChar(v14_3);
                                        }
                                        Object v13_2 = v1_0.b(v13_1);
                                        if (v13_2 == null) {
                                            v13_2 = 0;
                                        } else {
                                            com.yunke.module_db.manage.CustomerDbManage.INSTANCE.insert(v13_2);
                                        }
                                        v12_4.add(v13_2);
                                    }
                                }
                                Object v6_8 = v5_5.getData();
                                v6_8.getClass();
                                v11_0.addAll(((java.util.Collection) v6_8));
                                if (v11_0.size() < com.yunke.lib_common.util.SettingUtil.INSTANCE.nonEmpty(v5_5.getDataTotal())) {
                                    v1_0.setPageNum((v1_0.getPageNum() + 1));
                                    v3_1.L$0 = v1_0;
                                    v3_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_0);
                                    v3_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_0);
                                    v3_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_5);
                                    v3_1.L$4 = v5_5;
                                    v3_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_5);
                                    v3_1.I$0 = v2_5;
                                    v3_1.I$1 = 0;
                                    v3_1.label = 2;
                                    if (com.yunke.aioutbound.view.main.MainViewModel.d(v1_0, v0_0, v11_0, v3_1) != v4_1) {
                                        v0_2 = v5_5;
                                        v6_0 = v0_2;
                                    } else {
                                        return v4_1;
                                    }
                                }
                            }
                        }
                        v6_0 = v5_5;
                    }
                } else {
                    return v4_1;
                }
            } else {
                if (v5_0 == 1) {
                    com.yunke.lib_http.bean.ResultBean v0_12 = v3_1.I$0;
                    String v1_7 = ((java.util.ArrayList) v3_1.L$2);
                    com.yunke.lib_http.bean.ResultBean v5_4 = ((String) v3_1.L$1);
                    int v10_5 = ((com.yunke.aioutbound.view.main.MainViewModel) v3_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v2_0);
                        v2_5 = v0_12;
                        v0_0 = v5_4;
                        v5_2 = v2_0;
                        v11_0 = v1_7;
                        v1_0 = v10_5;
                    } catch (com.yunke.lib_http.bean.ResultBean v0_6) {
                        v1_0 = v10_5;
                        v0_8 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_6));
                    }
                } else {
                    if (v5_0 != 2) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        v0_2 = ((com.yunke.lib_http.bean.ResultBean) v3_1.L$4);
                        String v1 = ((java.util.ArrayList) v3_1.L$2);
                        v1_0 = ((com.yunke.aioutbound.view.main.MainViewModel) v3_1.L$0);
                        kotlin.ResultKt.throwOnFailure(v2_0);
                    }
                }
            }
        } catch (com.yunke.lib_http.bean.ResultBean v0_6) {
        }
        com.yunke.lib_http.bean.ResultBean v0_9 = kotlin.Result.exceptionOrNull-impl(v0_8);
        if (v0_9 != null) {
            String v1_5 = v1_0.getTAG();
            v1_5.getClass();
            ec4.n("getCustomerList error: ", v0_9.getMessage(), v1_5);
        }
        return kotlin.Unit.INSTANCE;
    }

    public final com.yunke.module_db.bean.CustomerDbBean b(com.yunke.module_api.bean.CustomerListBean p2)
    {
        String v2_5 = com.yunke.lib_common.util.GSonUtil.toJson(p2);
        if ((v2_5 == null) || (v2_5.length() <= 0)) {
            String v2_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            String v2_7 = kotlin.Result.exceptionOrNull-impl(v2_6);
            if (v2_7 != null) {
                int v1_1 = this.getTAG();
                v1_1.getClass();
                ec4.n("beanToDb: ", v2_7.getMessage(), v1_1);
            }
            return 0;
        } else {
            return ((com.yunke.module_db.bean.CustomerDbBean) com.yunke.lib_common.util.GSonUtil.fromJson(v2_5, com.yunke.module_db.bean.CustomerDbBean));
        }
    }

    public final void c(android.content.Context p10, String p11)
    {
        p11.getClass();
        kotlinx.coroutines.Job v0 = this.d;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.d = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new vh2(this, p10, p11, 0), 2, 0);
        return;
    }

    public void loadData(android.content.Context p21)
    {
        p21.getClass();
        this = super.loadData(p21);
        if (!com.yunke.lib_common.util.NetworkManager.INSTANCE.isNetworkAvailable(p21)) {
            this.getToastLd().postValue(p21.getString(com.yunke.lib_common.R$string.network_error_check_network));
            return;
        } else {
            com.yunke.lib_http.account.AccountManage v11 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (v11.isLogin()) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new yh2(2, 0), new q81(21), 0, 0, 0, 0, 0, 124, 0);
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xh2(2, 0), new q81(22), 0, 0, 0, 0, 0, 124, 0);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ai2(2, 0), 2, 0);
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new zh2(this, 0), 2, 0);
                if (v11.isNormalAppMode()) {
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new wh2(p21, this, 0), 2, 0);
                } else {
                    uh2 v1_10 = this.getTAG();
                    v1_10.getClass();
                    com.yunke.lib_common.util.LogUtil.i(v1_10, "工作机模式，跳过获取版本信息");
                }
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new uh2(this, 0), 2, 0);
                m94.c(p21, "进入主页");
            }
            return;
        }
    }
}
