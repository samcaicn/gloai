package com.yunke.lib_call.window.idle;
public final class IdleViewModel extends com.yunke.module_base.vm.BaseViewModel {
    private final androidx.lifecycle.MutableLiveData analyzeErrorLd;
    private final androidx.lifecycle.MutableLiveData analyzeLd;
    private final androidx.lifecycle.MutableLiveData backLd;
    private final androidx.lifecycle.MutableLiveData callRecordLd;
    private volatile String cancelSource;
    private final androidx.lifecycle.MutableLiveData customerLd;
    private final androidx.lifecycle.MutableLiveData groupListLd;
    private String intention;
    private kotlinx.coroutines.Job nextTimeJob;
    private final androidx.lifecycle.MutableLiveData nextTimeLd;
    private final androidx.lifecycle.MutableLiveData progressLd;
    private final androidx.lifecycle.MutableLiveData saveLd;
    private final androidx.lifecycle.MutableLiveData typeListLd;

    public IdleViewModel()
    {
        this.typeListLd = new androidx.lifecycle.MutableLiveData();
        this.groupListLd = new androidx.lifecycle.MutableLiveData();
        this.progressLd = new androidx.lifecycle.MutableLiveData();
        this.nextTimeLd = new androidx.lifecycle.MutableLiveData();
        this.backLd = new androidx.lifecycle.MutableLiveData();
        this.analyzeLd = new androidx.lifecycle.MutableLiveData();
        this.analyzeErrorLd = new androidx.lifecycle.MutableLiveData();
        this.saveLd = new androidx.lifecycle.MutableLiveData();
        this.customerLd = new androidx.lifecycle.MutableLiveData();
        this.callRecordLd = new androidx.lifecycle.MutableLiveData();
        this.cancelSource = "UNKNOWN";
        this.intention = "";
        return;
    }

    public static final synthetic Object access$allProgresses(com.yunke.lib_call.window.idle.IdleViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.allProgresses(p1);
    }

    public static final synthetic String access$getCancelSource$p(com.yunke.lib_call.window.idle.IdleViewModel p0)
    {
        return p0.cancelSource;
    }

    public static final synthetic Object access$getGroupList(com.yunke.lib_call.window.idle.IdleViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.getGroupList(p1);
    }

    public static final synthetic String access$getIntention$p(com.yunke.lib_call.window.idle.IdleViewModel p0)
    {
        return p0.intention;
    }

    public static final synthetic void access$getPhoneConf(com.yunke.lib_call.window.idle.IdleViewModel p0)
    {
        p0.getPhoneConf();
        return;
    }

    public static final synthetic Object access$getTagList(com.yunke.lib_call.window.idle.IdleViewModel p0, kotlin.coroutines.Continuation p1)
    {
        return p0.getTagList(p1);
    }

    public static final synthetic int access$getTipType(com.yunke.lib_call.window.idle.IdleViewModel p0, java.util.List p1, Integer p2)
    {
        return p0.getTipType(p1, p2);
    }

    public static final synthetic String access$getTipType1(com.yunke.lib_call.window.idle.IdleViewModel p0, java.util.List p1, Integer p2)
    {
        return p0.getTipType1(p1, p2);
    }

    public static final synthetic Object access$syncCustomerCrmFromIdle(com.yunke.lib_call.window.idle.IdleViewModel p0, long p1, String p3, Integer p4, int p5, String p6, kotlin.coroutines.Continuation p7)
    {
        return p0.syncCustomerCrmFromIdle(p1, p3, p4, p5, p6, p7);
    }

