package com.yunke.aioutbound.view.main.model;
public final class ModelListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public int b;
    public com.yunke.module_api.bean.ModelConfigBean c;

    public ModelListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType();
        return;
    }

    public static String C(android.content.Context p0, boolean p1)
    {
        int v1_1;
        if (p1 == 0) {
            v1_1 = com.yunke.lib_common.R$string.not_set;
        } else {
            v1_1 = com.yunke.lib_common.R$string.setting_value_configured;
        }
        String v0_1 = p0.getString(v1_1);
        v0_1.getClass();
        return v0_1;
    }

    public static u34 D(String p6, String p7, boolean p8)
    {
        return new u34(p6, p7, "", 0, Boolean.valueOf(p8));
    }

    public static String E(android.content.Context p2, com.yunke.module_api.bean.DirectionConfigBean p3)
    {
        if ((p3 == 0) || (p3.getTakeoverEnabled() != 1)) {
            if (p3 != 0) {
                int v3_5 = p3.getTakeoverPeriod();
                if ((v3_5 != 0) && ((v3_5.isEmpty() ^ int v0) == 1)) {
                    String v2_2 = p2.getString(com.yunke.lib_common.R$string.setting_value_configured);
                    v2_2.getClass();
                    return v2_2;
                }
            }
            String v2_1 = p2.getString(com.yunke.lib_common.R$string.not_set);
            v2_1.getClass();
            return v2_1;
        }
        v2_2 = p2.getString(com.yunke.lib_common.R$string.setting_value_configured);
        v2_2.getClass();
        return v2_2;
    }

    public static final Object b(com.yunke.aioutbound.view.main.model.ModelListViewModel p35, android.content.Context p36, int p37, kotlin.coroutines.jvm.internal.ContinuationImpl p38)
    {
        int v4_1;
        kotlin.Unit v2_0 = p37;
        p35.getClass();
        if (!(p38 instanceof com.yunke.aioutbound.view.main.model.b)) {
            v4_1 = new com.yunke.aioutbound.view.main.model.b(p35, p38);
        } else {
            v4_1 = ((com.yunke.aioutbound.view.main.model.b) p38);
            ym2 v5_45 = ((com.yunke.aioutbound.view.main.model.b) p38).label;
            if ((v5_45 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.b) p38).label = (v5_45 - -2147483648);
            }
        }
        u34 v6_27;
        int v15_3;
        String v7_21;
        Boolean v1_4;
        u34 v3_3;
        kotlin.Unit v2_1;
        ym2 v13_1;
        String v8_4;
        int v18_1;
        ym2 v5_46;
        int v4_4;
        int v14_8;
        u34 v17_3;
        u34 v6_46;
        String v10_13;
        String v8_19;
        kotlin.Unit v2_6;
        u34 v3_0 = v4_1.result;
        ym2 v5_24 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        u34 v6_18 = v4_1.label;
        if (v6_18 == null) {
            kotlin.ResultKt.throwOnFailure(v3_0);
            p35.c = tm2.t(p37);
            ym2 v13_2 = tm2.I(p37);
            u34 v3_4 = tm2.F(p37);
            u34 v6_33 = p35.getTAG();
            v6_33.getClass();
            s12.u("scriptType=", v13_2, "    ModelConfigManage size=", tm2.H(p35.b).size(), v6_33);
            u34 v6_34 = p35.a;
            String v8_12 = new java.util.ArrayList();
            String v12_17 = p36.getString(com.yunke.lib_common.R$string.worker_model);
            v12_17.getClass();
            String v7_23 = new ym2(0);
            v7_23.e(new u34(v12_17, "", v13_2, 1, 0));
            String v10_50 = v7_23.a();
            if (v10_50 != null) {
                v10_50.m(ep3.ic_model_worker);
            }
            u34 v17_2;
            v8_12.add(v7_23);
            v4_1.L$0 = p36;
            v4_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v13_2);
            v4_1.L$2 = v3_4;
            v4_1.L$3 = v8_12;
            v4_1.L$4 = v8_12;
            v4_1.L$5 = v8_12;
            v4_1.L$6 = p35;
            v4_1.L$7 = v6_34;
            v4_1.I$0 = p37;
            v4_1.I$1 = 0;
            v4_1.label = 1;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                String v10_5 = tm2.v(p37, "", 0);
                if (v10_5 == null) {
                    v10_5 = "";
                }
                String v7_11;
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_4, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                    String v7_8;
                    String v7_4 = tm2.y(p37);
                    if (v7_4 == null) {
                        v7_8 = 0;
                    } else {
                        if (v7_4.getGreetingType() != 2) {
                            v7_4 = 0;
                        }
                        if (v7_4 == null) {
                        } else {
                            String v7_7 = v7_4.getGreetingAudioName();
                            if (v7_7 == null) {
                            } else {
                                v7_8 = kotlin.text.StringsKt.trim(v7_7).toString();
                            }
                        }
                    }
                    if (v7_8 == null) {
                        v7_8 = "";
                    }
                    if (v7_8.length() > 0) {
                        v10_5 = v7_8;
                    }
                    String v7_10 = tm2.t(p37);
                    if (v7_10 != null) {
                        v7_11 = v7_10.getWorkScriptName();
                        if (v7_11 != null) {
                            String v20_0 = v10_5;
                            v7_11.getClass();
                            int v18_0 = p36.getString(com.yunke.lib_common.R$string.opening_greeting);
                            v18_0.getClass();
                            String v10_11 = kotlin.collections.CollectionsKt.arrayListOf(new u34[] {new u34(v18_0, "", v20_0, 0, 0), new u34(v18_0, "", v20_0, 0, 0)}));
                            String v12_2 = com.yunke.module_api.bean.WorkModelEnum.Companion;
                            if (!v12_2.supportsKnowledgeBase(v3_4, com.yunke.lib_http.account.AccountManage.INSTANCE.isPublicDomain())) {
                                v17_2 = v6_34;
                            } else {
                                int v14_5;
                                int v14_4 = tm2.y(p37);
                                if (v14_4 == 0) {
                                    v14_5 = 0;
                                } else {
                                    v14_5 = v14_4.getEnableCompanyKb();
                                }
                                int v15_1;
                                int v15_0 = tm2.y(p37);
                                if (v15_0 == 0) {
                                    v15_1 = 0;
                                } else {
                                    v15_1 = v15_0.getEnablePersonalKb();
                                }
                                String v24_0;
                                String v11_7 = p36.getString(com.yunke.lib_common.R$string.knowledge_status_unsupported);
                                v11_7.getClass();
                                v17_2 = v6_34;
                                u34 v6_19 = p36.getString(com.yunke.lib_common.R$string.knowledge_status_company);
                                v6_19.getClass();
                                kotlin.Unit v19_1 = v6_19;
                                u34 v6_21 = p36.getString(com.yunke.lib_common.R$string.knowledge_status_personal);
                                v6_21.getClass();
                                String v20_1 = v6_21;
                                u34 v6_23 = p36.getString(com.yunke.lib_common.R$string.not_enabled);
                                v6_23.getClass();
                                if (v12_2.supportsKnowledgeBase(v3_4)) {
                                    String v11_8 = com.yunke.module_api.bean.SwitchApiEnum.OPEN;
                                    String v12_4 = v11_8.getType();
                                    if ((v14_5 == 0) || (v14_5.intValue() != v12_4)) {
                                        String v11_9 = v11_8.getType();
                                        if ((v15_1 == 0) || (v15_1.intValue() != v11_9)) {
                                            v24_0 = v6_23;
                                        } else {
                                            v24_0 = v20_1;
                                        }
                                    } else {
                                        v24_0 = v19_1;
                                    }
                                } else {
                                    v24_0 = v11_7;
                                }
                                String v22_1 = p36.getString(com.yunke.lib_common.R$string.mine_knowledge_base);
                                v22_1.getClass();
                                v10_11.add(new u34(v22_1, "", v24_0, 0, 0));
                            }
                            v6_27 = new ym2(1);
                            if (p37 != com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()) {
                                String v22_2;
                                String v20_2 = p36.getString(com.yunke.lib_common.R$string.call_out_script);
                                v20_2.getClass();
                                if (v7_11.length() <= 0) {
                                    String v11_15 = p35.getContext();
                                    if (v11_15 == null) {
                                        v22_2 = v7_11;
                                    } else {
                                        String v11_16 = v11_15.getString(com.yunke.lib_common.R$string.please_select_script);
                                        if (v11_16 != null) {
                                            v22_2 = v11_16;
                                        }
                                    }
                                }
                                String v7_19 = new u34(v20_2, "", v22_2, 1, 0);
                                v7_19.m(ep3.ic_model_call_out);
                                v7_19.o(v10_11);
                                v6_27.e(v7_19);
                            } else {
                                String v22_3;
                                String v20_3 = p36.getString(com.yunke.lib_common.R$string.call_in_script);
                                v20_3.getClass();
                                if (v7_11.length() <= 0) {
                                    String v11_20 = p35.getContext();
                                    if (v11_20 == null) {
                                        v22_3 = v7_11;
                                    } else {
                                        String v11_21 = v11_20.getString(com.yunke.lib_common.R$string.please_select_script);
                                        if (v11_21 != null) {
                                            v22_3 = v11_21;
                                        }
                                    }
                                }
                                String v7_20 = new u34(v20_3, "", v22_3, 1, 0);
                                v7_20.m(ep3.ic_model_call_in);
                                v7_20.o(v10_11);
                                v6_27.e(v7_20);
                            }
                            if (v6_27 != v5_24) {
                                v15_3 = p36;
                                v7_21 = v3_4;
                                v10_13 = v8_12;
                                v14_8 = v10_13;
                                v1_4 = v17_2;
                                v3_3 = 0;
                                v8_4 = p35;
                                v17_3 = v13_2;
                                v13_1 = v14_8;
                                u34 v6_32;
                                u34 v6_30 = ((ym2) v6_27);
                                v8_4.e(v6_30);
                                v10_13.add(v6_30);
                                u34 v6_31 = tm2.t(v2_0);
                                if (v6_31 == null) {
                                    v6_32 = 0;
                                } else {
                                    v6_32 = v6_31.getDirectionConfig();
                                }
                                String v20_4;
                                kotlin.Unit v19_6;
                                String v8_7 = new ym2(1);
                                if (v2_0 != com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()) {
                                    ym2 v5_25;
                                    v20_4 = v5_24;
                                    v19_6 = "";
                                    if (v6_32 == null) {
                                        v5_25 = 0;
                                    } else {
                                        v5_25 = v6_32.getNoAnswerTimeout();
                                    }
                                    ym2 v5_27;
                                    if (v5_25 <= null) {
                                        v5_27 = v15_3.getString(com.yunke.lib_common.R$string.no_control);
                                        v5_27.getClass();
                                    } else {
                                        v5_27 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v5_25, v15_3);
                                    }
                                    String v24_3 = v5_27;
                                    ym2 v5_28;
                                    if (v6_32 == null) {
                                        v5_28 = 0;
                                    } else {
                                        v5_28 = v6_32.getAiStartDelaySec();
                                    }
                                    ym2 v5_30;
                                    if (v5_28 <= null) {
                                        v5_30 = v15_3.getString(com.yunke.lib_common.R$string.ai_start_immediately);
                                        v5_30.getClass();
                                    } else {
                                        v5_30 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v5_28, v15_3);
                                    }
                                    String v11_25;
                                    String v28 = v5_30;
                                    int v30_0 = v15_3.getString(com.yunke.lib_common.R$string.call_out_setting);
                                    v30_0.getClass();
                                    ym2 v5_32 = new u34(v30_0, "", "", 1, 0);
                                    v5_32.m(ep3.ic_model_call_out);
                                    Object[] v9_7 = new java.util.ArrayList();
                                    String v10_19 = v15_3.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_outbound_connect);
                                    v10_19.getClass();
                                    if (v6_32 == null) {
                                        v11_25 = 0;
                                    } else {
                                        v11_25 = v6_32.getAutoAiDialog();
                                    }
                                    String v12_11 = v15_3.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_outbound_connect_desc);
                                    v12_11.getClass();
                                    v9_7.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v10_19, v12_11, v11_25));
                                    if ((v6_32 != null) && (v6_32.getAutoAiDialog() == 1)) {
                                        int v30_1 = v15_3.getString(com.yunke.lib_common.R$string.automatic_takeover_out_time);
                                        v30_1.getClass();
                                        String v32_1 = com.yunke.aioutbound.view.main.model.ModelListViewModel.E(v15_3, v6_32);
                                        String v31_1 = v15_3.getString(com.yunke.lib_common.R$string.outbound_auto_takeover_time_desc);
                                        v31_1.getClass();
                                        v9_7.add(new u34(v30_1, v31_1, v32_1, 1, 0));
                                    }
                                    String v11_27;
                                    String v10_27 = v15_3.getString(com.yunke.lib_common.R$string.whether_to_call_the_risk_number);
                                    v10_27.getClass();
                                    if (v6_32 == null) {
                                        v11_27 = 1;
                                    } else {
                                        v11_27 = v6_32.getBlockRiskNumber();
                                    }
                                    String v10_29;
                                    String v12_13 = v15_3.getString(com.yunke.lib_common.R$string.whether_to_call_the_risk_number_desc);
                                    v12_13.getClass();
                                    v9_7.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v10_27, v12_13, v11_27));
                                    if (v6_32 == null) {
                                        v10_29 = 0;
                                    } else {
                                        v10_29 = v6_32.getAllowIncomingDuringTask();
                                    }
                                    String v12_14;
                                    String v11_30 = v15_3.getString(com.yunke.lib_common.R$string.allow_answer_during_task_gap);
                                    v11_30.getClass();
                                    if (v10_29 == null) {
                                        v12_14 = com.yunke.lib_common.R$string.allow_answer_during_task_gap_desc_off;
                                    } else {
                                        v12_14 = com.yunke.lib_common.R$string.allow_answer_during_task_gap_desc_on;
                                    }
                                    String v10_36;
                                    String v12_15 = v15_3.getString(v12_14);
                                    v12_15.getClass();
                                    v9_7.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v11_30, v12_15, v10_29));
                                    int v30_2 = v15_3.getString(com.yunke.lib_common.R$string.outbound_dialing_method);
                                    v30_2.getClass();
                                    String v10_32 = tm2.l();
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_32, com.yunke.module_api.bean.DialModeEnum.RELAY.getCode())) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_32, com.yunke.module_api.bean.DialModeEnum.SIP.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_32, com.yunke.module_api.bean.DialModeEnum.AXB.getCode())) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_32, com.yunke.module_api.bean.DialModeEnum.KHB.getCode())) {
                                                    v10_36 = v15_3.getString(com.yunke.lib_common.R$string.default_outbound_sim);
                                                    v10_36.getClass();
                                                } else {
                                                    v10_36 = v15_3.getString(com.yunke.lib_common.R$string.default_outbound_khb);
                                                    v10_36.getClass();
                                                }
                                            } else {
                                                v10_36 = v15_3.getString(com.yunke.lib_common.R$string.default_outbound_axb);
                                                v10_36.getClass();
                                            }
                                        } else {
                                            v10_36 = v15_3.getString(com.yunke.lib_common.R$string.default_outbound_sip);
                                            v10_36.getClass();
                                        }
                                    } else {
                                        v10_36 = v15_3.getString(com.yunke.lib_common.R$string.default_outbound_double_way);
                                        v10_36.getClass();
                                    }
                                    u34 v6_35;
                                    String v32_2 = v10_36;
                                    String v31_2 = v15_3.getString(com.yunke.lib_common.R$string.outbound_dialing_method_desc);
                                    v31_2.getClass();
                                    v9_7.add(new u34(v30_2, v31_2, v32_2, 1, 0));
                                    int v30_3 = v15_3.getString(com.yunke.lib_common.R$string.set_dialing_interval);
                                    v30_3.getClass();
                                    if (v6_32 == null) {
                                        v6_35 = 0;
                                    } else {
                                        v6_35 = v6_32.getDialInterval();
                                    }
                                    String v32_3 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v6_35, v15_3);
                                    String v31_3 = v15_3.getString(com.yunke.lib_common.R$string.set_dialing_interval_desc);
                                    v31_3.getClass();
                                    v9_7.add(new u34(v30_3, v31_3, v32_3, 1, 0));
                                    String v22_4 = v15_3.getString(com.yunke.lib_common.R$string.set_outgoing_no_answer_timeout);
                                    v22_4.getClass();
                                    String v23_3 = v15_3.getString(com.yunke.lib_common.R$string.outgoing_no_answer_timeout_desc);
                                    v23_3.getClass();
                                    v9_7.add(new u34(v22_4, v23_3, v24_3, 1, 0));
                                    String v26_2 = v15_3.getString(com.yunke.lib_common.R$string.set_ai_start_delay);
                                    v26_2.getClass();
                                    String v27 = v15_3.getString(com.yunke.lib_common.R$string.set_ai_start_delay_remark);
                                    v27.getClass();
                                    v9_7.add(new u34(v26_2, v27, v28, 1, 0));
                                    v5_32.o(v9_7);
                                    v8_7.e(v5_32);
                                } else {
                                    Object[] v9_8;
                                    String v20_5 = v15_3.getString(com.yunke.lib_common.R$string.call_in_setting);
                                    v20_5.getClass();
                                    String v10_47 = new u34(v20_5, "", "", 1, 0);
                                    v10_47.m(ep3.ic_model_call_in);
                                    String v11_45 = new java.util.ArrayList();
                                    String v12_19 = v15_3.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_inbound_connect);
                                    v12_19.getClass();
                                    if (v6_32 == null) {
                                        v19_6 = "";
                                        v9_8 = 0;
                                    } else {
                                        v19_6 = "";
                                        v9_8 = v6_32.getAutoAiDialog();
                                    }
                                    v20_4 = v5_24;
                                    ym2 v5_34 = v15_3.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_inbound_connect_desc);
                                    v5_34.getClass();
                                    v11_45.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v12_19, v5_34, v9_8));
                                    if ((v6_32 != null) && (v6_32.getAutoAiDialog() == 1)) {
                                        String v22_6 = v15_3.getString(com.yunke.lib_common.R$string.automatic_takeover_in_time);
                                        v22_6.getClass();
                                        String v24_5 = com.yunke.aioutbound.view.main.model.ModelListViewModel.E(v15_3, v6_32);
                                        String v23_5 = v15_3.getString(com.yunke.lib_common.R$string.inbound_auto_takeover_time_desc);
                                        v23_5.getClass();
                                        v11_45.add(new u34(v22_6, v23_5, v24_5, 1, 0));
                                    }
                                    v10_47.o(v11_45);
                                    v8_7.e(v10_47);
                                }
                                p35.e(v8_7);
                                v13_1.add(v8_7);
                                if (kotlin.jvm.internal.Intrinsics.areEqual(v7_21, com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                                    v18_1 = 0;
                                } else {
                                    String v10_52;
                                    ym2 v5_44 = new ym2(1);
                                    String v22_7 = v15_3.getString(com.yunke.lib_common.R$string.timbre_setting);
                                    v22_7.getClass();
                                    u34 v6_45 = new u34(v22_7, "", "", 1, 0);
                                    v6_45.m(ep3.ic_model_timbre);
                                    String v8_14 = tm2.F(v2_0);
                                    Object[] v9_10 = tm2.t(v2_0);
                                    if (v9_10 == null) {
                                        v10_52 = v19_6;
                                    } else {
                                        Object[] v9_13;
                                        Object[] v9_12 = v9_10.getVoiceConfig().getByWorkModel(v9_10.getWorkModel());
                                        if (v9_12 == null) {
                                            v9_13 = 0;
                                        } else {
                                            v9_13 = v9_12.getVoiceName();
                                        }
                                        if (v9_13 != null) {
                                            v10_52 = v9_13;
                                        }
                                    }
                                    String v11_72;
                                    Object[] v9_15 = new java.util.ArrayList();
                                    u34 v21_12 = com.yunke.module_api.bean.WorkModelEnum.DOU_DOU;
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, v21_12.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_14, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                                                            v11_72 = v15_3.getString(com.yunke.lib_common.R$string.timbre_library);
                                                            v11_72.getClass();
                                                        } else {
                                                            v11_72 = v15_3.getString(com.yunke.lib_common.R$string.local_voice);
                                                            v11_72.getClass();
                                                        }
                                                    } else {
                                                        v11_72 = v15_3.getString(com.yunke.lib_common.R$string.tantan_ai_voice);
                                                        v11_72.getClass();
                                                    }
                                                } else {
                                                    v11_72 = v15_3.getString(com.yunke.lib_common.R$string.xiaomi_ai_voice);
                                                    v11_72.getClass();
                                                }
                                            } else {
                                                v11_72 = v15_3.getString(com.yunke.lib_common.R$string.xiaotian_ai_voice);
                                                v11_72.getClass();
                                            }
                                        } else {
                                            v11_72 = v15_3.getString(com.yunke.lib_common.R$string.xiaoou_ai_voice);
                                            v11_72.getClass();
                                        }
                                    } else {
                                        v11_72 = v15_3.getString(com.yunke.lib_common.R$string.doubao_ai_voice);
                                        v11_72.getClass();
                                    }
                                    String v23_7 = v7_21;
                                    com.yunke.module_api.bean.ModelConfigBean v36_1 = v2_0;
                                    kotlin.Unit v2_2 = v9_15;
                                    v18_1 = 0;
                                    kotlin.Unit v19_10 = v3_3;
                                    u34 v3_5 = v8_14;
                                    v2_2.add(new u34(v11_72, v19_6, v10_52, 1, 0));
                                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, v21_12.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                                                    u34 v3_8 = v15_3.getString(com.yunke.lib_common.R$string.enable_clone_voice);
                                                    v3_8.getClass();
                                                    String v7_40 = tm2.R();
                                                    String v8_18 = v15_3.getString(com.yunke.lib_common.R$string.enable_clone_voice_tips);
                                                    v8_18.getClass();
                                                    v2_2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v3_8, v8_18, v7_40));
                                                }
                                            } else {
                                                u34 v3_11 = v15_3.getString(com.yunke.lib_common.R$string.speaking_speed);
                                                v3_11.getClass();
                                                String v7_43 = v15_3.getString(com.yunke.lib_common.R$string.multiple, new Object[] {String.valueOf(j45.d(j45.c()))}));
                                                v7_43.getClass();
                                                v2_2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v3_11, v7_43, ""));
                                            }
                                        } else {
                                            u34 v3_14 = v15_3.getString(com.yunke.lib_common.R$string.speaking_speed);
                                            v3_14.getClass();
                                            String v7_45 = v15_3.getString(com.yunke.lib_common.R$string.multiple, new Object[] {String.valueOf(tm2.A(v36_1))}));
                                            v7_45.getClass();
                                            v2_2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v3_14, v7_45, ""));
                                        }
                                    } else {
                                        u34 v3_22;
                                        u34 v3_17 = v15_3.getString(com.yunke.lib_common.R$string.speaking_speed);
                                        v3_17.getClass();
                                        String v7_47 = v15_3.getString(com.yunke.lib_common.R$string.multiple, new Object[] {String.valueOf(tm2.A(v36_1))}));
                                        v7_47.getClass();
                                        v2_2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v3_17, v7_47, ""));
                                        u34 v3_19 = tm2.t(v36_1);
                                        if (v3_19 == null) {
                                            v3_22 = 0;
                                        } else {
                                            u34 v3_21 = v3_19.getVoiceConfig().getByWorkModel(v3_19.getWorkModel());
                                            if (v3_21 == null) {
                                            } else {
                                                v3_22 = v3_21.getToneStyle();
                                            }
                                        }
                                        u34 v3_25;
                                        String v7_49 = x14.a;
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_22, v7_49.b())) {
                                            v3_25 = x14.b.a(v15_3);
                                        } else {
                                            v3_25 = v7_49.a(v15_3);
                                        }
                                        String v7_51 = v15_3.getString(com.yunke.lib_common.R$string.tone_and_style);
                                        v7_51.getClass();
                                        v2_2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v7_51, v3_25, ""));
                                    }
                                    v6_45.o(v2_2);
                                    v5_44.e(v6_45);
                                    p35.e(v5_44);
                                    v13_1.add(v5_44);
                                    v4_1.L$0 = v15_3;
                                    v4_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v17_3);
                                    v4_1.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v23_7);
                                    v4_1.L$3 = v14_8;
                                    v4_1.L$4 = v13_1;
                                    v4_1.L$5 = v13_1;
                                    v4_1.L$6 = p35;
                                    v4_1.L$7 = v1_4;
                                    kotlin.Unit v2_5 = v36_1;
                                    v4_1.I$0 = v2_5;
                                    v4_1.I$1 = v19_10;
                                    v4_1.label = 2;
                                    v3_0 = p35.g(v15_3, v2_5, v4_1);
                                    v2_1 = v20_4;
                                    if (v3_0 != v2_1) {
                                        v2_6 = p35;
                                        v5_46 = v13_1;
                                        v6_46 = v5_46;
                                        v8_19 = v14_8;
                                        v4_4 = v15_3;
                                        u34 v3_29 = ((ym2) v3_0);
                                        v2_6.e(v3_29);
                                        v5_46.add(v3_29);
                                        v15_3 = v4_4;
                                        v13_1 = v6_46;
                                        v14_8 = v8_19;
                                    } else {
                                        return v2_1;
                                    }
                                }
                            } else {
                                v2_1 = v5_24;
                                return v2_1;
                            }
                            ym2 v5_14;
                            kotlin.Unit v2_9 = new ym2(1);
                            int v4_7 = v15_3.getString(com.yunke.lib_common.R$string.idle_setting);
                            v4_7.getClass();
                            u34 v3_31 = new u34(v4_7, "", "", 1, 0);
                            v3_31.m(ep3.ic_model_idle);
                            int v4_10 = new java.util.ArrayList();
                            String v7_54 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_wechat_addition);
                            v7_54.getClass();
                            Object[] v9_30 = com.yunke.aioutbound.view.main.model.ModelListViewModel.C(v15_3, tm2.d(tm2.o(p35.b, com.yunke.module_api.bean.HangupTaskEnum.WECHAT.getType())));
                            String v8_22 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_wechat_addition_desc);
                            v8_22.getClass();
                            v4_10.add(new u34(v7_54, v8_22, v9_30, 1, 0));
                            String v7_0 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_qy_wechat_addition);
                            v7_0.getClass();
                            Object[] v9_0 = com.yunke.aioutbound.view.main.model.ModelListViewModel.C(v15_3, tm2.d(tm2.o(p35.b, com.yunke.module_api.bean.HangupTaskEnum.WECOM.getType())));
                            String v8_0 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_qy_wechat_addition_desc);
                            v8_0.getClass();
                            v4_10.add(new u34(v7_0, v8_0, v9_0, 1, 0));
                            String v7_2 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_sms_sending);
                            v7_2.getClass();
                            Object[] v9_1 = com.yunke.aioutbound.view.main.model.ModelListViewModel.C(v15_3, tm2.d(tm2.o(p35.b, com.yunke.module_api.bean.HangupTaskEnum.SMS.getType())));
                            String v8_1 = v15_3.getString(com.yunke.lib_common.R$string.set_up_automatic_sms_sending_desc);
                            v8_1.getClass();
                            v4_10.add(new u34(v7_2, v8_1, v9_1, 1, 0));
                            String v7_3 = v15_3.getString(com.yunke.lib_common.R$string.personalized_config);
                            v7_3.getClass();
                            ym2 v5_12 = tm2.t(p35.b);
                            if (v5_12 == null) {
                                v5_14 = v18_1;
                            } else {
                                ym2 v5_13 = v5_12.getPersonalizedConfig();
                                if (v5_13 == null) {
                                } else {
                                    v5_14 = v5_13.intValue();
                                }
                            }
                            ym2 v5_15;
                            if (v5_14 != 1) {
                                v5_15 = v18_1;
                            } else {
                                v5_15 = 1;
                            }
                            ym2 v5_21;
                            Object[] v9_2 = com.yunke.aioutbound.view.main.model.ModelListViewModel.C(v15_3, v5_15);
                            String v8_2 = v15_3.getString(com.yunke.lib_common.R$string.personalized_config_desc);
                            v8_2.getClass();
                            v4_10.add(new u34(v7_3, v8_2, v9_2, 1, 0));
                            String v7_5 = v15_3.getString(com.yunke.lib_common.R$string.set_up_whatsapp);
                            v7_5.getClass();
                            ym2 v5_19 = tm2.o(p35.b, com.yunke.module_api.bean.HangupTaskEnum.WHATSAPP.getType());
                            if ((v5_19 == null) || (v5_19.getEnabled() != 1)) {
                                v5_21 = v18_1;
                            } else {
                                v5_21 = 1;
                            }
                            Object[] v9_3 = com.yunke.aioutbound.view.main.model.ModelListViewModel.C(v15_3, v5_21);
                            String v8_3 = v15_3.getString(com.yunke.lib_common.R$string.set_up_whatsapp_desc);
                            v8_3.getClass();
                            v4_10.add(new u34(v7_5, v8_3, v9_3, 1, 0));
                            v3_31.o(v4_10);
                            v2_9.e(v3_31);
                            p35.e(v2_9);
                            v13_1.add(v2_9);
                            v1_4.postValue(v14_8);
                            p35.getRefreshLiveData().postValue(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_takeover_banner").postLiveData(kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1));
                            return kotlin.Unit.INSTANCE;
                        }
                    }
                    v7_11 = "";
                } else {
                    String v7_13 = com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.query(v04.a.a());
                    if (v7_13 != null) {
                        if (((java.util.Collection) v7_13).isEmpty()) {
                            v10_5 = "";
                        } else {
                            v10_5 = ((com.yunke.module_db.bean.ScriptRecordDbBean) v7_13.get(0)).getTextContent();
                        }
                    }
                    v7_11 = p36.getString(com.yunke.lib_common.R$string.script_type_local);
                }
            } else {
                v17_2 = v6_34;
                v6_27 = p35.f(p36, p37, v4_1);
            }
        } else {
            if (v6_18 == 1) {
                Boolean v1_5 = v4_1.I$1;
                v2_0 = v4_1.I$0;
                u34 v6_29 = ((androidx.lifecycle.MutableLiveData) v4_1.L$7);
                v8_4 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) v4_1.L$6);
                v10_13 = ((java.util.ArrayList) v4_1.L$5);
                String v11_24 = ((java.util.ArrayList) v4_1.L$4);
                String v12_9 = ((java.util.ArrayList) v4_1.L$3);
                ym2 v13_4 = ((String) v4_1.L$2);
                int v14_10 = ((String) v4_1.L$1);
                v15_3 = ((android.content.Context) v4_1.L$0);
                kotlin.ResultKt.throwOnFailure(v3_0);
                v3_3 = v1_5;
                v1_4 = v6_29;
                v6_27 = v3_0;
                v7_21 = v13_4;
                v17_3 = v14_10;
                v13_1 = v11_24;
                v14_8 = v12_9;
            } else {
                if (v6_18 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v1_4 = ((androidx.lifecycle.MutableLiveData) v4_1.L$7);
                    v2_6 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) v4_1.L$6);
                    v5_46 = ((java.util.ArrayList) v4_1.L$5);
                    v6_46 = ((java.util.ArrayList) v4_1.L$4);
                    v8_19 = ((java.util.ArrayList) v4_1.L$3);
                    Object[] v9 = ((String) v4_1.L$1);
                    v4_4 = ((android.content.Context) v4_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v3_0);
                    v18_1 = 0;
                }
            }
        }
    }

    public static final Object c(com.yunke.aioutbound.view.main.model.ModelListViewModel p0, String p1, nn2 p2)
    {
        p0.getClass();
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(p1, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())))) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    kotlin.Unit v0_18 = i61.a.c(p2);
                    if (v0_18 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return kotlin.Unit.INSTANCE;
                    } else {
                        return v0_18;
                    }
                }
            } else {
                kotlin.Unit v0_22 = w43.a.a(p2);
                if (v0_22 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    return v0_22;
                }
            }
        } else {
            kotlin.Unit v0_25 = g55.a.b(p2);
            if (v0_25 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return kotlin.Unit.INSTANCE;
            } else {
                return v0_25;
            }
        }
    }

    public static String n(int p3, android.content.Context p4)
    {
        if (p3 != 1) {
            String v3_4 = p4.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.format("%.1f", java.util.Arrays.copyOf(new Object[] {Float.valueOf((((float) p3) / 1148846080))}), 1))}));
            v3_4.getClass();
            return v3_4;
        } else {
            String v3_7 = p4.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(p3)}));
            v3_7.getClass();
            return v3_7;
        }
    }

    public static u34 r(String p6, String p7, String p8)
    {
        return new u34(p6, p8, p7, 1, 0);
    }

    public static String s(android.content.Context p3)
    {
        int v0_6 = com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.query(v04.c.a(), 1, 1);
        if ((v0_6 == 0) || ((((java.util.Collection) v0_6).isEmpty() ^ 1) != 1)) {
            String v3_1 = p3.getString(com.yunke.lib_common.R$string.go_to_record);
            v3_1.getClass();
            return v3_1;
        } else {
            String v3_2 = p3.getString(com.yunke.lib_common.R$string.recorded);
            v3_2.getClass();
            return v3_2;
        }
    }

    public static String v(int p5, android.content.Context p6)
    {
        String v5_4 = p6.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.format(java.util.Locale.getDefault(), "%.1f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p5) / 4652007308841189376))}), 1))}));
        if (v5_4 == null) {
            v5_4 = "";
        }
        return v5_4;
    }

    public static String w(int p1, android.content.Context p2)
    {
        String v1_3 = p2.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(p1)}));
        v1_3.getClass();
        return v1_3;
    }

    public static String x(android.content.Context p1, long p2)
    {
        String v1_1 = p1.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(p2)}));
        v1_1.getClass();
        return v1_1;
    }

    public final void A(boolean p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_1;
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            int v2_1 = v1_0.getDirectionConfig();
            v2_1.getClass();
            v1_1 = this;
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4094, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
        } else {
            v1_1 = this;
        }
        v1_1.q();
        wy3.P();
        v1_1.u();
        v1_1.t();
        return;
    }

    public final void B(boolean p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_1;
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            int v2_1 = v1_0.getDirectionConfig();
            v2_1.getClass();
            v1_1 = this;
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, p22, 0, 0, 3583, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
        } else {
            v1_1 = this;
        }
        v1_1.q();
        v1_1.t();
        return;
    }

    public final void d(java.util.ArrayList p2, android.content.Context p3, boolean p4)
    {
        u34 v1_3 = p3.getString(com.yunke.lib_common.R$string.ai_transfer_human_switch);
        v1_3.getClass();
        p2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v1_3, "", p4));
        if (p4 != 0) {
            u34 v1_1 = p3.getString(com.yunke.lib_common.R$string.ai_transfer_human_keyword);
            v1_1.getClass();
            int v4_2 = p3.getString(com.yunke.lib_common.R$string.setting_value_edit);
            v4_2.getClass();
            p2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v1_1, v4_2, ""));
            u34 v1_5 = p3.getString(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword);
            v1_5.getClass();
            String v3_1 = p3.getString(com.yunke.lib_common.R$string.setting_value_edit);
            v3_1.getClass();
            p2.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v1_5, v3_1, ""));
        }
        return;
    }

    public final void e(ym2 p5)
    {
        int v0_1;
        int v0_0 = p5.a();
        Object v1_0 = 0;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.h();
        }
        boolean v4_4;
        boolean v4_1 = ((java.util.List) this.a.getValue());
        if (!v4_1) {
            v4_4 = 0;
        } else {
            boolean v4_3 = ((Iterable) v4_1).iterator();
            while (v4_3.hasNext()) {
                boolean v3_3;
                Object v2_1 = v4_3.next();
                boolean v3_2 = ((ym2) v2_1).a();
                if (!v3_2) {
                    v3_3 = 0;
                } else {
                    v3_3 = v3_2.h();
                }
                if (kotlin.jvm.internal.Intrinsics.areEqual(v3_3, v0_1)) {
                    v1_0 = v2_1;
                    break;
                }
            }
            Object v1_1 = ((ym2) v1_0);
            if (v1_1 == null) {
            } else {
                v4_4 = v1_1.c();
            }
        }
        p5.d(v4_4);
        return;
    }

    public final Object f(android.content.Context p11, int p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        ym2 v0_2;
        if (!(p13 instanceof com.yunke.aioutbound.view.main.model.c)) {
            v0_2 = new com.yunke.aioutbound.view.main.model.c(this, p13);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.main.model.c) p13);
            int v1_2 = ((com.yunke.aioutbound.view.main.model.c) p13).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.c) p13).label = (v1_2 - -2147483648);
            }
        }
        String v13_1 = v0_2.result;
        int v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_1);
            v0_2.L$0 = p11;
            v0_2.I$0 = p12;
            v0_2.label = 1;
            v13_1 = this.l(v0_2);
            if (v13_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p12 = v0_2.I$0;
                p11 = ((android.content.Context) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v13_1);
            }
        }
        String v13_2 = ((kotlin.Pair) v13_1);
        java.util.ArrayList v10_6 = ((String) v13_2.component1());
        String v13_4 = ((String) v13_2.component2());
        ym2 v0_4 = new ym2(1);
        if (p12 != com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()) {
            String v5_0 = p11.getString(com.yunke.lib_common.R$string.outbound_staff);
            v5_0.getClass();
            u34 v4_1 = new u34(v5_0, "", "", 1, 0);
            v4_1.m(ep3.ic_model_call_out);
            String v11_2 = p11.getString(com.yunke.lib_common.R$string.select_outbound_guiji_staff);
            v11_2.getClass();
            if (v10_6 == null) {
                v10_6 = "";
            }
            v4_1.o(kotlin.collections.CollectionsKt.arrayListOf(new u34[] {com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v11_2, v10_6, "")})));
            v0_4.e(v4_1);
            return v0_4;
        } else {
            u34 v4_2 = p11.getString(com.yunke.lib_common.R$string.reception_staff);
            v4_2.getClass();
            u34 v3_3 = new u34(v4_2, "", "", 1, 0);
            v3_3.m(ep3.ic_model_call_in);
            java.util.ArrayList v10_13 = p11.getString(com.yunke.lib_common.R$string.select_reception_guiji_staff);
            v10_13.getClass();
            if (v13_4 == null) {
                v13_4 = "";
            }
            v3_3.o(kotlin.collections.CollectionsKt.arrayListOf(new u34[] {com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v10_13, v13_4, "")})));
            v0_4.e(v3_3);
            return v0_4;
        }
    }

    public final Object g(android.content.Context p25, int p26, kotlin.coroutines.jvm.internal.ContinuationImpl p27)
    {
        com.yunke.module_api.bean.CallConfigBean v4_10;
        if (!(p27 instanceof com.yunke.aioutbound.view.main.model.d)) {
            v4_10 = new com.yunke.aioutbound.view.main.model.d(this, p27);
        } else {
            v4_10 = ((com.yunke.aioutbound.view.main.model.d) p27);
            java.util.List v5_5 = ((com.yunke.aioutbound.view.main.model.d) p27).label;
            if ((v5_5 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.d) p27).label = (v5_5 - -2147483648);
            }
        }
        u34 v0_9;
        java.util.List v1_1;
        java.util.List v5_2;
        u34 v2_50;
        Object v3_0 = v4_10.result;
        java.util.List v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v6_0 = v4_10.label;
        int v7_1 = 0;
        if (!v6_0) {
            u34 v0_1;
            kotlin.ResultKt.throwOnFailure(v3_0);
            Object v3_2 = new ym2(1);
            u34 v10_5 = p25.getString(com.yunke.lib_common.R$string.calling_setting);
            v10_5.getClass();
            u34 v9_1 = new u34(v10_5, "", "", 1, 0);
            v9_1.m(ep3.ic_model_calling);
            v4_10.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p25);
            v4_10.L$1 = v3_2;
            v4_10.L$2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v3_2);
            v4_10.L$3 = v9_1;
            v4_10.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v9_1);
            v4_10.L$5 = v3_2;
            v4_10.L$6 = v9_1;
            v4_10.I$0 = p26;
            boolean v6_2 = 0;
            v4_10.I$1 = 0;
            v4_10.I$2 = 0;
            v4_10.label = 1;
            u34 v10_24 = tm2.F(p26);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                        String v13_0 = 0;
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_24, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                        v0_1 = this.h(p26, p25);
                                    } else {
                                        com.yunke.module_api.bean.CallConfigBean v4_9;
                                        com.yunke.module_api.bean.CallConfigBean v4_7 = tm2.t(p26);
                                        if (v4_7 == null) {
                                            v4_9 = 0;
                                        } else {
                                            v4_9 = v4_7.getCallConfig();
                                        }
                                        int v15_1;
                                        u34 v10_1 = kotlin.jvm.internal.Intrinsics.areEqual(tm2.B(p26), "plus");
                                        if (v10_1 == null) {
                                            v15_1 = com.yunke.lib_common.R$string.tantan_model_flash_name;
                                        } else {
                                            v15_1 = com.yunke.lib_common.R$string.tantan_model_plus_name;
                                        }
                                        u34 v10_2;
                                        String v19_0 = p25.getString(v15_1);
                                        v19_0.getClass();
                                        if (v10_1 == null) {
                                            v10_2 = com.yunke.lib_common.R$string.tantan_model_flash_desc;
                                        } else {
                                            v10_2 = com.yunke.lib_common.R$string.tantan_model_plus_desc;
                                        }
                                        String v18_0 = p25.getString(v10_2);
                                        v18_0.getClass();
                                        u34 v10_4 = new java.util.ArrayList();
                                        String v17_0 = p25.getString(com.yunke.lib_common.R$string.tantan_model_selection);
                                        v17_0.getClass();
                                        v10_4.add(new u34(v17_0, v18_0, v19_0, 1, 0));
                                        String v17_1 = p25.getString(com.yunke.lib_common.R$string.tantan_conversation_language);
                                        v17_1.getClass();
                                        String v19_1 = uh4.a(p25, tm2.q(p26));
                                        String v18_1 = p25.getString(com.yunke.lib_common.R$string.tantan_conversation_language_remark);
                                        v18_1.getClass();
                                        v10_4.add(new u34(v17_1, v18_1, v19_1, 1, 0));
                                        if (v4_9 != null) {
                                            v7_1 = v4_9.getHotwords();
                                        }
                                        u34 v2_7;
                                        u34 v2_3 = uh4.c(v7_1);
                                        int v16_4 = p25.getString(com.yunke.lib_common.R$string.tantan_asr_hotwords);
                                        v16_4.getClass();
                                        if (!v2_3.isEmpty()) {
                                            v2_7 = p25.getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_count, new Object[] {Integer.valueOf(v2_3.size())}));
                                        } else {
                                            v2_7 = p25.getString(com.yunke.lib_common.R$string.not_set);
                                        }
                                        String v18_2 = v2_7;
                                        v18_2.getClass();
                                        String v17_2 = p25.getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_desc);
                                        v17_2.getClass();
                                        v10_4.add(new u34(v16_4, v17_2, v18_2, 1, 0));
                                        int v16_5 = p25.getString(com.yunke.lib_common.R$string.opening_interrupt_delay);
                                        v16_5.getClass();
                                        if (v4_9 != null) {
                                            v13_0 = v4_9.getOpeningDelayInterruptMs();
                                        }
                                        int v7_5;
                                        String v18_3 = com.yunke.aioutbound.view.main.model.ModelListViewModel.x(p25, (v13_0 / 1000));
                                        String v17_3 = p25.getString(com.yunke.lib_common.R$string.opening_interrupt_delay_desc);
                                        v17_3.getClass();
                                        v10_4.add(new u34(v16_5, v17_3, v18_3, 1, 0));
                                        u34 v2_14 = p25.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait);
                                        v2_14.getClass();
                                        if (v4_9 == null) {
                                            v7_5 = 0;
                                        } else {
                                            v7_5 = v4_9.getProactiveInquiryEnabled();
                                        }
                                        u34 v11_1 = p25.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc_twice_hangup);
                                        v11_1.getClass();
                                        v10_4.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v2_14, v11_1, v7_5));
                                        if ((v4_9 != null) && (v4_9.getProactiveInquiryEnabled() == 1)) {
                                            String v12_0 = p25.getString(com.yunke.lib_common.R$string.ask_proactively_and_wait_time);
                                            v12_0.getClass();
                                            String v14_0 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v4_9.getAskWaitingTime(), p25);
                                            String v13_2 = p25.getString(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc);
                                            v13_2.getClass();
                                            v10_4.add(new u34(v12_0, v13_2, v14_0, 1, 0));
                                        }
                                        u34 v2_21;
                                        String v12_1 = p25.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
                                        v12_1.getClass();
                                        if (v4_9 == null) {
                                            v2_21 = 0;
                                        } else {
                                            v2_21 = v4_9.getAutoHangupWaitSeconds();
                                        }
                                        int v7_6;
                                        String v14_1 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v2_21, p25);
                                        String v13_3 = p25.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
                                        v13_3.getClass();
                                        v10_4.add(new u34(v12_1, v13_3, v14_1, 1, 0));
                                        u34 v2_24 = p25.getString(com.yunke.lib_common.R$string.open_call_history_memory);
                                        v2_24.getClass();
                                        if (v4_9 == null) {
                                            v7_6 = 0;
                                        } else {
                                            v7_6 = v4_9.isOpenCallHistoryMemory();
                                        }
                                        String v8_2 = p25.getString(com.yunke.lib_common.R$string.open_call_history_memory_desc);
                                        v8_2.getClass();
                                        v10_4.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v2_24, v8_2, v7_6));
                                        if (v4_9 != null) {
                                            v6_2 = v4_9.getAiTransferHumanEnabled();
                                        }
                                        this.d(v10_4, p25, v6_2);
                                        v0_1 = v10_4;
                                    }
                                } else {
                                    u34 v0_2 = tm2.t(p26);
                                    if (v0_2 != null) {
                                        v7_1 = v0_2.getCallConfig();
                                    }
                                    u34 v0_4;
                                    u34 v11_6 = p25.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
                                    v11_6.getClass();
                                    if (v7_1 == 0) {
                                        v0_4 = 0;
                                    } else {
                                        v0_4 = v7_1.getAutoHangupWaitSeconds();
                                    }
                                    String v13_5 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v0_4, p25);
                                    String v12_2 = p25.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
                                    v12_2.getClass();
                                    u34 v10_7 = new u34(v11_6, v12_2, v13_5, 1, 0);
                                    String v12_3 = p25.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity);
                                    v12_3.getClass();
                                    if (v7_1 != 0) {
                                        v6_2 = v7_1.getAiVoiceSensitivityMs();
                                    }
                                    String v14_4 = com.yunke.aioutbound.view.main.model.ModelListViewModel.v(v6_2, p25);
                                    String v13_6 = p25.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc);
                                    v13_6.getClass();
                                    v0_1 = kotlin.collections.CollectionsKt.arrayListOf(new u34[] {v10_7, new u34(v12_3, v13_6, v14_4, 1, 0)}));
                                }
                            } else {
                                u34 v2_27;
                                u34 v2_26 = tm2.t(p26);
                                if (v2_26 == null) {
                                    v2_27 = 0;
                                } else {
                                    v2_27 = v2_26.getCallConfig();
                                }
                                String v8_4;
                                com.yunke.module_api.bean.CallConfigBean v4_12 = new java.util.ArrayList();
                                u34 v11_10 = p25.getString(com.yunke.lib_common.R$string.xiaotian_vad_threshold);
                                v11_10.getClass();
                                if (v2_27 == null) {
                                    v8_4 = 0;
                                } else {
                                    v8_4 = Float.valueOf(v2_27.getVoiceSensitivity());
                                }
                                String v8_8;
                                String v13_7 = String.valueOf(v8_4);
                                String v12_5 = p25.getString(com.yunke.lib_common.R$string.xiaotian_vad_threshold_remark);
                                v12_5.getClass();
                                v4_12.add(new u34(v11_10, v12_5, v13_7, 1, 0));
                                u34 v11_11 = p25.getString(com.yunke.lib_common.R$string.pre_audio_for_voice_detection);
                                v11_11.getClass();
                                if (v2_27 == null) {
                                    v8_8 = 0;
                                } else {
                                    v8_8 = v2_27.getLeadingFillMs();
                                }
                                String v8_11;
                                String v13_8 = com.yunke.aioutbound.view.main.model.ModelListViewModel.n(v8_8, p25);
                                String v12_6 = p25.getString(com.yunke.lib_common.R$string.xiaotian_vad_prefix_padding_remark);
                                v12_6.getClass();
                                v4_12.add(new u34(v11_11, v12_6, v13_8, 1, 0));
                                u34 v11_12 = p25.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity);
                                v11_12.getClass();
                                if (v2_27 == null) {
                                    v8_11 = 0;
                                } else {
                                    v8_11 = v2_27.getSilenceDetectMs();
                                }
                                String v13_9 = com.yunke.aioutbound.view.main.model.ModelListViewModel.n(v8_11, p25);
                                String v12_7 = p25.getString(com.yunke.lib_common.R$string.xiaotian_vad_silence_duration_remark);
                                v12_7.getClass();
                                v4_12.add(new u34(v11_12, v12_7, v13_9, 1, 0));
                                u34 v11_13 = p25.getString(com.yunke.lib_common.R$string.xiaotian_asr_language);
                                v11_13.getClass();
                                if (v2_27 != null) {
                                    v7_1 = v2_27.getAsrLanguage();
                                }
                                int v7_10;
                                String v13_10 = w43.c(p25, w43.i(v7_1));
                                String v12_8 = p25.getString(com.yunke.lib_common.R$string.xiaotian_asr_language_remark);
                                v12_8.getClass();
                                v4_12.add(new u34(v11_13, v12_8, v13_10, 1, 0));
                                u34 v11_14 = p25.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
                                v11_14.getClass();
                                if (v2_27 == null) {
                                    v7_10 = 0;
                                } else {
                                    v7_10 = v2_27.getAutoHangupWaitSeconds();
                                }
                                String v13_11 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v7_10, p25);
                                String v12_9 = p25.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
                                v12_9.getClass();
                                v4_12.add(new u34(v11_14, v12_9, v13_11, 1, 0));
                                if (v2_27 != null) {
                                    v6_2 = v2_27.getAiTransferHumanEnabled();
                                }
                                this.d(v4_12, p25, v6_2);
                                v0_1 = v4_12;
                            }
                        } else {
                            com.yunke.module_api.bean.CallConfigBean v4_14 = tm2.t(p26);
                            if (v4_14 != null) {
                                v7_1 = v4_14.getCallConfig();
                            }
                            u34 v10_19;
                            com.yunke.module_api.bean.CallConfigBean v4_16 = com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p26));
                            if (v7_1 == 0) {
                                v10_19 = 0;
                            } else {
                                v10_19 = v7_1.getOpeningDelayInterruptEnabled();
                            }
                            boolean v6_8;
                            int v15_19 = new java.util.ArrayList();
                            if (v10_19 == null) {
                                v6_8 = p25.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_off);
                            } else {
                                v6_8 = p25.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_on);
                            }
                            v6_8.getClass();
                            u34 v11_16 = p25.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt);
                            v11_16.getClass();
                            v15_19.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v11_16, v6_8, v10_19));
                            if (v10_19 != null) {
                                String v19_4 = p25.getString(com.yunke.lib_common.R$string.opening_interrupt_delay);
                                v19_4.getClass();
                                if (v7_1 != 0) {
                                    v13_0 = v7_1.getOpeningDelayInterruptMs();
                                }
                                int v21_1 = com.yunke.aioutbound.view.main.model.ModelListViewModel.x(p25, (v13_0 / 1000));
                                int v20_3 = p25.getString(com.yunke.lib_common.R$string.opening_interrupt_delay_desc);
                                v20_3.getClass();
                                v15_19.add(new u34(v19_4, v20_3, v21_1, 1, 0));
                            }
                            if (v4_16 == null) {
                                u34 v2_28 = tm2.K(p26);
                                String v17_4 = p25.getString(com.yunke.lib_common.R$string.xiaoou_asr_language);
                                v17_4.getClass();
                                String v19_5 = g55.d(p25, v2_28);
                                String v18_6 = p25.getString(com.yunke.lib_common.R$string.xiaoou_asr_language_remark);
                                v18_6.getClass();
                                v15_19.add(new u34(v17_4, v18_6, v19_5, 1, 0));
                            }
                            if (v4_16 == null) {
                                boolean v6_15;
                                u34 v2_32 = p25.getString(com.yunke.lib_common.R$string.is_open_communication_care_mode);
                                v2_32.getClass();
                                if (v7_1 == 0) {
                                    v6_15 = 0;
                                } else {
                                    v6_15 = v7_1.getCareModeEnabled();
                                }
                                u34 v10_21 = p25.getString(com.yunke.lib_common.R$string.communication_care_mode_desc);
                                v10_21.getClass();
                                v15_19.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v2_32, v10_21, v6_15));
                            }
                            boolean v6_16;
                            u34 v2_35 = p25.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait);
                            v2_35.getClass();
                            if (v7_1 == 0) {
                                v6_16 = 0;
                            } else {
                                v6_16 = v7_1.getProactiveInquiryEnabled();
                            }
                            u34 v10_23 = p25.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc);
                            v10_23.getClass();
                            v15_19.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v2_35, v10_23, v6_16));
                            if ((v7_1 != 0) && (v7_1.getProactiveInquiryEnabled() == 1)) {
                                String v17_5 = p25.getString(com.yunke.lib_common.R$string.ask_proactively_and_wait_time);
                                v17_5.getClass();
                                String v19_6 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v7_1.getAskWaitingTime(), p25);
                                String v18_7 = p25.getString(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc);
                                v18_7.getClass();
                                v15_19.add(new u34(v17_5, v18_7, v19_6, 1, 0));
                            }
                            u34 v2_43;
                            String v17_6 = p25.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
                            v17_6.getClass();
                            if (v7_1 == 0) {
                                v2_43 = 0;
                            } else {
                                v2_43 = v7_1.getAutoHangupWaitSeconds();
                            }
                            String v19_7 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v2_43, p25);
                            String v18_8 = p25.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
                            v18_8.getClass();
                            v15_19.add(new u34(v17_6, v18_8, v19_7, 1, 0));
                            if (v4_16 == null) {
                                u34 v2_47;
                                String v17_7 = p25.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity);
                                v17_7.getClass();
                                if (v7_1 == 0) {
                                    v2_47 = 0;
                                } else {
                                    v2_47 = v7_1.getAiVoiceSensitivityMs();
                                }
                                String v19_8 = com.yunke.aioutbound.view.main.model.ModelListViewModel.v(v2_47, p25);
                                String v18_9 = p25.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc);
                                v18_9.getClass();
                                v15_19.add(new u34(v17_7, v18_9, v19_8, 1, 0));
                            }
                            boolean v6_17;
                            if (v7_1 == 0) {
                                v6_17 = 0;
                            } else {
                                v6_17 = v7_1.getAiTransferHumanEnabled();
                            }
                            this.d(v15_19, p25, v6_17);
                            v0_1 = v15_19;
                        }
                    } else {
                        v0_1 = this.h(p26, p25);
                    }
                } else {
                    v0_1 = this.j(p25, p26, v4_10);
                }
            } else {
                v0_1 = this.i(p25, p26, v4_10);
            }
            if (v0_1 != v5_1) {
                v1_1 = v3_2;
                v5_2 = v1_1;
                v2_50 = v9_1;
                v3_0 = v0_1;
                v0_9 = v2_50;
            } else {
                return v5_1;
            }
        } else {
            if (v6_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v0_9 = ((u34) v4_10.L$6);
                v1_1 = ((ym2) v4_10.L$5);
                v2_50 = ((u34) v4_10.L$3);
                v5_2 = ((ym2) v4_10.L$1);
                kotlin.ResultKt.throwOnFailure(v3_0);
            }
        }
        v0_9.o(((java.util.List) v3_0));
        v1_1.e(v2_50);
        return v5_2;
    }

    public final java.util.ArrayList h(int p14, android.content.Context p15)
    {
        int v0_1;
        int v0_0 = tm2.t(p14);
        String v1_0 = 0;
        if (v0_0 == 0) {
            v0_1 = 0;
        } else {
            v0_1 = v0_0.getCallConfig();
        }
        u34 v7_6;
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        int v3_0 = tm2.F(p14);
        boolean v4_0 = com.yunke.module_api.bean.WorkModelEnum.Companion;
        String v5_6 = v4_0.isDouDouFamily(v3_0);
        boolean v4_1 = v4_0.isDouDou2(v3_0);
        boolean v6 = 0;
        if (v0_1 == 0) {
            v7_6 = 0;
        } else {
            v7_6 = v0_1.getOpeningDelayInterruptEnabled();
        }
        if (v5_6 != null) {
            String v8_5;
            if (v7_6 == null) {
                v8_5 = p15.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_off);
            } else {
                v8_5 = p15.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_on);
            }
            v8_5.getClass();
            String v9_8 = p15.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt);
            v9_8.getClass();
            v2_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v9_8, v8_5, v7_6));
        }
        if ((v5_6 == null) || (v7_6 != null)) {
            String v9_9;
            String v8_8 = p15.getString(com.yunke.lib_common.R$string.opening_interrupt_delay);
            v8_8.getClass();
            if (v0_1 == 0) {
                v9_9 = 0;
            } else {
                v9_9 = v0_1.getOpeningDelayInterruptMs();
            }
            String v10_5 = com.yunke.aioutbound.view.main.model.ModelListViewModel.x(p15, (v9_9 / 1000));
            String v9_11 = p15.getString(com.yunke.lib_common.R$string.opening_interrupt_delay_desc);
            v9_11.getClass();
            v2_1.add(new u34(v8_8, v9_11, v10_5, 1, 0));
        }
        String v5_9;
        if (v0_1 == 0) {
            v5_9 = 0;
        } else {
            v5_9 = v0_1.getAiTransferHumanEnabled();
        }
        this.d(v2_1, p15, v5_9);
        if (v4_1) {
            String v5_1;
            String v8_9 = p15.getString(com.yunke.lib_common.R$string.backchannel);
            v8_9.getClass();
            if (tm2.i(p14).getListenResponseEnabled()) {
                String v5_13 = sk.d(p14, p15);
                u34 v7_16 = v5_13.a.ordinal();
                if (v7_16 == null) {
                    u34 v7_18 = p15.getString(com.yunke.lib_common.R$string.backchannel_state_on);
                    String v5_14 = v5_13.a();
                    String v9_13 = new StringBuilder();
                    v9_13.append(v7_18);
                    v9_13.append(" · ");
                    v9_13.append(v5_14);
                    v5_1 = v9_13.toString();
                } else {
                    if (v7_16 == 1) {
                        v5_1 = p15.getString(com.yunke.lib_common.R$string.backchannel_source_generating);
                        v5_1.getClass();
                    } else {
                        if (v7_16 == 2) {
                            v5_1 = p15.getString(com.yunke.lib_common.R$string.backchannel_source_missing);
                            v5_1.getClass();
                        } else {
                            if (v7_16 != 3) {
                                wq1.q();
                                return 0;
                            } else {
                                v5_1 = v5_13.e;
                                if (v5_1 == null) {
                                    v5_1 = "";
                                }
                            }
                        }
                    }
                }
            } else {
                v5_1 = p15.getString(com.yunke.lib_common.R$string.backchannel_state_off);
                v5_1.getClass();
            }
            String v10_0 = v5_1;
            String v9_2 = p15.getString(com.yunke.lib_common.R$string.backchannel_switch_desc);
            v9_2.getClass();
            v2_1.add(new u34(v8_9, v9_2, v10_0, 1, 0));
            u34 v7_3 = tm2.i(p14).getDoubaoDialect();
            z81.a.getClass();
            String v5_5 = b3.k(v7_3);
            String v14_1 = tm2.t(p14);
            if (v14_1 != null) {
                String v14_2 = v14_1.getVoiceConfig();
                if (v14_2 != null) {
                    String v14_3 = v14_2.getByWorkModel(v3_0);
                    if (v14_3 != null) {
                        v1_0 = v14_3.getVoiceId();
                    }
                }
            }
            if ((v1_0 != null) && ((v1_0.length() != 0) && (z81.b.contains(v1_0)))) {
                String v8_0 = p15.getString(com.yunke.lib_common.R$string.doubao_dialect);
                v8_0.getClass();
                String v10_1 = v5_5.a(p15);
                String v9_3 = p15.getString(com.yunke.lib_common.R$string.doubao_dialect_remark);
                v9_3.getClass();
                v2_1.add(new u34(v8_0, v9_3, v10_1, 1, 0));
            }
        }
        String v14_9;
        if (!v4_1) {
            v14_9 = com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc;
        } else {
            v14_9 = com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc_twice_hangup;
        }
        int v3_1;
        String v14_10 = p15.getString(v14_9);
        v14_10.getClass();
        String v1_2 = p15.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait);
        v1_2.getClass();
        if (v0_1 == 0) {
            v3_1 = 0;
        } else {
            v3_1 = v0_1.getProactiveInquiryEnabled();
        }
        v2_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v1_2, v14_10, v3_1));
        if ((v0_1 != 0) && (v0_1.getProactiveInquiryEnabled() == 1)) {
            String v8_1 = p15.getString(com.yunke.lib_common.R$string.ask_proactively_and_wait_time);
            v8_1.getClass();
            String v10_2 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v0_1.getAskWaitingTime(), p15);
            String v9_4 = p15.getString(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc);
            v9_4.getClass();
            v2_1.add(new u34(v8_1, v9_4, v10_2, 1, 0));
        }
        String v14_13;
        u34 v13_5 = p15.getString(com.yunke.lib_common.R$string.is_open_communication_care_mode);
        v13_5.getClass();
        if (v0_1 == 0) {
            v14_13 = 0;
        } else {
            v14_13 = v0_1.getCareModeEnabled();
        }
        u34 v13_8;
        String v1_4 = p15.getString(com.yunke.lib_common.R$string.communication_care_mode_desc);
        v1_4.getClass();
        v2_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v13_5, v1_4, v14_13));
        String v8_2 = p15.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
        v8_2.getClass();
        if (v0_1 == 0) {
            v13_8 = 0;
        } else {
            v13_8 = v0_1.getAutoHangupWaitSeconds();
        }
        u34 v13_11;
        String v10_3 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v13_8, p15);
        String v9_5 = p15.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
        v9_5.getClass();
        v2_1.add(new u34(v8_2, v9_5, v10_3, 1, 0));
        String v8_4 = p15.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity);
        v8_4.getClass();
        if (v0_1 == 0) {
            v13_11 = 0;
        } else {
            v13_11 = v0_1.getAiVoiceSensitivityMs();
        }
        String v10_4 = com.yunke.aioutbound.view.main.model.ModelListViewModel.v(v13_11, p15);
        String v9_6 = p15.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc);
        v9_6.getClass();
        v2_1.add(new u34(v8_4, v9_6, v10_4, 1, 0));
        u34 v13_14 = p15.getString(com.yunke.lib_common.R$string.open_call_history_memory);
        v13_14.getClass();
        if (v0_1 != 0) {
            v6 = v0_1.isOpenCallHistoryMemory();
        }
        String v14_15 = p15.getString(com.yunke.lib_common.R$string.open_call_history_memory_desc);
        v14_15.getClass();
        v2_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v13_14, v14_15, v6));
        return v2_1;
    }

    public final Object i(android.content.Context p20, int p21, kotlin.coroutines.jvm.internal.ContinuationImpl p22)
    {
        String v3_5;
        u34 v0_0 = this;
        String v1_0 = p20;
        if (!(p22 instanceof com.yunke.aioutbound.view.main.model.e)) {
            v3_5 = new com.yunke.aioutbound.view.main.model.e(this, p22);
        } else {
            v3_5 = ((com.yunke.aioutbound.view.main.model.e) p22);
            java.util.ArrayList v4_2 = ((com.yunke.aioutbound.view.main.model.e) p22).label;
            if ((v4_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.e) p22).label = (v4_2 - -2147483648);
            }
        }
        String v3_3;
        String v6_0;
        u34 v12_1;
        java.util.ArrayList v4_3;
        java.util.ArrayList v10_1;
        java.util.ArrayList v11_1;
        String v13_1;
        int v2_0;
        int v5_0;
        int v2_1 = v3_5.result;
        java.util.ArrayList v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_1 = v3_5.label;
        String v6_1 = 0;
        int v8 = 1;
        int v9 = 0;
        if (v5_1 == 0) {
            kotlin.ResultKt.throwOnFailure(v2_1);
            v13_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_type", "glm-4.5-air");
            int v2_9 = tm2.t(p21);
            if (v2_9 != 0) {
                v6_1 = v2_9.getCallConfig();
            }
            if (v6_1 == null) {
                v2_0 = 0;
            } else {
                v2_0 = v6_1.getAutoHangupAfterOpening();
            }
            if (v6_1 == null) {
                v5_0 = 0;
            } else {
                v5_0 = v6_1.getNoResponseAutoHangup();
            }
            u34 v12_4;
            v10_1 = new java.util.ArrayList();
            java.util.ArrayList v11_3 = p20.getString(com.yunke.lib_common.R$string.is_open_listen_friendly_script);
            v11_3.getClass();
            if (v6_1 == null) {
                v12_4 = 1;
            } else {
                v12_4 = v6_1.getFriendlyListen();
            }
            v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v11_3, "", v12_4));
            if ((v6_1 == null) || (v6_1.getFriendlyListen() != 1)) {
                v11_1 = v10_1;
            } else {
                java.util.ArrayList v11_7 = p20.getString(com.yunke.lib_common.R$string.listen_friendly_script);
                v11_7.getClass();
                v3_5.L$0 = p20;
                v3_5.L$1 = v13_1;
                v3_5.L$2 = v6_1;
                v3_5.L$3 = v10_1;
                v3_5.L$4 = v10_1;
                v3_5.L$5 = v11_7;
                v3_5.L$6 = this;
                v3_5.L$7 = v10_1;
                v3_5.I$0 = p21;
                v3_5.I$1 = v2_0;
                v3_5.I$2 = v5_0;
                v3_5.I$3 = 0;
                v3_5.label = 1;
                v3_3 = com.yunke.aioutbound.view.main.model.ModelListViewModel.s(p20);
                if (v3_3 != v4_1) {
                    v12_1 = v6_1;
                    v4_3 = v10_1;
                    v6_0 = v11_7;
                    v11_1 = v4_3;
                    String v3_4 = ((String) v3_3);
                    String v14_1 = v1_0.getString(com.yunke.lib_common.R$string.listen_friendly_script_tips);
                    v14_1.getClass();
                    v0_0.getClass();
                    v4_3.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v6_0, v3_4, v14_1));
                    v6_1 = v12_1;
                } else {
                    return v4_1;
                }
            }
        } else {
            if (v5_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                u34 v0_30 = v3_5.I$2;
                String v1_2 = v3_5.I$1;
                v4_3 = ((java.util.ArrayList) v3_5.L$7);
                int v5_5 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) v3_5.L$6);
                v6_0 = ((String) v3_5.L$5);
                v10_1 = ((java.util.ArrayList) v3_5.L$4);
                v11_1 = ((java.util.ArrayList) v3_5.L$3);
                v12_1 = ((com.yunke.module_api.bean.CallConfigBean) v3_5.L$2);
                v13_1 = ((String) v3_5.L$1);
                String v3_2 = ((android.content.Context) v3_5.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v5_0 = v0_30;
                v0_0 = v5_5;
                v2_0 = v1_2;
                v1_0 = v3_2;
                v3_3 = v2_1;
            }
        }
        String v3_6;
        u34 v0_3 = v1_0.getString(com.yunke.lib_common.R$string.is_open_ai_dialogue);
        v0_3.getClass();
        if (v6_1 == null) {
            v3_6 = 0;
        } else {
            v3_6 = v6_1.getAiMatchScriptEnabled();
        }
        v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_3, "", v3_6));
        if ((v6_1 != null) && (v6_1.getAiMatchScriptEnabled() == 1)) {
            u34 v0_7 = v1_0.getString(com.yunke.lib_common.R$string.ai_matching_model_selection);
            v0_7.getClass();
            String v3_7 = v6_1.getAiMatchModel();
            if (v3_7 != null) {
                v13_1 = v3_7;
            }
            v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v0_7, v13_1, ""));
        }
        String v3_8;
        u34 v0_10 = v1_0.getString(com.yunke.lib_common.R$string.hang_up_after_playing);
        v0_10.getClass();
        if (v2_0 == 0) {
            v3_8 = 0;
        } else {
            v3_8 = 1;
        }
        v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_10, "", v3_8));
        if (v2_0 == 0) {
            int v2_2;
            u34 v0_13 = v1_0.getString(com.yunke.lib_common.R$string.manual_after_opening_script);
            v0_13.getClass();
            if (v6_1 == null) {
                v2_2 = 0;
            } else {
                v2_2 = v6_1.getTransferHumanAfterOpening();
            }
            v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_13, "", v2_2));
        }
        int v2_3;
        String v13_2 = v1_0.getString(com.yunke.lib_common.R$string.opening_interrupt_delay);
        v13_2.getClass();
        if (v6_1 == null) {
            v2_3 = 0;
        } else {
            v2_3 = v6_1.getOpeningDelayInterruptMs();
        }
        int v2_6;
        String v15 = com.yunke.aioutbound.view.main.model.ModelListViewModel.x(v1_0, (v2_3 / 1000));
        String v14_3 = v1_0.getString(com.yunke.lib_common.R$string.opening_interrupt_delay_desc);
        v14_3.getClass();
        v10_1.add(new u34(v13_2, v14_3, v15, 1, 0));
        u34 v0_18 = v1_0.getString(com.yunke.lib_common.R$string.switch_to_manual_answering_after_default_reply_script);
        v0_18.getClass();
        if (v6_1 == null) {
            v2_6 = 0;
        } else {
            v2_6 = v6_1.getTransferHumanAfterDefaultReply();
        }
        v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_18, "", v2_6));
        u34 v0_21 = v1_0.getString(com.yunke.lib_common.R$string.customer_hung_up_after_the_timeout_due_to_no_feedback);
        v0_21.getClass();
        if (v5_0 == 0) {
            v8 = 0;
        }
        v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_21, "", v8));
        if (v5_0 == 0) {
            int v2_7;
            u34 v0_24 = v1_0.getString(com.yunke.lib_common.R$string.customer_feedback_timeout_switch_to_manual_answering);
            v0_24.getClass();
            if (v6_1 == null) {
                v2_7 = 0;
            } else {
                v2_7 = v6_1.getNoResponseTransferHuman();
            }
            v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v0_24, "", v2_7));
        }
        u34 v0_27 = v1_0.getString(com.yunke.lib_common.R$string.timeout_duration);
        v0_27.getClass();
        if (v6_1 != null) {
            v9 = v6_1.getNoResponseTimeoutSeconds();
        }
        v10_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v0_27, com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v9, v1_0), ""));
        return v11_1;
    }

    public final Object j(android.content.Context p12, int p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        android.content.Context v0_2;
        if (!(p14 instanceof com.yunke.aioutbound.view.main.model.f)) {
            v0_2 = new com.yunke.aioutbound.view.main.model.f(this, p14);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.main.model.f) p14);
            java.util.ArrayList v1_2 = ((com.yunke.aioutbound.view.main.model.f) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.f) p14).label = (v1_2 - -2147483648);
            }
        }
        String v14_1;
        java.util.ArrayList v2_5;
        android.content.Context v0_3;
        String v13_2;
        java.util.ArrayList v11_3;
        int v12_2;
        java.util.ArrayList v1_3;
        String v14_2 = v0_2.result;
        java.util.ArrayList v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v2_0 = v0_2.label;
        com.yunke.module_api.bean.CallConfigBean v3_0 = 0;
        int v4 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v14_2);
            String v14_3 = tm2.t(p13);
            if (v14_3 != null) {
                v3_0 = v14_3.getCallConfig();
            }
            v04 v6_1;
            v14_1 = new java.util.ArrayList();
            java.util.ArrayList v2_2 = p12.getString(com.yunke.lib_common.R$string.is_open_listen_friendly_script);
            v2_2.getClass();
            if (v3_0 == null) {
                v6_1 = 1;
            } else {
                v6_1 = v3_0.getFriendlyListen();
            }
            String v7_2 = p12.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
            v7_2.getClass();
            v14_1.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.D(v2_2, v7_2, v6_1));
            if ((v3_0 == null) || (v3_0.getFriendlyListen() != 1)) {
                v2_5 = v14_1;
            } else {
                java.util.ArrayList v2_8 = p12.getString(com.yunke.lib_common.R$string.listen_friendly_script);
                v2_8.getClass();
                v0_2.L$0 = p12;
                v0_2.L$1 = v3_0;
                v0_2.L$2 = v14_1;
                v0_2.L$3 = v14_1;
                v0_2.L$4 = v2_8;
                v0_2.L$5 = this;
                v0_2.L$6 = v14_1;
                v0_2.I$0 = p13;
                v0_2.I$1 = 0;
                v0_2.label = 1;
                String v13_1 = com.yunke.aioutbound.view.main.model.ModelListViewModel.s(p12);
                if (v13_1 != v1_1) {
                    v0_3 = p12;
                    v1_3 = v14_1;
                    v12_2 = this;
                    v14_2 = v13_1;
                    v11_3 = v1_3;
                    v13_2 = v2_8;
                    v2_5 = v11_3;
                    String v14_5 = ((String) v14_2);
                    u34 v5_4 = v0_3.getString(com.yunke.lib_common.R$string.listen_friendly_script_tips);
                    v5_4.getClass();
                    v12_2.getClass();
                    v11_3.add(com.yunke.aioutbound.view.main.model.ModelListViewModel.r(v13_2, v14_5, v5_4));
                    p12 = v0_3;
                    v14_1 = v1_3;
                } else {
                    return v1_1;
                }
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v11_3 = ((java.util.ArrayList) v0_2.L$6);
                v12_2 = ((com.yunke.aioutbound.view.main.model.ModelListViewModel) v0_2.L$5);
                v13_2 = ((String) v0_2.L$4);
                v1_3 = ((java.util.ArrayList) v0_2.L$3);
                v2_5 = ((java.util.ArrayList) v0_2.L$2);
                v3_0 = ((com.yunke.module_api.bean.CallConfigBean) v0_2.L$1);
                v0_3 = ((android.content.Context) v0_2.L$0);
                kotlin.ResultKt.throwOnFailure(v14_2);
            }
        }
        v04 v6_0 = p12.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up);
        v6_0.getClass();
        if (v3_0 != null) {
            v4 = v3_0.getAutoHangupWaitSeconds();
        }
        String v8 = com.yunke.aioutbound.view.main.model.ModelListViewModel.w(v4, p12);
        String v7_0 = p12.getString(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc);
        v7_0.getClass();
        v14_1.add(new u34(v6_0, v7_0, v8, 1, 0));
        return v2_5;
    }

    public final com.yunke.module_api.bean.ModelConfigBean k()
    {
        int v0_1 = this.c;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.fillMissingConfigs();
        }
    }

    public final Object l(kotlin.coroutines.jvm.internal.ContinuationImpl p12)
    {
        boolean v0_7;
        if (!(p12 instanceof com.yunke.aioutbound.view.main.model.g)) {
            v0_7 = new com.yunke.aioutbound.view.main.model.g(this, p12);
        } else {
            v0_7 = ((com.yunke.aioutbound.view.main.model.g) p12);
            String v1_3 = ((com.yunke.aioutbound.view.main.model.g) p12).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.g) p12).label = (v1_3 - -2147483648);
            }
        }
        String v12_5 = v0_7.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean v2_2 = v0_7.label;
        try {
            if (!v2_2) {
                kotlin.ResultKt.throwOnFailure(v12_5);
                String v12_12 = a75.f(com.yunke.lib_call.CallApp.INSTANCE.getContext());
                if (v12_12.length() == 0) {
                    v12_12 = x6.g();
                    v12_12.getClass();
                }
                int v5_11 = x6.g();
                v5_11.getClass();
                v0_7.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v12_12);
                v0_7.label = 1;
                v12_5 = qe.a.u(v12_12, v5_11, v0_7);
                if (v12_5 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_2 != 1) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    kotlin.ResultKt.throwOnFailure(v12_5);
                }
            }
        } catch (boolean v0_3) {
            String v12_7 = v0_3;
            kotlin.Pair v11_1 = this.getTAG();
            v11_1.getClass();
            String v12_8 = v12_7.getMessage();
            boolean v0_5 = new StringBuilder("fetchBaiRongSettings ");
            v0_5.append(v12_8);
            com.yunke.lib_common.util.LogUtil.e(v11_1, v0_5.toString());
            return kotlin.TuplesKt.to(0, 0);
        }
        String v12_13 = ((com.yunke.lib_http.bean.ResultBean) v12_5);
        if (!v12_13.getSuccess()) {
            return kotlin.TuplesKt.to(0, 0);
        } else {
            String v1_9;
            String v12_15 = ((com.yunke.module_api.bean.BaiRongAgentListBean) v12_13.getData());
            boolean v0_2 = 0;
            if (v12_15 == null) {
                v1_9 = 0;
            } else {
                String v1_4 = v12_15.getOutbound();
                if (v1_4 == null) {
                } else {
                    String v1_5 = ((Iterable) v1_4);
                    boolean v2_7 = new java.util.ArrayList();
                    String v1_6 = v1_5.iterator();
                    while (v1_6.hasNext()) {
                        int v3_4 = v1_6.next();
                        if (((com.yunke.module_api.bean.BaiRongAgentBean) v3_4).isBand()) {
                            v2_7.add(v3_4);
                        }
                    }
                    String v1_8 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_7));
                    int v3_9 = v2_7.size();
                    int v5_7 = 0;
                    while (v5_7 < v3_9) {
                        String v6_1 = v2_7.get(v5_7);
                        v5_7++;
                        v1_8.add(((com.yunke.module_api.bean.BaiRongAgentBean) v6_1).getAgentName());
                    }
                    int v5_12;
                    if (v1_8.isEmpty()) {
                        v5_12 = 0;
                    } else {
                        v5_12 = v1_8;
                    }
                    if (v5_12 == 0) {
                    } else {
                        v1_9 = kotlin.collections.CollectionsKt.o(v5_12, "、", 0, 0, 0, 62);
                    }
                }
            }
            String v12_6;
            if (v12_15 == null) {
                v12_6 = 0;
            } else {
                String v12_16 = v12_15.getInbound();
                if (v12_16 == null) {
                } else {
                    String v12_1 = ((Iterable) v12_16);
                    boolean v2_1 = new java.util.ArrayList();
                    String v12_2 = v12_1.iterator();
                    while (v12_2.hasNext()) {
                        int v3_3 = v12_2.next();
                        if (((com.yunke.module_api.bean.BaiRongAgentBean) v3_3).isBand()) {
                            v2_1.add(v3_3);
                        }
                    }
                    String v12_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_1));
                    int v3_2 = v2_1.size();
                    while (v0_2 < v3_2) {
                        int v5_1 = v2_1.get(v0_2);
                        v0_2++;
                        v12_4.add(((com.yunke.module_api.bean.BaiRongAgentBean) v5_1).getAgentName());
                    }
                    int v5_0;
                    if (v12_4.isEmpty()) {
                        v5_0 = 0;
                    } else {
                        v5_0 = v12_4;
                    }
                    if (v5_0 == 0) {
                    } else {
                        v12_6 = kotlin.collections.CollectionsKt.o(v5_0, "、", 0, 0, 0, 62);
                    }
                }
            }
            this = kotlin.TuplesKt.to(v1_9, v12_6);
            return this;
        }
    }

    public final void loadData(android.content.Context p8)
    {
        p8.getClass();
        super.loadData(p8);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new mn2(this, p8, this.b, 0), 2, 0);
        return;
    }

    public final void m(android.content.Context p9, int p10, boolean p11)
    {
        p9.getClass();
        this.setContext(p9);
        this.b = p10;
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new nn2(p11, this, p10, p9, 0), 2, 0);
        return;
    }

    public final void o(kotlin.jvm.functions.Function1 p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, ((com.yunke.module_api.bean.CallConfigBean) p22.invoke(v1_0.getCallConfig())), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131007, 0);
            return;
        } else {
            return;
        }
    }

    public final void p(kotlin.jvm.functions.Function1 p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            com.yunke.module_api.bean.ModelConfigBean v0_0 = v1_0.getVoiceConfig().getByWorkModel(v1_0.getWorkModel());
            if (v0_0 == null) {
                v0_0 = new com.yunke.module_api.bean.VoiceConfigBean(0, "", "", 0, 0, 0, 0, 0, 128, 0);
            }
            com.yunke.module_api.bean.VoiceConfigTypeBean v7_2 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v1_0.getVoiceConfig(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v7_2.setByWorkModel(v1_0.getWorkModel(), ((com.yunke.module_api.bean.VoiceConfigBean) p22.invoke(v0_0)));
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, v7_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0);
            return;
        } else {
            return;
        }
    }

    public final void q()
    {
        int v0_0 = this.c;
        if (v0_0 != 0) {
            tm2.E0(v0_0);
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new sn2(0, this, 0), 2, 0);
        return;
    }

    public final void t()
    {
        android.content.Context v0 = this.getContext();
        if (v0 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new on2(this, v0, 0), 2, 0);
            return;
        } else {
            return;
        }
    }

    public final void u()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new pn2(this, 0), 2, 0);
        return;
    }

    public final void y(boolean p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_1;
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            int v2_1 = v1_0.getDirectionConfig();
            v2_1.getClass();
            v1_1 = this;
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, 0, 0, 0, 0, 0, p22, 0, 0, 0, 0, 0, 0, 4063, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
        } else {
            v1_1 = this;
        }
        v1_1.q();
        v1_1.t();
        return;
    }

    public final void z(boolean p22)
    {
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_1;
        com.yunke.aioutbound.view.main.model.ModelListViewModel v1_0 = this.k();
        if (v1_0 != null) {
            int v2_1 = v1_0.getDirectionConfig();
            v2_1.getClass();
            v1_1 = this;
            this.c = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, p22, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4094, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
        } else {
            v1_1 = this;
        }
        v1_1.q();
        v1_1.u();
        v1_1.t();
        return;
    }
}
