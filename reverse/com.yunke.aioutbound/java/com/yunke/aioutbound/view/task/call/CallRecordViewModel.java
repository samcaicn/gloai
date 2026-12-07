package com.yunke.aioutbound.view.task.call;
public final class CallRecordViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;

    public CallRecordViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.task.call.CallRecordViewModel p13, com.yunke.module_db.bean.CallRecordDbBean p14, kotlin.coroutines.jvm.internal.ContinuationImpl p15)
    {
        com.yunke.aioutbound.view.task.call.a v1_1;
        androidx.lifecycle.MutableLiveData v0 = p13.b;
        if (!(p15 instanceof com.yunke.aioutbound.view.task.call.a)) {
            v1_1 = new com.yunke.aioutbound.view.task.call.a(p13, p15);
        } else {
            v1_1 = ((com.yunke.aioutbound.view.task.call.a) p15);
            Object v2_2 = ((com.yunke.aioutbound.view.task.call.a) p15).label;
            if ((v2_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.call.a) p15).label = (v2_2 - -2147483648);
            }
        }
        java.util.Iterator v15_9 = v1_1.result;
        Object v2_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v3_4 = v1_1.label;
        Boolean v8_0 = 0;
        if (v3_4 == null) {
            kotlin.ResultKt.throwOnFailure(v15_9);
            java.util.Iterator v15_19 = p13.getTAG();
            v15_19.getClass();
            qq0.s("callActionId=", p14.getActionId(), "    dbBean.path=", p14.getPath(), v15_19);
            java.util.Iterator v15_20 = qe.a;
            java.util.ArrayList v3_7 = p14.getActionId();
            v1_1.L$0 = p14;
            v1_1.label = 1;
            v15_9 = qe.t().getRecordingByCallId(v15_20.getResponseBody(ee.u(v15_20, "callId", v3_7)), v1_1);
            if (v15_9 != v2_1) {
                com.yunke.aioutbound.bean.CallingChatBean v9_5;
                java.util.Iterator v15_22 = ((com.yunke.lib_http.bean.ResultBean) v15_9);
                java.util.ArrayList v3_9 = p13.getTAG();
                v3_9.getClass();
                java.util.ArrayList v5_10 = p14.getActionId();
                com.yunke.aioutbound.bean.CallingChatBean v9_4 = ((com.yunke.module_api.bean.RecordingDetailBean) v15_22.getData());
                if (v9_4 == null) {
                    v9_5 = 0;
                } else {
                    v9_5 = v9_4.getRecordingUrl();
                }
                String v10_2 = p14.getPath();
                java.util.ArrayList v5_11 = qq0.m("callActionId=", v5_10, "  recordingUrl=", v9_5, "    path=");
                v5_11.append(v10_2);
                com.yunke.lib_common.util.LogUtil.w(v3_9, v5_11.toString());
                if ((!v15_22.getSuccess()) && (!kotlin.jvm.internal.Intrinsics.areEqual(v15_22.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType()))) {
                    v0.postValue(p14);
                    p13.d(p14);
                } else {
                    java.util.ArrayList v3_16;
                    java.util.ArrayList v3_15 = ((com.yunke.module_api.bean.RecordingDetailBean) v15_22.getData());
                    if (v3_15 == null) {
                        v3_16 = 0;
                    } else {
                        v3_16 = v3_15.getRecordingUrl();
                    }
                    if ((v3_16 != null) && (!kotlin.text.StringsKt.isBlank(v3_16))) {
                        p14.setPath(v3_16);
                    }
                    v0.postValue(p14);
                    java.util.ArrayList v3_1 = new java.util.ArrayList();
                    java.util.ArrayList v5_1 = ((com.yunke.module_api.bean.RecordingDetailBean) v15_22.getData());
                    if (v5_1 != null) {
                        java.util.ArrayList v5_2 = v5_1.getRecordingContent();
                        if ((v5_2 != null) && (v5_2.length() > 0)) {
                            java.util.Iterator v15_2 = ((com.yunke.module_api.bean.RecordingDetailBean) v15_22.getData());
                            if (v15_2 != null) {
                                v8_0 = v15_2.getRecordingContent();
                            }
                            java.util.Iterator v15_5 = new com.yunke.aioutbound.view.task.call.CallRecordViewModel$bindLocalRecord$2$1().getType();
                            v15_5.getClass();
                            java.util.Iterator v15_7 = ((java.util.List) com.yunke.lib_common.util.GSonUtil.fromJson(v8_0, v15_5));
                            if (v15_7 != null) {
                                java.util.Iterator v15_8 = ((Iterable) v15_7);
                                java.util.ArrayList v5_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v15_8));
                                java.util.Iterator v15_10 = v15_8.iterator();
                                while (v15_10.hasNext()) {
                                    Boolean v8_4 = ((com.yunke.module_api.bean.ChatTextBean) v15_10.next());
                                    String v10_0 = v8_4.getText();
                                    com.yunke.aioutbound.bean.ChatEnum v11_0 = com.yunke.aioutbound.bean.ChatEnum.ME;
                                    if (v8_4.getChannelId() != v11_0.getType()) {
                                        v11_0 = com.yunke.aioutbound.bean.ChatEnum.OTHER;
                                    }
                                    v5_5.add(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v3_1.add(new com.yunke.aioutbound.bean.CallingChatBean(v10_0, v11_0))));
                                }
                            }
                        }
                    }
                    if (v3_1.isEmpty()) {
                        p13.d(p14);
                    } else {
                        p13.a.postValue(v3_1);
                    }
                }
                if (!kotlin.text.StringsKt.q(p14.getPath(), "/storage/emulated/0/Android/")) {
                    java.util.Iterator v15_18 = p14.getPhone();
                    v1_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p14);
                    v1_1.label = 3;
                    if (p13.e(v15_18) == v2_1) {
                        return v2_1;
                    }
                } else {
                    java.util.Iterator v15_15 = p13.getTAG();
                    v15_15.getClass();
                    ec4.o("callActionId=", p14.getActionId(), "    重新上传音频文件", v15_15);
                    v1_1.L$0 = p14;
                    v1_1.label = 2;
                    v15_9 = it4.a.g(p14, v1_1);
                    if (v15_9 != v2_1) {
                        java.util.Iterator v15_17 = ((String) v15_9);
                        if (v15_17.length() <= 0) {
                        } else {
                            p14.setPath(v15_17);
                            v0.postValue(p14);
                        }
                    }
                }
            }
        } else {
            if (v3_4 == 1) {
                p14 = ((com.yunke.module_db.bean.CallRecordDbBean) v1_1.L$0);
                kotlin.ResultKt.throwOnFailure(v15_9);
            } else {
                if (v3_4 == 2) {
                    p14 = ((com.yunke.module_db.bean.CallRecordDbBean) v1_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v15_9);
                } else {
                    if (v3_4 != 3) {
                        br2.j("call to \'resume\' before \'invoke\' with coroutine");
                        return 0;
                    } else {
                        kotlin.ResultKt.throwOnFailure(v15_9);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static final Object c(com.yunke.aioutbound.view.task.call.CallRecordViewModel p19, String p20, String p21, String p22, kotlin.coroutines.jvm.internal.ContinuationImpl p23)
    {
        String v3_1;
        int v1_0 = p20;
        p19.getClass();
        if (!(p23 instanceof com.yunke.aioutbound.view.task.call.b)) {
            v3_1 = new com.yunke.aioutbound.view.task.call.b(p19, p23);
        } else {
            v3_1 = ((com.yunke.aioutbound.view.task.call.b) p23);
            String v4_3 = ((com.yunke.aioutbound.view.task.call.b) p23).label;
            if ((v4_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.task.call.b) p23).label = (v4_3 - -2147483648);
            }
        }
        com.yunke.lib_http.bean.ResultBean v5_1;
        String v12;
        String v2_0 = v3_1.result;
        String v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.lib_http.bean.ResultBean v5_0 = v3_1.label;
        if (v5_0 == null) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            String v2_3 = qe.a;
            v3_1.L$0 = p20;
            v5_1 = p21;
            v3_1.L$1 = p21;
            v3_1.L$2 = p22;
            v3_1.label = 1;
            v2_0 = qe.t().getRecordingByCallId(v2_3.getResponseBody(ee.u(v2_3, "callId", p20)), v3_1);
            if (v2_0 != v4_1) {
                v12 = p22;
                int v13_7;
                String v11 = v5_1;
                com.yunke.lib_http.bean.ResultBean v5_4 = ((com.yunke.lib_http.bean.ResultBean) v2_0);
                java.util.ArrayList v7_10 = p19.getTAG();
                v7_10.getClass();
                com.yunke.module_db.bean.CallRecordDbBean v9_1 = v5_4.getSuccess();
                java.util.ArrayList v10_6 = v5_4.getCode();
                int v13_6 = ((com.yunke.module_api.bean.RecordingDetailBean) v5_4.getData());
                if (v13_6 == 0) {
                    v13_7 = 0;
                } else {
                    v13_7 = v13_6.getRecordingUrl();
                }
                ee.C(ec4.j("remote getRecordingByCallId callActionId=", v1_0, " success=", " code=", v9_1), v10_6, " url=", v13_7, v7_10);
                if ((v5_4.getSuccess()) || (kotlin.jvm.internal.Intrinsics.areEqual(v5_4.getCode(), com.yunke.lib_http.enums.Status.SUCCESS.getType()))) {
                    java.util.ArrayList v7_1;
                    com.yunke.module_db.bean.CallRecordDbBean v9_4 = new com.yunke.module_db.bean.CallRecordDbBean("", v11, v12, "", "", "", "", System.currentTimeMillis());
                    v9_4.setActionId(v1_0);
                    java.util.ArrayList v7_0 = ((com.yunke.module_api.bean.RecordingDetailBean) v5_4.getData());
                    if (v7_0 == null) {
                        v7_1 = 0;
                    } else {
                        v7_1 = v7_0.getRecordingUrl();
                    }
                    if (v7_1 == null) {
                        v7_1 = "";
                    }
                    v9_4.setPath(v7_1);
                    p19.b.postValue(v9_4);
                    java.util.ArrayList v7_4 = new java.util.ArrayList();
                    java.util.Iterator v8_1 = ((com.yunke.module_api.bean.RecordingDetailBean) v5_4.getData());
                    if (v8_1 != null) {
                        java.util.Iterator v8_2 = v8_1.getRecordingContent();
                        if ((v8_2 != null) && (v8_2.length() > 0)) {
                            java.util.Iterator v8_6;
                            java.util.Iterator v8_5 = ((com.yunke.module_api.bean.RecordingDetailBean) v5_4.getData());
                            if (v8_5 == null) {
                                v8_6 = 0;
                            } else {
                                v8_6 = v8_5.getRecordingContent();
                            }
                            java.util.ArrayList v10_2 = new com.yunke.aioutbound.view.task.call.CallRecordViewModel$loadRemoteByCallActionId$2$1().getType();
                            v10_2.getClass();
                            java.util.Iterator v8_8 = ((java.util.List) com.yunke.lib_common.util.GSonUtil.fromJson(v8_6, v10_2));
                            if (v8_8 != null) {
                                java.util.Iterator v8_9 = ((Iterable) v8_8);
                                java.util.ArrayList v10_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v8_9));
                                java.util.Iterator v8_10 = v8_9.iterator();
                                while (v8_10.hasNext()) {
                                    int v13_3 = ((com.yunke.module_api.bean.ChatTextBean) v8_10.next());
                                    String v15_0 = v13_3.getText();
                                    com.yunke.aioutbound.bean.ChatEnum v16_0 = com.yunke.aioutbound.bean.ChatEnum.ME;
                                    if (v13_3.getChannelId() != v16_0.getType()) {
                                        v16_0 = com.yunke.aioutbound.bean.ChatEnum.OTHER;
                                    }
                                    v10_4.add(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7_4.add(new com.yunke.aioutbound.bean.CallingChatBean(v15_0, v16_0))));
                                }
                            }
                        }
                    }
                    p19.a.postValue(v7_4);
                    if (!kotlin.text.StringsKt.isBlank(v12)) {
                        v3_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v1_0);
                        v3_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11);
                        v3_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12);
                        v3_1.L$3 = v2_0;
                        v3_1.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_4);
                        v3_1.L$5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_4);
                        v3_1.L$6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v7_4);
                        v3_1.I$0 = 0;
                        v3_1.label = 2;
                        if (p19.e(v12) == v4_1) {
                            return v4_1;
                        }
                    }
                } else {
                    kotlin.Unit v0_2 = p19.getTAG();
                    v0_2.getClass();
                    qq0.s("远端录音查询失败 callActionId=", v1_0, " message=", v5_4.getMessage(), v0_2);
                    return kotlin.Unit.INSTANCE;
                }
            }
        } else {
            if (v5_0 == 1) {
                int v1_10 = ((String) v3_1.L$2);
                v5_1 = ((String) v3_1.L$1);
                java.util.ArrayList v7_9 = ((String) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v12 = v1_10;
                v1_0 = v7_9;
            } else {
                if (v5_0 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.Unit v0 = ((com.yunke.module_db.bean.CallRecordDbBean) v3_1.L$5);
                    v0 = ((String) v3_1.L$2);
                    v0 = ((String) v3_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v2_0);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public final void d(com.yunke.module_db.bean.CallRecordDbBean p7)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        if (p7.getContent().length() > 0) {
            java.util.Iterator v7_3 = ((Iterable) kotlin.text.StringsKt.S(p7.getContent(), new String[] {"&;"}), 0, 6)).iterator();
            while (v7_3.hasNext()) {
                com.yunke.aioutbound.bean.ChatEnum v1_5 = kotlin.text.StringsKt.S(((String) v7_3.next()), new String[] {":"}), 2, 2);
                if (v1_5.size() == 2) {
                    com.yunke.aioutbound.bean.ChatEnum v1_8;
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_5.get(0), "客服")) {
                        v1_8 = com.yunke.aioutbound.bean.ChatEnum.OTHER;
                    } else {
                        v1_8 = com.yunke.aioutbound.bean.ChatEnum.ME;
                    }
                    v0_1.add(new com.yunke.aioutbound.bean.CallingChatBean(((String) v1_5.get(1)), v1_8));
                }
            }
        }
        this.a.postValue(v0_1);
        return;
    }

    public final kotlin.Unit e(String p2)
    {
        kotlin.Unit v1_2 = this.e;
        if (!com.yunke.lib_http.account.AccountManage.INSTANCE.isBluetoothMode()) {
            Boolean v2_6 = com.yunke.module_db.manage.CustomerDbManage.INSTANCE.query(p2);
            if (v2_6 != null) {
                v1_2.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean((((java.util.Collection) v2_6).isEmpty() ^ 1)));
            }
        } else {
            v1_2.postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0));
        }
        return kotlin.Unit.INSTANCE;
    }
}
