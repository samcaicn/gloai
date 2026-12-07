package com.yunke.aioutbound.view.main.model;
public final class ModelSettingViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public int e;
    public String f;
    public com.yunke.module_api.bean.ModelConfigBean g;
    public java.util.List h;
    public java.util.List i;

    public ModelSettingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.f = "";
        this.h = kotlin.collections.CollectionsKt.emptyList();
        this.i = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.main.model.ModelSettingViewModel p22, io2 p23, int p24, kotlin.coroutines.jvm.internal.ContinuationImpl p25)
    {
        u34 v4_1;
        p22.getClass();
        if (!(p25 instanceof com.yunke.aioutbound.view.main.model.h)) {
            v4_1 = new com.yunke.aioutbound.view.main.model.h(p22, p25);
        } else {
            v4_1 = ((com.yunke.aioutbound.view.main.model.h) p25);
            String v5_70 = ((com.yunke.aioutbound.view.main.model.h) p25).label;
            if ((v5_70 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.h) p25).label = (v5_70 - -2147483648);
            }
        }
        java.util.ArrayList v3_0;
        u34 v10_0;
        Object v1_1;
        java.util.ArrayList v3_2 = v4_1.result;
        String v5_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v6_1 = v4_1.label;
        int v8_3 = 0;
        if (v6_1 == null) {
            kotlin.ResultKt.throwOnFailure(v3_2);
            u34 v11_2 = tm2.I(p24);
            v10_0 = new u34(v11_2, "", "", 1, 0);
            v10_0.m(ep3.ic_takeover_top_icon);
            java.util.ArrayList v3_5 = tm2.F(p24);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.LOCAL.getCode())) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_LI.getCode())) {
                    if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.DOU_DOU_2.getCode()))) {
                        String v6_2 = 0;
                        u34 v11_1 = "";
                        boolean v12_1 = 0;
                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_TIAN.getCode())) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v3_5, com.yunke.module_api.bean.WorkModelEnum.TAN_TAN.getCode())) {
                                        v3_0 = p22.g(p23);
                                        p22.p(v10_0, v3_0);
                                        return kotlin.Unit.INSTANCE;
                                    } else {
                                        Integer v2_0;
                                        Integer v2_65 = p22.g;
                                        if (v2_65 == null) {
                                            v2_0 = 0;
                                        } else {
                                            v2_0 = v2_65.getCallConfig();
                                        }
                                        String v14_1;
                                        v3_0 = new java.util.ArrayList();
                                        u34 v13_2 = kotlin.jvm.internal.Intrinsics.areEqual(tm2.B(p22.e), "plus");
                                        if (v13_2 == null) {
                                            v14_1 = com.yunke.lib_common.R$string.tantan_model_flash_name;
                                        } else {
                                            v14_1 = com.yunke.lib_common.R$string.tantan_model_plus_name;
                                        }
                                        u34 v13_3;
                                        if (v13_2 == null) {
                                            v13_3 = com.yunke.lib_common.R$string.tantan_model_flash_desc;
                                        } else {
                                            v13_3 = com.yunke.lib_common.R$string.tantan_model_plus_desc;
                                        }
                                        u34 v13_17;
                                        v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.tantan_model_selection))), ((String) p23.invoke(Integer.valueOf(v13_3))), ((String) p23.invoke(Integer.valueOf(v14_1))), 1, 0));
                                        v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.tantan_conversation_language))), ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.tantan_conversation_language_remark))), uh4.a(p22.getContext(), tm2.q(p22.e)), 1, 0));
                                        if (v2_0 == null) {
                                            v13_17 = 0;
                                        } else {
                                            v13_17 = v2_0.getHotwords();
                                        }
                                        int v17_4;
                                        u34 v13_18 = uh4.c(v13_17);
                                        String v15_5 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.tantan_asr_hotwords)));
                                        String v16_6 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.tantan_asr_hotwords_desc)));
                                        if (!v13_18.isEmpty()) {
                                            u34 v4_5 = p22.getContext();
                                            if (v4_5 != null) {
                                                v8_3 = v4_5.getString(com.yunke.lib_common.R$string.tantan_asr_hotwords_count, new Object[] {Integer.valueOf(v13_18.size())}));
                                            }
                                            if (v8_3 != 0) {
                                                v17_4 = v8_3;
                                            } else {
                                                v17_4 = v11_1;
                                            }
                                        } else {
                                            v11_1 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.not_set)));
                                        }
                                        v3_0.add(new u34(v15_5, v16_6, v17_4, 1, 0));
                                        String v16_8 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay)));
                                        int v17_6 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay_desc)));
                                        if (v2_0 != null) {
                                            v6_2 = v2_0.getOpeningDelayInterruptMs();
                                        }
                                        u34 v4_21;
                                        v3_0.add(new u34(v16_8, v17_6, p22.w((v6_2 / 1000)), 1, 0));
                                        int v17_8 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait)));
                                        int v18_7 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc_twice_hangup)));
                                        if (v2_0 == null) {
                                            v4_21 = 0;
                                        } else {
                                            v4_21 = v2_0.getProactiveInquiryEnabled();
                                        }
                                        v3_0.add(new u34(v17_8, v18_7, "", 0, Boolean.valueOf(v4_21)));
                                        if ((v2_0 != null) && (v2_0.getProactiveInquiryEnabled() == 1)) {
                                            v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ask_proactively_and_wait_time))), ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc))), p22.v(v2_0.getAskWaitingTime()), 1, 0));
                                        }
                                        String v7_2;
                                        String v5_6 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
                                        String v6_7 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
                                        if (v2_0 == null) {
                                            v7_2 = 0;
                                        } else {
                                            v7_2 = v2_0.getAutoHangupWaitSeconds();
                                        }
                                        u34 v4_39;
                                        v3_0.add(new u34(v5_6, v6_7, p22.v(v7_2), 1, 0));
                                        String v14_12 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.open_call_history_memory)));
                                        String v15_12 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.open_call_history_memory_desc)));
                                        if (v2_0 == null) {
                                            v4_39 = 0;
                                        } else {
                                            v4_39 = v2_0.isOpenCallHistoryMemory();
                                        }
                                        v3_0.add(new u34(v14_12, v15_12, "", 0, Boolean.valueOf(v4_39)));
                                        if (v2_0 != null) {
                                            v12_1 = v2_0.getAiTransferHumanEnabled();
                                        }
                                        v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_switch))), "", "", 0, Boolean.valueOf(v12_1)));
                                        if (!v12_1) {
                                            p22.p(v10_0, v3_0);
                                            return kotlin.Unit.INSTANCE;
                                        } else {
                                            v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                            v3_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                            p22.p(v10_0, v3_0);
                                            return kotlin.Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    Integer v2_20 = p22.g;
                                    if (v2_20 != null) {
                                        v8_3 = v2_20.getCallConfig();
                                    }
                                    String v5_11;
                                    java.util.ArrayList v3_9 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
                                    u34 v4_47 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
                                    if (v8_3 == 0) {
                                        v5_11 = 0;
                                    } else {
                                        v5_11 = v8_3.getAutoHangupWaitSeconds();
                                    }
                                    Integer v2_22 = new u34(v3_9, v4_47, p22.v(v5_11), 1, 0);
                                    String v14_16 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity)));
                                    String v15_15 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc)));
                                    if (v8_3 != 0) {
                                        v12_1 = v8_3.getAiVoiceSensitivityMs();
                                    }
                                    v3_0 = kotlin.collections.CollectionsKt.arrayListOf(new u34[] {v2_22, new u34(v14_16, v15_15, p22.u(v12_1), 1, 0)}));
                                    p22.p(v10_0, v3_0);
                                    return kotlin.Unit.INSTANCE;
                                }
                            } else {
                                Integer v2_24;
                                Integer v2_23 = p22.g;
                                if (v2_23 == null) {
                                    v2_24 = 0;
                                } else {
                                    v2_24 = v2_23.getCallConfig();
                                }
                                java.util.ArrayList v3_15;
                                if (v2_24 == null) {
                                    v3_15 = 0;
                                } else {
                                    v3_15 = v2_24.getAiTransferHumanEnabled();
                                }
                                u34 v4_54;
                                String v14_18 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_threshold)));
                                String v15_17 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_threshold_remark)));
                                if (v2_24 == null) {
                                    v4_54 = 0;
                                } else {
                                    v4_54 = Float.valueOf(v2_24.getVoiceSensitivity());
                                }
                                u34 v4_63;
                                u34 v13_29 = new u34(v14_18, v15_17, String.valueOf(v4_54), 1, 0);
                                String v15_19 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_prefix_padding)));
                                String v16_18 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_prefix_padding_remark)));
                                if (v2_24 == null) {
                                    v4_63 = 0;
                                } else {
                                    v4_63 = v2_24.getLeadingFillMs();
                                }
                                u34 v4_64;
                                String v5_13 = p22.getContext();
                                if (v5_13 == null) {
                                    v4_64 = 0;
                                } else {
                                    v4_64 = v5_13.getString(com.yunke.lib_common.R$string.milliseconds_format, new Object[] {String.valueOf(v4_63)}));
                                }
                                int v17_14;
                                if (v4_64 != null) {
                                    v17_14 = v4_64;
                                } else {
                                    v17_14 = "";
                                }
                                u34 v4_73;
                                new u34(v15_19, v16_18, v17_14, 1, 0);
                                String v16_20 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_silence_duration)));
                                int v17_16 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_vad_silence_duration_remark)));
                                if (v2_24 == null) {
                                    v4_73 = 0;
                                } else {
                                    v4_73 = v2_24.getSilenceDetectMs();
                                }
                                u34 v4_74;
                                String v5_14 = p22.getContext();
                                if (v5_14 == null) {
                                    v4_74 = 0;
                                } else {
                                    v4_74 = v5_14.getString(com.yunke.lib_common.R$string.milliseconds_format, new Object[] {String.valueOf(v4_73)}));
                                }
                                int v18_14;
                                if (v4_74 != null) {
                                    v18_14 = v4_74;
                                } else {
                                    v18_14 = "";
                                }
                                new u34(v16_20, v17_16, v18_14, 1, 0);
                                int v17_18 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_asr_language)));
                                int v18_16 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaotian_asr_language_remark)));
                                u34 v4_83 = p22.getContext();
                                if (v2_24 != null) {
                                    v8_3 = v2_24.getAsrLanguage();
                                }
                                new u34(v17_18, v18_16, w43.c(v4_83, w43.i(v8_3)), 1, 0);
                                String v5_17 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
                                String v6_20 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
                                if (v2_24 != null) {
                                    v12_1 = v2_24.getAutoHangupWaitSeconds();
                                }
                                new u34(v5_17, v6_20, p22.v(v12_1), 1, 0);
                                int v18_17 = new u34;
                                v18_17(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_switch))), "", "", 0, Boolean.valueOf(v3_15));
                                Integer v2_36 = kotlin.collections.CollectionsKt.arrayListOf(new u34[] {v13_29, v18_17}));
                                if (v3_15 != null) {
                                    v2_36.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                    v2_36.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                }
                                v3_0 = v2_36;
                                p22.p(v10_0, v3_0);
                                return kotlin.Unit.INSTANCE;
                            }
                        } else {
                            Integer v2_40;
                            Integer v2_39 = p22.g;
                            if (v2_39 == null) {
                                v2_40 = 0;
                            } else {
                                v2_40 = v2_39.getCallConfig();
                            }
                            java.util.ArrayList v3_27;
                            if (v2_40 == null) {
                                v3_27 = 0;
                            } else {
                                v3_27 = v2_40.getAiTransferHumanEnabled();
                            }
                            String v5_24;
                            u34 v4_95 = com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOu2(tm2.F(p22.e));
                            if (v2_40 == null) {
                                v5_24 = 0;
                            } else {
                                v5_24 = v2_40.getOpeningDelayInterruptEnabled();
                            }
                            String v14_25;
                            u34 v13_32 = new java.util.ArrayList();
                            if (v5_24 == null) {
                                v14_25 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_off)));
                            } else {
                                v14_25 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_on)));
                            }
                            v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt))), v14_25, "", 0, Boolean.valueOf(v5_24)));
                            if (v5_24 != null) {
                                int v17_22 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay)));
                                int v18_20 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay_desc)));
                                if (v2_40 != null) {
                                    v6_2 = v2_40.getOpeningDelayInterruptMs();
                                }
                                v13_32.add(new u34(v17_22, v18_20, p22.w((v6_2 / 1000)), 1, 0));
                            }
                            if (v4_95 == null) {
                                String v5_33 = tm2.K(p22.e);
                                String v6_24 = p22.getContext();
                                if (v6_24 != null) {
                                    v8_3 = g55.d(v6_24, v5_33);
                                }
                                int v17_23;
                                if (v8_3 != 0) {
                                    v17_23 = v8_3;
                                } else {
                                    v17_23 = "";
                                }
                                v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaoou_asr_language))), ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.xiaoou_asr_language_remark))), v17_23, 1, 0));
                            }
                            if (v4_95 == null) {
                                String v5_46;
                                String v16_30 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_communication_care_mode)));
                                int v17_25 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.communication_care_mode_desc)));
                                if (v2_40 == null) {
                                    v5_46 = 0;
                                } else {
                                    v5_46 = v2_40.getCareModeEnabled();
                                }
                                v13_32.add(new u34(v16_30, v17_25, "", 0, Boolean.valueOf(v5_46)));
                            }
                            String v5_53;
                            int v17_27 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait)));
                            int v18_24 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc)));
                            if (v2_40 == null) {
                                v5_53 = 0;
                            } else {
                                v5_53 = v2_40.getProactiveInquiryEnabled();
                            }
                            v13_32.add(new u34(v17_27, v18_24, "", 0, Boolean.valueOf(v5_53)));
                            if ((v2_40 != null) && (v2_40.getProactiveInquiryEnabled() == 1)) {
                                v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ask_proactively_and_wait_time))), ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc))), p22.v(v2_40.getAskWaitingTime()), 1, 0));
                            }
                            String v5_69;
                            String v16_36 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
                            int v17_30 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
                            if (v2_40 == null) {
                                v5_69 = 0;
                            } else {
                                v5_69 = v2_40.getAutoHangupWaitSeconds();
                            }
                            v13_32.add(new u34(v16_36, v17_30, p22.v(v5_69), 1, 0));
                            if (v4_95 == null) {
                                int v17_32 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity)));
                                int v18_28 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc)));
                                if (v2_40 != null) {
                                    v12_1 = v2_40.getAiVoiceSensitivityMs();
                                }
                                v13_32.add(new u34(v17_32, v18_28, p22.u(v12_1), 1, 0));
                            }
                            v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_switch))), "", "", 0, Boolean.valueOf(v3_27)));
                            if (v3_27 != null) {
                                v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                v13_32.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword))), "", ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                            }
                            v3_0 = v13_32;
                            p22.p(v10_0, v3_0);
                            return kotlin.Unit.INSTANCE;
                        }
                    } else {
                        v3_0 = p22.g(p23);
                        p22.p(v10_0, v3_0);
                        return kotlin.Unit.INSTANCE;
                    }
                } else {
                    v4_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p23);
                    v4_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_2);
                    v4_1.L$2 = v10_0;
                    v4_1.I$0 = p24;
                    v4_1.label = 2;
                    v3_2 = p22.i(p23, v4_1);
                    if (v3_2 != v5_1) {
                        v1_1 = v10_0;
                        v3_0 = ((java.util.ArrayList) v3_2);
                        v10_0 = v1_1;
                        p22.p(v10_0, v3_0);
                        return kotlin.Unit.INSTANCE;
                    }
                }
            } else {
                v4_1.L$0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(p23);
                v4_1.L$1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_2);
                v4_1.L$2 = v10_0;
                v4_1.I$0 = p24;
                v4_1.label = 1;
                v3_2 = p22.h(p23, v4_1);
                if (v3_2 != v5_1) {
                    v1_1 = v10_0;
                    v3_0 = ((java.util.ArrayList) v3_2);
                }
            }
            return v5_1;
        } else {
            if (v6_1 == 1) {
                v1_1 = ((u34) v4_1.L$2);
                Integer v2 = ((kotlin.jvm.functions.Function1) v4_1.L$0);
                kotlin.ResultKt.throwOnFailure(v3_2);
            } else {
                if (v6_1 != 2) {
                    br2.j("call to \'resume\' before \'invoke\' with coroutine");
                    return 0;
                } else {
                    v1_1 = ((u34) v4_1.L$2);
                    v2 = ((kotlin.jvm.functions.Function1) v4_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v3_2);
                }
            }
        }
        p22.p(v10_0, v3_0);
        return kotlin.Unit.INSTANCE;
    }

    public static final Object c(com.yunke.aioutbound.view.main.model.ModelSettingViewModel p22, io2 p23, kotlin.coroutines.jvm.internal.ContinuationImpl p24)
    {
        Object v3_1;
        boolean v1_0 = p23;
        p22.getClass();
        if (!(p24 instanceof com.yunke.aioutbound.view.main.model.i)) {
            v3_1 = new com.yunke.aioutbound.view.main.model.i(p22, p24);
        } else {
            v3_1 = ((com.yunke.aioutbound.view.main.model.i) p24);
            ho2 v4_36 = ((com.yunke.aioutbound.view.main.model.i) p24).label;
            if ((v4_36 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.i) p24).label = (v4_36 - -2147483648);
            }
        }
        u34 v8_1;
        java.util.ArrayList v5_10;
        java.util.ArrayList v10_0;
        ho2 v4_2;
        ho2 v2_6;
        u34 v9_1;
        String v11_20;
        ho2 v2_0 = v3_1.result;
        ho2 v4_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        java.util.ArrayList v5_6 = v3_1.label;
        Boolean v7 = 0;
        if (v5_6 == null) {
            ho2 v2_14;
            kotlin.ResultKt.throwOnFailure(v2_0);
            v9_1 = new u34(((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.recording_and_ambient_sound))), "", "", 1, 0);
            v9_1.m(ep3.ic_model_record_noisn);
            ho2 v2_11 = p22.g;
            if (v2_11 == null) {
                v2_14 = new com.yunke.module_api.bean.CommonConfigBean(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
            } else {
                v2_14 = v2_11.getCommonConfig();
                if (v2_14 == null) {
                }
            }
            java.util.ArrayList v5_20;
            java.util.ArrayList v5_19 = p22.getContext();
            if (v5_19 == null) {
                v5_20 = 0;
            } else {
                v5_20 = v5_19.getString(com.yunke.lib_common.R$string.noise_reduction_level_value, new Object[] {Integer.valueOf(v2_14.getNoiseReductionLevel())}));
            }
            v10_0 = new java.util.ArrayList();
            String v11_33 = com.yunke.lib_http.account.AccountManage.INSTANCE;
            if (!v11_33.isBluetoothMode()) {
                v10_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_record_external_sound))), "", "", 0, Boolean.valueOf(v2_14.getRecordExternalSound())));
            }
            if ((!s63.r()) && ((com.yunke.lib_common.util.AppUtil.getPhoneType() != com.yunke.lib_common.bean.PhoneBrandEnum.HUAWEI) || (v11_33.isNormalAppMode()))) {
                v10_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_ai_ambient_sound))), "", "", 0, Boolean.valueOf(v2_14.getAmbientSound())));
                if (v2_14.getAmbientSound()) {
                    v10_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_ambient_sound_type))), "", p22.f(tm2.f()), 1, 0));
                }
            }
            int v17_2;
            String v15_3 = ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.noise_reduction_level)));
            Object vtmp40 = p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.noise_reduction_level_remark));
            if (v5_20 != null) {
                v17_2 = v5_20;
            } else {
                v17_2 = "";
            }
            v10_0.add(new u34(v15_3, ((String) vtmp40), v17_2, 1, 0));
            v10_0.add(new u34(((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_unanswered_call_recording))), ((String) p23.invoke(Integer.valueOf(com.yunke.lib_common.R$string.recognize_unconnected_reason_remark))), "", 0, Boolean.valueOf(v2_14.getRecognizeUnconnectedReason())));
            v2_6 = new u34(((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_duration))), "", "", 1, 0);
            v2_6.m(ep3.ic_max_call_duration);
            java.util.ArrayList v5_8 = tm2.j0();
            if (v5_8.length() != 0) {
                v11_20 = ((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.setting_value_configured)));
            } else {
                v11_20 = ((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.not_set)));
            }
            if (kotlin.collections.CollectionsKt.toList(tm2.i).isEmpty()) {
                v3_1.L$0 = p23;
                v3_1.L$1 = v9_1;
                v3_1.L$2 = v10_0;
                v3_1.L$3 = v2_6;
                v3_1.L$4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v5_8);
                v3_1.L$5 = v11_20;
                v3_1.label = 1;
                if (tm2.a.G(v3_1) != v4_1) {
                    v4_2 = v2_6;
                    v8_1 = v9_1;
                    v5_10 = v10_0;
                    v2_6 = v4_2;
                    v10_0 = v5_10;
                    v9_1 = v8_1;
                } else {
                    return v4_1;
                }
            }
        } else {
            if (v5_6 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                boolean v1_2 = ((String) v3_1.L$5);
                v4_2 = ((u34) v3_1.L$3);
                v5_10 = ((java.util.ArrayList) v3_1.L$2);
                v8_1 = ((u34) v3_1.L$1);
                Object v3_4 = ((kotlin.jvm.functions.Function1) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                v11_20 = v1_2;
                v1_0 = v3_4;
            }
        }
        Object v3_13;
        String v14_7 = v11_20;
        Object v3_7 = ((Iterable) kotlin.collections.CollectionsKt.toList(tm2.i));
        if ((!(v3_7 instanceof java.util.Collection)) || (!((java.util.Collection) v3_7).isEmpty())) {
            Object v3_8 = v3_7.iterator();
            while (v3_8.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.WorkModelBean) v3_8.next()).getCode(), com.yunke.module_api.bean.WorkModelEnum.BAI_RONG.getCode())) {
                    Object v3_11 = v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_duration_desc));
                    ho2 v4_16 = v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_duration_bairong_note));
                    java.util.ArrayList v5_15 = new StringBuilder();
                    v5_15.append(v3_11);
                    v5_15.append("\n");
                    v5_15.append(v4_16);
                    v3_13 = v5_15.toString();
                }
            }
            v3_13 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_duration_desc)));
        }
        String v18_5;
        int v17_7 = v3_13;
        int v16_9 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_duration)));
        Object v3_22 = tm2.m0(Integer.valueOf(tm2.i0()));
        ho2 v4_17 = p22.getContext();
        if (v4_17 == null) {
            v18_5 = "";
        } else {
            Object v3_26 = v4_17.getString(com.yunke.lib_common.R$string.max_call_duration_minutes_format, new Object[] {Integer.valueOf((v3_22 / 60))}));
            if (v3_26 != null) {
                v18_5 = v3_26;
            }
        }
        Object v3_29 = kotlin.collections.CollectionsKt.listOf(new u34[] {new u34(v16_9, v17_7, v18_5, 1, 0), new u34(((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_hangup_script))), ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.max_call_hangup_script_desc))), v14_7, 1, 0)}));
        String v11_28 = new u34(((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.app_setting))), "", "", 1, 0);
        v11_28.m(ep3.ic_app_setting);
        boolean v13_12 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.enable_background_operation)));
        String v14_11 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.enable_background_operation_tip)));
        boolean v1_4 = p22.g;
        if (v1_4) {
            boolean v1_5 = v1_4.getCommonConfig();
            if (v1_5) {
                v7 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v1_5.getAppBackgroundEnabled());
            }
        }
        boolean v1_7 = kotlin.collections.CollectionsKt.listOf(new u34(v13_12, v14_11, "", 0, v7));
        p22.a.postValue(v10_0);
        p22.b.postValue(kotlin.collections.CollectionsKt.listOf(new ho2[] {new ho2(v9_1, v10_0), new ho2(v2_6, v3_29), new ho2(v11_28, v1_7)})));
        return kotlin.Unit.INSTANCE;
    }

    public static final kotlin.Unit d(com.yunke.aioutbound.view.main.model.ModelSettingViewModel p17, kotlin.jvm.functions.Function1 p18)
    {
        p17.getClass();
        u34 v1_0 = new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.mine_character_designpng))), "", "", 1, 0);
        v1_0.m(ep3.ic_takeover_top_icon);
        k9 v3_2 = new k9(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.not_set))), 24);
        com.yunke.module_api.bean.PersonaBean v2_5 = da3.a();
        java.util.ArrayList v4_3 = new java.util.ArrayList();
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.name))), "", ((String) v3_2.invoke(v2_5.getName())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.nick_name))), "", ((String) v3_2.invoke(v2_5.getNickname())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.wx_no))), "", ((String) v3_2.invoke(v2_5.getWechat())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.phone_number))), "", ((String) v3_2.invoke(v2_5.getCellphone())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.position))), "", ((String) v3_2.invoke(v2_5.getPosition())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.personal_skills))), "", ((String) v3_2.invoke(v2_5.getSkills())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.remark1))), "", ((String) v3_2.invoke(v2_5.getRemark1())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.remark2))), "", ((String) v3_2.invoke(v2_5.getRemark2())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.remark3))), "", ((String) v3_2.invoke(v2_5.getRemark3())), 1, 0));
        v4_3.add(new u34(((String) p18.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.remark4))), "", ((String) v3_2.invoke(v2_5.getRemark4())), 1, 0));
        p17.p(v1_0, v4_3);
        return kotlin.Unit.INSTANCE;
    }

    public static final Object e(com.yunke.aioutbound.view.main.model.ModelSettingViewModel p24, io2 p25, kotlin.coroutines.jvm.internal.ContinuationImpl p26)
    {
        java.util.ArrayList v3_1;
        u34 v1_0 = p25;
        p24.getClass();
        if (!(p26 instanceof com.yunke.aioutbound.view.main.model.k)) {
            v3_1 = new com.yunke.aioutbound.view.main.model.k(p24, p26);
        } else {
            v3_1 = ((com.yunke.aioutbound.view.main.model.k) p26);
            Object v4_6 = ((com.yunke.aioutbound.view.main.model.k) p26).label;
            if ((v4_6 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.k) p26).label = (v4_6 - -2147483648);
            }
        }
        u34 v7_1;
        Integer v2_0 = v3_1.result;
        Object v4_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_0 = v3_1.label;
        int v6_1 = 1;
        if (v5_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v2_0);
            v7_1 = new u34(((String) p25.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.personalized_config))), ((String) p25.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.personalized_config_desc))), "", 1, 0);
            v7_1.m(ep3.ic_call_ended_icon);
            v3_1.L$0 = p25;
            v3_1.L$1 = v7_1;
            v3_1.label = 1;
            if (p24.l(v3_1) == v4_5) {
                return v4_5;
            }
        } else {
            if (v5_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                u34 v1_4 = ((u34) v3_1.L$1);
                java.util.ArrayList v3_8 = ((kotlin.jvm.functions.Function1) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_0);
                ((kotlin.Result) v2_0).unbox-impl();
                v7_1 = v1_4;
                v1_0 = v3_8;
            }
        }
        java.util.List v8_5;
        Integer v2_16 = p24.g;
        java.util.ArrayList v3_10 = 0;
        if (v2_16 == null) {
            v8_5 = 0;
        } else {
            Integer v2_17 = v2_16.getIntentionTemplateId();
            if (v2_17 == null) {
            } else {
                v8_5 = v2_17.longValue();
            }
        }
        Integer v2_18 = p24.g;
        if (v2_18 != null) {
            Integer v2_19 = v2_18.getCustomTemplateId();
            if (v2_19 != null) {
                v3_10 = v2_19.longValue();
            }
        }
        Integer v2_22;
        Integer v2_20 = p24.g;
        if (v2_20 == null) {
            v2_22 = 0;
        } else {
            Integer v2_21 = v2_20.getPersonalizedConfig();
            if (v2_21 == null) {
            } else {
                v2_22 = v2_21.intValue();
            }
        }
        Integer v2_23;
        if (v2_22 != 1) {
            v2_23 = 0;
        } else {
            v2_23 = 1;
        }
        String v10_2;
        if (p24.e != com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()) {
            v10_2 = ((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_personalized_config_outbound_desc)));
        } else {
            v10_2 = ((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_personalized_config_inbound_desc)));
        }
        int v9_1;
        String v13 = v10_2;
        String v10_9 = ((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.please_select_config)));
        java.util.List v8_1 = com.yunke.aioutbound.view.main.model.ModelSettingViewModel.s(p24.h, Long.valueOf(v8_5));
        if (v8_1.length() != 0) {
            v9_1 = 0;
        } else {
            v9_1 = 1;
        }
        String v17;
        if (v9_1 == 0) {
            v17 = v8_1;
        } else {
            v17 = v10_9;
        }
        java.util.ArrayList v3_3 = com.yunke.aioutbound.view.main.model.ModelSettingViewModel.s(p24.i, Long.valueOf(v3_10));
        if (v3_3.length() != 0) {
            v6_1 = 0;
        }
        String v21;
        if (v6_1 == 0) {
            v21 = v3_3;
        } else {
            v21 = v10_9;
        }
        java.util.ArrayList v3_5 = new java.util.ArrayList();
        v3_5.add(new u34(((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_personalized_config))), v13, "", 0, Boolean.valueOf(v2_23)));
        if (v2_23 != null) {
            v3_5.add(new u34(((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.personalized_intention_config))), "", v17, 1, 0));
            v3_5.add(new u34(((String) v1_0.invoke(Integer.valueOf(com.yunke.lib_common.R$string.business_field_config))), "", v21, 1, 0));
        }
        p24.p(v7_1, v3_5);
        return kotlin.Unit.INSTANCE;
    }

    public static String s(java.util.List p7, Long p8)
    {
        if (p8.longValue() > 0) {
            String v7_3 = ((Iterable) p7).iterator();
            do {
                com.yunke.module_api.bean.TagTemplateBean v0_1;
                String v1 = 0;
                if (!v7_3.hasNext()) {
                    v0_1 = 0;
                    break;
                } else {
                    v0_1 = v7_3.next();
                    long v2_2 = ((com.yunke.module_api.bean.TagTemplateBean) v0_1).getId();
                    long v3 = p8.longValue();
                }
            } while((v2_2 == 0) || (v2_2.longValue() != v3));
            com.yunke.module_api.bean.TagTemplateBean v0_2 = ((com.yunke.module_api.bean.TagTemplateBean) v0_1);
            if (v0_2 != null) {
                v1 = v0_2.getName();
            }
            if (v1 != null) {
                return v1;
            }
        }
        return "";
    }

    public final String f(String p2)
    {
        p2.getClass();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "callcenter")) {
            String v1_4 = this.getContext();
            if (v1_4 != null) {
                String v1_1 = v1_4.getString(com.yunke.lib_common.R$string.ai_ambient_sound_office);
                if (v1_1 != null) {
                    return v1_1;
                }
            }
            return "";
        } else {
            String v1_2 = this.getContext();
            if (v1_2 != null) {
                String v1_3 = v1_2.getString(com.yunke.lib_common.R$string.ai_ambient_sound_callcenter);
                if (v1_3 != null) {
                    return v1_3;
                }
            }
            return "";
        }
    }

    public final java.util.ArrayList g(kotlin.jvm.functions.Function1 p22)
    {
        int v2_1;
        int v2_0 = this.g;
        String v3_0 = 0;
        if (v2_0 == 0) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.getCallConfig();
        }
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        Object v5_0 = com.yunke.module_api.bean.WorkModelEnum.Companion;
        if (v5_0.isDouDou2(tm2.F(this.e))) {
            String v11_25;
            u34 v9_19 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.backchannel)));
            String v10_11 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.backchannel_switch_desc)));
            boolean v6_10 = this.getContext();
            if (v6_10) {
                boolean v6_13;
                if (tm2.i(this.e).getListenResponseEnabled()) {
                    String v11_20 = sk.d(this.e, v6_10);
                    String v12_17 = v11_20.a.ordinal();
                    if (v12_17 == null) {
                        boolean v6_11 = v6_10.getString(com.yunke.lib_common.R$string.backchannel_state_on);
                        String v11_21 = v11_20.a();
                        String v12_20 = new StringBuilder();
                        v12_20.append(v6_11);
                        v12_20.append(" · ");
                        v12_20.append(v11_21);
                        v6_13 = v12_20.toString();
                    } else {
                        if (v12_17 == 1) {
                            v6_13 = v6_10.getString(com.yunke.lib_common.R$string.backchannel_source_generating);
                            v6_13.getClass();
                        } else {
                            if (v12_17 == 2) {
                                v6_13 = v6_10.getString(com.yunke.lib_common.R$string.backchannel_source_missing);
                                v6_13.getClass();
                            } else {
                                if (v12_17 != 3) {
                                    wq1.q();
                                    return 0;
                                } else {
                                    v6_13 = v11_20.e;
                                    if (!v6_13) {
                                        v11_25 = "";
                                        v4_1.add(new u34(v9_19, v10_11, v11_25, 1, 0));
                                        boolean v6_15 = this.getContext();
                                        u34 v9_31 = tm2.i(this.e).getDoubaoDialect();
                                        z81.a.getClass();
                                        u34 v8_0 = b3.k(v9_31);
                                        Boolean v16_1 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.doubao_dialect)));
                                        Boolean v17_1 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.doubao_dialect_remark)));
                                        if (v6_15) {
                                            v3_0 = v8_0.a(v6_15);
                                        }
                                        String v18;
                                        if (v3_0 != null) {
                                            v18 = v3_0;
                                        } else {
                                            v18 = "";
                                        }
                                        v4_1.add(new u34(v16_1, v17_1, v18, 1, 0));
                                        u34 v8_1;
                                        String v3_3 = v5_0.isDouDouFamily(tm2.F(this.e));
                                        boolean v6_1 = 0;
                                        if (v2_1 == 0) {
                                            v8_1 = 0;
                                        } else {
                                            v8_1 = v2_1.getOpeningDelayInterruptEnabled();
                                        }
                                        if (v3_3 != null) {
                                            u34 v9_9;
                                            if (v8_1 == null) {
                                                v9_9 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_off)));
                                            } else {
                                                v9_9 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt_desc_on)));
                                            }
                                            v4_1.add(new u34(((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt))), v9_9, "", 0, Boolean.valueOf(v8_1)));
                                        }
                                        if ((v3_3 == null) || (v8_1 != null)) {
                                            u34 v8_2;
                                            String v12_2 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay)));
                                            int v13_2 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.opening_interrupt_delay_desc)));
                                            if (v2_1 == 0) {
                                                v8_2 = 0;
                                            } else {
                                                v8_2 = v2_1.getOpeningDelayInterruptMs();
                                            }
                                            v4_1.add(new u34(v12_2, v13_2, this.w((v8_2 / 1000)), 1, 0));
                                        }
                                        String v3_16;
                                        int v13_4 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.is_open_communication_care_mode)));
                                        int v14_4 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.communication_care_mode_desc)));
                                        if (v2_1 == 0) {
                                            v3_16 = 0;
                                        } else {
                                            v3_16 = v2_1.getCareModeEnabled();
                                        }
                                        String v3_20;
                                        v4_1.add(new u34(v13_4, v14_4, "", 0, Boolean.valueOf(v3_16)));
                                        if (!v5_0.isDouDou2(tm2.F(this.e))) {
                                            v3_20 = com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc;
                                        } else {
                                            v3_20 = com.yunke.lib_common.R$string.enable_proactive_inquiry_wait_desc_twice_hangup;
                                        }
                                        String v3_23;
                                        u34 v9_17 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait)));
                                        String v10_3 = ((String) p22.invoke(Integer.valueOf(v3_20)));
                                        if (v2_1 == 0) {
                                            v3_23 = 0;
                                        } else {
                                            v3_23 = v2_1.getProactiveInquiryEnabled();
                                        }
                                        v4_1.add(new u34(v9_17, v10_3, "", 0, Boolean.valueOf(v3_23)));
                                        if ((v2_1 != 0) && (v2_1.getProactiveInquiryEnabled() == 1)) {
                                            v4_1.add(new u34(((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ask_proactively_and_wait_time))), ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.proactive_inquiry_wait_time_desc))), this.v(v2_1.getAskWaitingTime()), 1, 0));
                                        }
                                        String v3_38;
                                        String v10_7 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
                                        String v11_7 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
                                        if (v2_1 == 0) {
                                            v3_38 = 0;
                                        } else {
                                            v3_38 = v2_1.getAutoHangupWaitSeconds();
                                        }
                                        String v3_45;
                                        v4_1.add(new u34(v10_7, v11_7, this.v(v3_38), 1, 0));
                                        String v11_9 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity)));
                                        String v12_9 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_sound_sensitivity_desc)));
                                        if (v2_1 == 0) {
                                            v3_45 = 0;
                                        } else {
                                            v3_45 = v2_1.getAiVoiceSensitivityMs();
                                        }
                                        Object v0_7;
                                        v4_1.add(new u34(v11_9, v12_9, this.u(v3_45), 1, 0));
                                        String v12_11 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.open_call_history_memory)));
                                        int v13_10 = ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.open_call_history_memory_desc)));
                                        if (v2_1 == 0) {
                                            v0_7 = 0;
                                        } else {
                                            v0_7 = v2_1.isOpenCallHistoryMemory();
                                        }
                                        v4_1.add(new u34(v12_11, v13_10, "", 0, Boolean.valueOf(v0_7)));
                                        if (v2_1 != 0) {
                                            v6_1 = v2_1.getAiTransferHumanEnabled();
                                        }
                                        v4_1.add(new u34(((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_switch))), "", "", 0, Boolean.valueOf(v6_1)));
                                        if (v6_1) {
                                            v4_1.add(new u34(((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_keyword))), "", ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                            v4_1.add(new u34(((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword))), "", ((String) p22.invoke(Integer.valueOf(com.yunke.lib_common.R$string.setting_value_edit))), 1, 0));
                                        }
                                        return v4_1;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    v6_13 = v6_10.getString(com.yunke.lib_common.R$string.backchannel_state_off);
                    v6_13.getClass();
                }
                v11_25 = v6_13;
            }
        }
    }

    public final Object h(kotlin.jvm.functions.Function1 p23, kotlin.coroutines.jvm.internal.ContinuationImpl p24)
    {
        java.util.ArrayList v3_1;
        Object v1_0 = p23;
        if (!(p24 instanceof com.yunke.aioutbound.view.main.model.j)) {
            v3_1 = new com.yunke.aioutbound.view.main.model.j(this, p24);
        } else {
            v3_1 = ((com.yunke.aioutbound.view.main.model.j) p24);
            Object v4_16 = ((com.yunke.aioutbound.view.main.model.j) p24).label;
            if ((v4_16 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.j) p24).label = (v4_16 - -2147483648);
            }
        }
        java.util.ArrayList v3_4;
        u34 v12_0;
        Object v4_0;
        java.util.ArrayList v3_5;
        u34 v13_1;
        int v5_2;
        int v2_0;
        String v16_1;
        java.util.ArrayList v6_2;
        u34 v11_0;
        java.util.ArrayList v9_2;
        int v2_1 = v3_1.result;
        Object v4_7 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_3 = v3_1.label;
        java.util.ArrayList v6_3 = 0;
        int v7 = 1;
        int v8 = 0;
        if (v5_3 == 0) {
            kotlin.ResultKt.throwOnFailure(v2_1);
            v13_1 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_type", "glm-4.5-air");
            int v2_22 = this.g;
            if (v2_22 != 0) {
                v6_3 = v2_22.getCallConfig();
            }
            if (v6_3 == null) {
                v2_0 = 0;
            } else {
                v2_0 = v6_3.getAutoHangupAfterOpening();
            }
            if (v6_3 == null) {
                v5_2 = 0;
            } else {
                v5_2 = v6_3.getNoResponseAutoHangup();
            }
            u34 v10_9;
            v9_2 = new java.util.ArrayList();
            String v15_15 = ((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.is_open_listen_friendly_script)));
            if (v6_3 == null) {
                v10_9 = 1;
            } else {
                v10_9 = v6_3.getFriendlyListen();
            }
            v9_2.add(new u34(v15_15, "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v10_9)));
            if ((v6_3 == null) || (v6_3.getFriendlyListen() != 1)) {
                v3_5 = v9_2;
            } else {
                u34 v10_14 = ((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.listen_friendly_script)));
                u34 v11_10 = ((String) p23.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.listen_friendly_script_tips)));
                v3_1.L$0 = p23;
                v3_1.L$1 = v13_1;
                v3_1.L$2 = v6_3;
                v3_1.L$3 = v9_2;
                v3_1.L$4 = v9_2;
                v3_1.L$5 = v11_10;
                v3_1.L$6 = v10_14;
                v3_1.L$7 = v9_2;
                v3_1.I$0 = v2_0;
                v3_1.I$1 = v5_2;
                v3_1.I$2 = 0;
                v3_1.label = 1;
                java.util.ArrayList v3_8 = this.q();
                if (v3_8 != v4_7) {
                    v4_0 = v2_0;
                    v2_1 = v3_8;
                    v16_1 = v6_3;
                    v3_4 = v9_2;
                    v6_2 = v3_4;
                    v12_0 = v11_10;
                    v11_0 = v10_14;
                    int v17_0 = v13_1;
                    v9_2.add(new u34(v11_0, v12_0, ((String) v2_1), 1, 0));
                    v9_2 = v3_4;
                    v2_0 = v4_0;
                    v3_5 = v6_2;
                    v6_3 = v16_1;
                    v13_1 = v17_0;
                } else {
                    return v4_7;
                }
            }
        } else {
            if (v5_3 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                Object v1_1 = v3_1.I$1;
                v4_0 = v3_1.I$0;
                int v5_1 = ((java.util.ArrayList) v3_1.L$7);
                java.util.ArrayList v6_1 = ((String) v3_1.L$6);
                java.util.ArrayList v9_1 = ((String) v3_1.L$5);
                u34 v10_1 = ((java.util.ArrayList) v3_1.L$4);
                u34 v11_2 = ((java.util.ArrayList) v3_1.L$3);
                u34 v12_2 = ((com.yunke.module_api.bean.CallConfigBean) v3_1.L$2);
                v13_1 = ((String) v3_1.L$1);
                java.util.ArrayList v3_3 = ((kotlin.jvm.functions.Function1) v3_1.L$0);
                kotlin.ResultKt.throwOnFailure(v2_1);
                v11_0 = v6_1;
                v6_2 = v11_2;
                v16_1 = v12_2;
                v12_0 = v9_1;
                v9_2 = v5_1;
                v5_2 = v1_1;
                v1_0 = v3_3;
                v3_4 = v10_1;
            }
        }
        Object v4_5;
        String v15_2 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.is_open_ai_dialogue)));
        if (v6_3 == null) {
            v4_5 = 0;
        } else {
            v4_5 = v6_3.getAiMatchScriptEnabled();
        }
        v9_2.add(new u34(v15_2, "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_5)));
        if ((v6_3 != null) && (v6_3.getAiMatchScriptEnabled() == 1)) {
            int v17_2;
            String v15_4 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.ai_matching_model_selection)));
            Object v4_11 = v6_3.getAiMatchModel();
            if (v4_11 != null) {
                v17_2 = v4_11;
            } else {
                v17_2 = v13_1;
            }
            v9_2.add(new u34(v15_4, "", v17_2, 1, 0));
        }
        Object v4_15;
        Object vtmp17 = v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.hang_up_after_playing));
        if (v2_0 == 0) {
            v4_15 = 0;
        } else {
            v4_15 = 1;
        }
        v9_2.add(new u34(((String) vtmp17), "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v4_15)));
        if (v2_0 == 0) {
            int v2_6;
            int v17_5 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.manual_after_opening_script)));
            if (v6_3 == null) {
                v2_6 = 0;
            } else {
                v2_6 = v6_3.getTransferHumanAfterOpening();
            }
            v9_2.add(new u34(v17_5, "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_6)));
        }
        u34 v13_4;
        u34 v11_4 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.opening_interrupt_delay)));
        u34 v12_4 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.opening_interrupt_delay_desc)));
        if (v6_3 == null) {
            v13_4 = 0;
        } else {
            v13_4 = v6_3.getOpeningDelayInterruptMs();
        }
        int v2_18;
        v9_2.add(new u34(v11_4, v12_4, this.w((v13_4 / 1000)), 1, 0));
        u34 v12_6 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.switch_to_manual_answering_after_default_reply_script)));
        if (v6_3 == null) {
            v2_18 = 0;
        } else {
            v2_18 = v6_3.getTransferHumanAfterDefaultReply();
        }
        v9_2.add(new u34(v12_6, "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_18)));
        int v2_20 = kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.customer_hung_up_after_the_timeout_due_to_no_feedback);
        if (v5_2 == 0) {
            v7 = 0;
        }
        v9_2.add(new u34(((String) v1_0.invoke(v2_20)), "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v7)));
        if (v5_2 == 0) {
            int v2_26;
            u34 v14_9 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.customer_feedback_timeout_switch_to_manual_answering)));
            if (v6_3 == null) {
                v2_26 = 0;
            } else {
                v2_26 = v6_3.getNoResponseTransferHuman();
            }
            v9_2.add(new u34(v14_9, "", "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_26)));
        }
        String v15_13 = ((String) v1_0.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.timeout_duration)));
        if (v6_3 != null) {
            v8 = v6_3.getNoResponseTimeoutSeconds();
        }
        v9_2.add(new u34(v15_13, "", this.v(v8), 1, 0));
        return v3_5;
    }

    public final Object i(kotlin.jvm.functions.Function1 p13, kotlin.coroutines.jvm.internal.ContinuationImpl p14)
    {
        Object v0_9;
        if (!(p14 instanceof com.yunke.aioutbound.view.main.model.l)) {
            v0_9 = new com.yunke.aioutbound.view.main.model.l(this, p14);
        } else {
            v0_9 = ((com.yunke.aioutbound.view.main.model.l) p14);
            com.yunke.module_api.bean.CallConfigBean v1_3 = ((com.yunke.aioutbound.view.main.model.l) p14).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.l) p14).label = (v1_3 - -2147483648);
            }
        }
        com.yunke.module_api.bean.CallConfigBean v3_1;
        com.yunke.module_api.bean.CallConfigBean v1_1;
        Object v2_1;
        String v14_2;
        Object v0_2;
        com.yunke.module_api.bean.CallConfigBean v13_2;
        String v7_0;
        String v6_2;
        String v14_1 = v0_9.result;
        com.yunke.module_api.bean.CallConfigBean v1_2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object v2_2 = v0_9.label;
        com.yunke.module_api.bean.CallConfigBean v3_2 = 0;
        int v4 = 0;
        if (v2_2 == null) {
            kotlin.ResultKt.throwOnFailure(v14_1);
            String v14_3 = this.g;
            if (v14_3 != null) {
                v3_2 = v14_3.getCallConfig();
            }
            Object v2_9;
            v14_2 = new java.util.ArrayList();
            String v7_4 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.is_open_listen_friendly_script)));
            String v8_4 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
            if (v3_2 == null) {
                v2_9 = 1;
            } else {
                v2_9 = v3_2.getFriendlyListen();
            }
            v14_2.add(new u34(v7_4, v8_4, "", 0, kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v2_9)));
            if ((v3_2 == null) || (v3_2.getFriendlyListen() != 1)) {
                v1_1 = v14_2;
            } else {
                Object v2_15 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.listen_friendly_script)));
                String v6_10 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.listen_friendly_script_tips)));
                v0_9.L$0 = p13;
                v0_9.L$1 = v3_2;
                v0_9.L$2 = v14_2;
                v0_9.L$3 = v14_2;
                v0_9.L$4 = v6_10;
                v0_9.L$5 = v2_15;
                v0_9.L$6 = v14_2;
                v0_9.I$0 = 0;
                v0_9.label = 1;
                Object v0_11 = this.q();
                if (v0_11 != v1_2) {
                    v1_1 = v14_2;
                    v7_0 = v6_10;
                    v14_1 = v0_11;
                    v6_2 = v2_15;
                    v2_1 = v3_2;
                    v0_2 = p13;
                    v13_2 = v1_1;
                    v3_1 = v13_2;
                    v13_2.add(new u34(v6_2, v7_0, ((String) v14_1), 1, 0));
                    p13 = v0_2;
                    v14_2 = v3_1;
                    v3_2 = v2_1;
                } else {
                    return v1_2;
                }
            }
        } else {
            if (v2_2 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v13_2 = ((java.util.ArrayList) v0_9.L$6);
                com.yunke.module_api.bean.CallConfigBean v1_5 = ((String) v0_9.L$5);
                Object v2_0 = ((String) v0_9.L$4);
                v3_1 = ((java.util.ArrayList) v0_9.L$3);
                u34 v5_1 = ((java.util.ArrayList) v0_9.L$2);
                String v6_1 = ((com.yunke.module_api.bean.CallConfigBean) v0_9.L$1);
                v0_2 = ((kotlin.jvm.functions.Function1) v0_9.L$0);
                kotlin.ResultKt.throwOnFailure(v14_1);
                v7_0 = v2_0;
                v2_1 = v6_1;
                v6_2 = v1_5;
                v1_1 = v5_1;
            }
        }
        String v6_4 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up)));
        String v7_2 = ((String) p13.invoke(kotlin.coroutines.jvm.internal.Boxing.boxInt(com.yunke.lib_common.R$string.auto_hang_up_wait_time_desc)));
        if (v3_2 != null) {
            v4 = v3_2.getAutoHangupWaitSeconds();
        }
        v14_2.add(new u34(v6_4, v7_2, this.v(v4), 1, 0));
        return v1_1;
    }

    public final void j(int p9, String p10, long p11)
    {
        if ((p11 > 0) && ((p10 != null) && (!kotlin.text.StringsKt.isBlank(p10)))) {
            Object v1_0 = new com.yunke.module_api.bean.TagTemplateBean(Long.valueOf(p11), p10, Integer.valueOf(p9), 0, 8, 0);
            if (p9 != 1) {
                java.util.List v9_2 = ((java.util.Collection) kotlin.collections.CollectionsKt.listOf(v1_0));
                java.util.Iterator v10_3 = ((Iterable) this.i);
                java.util.ArrayList v0_3 = new java.util.ArrayList();
                java.util.Iterator v10_4 = v10_3.iterator();
                while (v10_4.hasNext()) {
                    Object v1_2 = v10_4.next();
                    long v2_2 = ((com.yunke.module_api.bean.TagTemplateBean) v1_2).getId();
                    if ((v2_2 == 0) || (v2_2.longValue() != p11)) {
                        v0_3.add(v1_2);
                    }
                }
                this.i = kotlin.collections.CollectionsKt.plus(v9_2, v0_3);
            } else {
                java.util.List v9_5 = ((java.util.Collection) kotlin.collections.CollectionsKt.listOf(v1_0));
                java.util.Iterator v10_6 = ((Iterable) this.h);
                java.util.ArrayList v0_6 = new java.util.ArrayList();
                java.util.Iterator v10_7 = v10_6.iterator();
                while (v10_7.hasNext()) {
                    Object v1_4 = v10_7.next();
                    long v2_7 = ((com.yunke.module_api.bean.TagTemplateBean) v1_4).getId();
                    if ((v2_7 == 0) || (v2_7.longValue() != p11)) {
                        v0_6.add(v1_4);
                    }
                }
                this.h = kotlin.collections.CollectionsKt.plus(v9_5, v0_6);
                return;
            }
        }
        return;
    }

    public final com.yunke.module_api.bean.ModelConfigBean k()
    {
        int v0_1 = this.g;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.fillMissingConfigs();
        }
    }

    public final Object l(kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.aioutbound.view.main.model.m v0_2;
        if (!(p6 instanceof com.yunke.aioutbound.view.main.model.m)) {
            v0_2 = new com.yunke.aioutbound.view.main.model.m(this, p6);
        } else {
            v0_2 = ((com.yunke.aioutbound.view.main.model.m) p6);
            Object v1_2 = ((com.yunke.aioutbound.view.main.model.m) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.main.model.m) p6).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            kotlin.Result v6_3 = new mo2(this, 0);
            v0_2.label = 1;
            v6_1 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(v6_3, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(v6_1);
            }
        }
        return ((kotlin.Result) v6_1).unbox-impl();
    }

    public final void m(kotlin.jvm.functions.Function1 p22)
    {
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_0 = this.k();
        if (v1_0 != null) {
            this.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, ((com.yunke.module_api.bean.CallConfigBean) p22.invoke(v1_0.getCallConfig())), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131007, 0);
            return;
        } else {
            return;
        }
    }

    public final void n(kotlin.jvm.functions.Function1 p22)
    {
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_0 = this.k();
        if (v1_0 != null) {
            com.yunke.module_api.bean.ModelConfigBean v0_0 = v1_0.getVoiceConfig().getByWorkModel(v1_0.getWorkModel());
            if (v0_0 == null) {
                v0_0 = new com.yunke.module_api.bean.VoiceConfigBean(0, "", "", 0, 0, 0, 0, 0, 128, 0);
            }
            com.yunke.module_api.bean.VoiceConfigTypeBean v7_2 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v1_0.getVoiceConfig(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
            v7_2.setByWorkModel(v1_0.getWorkModel(), ((com.yunke.module_api.bean.VoiceConfigBean) p22.invoke(v0_0)));
            this.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, v7_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0);
            return;
        } else {
            return;
        }
    }

    public final void o()
    {
        int v0_0 = this.g;
        if (v0_0 != 0) {
            tm2.E0(v0_0);
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ro2(0, this, 0), 2, 0);
        return;
    }

    public final void p(u34 p2, java.util.ArrayList p3)
    {
        this.a.postValue(p3);
        this.b.postValue(kotlin.collections.CollectionsKt.listOf(new ho2(p2, p3)));
        return;
    }

    public final String q()
    {
        int v0_6 = com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.query(v04.c.a(), 1, 1);
        if ((v0_6 == 0) || ((((java.util.Collection) v0_6).isEmpty() ^ 1) != 1)) {
            String v3_1 = this.getContext();
            if (v3_1 != null) {
                String v3_2 = v3_1.getString(com.yunke.lib_common.R$string.go_to_record);
                if (v3_2 != null) {
                    return v3_2;
                }
            }
        } else {
            String v3_3 = this.getContext();
            if (v3_3 != null) {
                String v3_4 = v3_3.getString(com.yunke.lib_common.R$string.recorded);
                if (v3_4 != null) {
                    return v3_4;
                }
            }
        }
        return "";
    }

    public final void r()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new no2(this, 0), 2, 0);
        return;
    }

    public final void t()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new oo2(this, 0), 2, 0);
        return;
    }

    public final String u(int p6)
    {
        String v5_2;
        Object[] v6_2 = String.format(java.util.Locale.getDefault(), "%.1f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p6) / 4652007308841189376))}), 1));
        String v5_1 = this.getContext();
        if (v5_1 == null) {
            v5_2 = 0;
        } else {
            v5_2 = v5_1.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {v6_2}));
        }
        if (v5_2 == null) {
            v5_2 = "";
        }
        return v5_2;
    }

    public final String v(int p2)
    {
        String v1_2;
        String v1_1 = this.getContext();
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(p2)}));
        }
        if (v1_2 == null) {
            v1_2 = "";
        }
        return v1_2;
    }

    public final String w(long p2)
    {
        String v1_2;
        String v1_1 = this.getContext();
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(p2)}));
        }
        if (v1_2 == null) {
            v1_2 = "";
        }
        return v1_2;
    }
}