    private final Object allProgresses(kotlin.coroutines.Continuation p5)
    {
        com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1 v0_2;
        if (!(p5 instanceof com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1)) {
            v0_2 = new com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1(this, p5);
        } else {
            v0_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1) p5);
            Object v1_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.window.idle.IdleViewModel$allProgresses$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.module_api.service.ApiService v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            java.util.List v5_2 = qe.a;
            v0_2.label = 1;
            v5_2.getClass();
            v5_1 = qe.t().allProgresses(v5_2.getResponseBody("{}"), v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.util.List v5_4 = ((com.yunke.lib_http.bean.ResultBean) v5_1);
        if (v5_4 != null) {
            java.util.List v5_6 = ((java.util.List) v5_4.getData());
            if (v5_6 != null) {
                this.progressLd.postValue(v5_6);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit b(com.yunke.module_api.bean.PhoneConfigBean p0)
    {
        return com.yunke.lib_call.window.idle.IdleViewModel.getPhoneConf$lambda$0(p0);
    }

    public static synthetic boolean c()
    {
        return com.yunke.lib_call.window.idle.IdleViewModel.getUIDataList$lambda$0();
    }

    public static synthetic Object getCallRecord$default(com.yunke.lib_call.window.idle.IdleViewModel p13, String p14, long p15, java.util.List p17, Integer p18, String p19, String p20, boolean p21, String p22, Integer p23, kotlin.coroutines.Continuation p24, int p25, Object p26)
    {
        Integer v11;
        if ((p25 & 256) == 0) {
            v11 = p23;
        } else {
            v11 = 0;
        }
        return p13.getCallRecord(p14, p15, p17, p18, p19, p20, p21, p22, v11, p24);
    }

    private final Object getGroupList(kotlin.coroutines.Continuation p5)
    {
        com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1 v0_2;
        if (!(p5 instanceof com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1)) {
            v0_2 = new com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1(this, p5);
        } else {
            v0_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1) p5);
            Object v1_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.window.idle.IdleViewModel$getGroupList$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_2.label = 1;
            v5_1 = qe.a.d0(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.util.List v5_3 = ((com.yunke.lib_http.bean.ResultBean) v5_1);
        if (v5_3 != null) {
            java.util.List v5_5 = ((java.util.List) v5_3.getData());
            if (v5_5 != null) {
                this.groupListLd.postValue(v5_5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void getPhoneConf()
    {
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new com.yunke.lib_call.window.idle.IdleViewModel$getPhoneConf$1(0), new q81(10), 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    private static final kotlin.Unit getPhoneConf$lambda$0(com.yunke.module_api.bean.PhoneConfigBean p1)
    {
        p1.getClass();
        tm2.x0(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final Object getTagList(kotlin.coroutines.Continuation p5)
    {
        com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1 v0_2;
        if (!(p5 instanceof com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1)) {
            v0_2 = new com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1(this, p5);
        } else {
            v0_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1) p5);
            Object v1_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1) p5).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.window.idle.IdleViewModel$getTagList$1) p5).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v5_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v5_1);
            v0_2.label = 1;
            v5_1 = qe.a.y(v0_2);
            if (v5_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v5_1);
            }
        }
        java.util.List v5_3 = ((com.yunke.lib_http.bean.ResultBean) v5_1);
        if (v5_3 != null) {
            java.util.List v5_5 = ((java.util.List) v5_3.getData());
            if (v5_5 != null) {
                this.typeListLd.postValue(v5_5);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final int getTipType(java.util.List p6, Integer p7)
    {
        int v0;
        if (p7 == null) {
            v0 = 0;
        } else {
            v0 = p7.intValue();
        }
        String v1_3 = new java.util.ArrayList();
        String v6_10 = ((Iterable) p6).iterator();
        while (v6_10.hasNext()) {
            String v2_3 = v6_10.next();
            if (((com.yunke.module_api.bean.SystemTagBean) v2_3).isSelected()) {
                v1_3.add(v2_3);
            }
        }
        if (!v1_3.isEmpty()) {
            String v6_3 = ((com.yunke.module_api.bean.SystemTagBean) kotlin.collections.CollectionsKt.first(v1_3));
            String v1_0 = v6_3.getTagName();
            if (v1_0 == null) {
                v1_0 = "";
            }
            this.intention = v1_0;
            v0 = v6_3.getTagCode();
            String v1_1 = this.getTAG();
            v1_1.getClass();
            String v2_1 = v6_3.getTagName();
            String v6_4 = v6_3.getTagCode();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("getTipType() intentionType=");
            v3_1.append(v0);
            v3_1.append(" tagName=");
            v3_1.append(v2_1);
            v3_1.append(" tagCode=");
            v3_1.append(v6_4);
            v3_1.append(" fallbackTipType=");
            v3_1.append(p7);
            com.yunke.lib_common.util.LogUtil.w(v1_1, v3_1.toString());
        }
        return v0;
    }

    public static synthetic int getTipType$default(com.yunke.lib_call.window.idle.IdleViewModel p0, java.util.List p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.getTipType(p1, p2);
    }

    private final String getTipType1(java.util.List p6, Integer p7)
    {
        int v0_1 = new java.util.ArrayList();
        String v6_6 = ((Iterable) p6).iterator();
        while (v6_6.hasNext()) {
            String v1_1 = v6_6.next();
            if (((com.yunke.module_api.bean.SystemTagBean) v1_1).isSelected()) {
                v0_1.add(v1_1);
            }
        }
        if (v0_1.isEmpty()) {
            String v5_1;
            if (p7 == null) {
                v5_1 = 0;
            } else {
                v5_1 = p7.intValue();
            }
            return String.valueOf(v5_1);
        } else {
            String v6_3 = ((com.yunke.module_api.bean.SystemTagBean) kotlin.collections.CollectionsKt.first(v0_1));
            int v0_2 = v6_3.getTagCode();
            String v5_3 = this.getTAG();
            v5_3.getClass();
            String v6_5 = ec4.h("更新意向度 tagName=", v6_3.getTagCode(), v6_3.getTagName(), " tagCode=", " fallbackTipType=");
            v6_5.append(p7);
            v6_5.append(" result=");
            v6_5.append(v0_2);
            com.yunke.lib_common.util.LogUtil.w(v5_3, v6_5.toString());
            return String.valueOf(v0_2);
        }
    }

    public static synthetic String getTipType1$default(com.yunke.lib_call.window.idle.IdleViewModel p0, java.util.List p1, Integer p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        return p0.getTipType1(p1, p2);
    }

    public static synthetic void getUIDataList$default(com.yunke.lib_call.window.idle.IdleViewModel p6, android.content.Context p7, long p8, String p10, kotlin.jvm.functions.Function0 p11, int p12, Object p13)
    {
        if ((p12 & 8) != 0) {
            p11 = new yo1(1);
        }
        p6.getUIDataList(p7, p8, p10, p11);
        return;
    }

    private static final boolean getUIDataList$lambda$0()
    {
        return 0;
    }

    public static synthetic void markCancelSource$default(com.yunke.lib_call.window.idle.IdleViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.markCancelSource(p1, p2);
        return;
    }

    public static synthetic void putCallRecord$default(com.yunke.lib_call.window.idle.IdleViewModel p15, String p16, long p17, String p19, java.util.List p20, Integer p21, String p22, String p23, boolean p24, String p25, Integer p26, boolean p27, int p28, Object p29)
    {
        Integer v13;
        if ((p28 & 512) == 0) {
            v13 = p26;
        } else {
            v13 = 0;
        }
        boolean v14;
        if ((p28 & 1024) == 0) {
            v14 = p27;
        } else {
            v14 = 1;
        }
        p15.putCallRecord(p16, p17, p19, p20, p21, p22, p23, p24, p25, v13, v14);
        return;
    }

    public static synthetic void received$default(com.yunke.lib_call.window.idle.IdleViewModel p1, String p2, String p3, long p4, Integer p6, java.util.List p7, long p8, String p10, Integer p11, Integer p12, String p13, int p14, Object p15)
    {
        if ((p14 & 128) != 0) {
            p11 = 0;
        }
        if ((p14 & 256) != 0) {
            p12 = 0;
        }
        if ((p14 & 512) != 0) {
            p13 = 0;
        }
        p1.received(p2, p3, p4, p6, p7, p8, p10, p11, p12, p13);
        return;
    }

    public static synthetic void saveCallRecord$default(com.yunke.lib_call.window.idle.IdleViewModel p12, String p13, long p14, java.util.List p16, Integer p17, String p18, String p19, boolean p20, String p21, Integer p22, int p23, Object p24)
    {
        Integer v11;
        if ((p23 & 256) == 0) {
            v11 = p22;
        } else {
            v11 = 0;
        }
        p12.saveCallRecord(p13, p14, p16, p17, p18, p19, p20, p21, v11);
        return;
    }

    private final Object syncCustomerCrmFromIdle(long p20, String p22, Integer p23, int p24, String p25, kotlin.coroutines.Continuation p26)
    {
        com.yunke.lib_call.window.idle.IdleViewModel v4_0;
        com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1 v3_1;
        okhttp3.RequestBody v1_0 = p20;
        if (!(p26 instanceof com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1)) {
            v4_0 = this;
            v3_1 = new com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1(this, p26);
        } else {
            v3_1 = ((com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1) p26);
            com.yunke.lib_call.window.idle.IdleViewModel v4_2 = ((com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1) p26).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.lib_call.window.idle.IdleViewModel$syncCustomerCrmFromIdle$1) p26).label = (v4_2 - -2147483648);
                v4_0 = this;
            }
        }
        int v11_1;
        int v14_0;
        com.yunke.module_db.bean.CallRecordDbBean v8_1;
        Object v6_1;
        int v11_3;
        okhttp3.RequestBody v1_3;
        kotlin.Pair v13_1;
        Integer v15_0;
        String v12_2;
        int v14_3;
        int v2_0;
        Object v7_0;
        okhttp3.RequestBody v1_1;
        String v16;
        Object v0_7 = v3_1.result;
        Object v5_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v6_2 = v3_1.label;
        try {
            if (v6_2 == null) {
                kotlin.ResultKt.throwOnFailure(v0_7);
                v13_1 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.query(p20);
                if (v13_1 != null) {
                    Object v0_28 = kotlin.text.StringsKt.trim(v13_1.getCustomerId()).toString();
                    if (v0_28.length() <= 0) {
                        v6_1 = 0;
                    } else {
                        v6_1 = v0_28;
                    }
                    if (v6_1 != null) {
                        Object v7_2;
                        if (p23 == null) {
                            v7_2 = 0;
                        } else {
                            Object v0_37;
                            if (p23.intValue() <= 0) {
                                v0_37 = 0;
                            } else {
                                v0_37 = p23;
                            }
                            if (v0_37 == null) {
                            } else {
                                v7_2 = String.valueOf(v0_37.intValue());
                            }
                        }
                        if ((v7_2 != null) && (v7_2.length() != 0)) {
                            try {
                                int v11_2 = p22;
                                try {
                                    v3_1.L$0 = p22;
                                    v3_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p23);
                                    String v12_1 = p25;
                                    try {
                                        v3_1.L$2 = p25;
                                        v3_1.L$3 = v13_1;
                                        v3_1.L$4 = v6_1;
                                        v3_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_2);
                                        v3_1.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_0);
                                        v3_1.J$0 = p20;
                                        v14_0 = p24;
                                        try {
                                            v3_1.I$0 = p24;
                                            v3_1.I$1 = 0;
                                            v3_1.label = 1;
                                            v0_7 = qe.a.i(v7_2, v6_1, v3_1);
                                        } catch (Object v0_3) {
                                            v15_0 = p23;
                                            Object v0_5 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_3));
                                            v2_0 = v7_2;
                                            v7_0 = v11_2;
                                            v1_1 = v12_1;
                                            v11_1 = v1_0;
                                            Object v0_8 = kotlin.Result.exceptionOrNull-impl(v0_5);
                                            v16 = 1;
                                            if (v0_8 == null) {
                                                v8_1 = v13_1;
                                                if (v14_0 <= 0) {
                                                    if (v1_1.length() > 0) {
                                                        kotlin.Pair v13_10;
                                                        Object v0_19 = kotlin.TuplesKt.to("id", v6_1);
                                                        if (v7_0.length() != 0) {
                                                            v13_10 = v7_0;
                                                        } else {
                                                            v13_10 = v8_1.getPhone();
                                                        }
                                                        int v20_1 = v1_1;
                                                        Object v0_22 = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {v0_19, kotlin.TuplesKt.to("cellPhone", v13_10), kotlin.TuplesKt.to("bookingTime", v1_1), kotlin.TuplesKt.to("actState", kotlin.coroutines.jvm.internal.Boxing.boxInt(v16))}));
                                                        okhttp3.RequestBody v1_8 = kotlin.text.StringsKt.trim(v8_1.getCustomerName()).toString();
                                                        if (v1_8.length() <= 0) {
                                                            v1_8 = 0;
                                                        } else {
                                                        }
                                                        if (v1_8 != null) {
                                                            v0_22.put("customerName", v1_8);
                                                        }
                                                        okhttp3.RequestBody v1_9 = qe.a;
                                                        java.util.List v9_4 = kotlin.collections.CollectionsKt.listOf(v0_22);
                                                        v3_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_0);
                                                        v3_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v15_0);
                                                        v3_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v20_1);
                                                        v3_1.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v8_1);
                                                        v3_1.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v6_1);
                                                        v3_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_0);
                                                        v3_1.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_0);
                                                        v3_1.L$7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v0_22);
                                                        v3_1.J$0 = v11_1;
                                                        v3_1.I$0 = v14_0;
                                                        v3_1.I$1 = 0;
                                                        v3_1.label = 3;
                                                        v1_9.getClass();
                                                        v0_7 = qe.t().addAndUpdatePlanCustomer(v1_9.getResponseBody(v9_4), v3_1);
                                                        if (v0_7 != v5_0) {
                                                            Object v0_31 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_7));
                                                            Object v0_33 = kotlin.Result.exceptionOrNull-impl(v0_31);
                                                            if (v0_33 != null) {
                                                                okhttp3.RequestBody v1_19 = v4_0.getTAG();
                                                                v1_19.getClass();
                                                                ec4.w("sync booking error: ", v0_33.getMessage(), v1_19);
                                                            }
                                                        } else {
                                                            return v5_0;
                                                        }
                                                    }
                                                } else {
                                                    try {
                                                        kotlin.Pair v10_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.getCompany();
                                                        v3_1.L$0 = v7_0;
                                                        v3_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v15_0);
                                                        v3_1.L$2 = v1_1;
                                                        v3_1.L$3 = v8_1;
                                                        v3_1.L$4 = v6_1;
                                                        v3_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v2_0);
                                                        v3_1.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v4_0);
                                                        v3_1.J$0 = v11_1;
                                                        v3_1.I$0 = v14_0;
                                                        v3_1.I$1 = 0;
                                                        v3_1.label = 2;
                                                        v0_7 = qe.a.t0(v6_1, v10_2, v14_0, v3_1);
                                                    } catch (Object v0_11) {
                                                        v14_3 = v1_1;
                                                        v1_3 = v14_0;
                                                        v12_2 = v11_1;
                                                        v11_3 = v7_0;
                                                        Object v0_13 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_11));
                                                        v14_0 = v1_3;
                                                        v1_1 = v14_3;
                                                        v7_0 = v11_3;
                                                        v11_1 = v12_2;
                                                        Object v0_15 = kotlin.Result.exceptionOrNull-impl(v0_13);
                                                        if (v0_15 == null) {
                                                        } else {
                                                            kotlin.Pair v10_4 = v4_0.getTAG();
                                                            v10_4.getClass();
                                                            ec4.w("sync progress error: ", v0_15.getMessage(), v10_4);
                                                        }
                                                    }
                                                    if (v0_7 != v5_0) {
                                                        v14_3 = v1_1;
                                                        v1_3 = v14_0;
                                                        v12_2 = v11_1;
                                                        v11_3 = v7_0;
                                                        try {
                                                            v0_13 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_7));
                                                        } catch (Object v0_11) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                kotlin.Pair v10_0 = v4_0.getTAG();
                                                v10_0.getClass();
                                                ec4.w("sync group error: ", v0_8.getMessage(), v10_0);
                                            }
                                        }
                                        if (v0_7 != v5_0) {
                                            v15_0 = p23;
                                            v2_0 = v7_2;
                                            v7_0 = p22;
                                            v1_1 = p25;
                                            v11_1 = p20;
                                            try {
                                                v0_5 = kotlin.Result.constructor-impl(((com.yunke.lib_http.bean.ResultBean) v0_7));
                                            } catch (Object v0_3) {
                                                v12_1 = v1_1;
                                                v11_2 = v7_0;
                                                v7_2 = v2_0;
                                                v1_0 = v11_1;
                                            }
                                        }
                                    } catch (Object v0_3) {
                                        v14_0 = p24;
                                    }
                                } catch (Object v0_3) {
                                    v14_0 = p24;
                                    v12_1 = p25;
                                }
                            } catch (Object v0_3) {
                                v11_2 = p22;
                            }
                        } else {
                            v14_0 = p24;
                            v16 = 1;
                            v15_0 = p23;
                            v2_0 = v7_2;
                            v7_0 = p22;
                            v1_1 = p25;
                            v11_1 = p20;
                        }
                    } else {
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    return kotlin.Unit.INSTANCE;
                }
            } else {
                if (v6_2 == 1) {
                    okhttp3.RequestBody v1_2 = v3_1.I$0;
                    v11_1 = v3_1.J$0;
                    v2_0 = ((String) v3_1.L$5);
                    v6_1 = ((String) v3_1.L$4);
                    v13_1 = ((com.yunke.module_db.bean.CallRecordDbBean) v3_1.L$3);
                    int v14_2 = ((String) v3_1.L$2);
                    v15_0 = ((Integer) v3_1.L$1);
                    v7_0 = ((String) v3_1.L$0);
                    try {
                        kotlin.ResultKt.throwOnFailure(v0_7);
                        v14_0 = v1_2;
                        v1_1 = v14_2;
                    } catch (Object v0_3) {
                        int v17_2 = v14_0;
                        v14_0 = v1_1;
                        v7_2 = v2_0;
                        v1_0 = v11_1;
                        v12_1 = v17_2;
                        v11_2 = v7_0;
                    }
                } else {
                    if (v6_2 == 2) {
                        v1_3 = v3_1.I$0;
                        v12_2 = v3_1.J$0;
                        v2_0 = ((String) v3_1.L$5);
                        v6_1 = ((String) v3_1.L$4);
                        v8_1 = ((com.yunke.module_db.bean.CallRecordDbBean) v3_1.L$3);
                        v14_3 = ((String) v3_1.L$2);
                        v15_0 = ((Integer) v3_1.L$1);
                        v11_3 = ((String) v3_1.L$0);
                        try {
                            kotlin.ResultKt.throwOnFailure(v0_7);
                            v16 = 1;
                        } catch (Object v0_11) {
                            v16 = 1;
                        }
                    } else {
                        if (v6_2 != 3) {
                            br2.j("call to \'resume\' before \'invoke\' with coroutine");
                            return 0;
                        } else {
                            okhttp3.RequestBody v1 = ((com.yunke.lib_call.window.idle.IdleViewModel) v3_1.L$6);
                            v1 = ((String) v3_1.L$4);
                            v1 = ((String) v3_1.L$2);
                            v1 = ((String) v3_1.L$0);
                            kotlin.ResultKt.throwOnFailure(v0_7);
                        }
                    }
                }
            }
        } catch (Object v0_29) {
            v0_31 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_29));
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void cancelCountdownTick()
    {
        kotlinx.coroutines.Job v0 = this.nextTimeJob;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.nextTimeJob = 0;
        return;
    }

    public final void cancelRetryAnalyze()
    {
        return;
    }

    public final androidx.lifecycle.MutableLiveData getAnalyzeErrorLd()
    {
        return this.analyzeErrorLd;
    }

    public final androidx.lifecycle.MutableLiveData getAnalyzeLd()
    {
        return this.analyzeLd;
    }

    public final androidx.lifecycle.MutableLiveData getBackLd()
    {
        return this.backLd;
    }

    public final Object getCallRecord(String p3, long p4, java.util.List p6, Integer p7, String p8, String p9, boolean p10, String p11, Integer p12, kotlin.coroutines.Continuation p13)
    {
        com.yunke.module_db.manage.CallRecordDbManage v13_0 = this.getTAG();
        v13_0.getClass();
        String v0_1 = new StringBuilder("提交挂机弹屏数据  summary=");
        v0_1.append(p9);
        com.yunke.lib_common.util.LogUtil.w(v13_0, v0_1.toString());
        com.yunke.module_db.manage.CallRecordDbManage v13_1 = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE;
        com.yunke.module_db.bean.CallRecordDbBean v4_1 = v13_1.query(p4);
        if (v4_1 == null) {
            return 0;
        } else {
            String v2_3;
            v4_1.setTaskSubId(p3);
            v4_1.setTipType(this.getTipType(p6, p12));
            if (p7 == null) {
                v2_3 = 0;
            } else {
                v2_3 = p7.intValue();
            }
            v4_1.setProgress(v2_3);
            if (p8 == null) {
                p8 = "";
            }
            v4_1.setNextContactTime(p8);
            if (p9 == null) {
                p9 = "";
            }
            v4_1.setSummary(p9);
            v4_1.setOrdinaryTelephone(p10);
            v4_1.setNormalTag(p11);
            v13_1.insert(v4_1);
            return v4_1;
        }
    }

    public final androidx.lifecycle.MutableLiveData getCallRecordLd()
    {
        return this.callRecordLd;
    }

    public final androidx.lifecycle.MutableLiveData getCustomerLd()
    {
        return this.customerLd;
    }

    public final androidx.lifecycle.MutableLiveData getGroupListLd()
    {
        return this.groupListLd;
    }

    public final void getNextTime(long p10)
    {
        kotlinx.coroutines.Job v0 = this.nextTimeJob;
        if (v0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0, 0, 1, 0);
        }
        this.nextTimeJob = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.idle.IdleViewModel$getNextTime$1(p10, this, 0), 2, 0);
        return;
    }

    public final androidx.lifecycle.MutableLiveData getNextTimeLd()
    {
        return this.nextTimeLd;
    }

    public final androidx.lifecycle.MutableLiveData getProgressLd()
    {
        return this.progressLd;
    }

    public final androidx.lifecycle.MutableLiveData getSaveLd()
    {
        return this.saveLd;
    }

    public final androidx.lifecycle.MutableLiveData getTypeListLd()
    {
        return this.typeListLd;
    }

    public final void getUIDataList(android.content.Context p7, long p8, String p10, kotlin.jvm.functions.Function0 p11)
    {
        p7.getClass();
        p10.getClass();
        p11.getClass();
        kotlinx.coroutines.CoroutineScope v6_1 = androidx.lifecycle.ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.CoroutineDispatcher v7_1 = kotlinx.coroutines.Dispatchers.getIO();
        com.yunke.lib_call.window.idle.IdleViewModel$getUIDataList$2 v9 = new com.yunke.lib_call.window.idle.IdleViewModel$getUIDataList$2;
        v9(this, p7, p10, p11, 0);
        kotlinx.coroutines.BuildersKt.launch$default(v6_1, v7_1, 0, v9, 2, 0);
        return;
    }

    public final boolean isAnalyzeCompleted()
    {
        return 0;
    }

    public final void markCancelSource(String p3, boolean p4)
    {
        p3.getClass();
        if ((!p4) && (!kotlin.jvm.internal.Intrinsics.areEqual(this.cancelSource, "UNKNOWN"))) {
            return;
        } else {
            this.cancelSource = p3;
            String v2_1 = this.getTAG();
            v2_1.getClass();
            StringBuilder v0_1 = new StringBuilder("挂机弹屏取消来源标记 source=");
            v0_1.append(p3);
            v0_1.append(" force=");
            v0_1.append(p4);
            com.yunke.lib_common.util.LogUtil.w(v2_1, v0_1.toString());
            return;
        }
    }

    public final void putCallRecord(String p17, long p18, String p20, java.util.List p21, Integer p22, String p23, String p24, boolean p25, String p26, Integer p27, boolean p28)
    {
        p17.getClass();
        p20.getClass();
        p21.getClass();
        p26.getClass();
        this.getShowLoading().postValue("Loading...");
        try {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.idle.IdleViewModel$putCallRecord$1(this, p17, p18, p21, p22, p23, p24, p25, p26, p27, p28, 0), 2, 0);
            return;
        } catch (Exception v0_0) {
            v0_0.printStackTrace();
            return;
        }
    }

    public final void query(long p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.idle.IdleViewModel$query$1(this, p7, 0), 2, 0);
        return;
    }

    public final void received(String p18, String p19, long p20, Integer p22, java.util.List p23, long p24, String p26, Integer p27, Integer p28, String p29)
    {
        p23.getClass();
        p26.getClass();
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.idle.IdleViewModel$received$1(p20, p18, this, p23, p27, p19, p22, p24, p26, p28, p29, 0), 2, 0);
        return;
    }

    public final void saveCallRecord(String p16, long p17, java.util.List p19, Integer p20, String p21, String p22, boolean p23, String p24, Integer p25)
    {
        p16.getClass();
        p19.getClass();
        p24.getClass();
        kotlinx.coroutines.CoroutineScope v0_0 = this.getTAG();
        v0_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v0_0, "挂机弹屏数据   暂时保存到本地");
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new com.yunke.lib_call.window.idle.IdleViewModel$saveCallRecord$1(this, p16, p17, p19, p20, p21, p22, p23, p24, p25, 0), 2, 0);
        return;
    }
}
