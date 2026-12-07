package com.yunke.aioutbound.view.task.create;
public final class CreatePhoneViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public com.yunke.aioutbound.bean.PhoneFilterBean c;

    public CreatePhoneViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final Object b(java.util.List p9, kotlin.coroutines.jvm.internal.ContinuationImpl p10)
    {
        java.util.ArrayList v0_9;
        if (!(p10 instanceof com.yunke.aioutbound.view.task.create.a)) {
            v0_9 = new com.yunke.aioutbound.view.task.create.a(this, p10);
        } else {
            v0_9 = ((com.yunke.aioutbound.view.task.create.a) p10);
            kotlin.Unit v1_13 = ((com.yunke.aioutbound.view.task.create.a) p10).label;
            if ((v1_13 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.create.a) p10).label = (v1_13 - -2147483648);
            }
        }
        com.yunke.aioutbound.view.task.create.a v6 = v0_9;
        Object v10_1 = v6.result;
        java.util.ArrayList v0_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        kotlin.Unit v1_10 = v6.label;
        String v2_3 = 1;
        String v7 = 0;
        try {
            if (v1_10 == null) {
                kotlin.ResultKt.throwOnFailure(v10_1);
                if ((p9 == null) || ((((java.util.Collection) p9).isEmpty() ^ v2_3) != v2_3)) {
                    java.util.Iterator v9_8 = this.getTAG();
                    v9_8.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v9_8, "图片上传识别结果: customerList is null 没有识别到号码~ ");
                    java.util.Iterator v9_9 = this.getToastLd();
                    android.content.Context v8_3 = this.getContext();
                    if (v8_3 != null) {
                        v7 = v8_3.getString(com.yunke.lib_common.R$string.no_number_recognized);
                    }
                    v9_9.postValue(v7);
                } else {
                    String v3_3;
                    Object v10_11 = this.c;
                    if (v10_11 == null) {
                        v3_3 = 0;
                    } else {
                        v3_3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_11.isMobile());
                    }
                    StringBuilder v4_2;
                    Object v10_14 = this.c;
                    if (v10_14 == null) {
                        v4_2 = 0;
                    } else {
                        v4_2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_14.isLandline());
                    }
                    String v5_1;
                    Object v10_17 = this.c;
                    if (v10_17 == null) {
                        v5_1 = 0;
                    } else {
                        v5_1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_17.isFlexible());
                    }
                    v6.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p9);
                    v6.I$0 = 0;
                    v6.label = 1;
                    v10_1 = qe.a.b0(p9, v3_3, v4_2, v5_1, v6);
                    if (v10_1 != v0_5) {
                        Object v10_22 = ((com.yunke.lib_http.bean.ResultBean) v10_1);
                        if (v10_22 == null) {
                            v10_22 = 0;
                        } else {
                            if (!v10_22.getSuccess()) {
                                this.getToastLd().postValue(v10_22.getMessage());
                            } else {
                                java.util.Iterator v9_14 = ((com.yunke.module_api.bean.PhotoListBean) v10_22.getData());
                                if (v9_14 != null) {
                                    java.util.Iterator v9_1 = v9_14.getCustomerList();
                                    if (v9_1 != null) {
                                        java.util.Iterator v9_2 = ((Iterable) v9_1);
                                        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v9_2));
                                        java.util.Iterator v9_3 = v9_2.iterator();
                                        while (v9_3.hasNext()) {
                                            kotlin.Unit v1_4 = ((com.yunke.module_api.bean.PhoneBean) v9_3.next());
                                            String v2_0 = this.getTAG();
                                            v2_0.getClass();
                                            String v3_0 = v1_4.getCellphone();
                                            kotlin.Unit v1_5 = v1_4.getCustomerName();
                                            StringBuilder v4_1 = new StringBuilder();
                                            v4_1.append("手机号码校验结果: phone=");
                                            v4_1.append(v3_0);
                                            v4_1.append("    ==  ");
                                            v4_1.append(v1_5);
                                            v4_1.append(" ");
                                            com.yunke.lib_common.util.LogUtil.w(v2_0, v4_1.toString());
                                            v0_2.add(kotlin.Unit.INSTANCE);
                                        }
                                    }
                                }
                                this.a.postValue(v10_22.getData());
                            }
                        }
                        java.util.Iterator v9_5 = kotlin.Result.constructor-impl(v10_22);
                        Object v10_2 = kotlin.Result.exceptionOrNull-impl(v9_5);
                        if (v10_2 != null) {
                            java.util.ArrayList v0_6 = this.getTAG();
                            v0_6.getClass();
                            kotlin.Unit v1_9 = v10_2.getMessage();
                            String v2_2 = new StringBuilder("phoneValidate error: ");
                            v2_2.append(v1_9);
                            com.yunke.lib_common.util.LogUtil.e(v0_6, v2_2.toString());
                            java.util.ArrayList v0_7 = this.getToastLd();
                            android.content.Context v8_1 = this.getContext();
                            if (v8_1 != null) {
                                Object v10_3 = v10_2.getMessage();
                                if (v10_3 == null) {
                                    v10_3 = "";
                                }
                                v7 = v8_1.getString(com.yunke.lib_common.R$string.validate_failed_with_reason, new Object[] {v10_3}));
                            }
                            v0_7.postValue(v7);
                        }
                        kotlin.Result.box-impl(v9_5);
                    } else {
                        return v0_5;
                    }
                }
            } else {
                if (v1_10 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v10_1);
                }
            }
        } catch (java.util.ArrayList v0_4) {
            v9_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
        }
        return kotlin.Unit.INSTANCE;
    }

    public final Object c(boolean p12, java.util.List p13, kotlin.coroutines.jvm.internal.SuspendLambda p14)
    {
        if (p13 != null) {
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p13)));
            java.util.Iterator v0_2 = ((Iterable) p13).iterator();
            while (v0_2.hasNext()) {
                com.yunke.module_db.manage.CallTaskCustomerDbManage v2_2 = ((com.yunke.module_api.bean.PhoneBean) v0_2.next());
                if (p12 == null) {
                    com.yunke.module_db.bean.CallTaskCustomerDbBean v4_0 = this.getTAG();
                    v4_0.getClass();
                    com.yunke.lib_common.util.LogUtil.w(v4_0, s12.k("手动输入上传识别结果: phone=", v2_2.getCellphone(), "    ==  ", v2_2.getCustomerName(), " "));
                } else {
                    com.yunke.module_db.bean.CallTaskCustomerDbBean v4_1 = this.getTAG();
                    v4_1.getClass();
                    String v5_1 = v2_2.getCellphone();
                    String v6_1 = v2_2.getCustomerName();
                    String v7_1 = v2_2.getOtherInfo();
                    String v3_1 = qq0.m("图片上传识别结果: phone=", v5_1, "    ==  ", v6_1, "  remark=");
                    v3_1.append(v7_1);
                    com.yunke.lib_common.util.LogUtil.w(v4_1, v3_1.toString());
                    String v3_3 = v2_2.getOtherInfo();
                    if ((v3_3 != null) && (v3_3.length() > 0)) {
                        String v3_5 = v2_2.getCellphone();
                        if ((v3_5 != null) && (v3_5.length() > 0)) {
                            String v6_2;
                            String v3_7 = v2_2.getCustomerName();
                            if (v3_7 != null) {
                                v6_2 = v3_7;
                            } else {
                                v6_2 = "";
                            }
                            String v7_2;
                            String v3_8 = v2_2.getCustomerCompany();
                            if (v3_8 != null) {
                                v7_2 = v3_8;
                            } else {
                                v7_2 = "";
                            }
                            String v8_1;
                            String v3_9 = v2_2.getPosition();
                            if (v3_9 != null) {
                                v8_1 = v3_9;
                            } else {
                                v8_1 = "";
                            }
                            String v9_1 = v2_2.getCellphone();
                            v9_1.getClass();
                            String v10 = v2_2.getOtherInfo();
                            v10.getClass();
                            com.yunke.module_db.manage.CallTaskCustomerDbManage.INSTANCE.insert(new com.yunke.module_db.bean.CallTaskCustomerDbBean("", v6_2, v7_2, v8_1, v9_1, v10));
                        }
                    }
                }
                v1_1.add(kotlin.Unit.INSTANCE);
            }
        }
        kotlin.Unit v11_1 = this.b(p13, p14);
        if (v11_1 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return kotlin.Unit.INSTANCE;
        } else {
            return v11_1;
        }
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new sp0(this, p7, 0), 2, 0);
        return;
    }
}
