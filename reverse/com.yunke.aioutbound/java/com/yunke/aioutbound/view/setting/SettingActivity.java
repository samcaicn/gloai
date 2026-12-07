package com.yunke.aioutbound.view.setting;
public final class SettingActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final String TIME_PATTERN;
    private int currSpeedPosition;
    private final java.util.List doubaoVoiceNames;
    private int doubaoVoicePos;
    private final java.util.List doubaoVoiceValues;
    private final u7 fileChooserLauncher;
    private final java.util.List glmList;
    private int glmPosition;
    private int levelPosition;
    private final java.util.List mAITimeOutList;
    private final java.util.List mLevelList;
    private final java.util.List mOutNoAnswerList;
    private final java.util.List mTimeList;
    private final java.util.List mTimeOutList;
    private final java.util.List mTimePeriodList;
    private int outNoAnswerPosition;
    private int timeAIOutPosition;
    private int timeOutPosition;
    private int timePosition;
    private java.util.List voiceSpeedList;

    public SettingActivity()
    {
        this.TIME_PATTERN = "HH:mm";
        this.levelPosition = 7;
        this.mTimeList = new java.util.ArrayList();
        this.mTimeOutList = new java.util.ArrayList();
        this.mOutNoAnswerList = new java.util.ArrayList();
        this.mAITimeOutList = new java.util.ArrayList();
        this.mLevelList = new java.util.ArrayList();
        this.mTimePeriodList = new java.util.ArrayList();
        this.voiceSpeedList = new java.util.ArrayList();
        String v3 = "glm-4.7-flashx";
        this.glmList = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"glm-4.5-airx", "glm-5.1"}));
        this.doubaoVoiceValues = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"zh_female_vv_jupiter_bigtts", "zh_female_xiaohe_jupiter_bigtts", "zh_male_yunzhou_jupiter_bigtts", "zh_male_xiaotian_jupiter_bigtts"}));
        this.doubaoVoiceNames = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"活泼女声", "台湾女声", "沉稳男声", "磁性男声"}));
        this.doubaoVoicePos = 1;
        u7 v0_25 = this.registerForActivityResult(new t7(2), new br2());
        v0_25.getClass();
        this.fileChooserLauncher = v0_25;
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic int access$getCurrSpeedPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.currSpeedPosition;
    }

    public static final synthetic java.util.List access$getDoubaoVoiceNames$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.doubaoVoiceNames;
    }

    public static final synthetic java.util.List access$getDoubaoVoiceValues$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.doubaoVoiceValues;
    }

    public static final synthetic java.util.List access$getGlmList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.glmList;
    }

    public static final synthetic java.util.List access$getMAITimeOutList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.mAITimeOutList;
    }

    public static final synthetic java.util.List access$getMLevelList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.mLevelList;
    }

    public static final synthetic java.util.List access$getMOutNoAnswerList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.mOutNoAnswerList;
    }

    public static final synthetic java.util.List access$getMTimeList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.mTimeList;
    }

    public static final synthetic java.util.List access$getMTimeOutList$p(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return p0.mTimeOutList;
    }

    public static final synthetic void access$setCurrSpeedPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.currSpeedPosition = p1;
        return;
    }

    public static final synthetic void access$setDoubaoVoicePos$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.doubaoVoicePos = p1;
        return;
    }

    public static final synthetic void access$setGlmPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.glmPosition = p1;
        return;
    }

    public static final synthetic void access$setLevelPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.levelPosition = p1;
        return;
    }

    public static final synthetic void access$setOutNoAnswerPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.outNoAnswerPosition = p1;
        return;
    }

    public static final synthetic void access$setTimeAIOutPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.timeAIOutPosition = p1;
        return;
    }

    public static final synthetic void access$setTimeOutPosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.timeOutPosition = p1;
        return;
    }

    public static final synthetic void access$setTimePosition$p(com.yunke.aioutbound.view.setting.SettingActivity p0, int p1)
    {
        p0.timePosition = p1;
        return;
    }

    public static final synthetic void access$updateItem(com.yunke.aioutbound.view.setting.SettingActivity p0, String p1, String p2)
    {
        p0.updateItem(p1, p2);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.setting.SettingViewModel access$viewModel(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return ((com.yunke.aioutbound.view.setting.SettingViewModel) p0.viewModel());
    }

    private final void checkPermissions()
    {
        if ((af2.m(this.getContext(), "android.permission.READ_EXTERNAL_STORAGE") == 0) && (af2.m(this.getContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
            this.openDocument();
            return;
        } else {
            af2.e0(this, new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"}), 100066);
            return;
        }
    }

    private static final void fileChooserLauncher$lambda$0(androidx.activity.result.ActivityResult p2)
    {
        if (p2.a == -1) {
            android.content.Intent v2_1 = p2.b;
            if (v2_1 != null) {
                v2_1.getData();
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.setting.SettingActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    private final void onSpeed()
    {
        com.yunke.aioutbound.dialog.DataWheelDialog v0_1 = ((java.util.Collection) this.voiceSpeedList);
        if ((v0_1 != null) && (!v0_1.isEmpty())) {
            com.yunke.aioutbound.dialog.DataWheelDialog v0_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v0_4.show();
            v0_4.c(this.voiceSpeedList, this.currSpeedPosition);
            v0_4.b = new o34(this, 0);
        }
        return;
    }

    private final void openDocument()
    {
        android.content.Intent v0_1 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
        v0_1.addCategory("android.intent.category.OPENABLE");
        v0_1.setType("application/zip");
        this.fileChooserLauncher.a(v0_1);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.setting.SettingActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.setting.SettingActivity p0, z34 p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.setting.SettingActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.setting.SettingActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    private final void setDatePeriod(String p5)
    {
        com.yunke.aioutbound.dialog.TakeoverTimeDialog v0_1 = new com.yunke.aioutbound.dialog.TakeoverTimeDialog(this.getContext(), new ef2(this, 14));
        v0_1.show();
        v0_1.g(p5);
        return;
    }

    private static final kotlin.Unit setDatePeriod$lambda$0(com.yunke.aioutbound.view.setting.SettingActivity p1)
    {
        com.yunke.aioutbound.view.setting.SettingViewModel v0_1 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p1.viewModel());
        if (v0_1 != null) {
            v0_1.d(p1.getContext());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setItemClick(String p11)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.ai_call_mode))) {
            int v2_0 = 0;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.doubao_ai_voice))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_dialing_interval))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_outgoing_no_answer_timeout))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_ai_start_delay))) {
                            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.automatic_takeover_in_time))) && (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.automatic_takeover_out_time)))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.timeout_duration))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_up_whatsapp))) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_up_automatic_wechat_addition))) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_up_automatic_qy_wechat_addition))) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_up_automatic_sms_sending))) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.set_info_extract_fields))) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.how_to_add_ai_call_scripts))) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.ai_matching_model_selection))) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.how_to_create_ai_tasks))) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.timbre_library))) {
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up))) {
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.sound_speed))) {
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.pre_set_script_library))) {
                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.update_pb_sort))) {
                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.wechat_notify_recipient))) {
                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.ai_ambient_sound_type))) {
                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.noise_reduction_level))) {
                                                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(p11, this.getString(com.yunke.lib_common.R$string.sip_test_mode))) {
                                                                                                        ee.z(this.getContext(), "/App/OutboundDialMethodActivity", 0, this.getContext());
                                                                                                    }
                                                                                                    return;
                                                                                                } else {
                                                                                                    String v0_31 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
                                                                                                    v0_31.c();
                                                                                                    v0_31.e(p11);
                                                                                                    q34 v1_2 = this.getString(com.yunke.lib_common.R$string.noise_reduction_level_unit);
                                                                                                    v1_2.getClass();
                                                                                                    int v2_2 = ((com.yunke.aioutbound.databinding.DialogWheelTimeBinding) v0_31.getMViewBinding());
                                                                                                    if (v2_2 != 0) {
                                                                                                        int v2_3 = v2_2.tvTime;
                                                                                                        if (v2_3 != 0) {
                                                                                                            v2_3.setText(v1_2);
                                                                                                        }
                                                                                                    }
                                                                                                    v0_31.d(this.mLevelList, this.levelPosition);
                                                                                                    v0_31.b = new q34(this, p11);
                                                                                                    return;
                                                                                                }
                                                                                            } else {
                                                                                                String v0_33 = tm2.l;
                                                                                                q34 v1_7 = ((Iterable) v0_33);
                                                                                                com.yunke.aioutbound.dialog.DataWheelDialog v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_7));
                                                                                                q34 v1_8 = v1_7.iterator();
                                                                                                while (v1_8.hasNext()) {
                                                                                                    String v4_4 = ((String) v1_8.next());
                                                                                                    if (((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel()) != null) {
                                                                                                        v4_4 = com.yunke.aioutbound.view.setting.SettingViewModel.c(this.getContext(), v4_4);
                                                                                                    }
                                                                                                    v3_2.add(v4_4);
                                                                                                }
                                                                                                q34 v1_9 = kotlin.collections.CollectionsKt.toMutableList(v3_2);
                                                                                                int v2_5 = kotlin.ranges.RangesKt.coerceAtLeast(v0_33.indexOf(tm2.f()), 0);
                                                                                                com.yunke.aioutbound.dialog.DataWheelDialog v3_6 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
                                                                                                v3_6.show();
                                                                                                v3_6.c(v1_9, v2_5);
                                                                                                v3_6.b = new qm4(v0_33, this, p11, v1_9);
                                                                                                return;
                                                                                            }
                                                                                        } else {
                                                                                            String v0_39 = new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow();
                                                                                            q34 v1_12 = this.getString(com.yunke.lib_common.R$string.wechat_notify_recipient);
                                                                                            v1_12.getClass();
                                                                                            v0_39.setTitle(v1_12).setHide(this.getString(com.yunke.lib_common.R$string.please_input_wechat_username)).setContent("filehelper").setOnClickListener(new p34(this, p11));
                                                                                            return;
                                                                                        }
                                                                                    } else {
                                                                                        String v11_4 = com.yunke.lib_common.util.SharedManage.INSTANCE.getInt("is_open_pb_sort", 0);
                                                                                        if ((v11_4 >= null) && (v11_4 < kotlin.collections.CollectionsKt.mutableListOf(new String[] {"模式1", "模式2"})).size())) {
                                                                                            v2_0 = v11_4;
                                                                                        }
                                                                                        String v11_6 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
                                                                                        v11_6.show();
                                                                                        v11_6.c(kotlin.collections.CollectionsKt.mutableListOf(new String[] {"模式1", "模式2"})), v2_0);
                                                                                        v11_6.b = new mq3(this, 3);
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    this.checkPermissions();
                                                                                    return;
                                                                                }
                                                                            } else {
                                                                                this.onSpeed();
                                                                                return;
                                                                            }
                                                                        } else {
                                                                            if (!v2.b()) {
                                                                                String v0_54 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
                                                                                v0_54.c();
                                                                                v0_54.e(p11);
                                                                                v0_54.d(this.mAITimeOutList, this.timeAIOutPosition);
                                                                                v0_54.b = new r34(this, p11, 3);
                                                                                return;
                                                                            } else {
                                                                                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (v2.a()) {
                                                                            ee.z(this.getContext(), "/App/TimbreActivity", 0, this.getContext());
                                                                            return;
                                                                        } else {
                                                                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    android.content.Context v10_3 = this.getContext();
                                                                    String v0_58 = new android.os.Bundle();
                                                                    v0_58.putString("type", p11);
                                                                    ee.z(v10_3, "/App/GuideActivity", v0_58, v10_3);
                                                                    return;
                                                                }
                                                            } else {
                                                                String v11_12 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
                                                                v11_12.show();
                                                                v11_12.c(this.glmList, this.glmPosition);
                                                                v11_12.b = new au3(this, 2);
                                                                return;
                                                            }
                                                        } else {
                                                            android.content.Context v10_4 = this.getContext();
                                                            String v0_65 = new android.os.Bundle();
                                                            v0_65.putString("type", p11);
                                                            ee.z(v10_4, "/App/GuideActivity", v0_65, v10_4);
                                                            return;
                                                        }
                                                    } else {
                                                        this.startActivity(new android.content.Intent(this.getContext(), com.yunke.lib_call.activity.InfoExtractSettingActivity));
                                                        return;
                                                    }
                                                } else {
                                                    ee.z(this.getContext(), "/App/SettingSmsActivity", 0, this.getContext());
                                                    return;
                                                }
                                            } else {
                                                ee.z(this.getContext(), "/App/SettingQYWechatActivity", 0, this.getContext());
                                                return;
                                            }
                                        } else {
                                            ee.z(this.getContext(), "/App/SettingWechatActivity", 0, this.getContext());
                                            return;
                                        }
                                    } else {
                                        ee.z(this.getContext(), "/App/SettingWhatsAppActivity", 0, this.getContext());
                                        return;
                                    }
                                } else {
                                    if (!v2.b()) {
                                        String v0_71 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
                                        v0_71.c();
                                        v0_71.e(p11);
                                        v0_71.d(this.mTimeOutList, this.timeOutPosition);
                                        v0_71.b = new r34(this, p11, 2);
                                        return;
                                    } else {
                                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                        return;
                                    }
                                }
                            } else {
                                this.setDatePeriod(p11);
                                return;
                            }
                        } else {
                            String v0_76 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                            if (v0_76 != null) {
                                String v0_77 = v0_76.b;
                                if (v0_77 != null) {
                                    String v0_79 = ((z34) v0_77.getValue());
                                    if (v0_79 != null) {
                                        v2_0 = v0_79.d();
                                    }
                                }
                            }
                            String v0_81 = new com.yunke.aioutbound.dialog.AiStartDelayDialog(this.getContext());
                            v0_81.f(v2_0);
                            v0_81.c = new u(21, this, p11);
                            v0_81.setWindow();
                            return;
                        }
                    } else {
                        String v0_84 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
                        v0_84.c();
                        v0_84.e(p11);
                        v0_84.d(this.mOutNoAnswerList, this.outNoAnswerPosition);
                        v0_84.b = new s34(this, p11);
                        return;
                    }
                } else {
                    String v0_86 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
                    v0_86.c();
                    v0_86.e(p11);
                    v0_86.d(this.mTimeList, this.timePosition);
                    v0_86.b = new r34(this, p11, 1);
                    return;
                }
            } else {
                String v0_89 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
                v0_89.show();
                v0_89.c(this.doubaoVoiceNames, this.doubaoVoicePos);
                v0_89.b = new r34(this, p11, 0);
                return;
            }
        } else {
            com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/FirmwareActivity").with(0).navigation(this);
            return;
        }
    }

    private static final kotlin.Unit setItemClick$lambda$0(com.yunke.aioutbound.view.setting.SettingActivity p2, String p3, int p4)
    {
        int v0_1;
        if (p4 <= 0) {
            v0_1 = p2.getString(com.yunke.lib_common.R$string.ai_start_immediately);
            v0_1.getClass();
        } else {
            int v0_4 = new StringBuilder();
            v0_4.append(p4);
            v0_4.append("s");
            v0_1 = v0_4.toString();
        }
        kotlin.Unit v2_3 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p2.updateItem(p3, v0_1).viewModel());
        if (v2_3 != null) {
            z34 v3_1 = v2_3.f;
            if (v3_1 != null) {
                v3_1.d0(kotlin.ranges.RangesKt.coerceAtLeast(p4, 0));
            }
            v2_3.e();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.setting.SettingActivity p5, java.util.List p6)
    {
        java.util.ArrayList v0_0 = p5.getMAdapter();
        p6.getClass();
        v0_0.setList(p6);
        java.util.Iterator v6_3 = ((Iterable) p5.mLevelList);
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v6_3));
        java.util.Iterator v6_1 = v6_3.iterator();
        int v1_0 = 0;
        while (v6_1.hasNext()) {
            int v2_1 = v6_1.next();
            int v3 = (v1_0 + 1);
            if (v1_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (((Number) v2_1).intValue() == tm2.k0()) {
                p5.levelPosition = v1_0;
            }
            v0_2.add(kotlin.Unit.INSTANCE);
            v1_0 = v3;
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.setting.SettingActivity p7, z34 p8)
    {
        if (p8 != null) {
            java.util.Iterator v0_3 = ((Iterable) p7.mTimeList);
            java.util.ArrayList v1_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
            java.util.Iterator v0_11 = v0_3.iterator();
            int v2_2 = 0;
            int v3_0 = 0;
            while (v0_11.hasNext()) {
                int v4_12 = v0_11.next();
                int v5_3 = (v3_0 + 1);
                if (v3_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (p8.p() == ((Number) v4_12).intValue()) {
                    p7.timePosition = v3_0;
                }
                v1_7.add(kotlin.Unit.INSTANCE);
                v3_0 = v5_3;
            }
            java.util.Iterator v0_2 = ((Iterable) p7.mTimeOutList);
            java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_2));
            java.util.Iterator v0_4 = v0_2.iterator();
            int v3_3 = 0;
            while (v0_4.hasNext()) {
                int v4_9 = v0_4.next();
                int v5_2 = (v3_3 + 1);
                if (v3_3 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (p8.w() == ((Number) v4_9).intValue()) {
                    p7.timeOutPosition = v3_3;
                }
                v1_1.add(kotlin.Unit.INSTANCE);
                v3_3 = v5_2;
            }
            java.util.Iterator v0_6 = ((Iterable) p7.mAITimeOutList);
            java.util.ArrayList v1_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_6));
            java.util.Iterator v0_7 = v0_6.iterator();
            int v3_5 = 0;
            while (v0_7.hasNext()) {
                int v4_6 = v0_7.next();
                int v5_1 = (v3_5 + 1);
                if (v3_5 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (p8.b() == ((Number) v4_6).intValue()) {
                    p7.timeAIOutPosition = v3_5;
                }
                v1_4.add(kotlin.Unit.INSTANCE);
                v3_5 = v5_1;
            }
            java.util.Iterator v0_9 = ((Iterable) p7.mOutNoAnswerList);
            java.util.ArrayList v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_9));
            java.util.Iterator v0_10 = v0_9.iterator();
            while (v0_10.hasNext()) {
                int v3_8 = v0_10.next();
                int v4_5 = (v2_2 + 1);
                if (v2_2 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                if (p8.x() == ((Number) v3_8).intValue()) {
                    p7.outNoAnswerPosition = v2_2;
                }
                v1_6.add(kotlin.Unit.INSTANCE);
                v2_2 = v4_5;
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.setting.SettingActivity p0, Integer p1)
    {
        p1.getClass();
        p0.currSpeedPosition = p1.intValue();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.setting.SettingActivity p4, java.util.List p5)
    {
        if ((p5 != null) && ((((java.util.Collection) p5).isEmpty() ^ 1) == 1)) {
            p4.voiceSpeedList.clear();
            java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p5)));
            java.util.Iterator v5_2 = ((Iterable) p5).iterator();
            while (v5_2.hasNext()) {
                java.util.List v2 = p4.voiceSpeedList;
                Boolean v1_6 = p4.getString(com.yunke.lib_common.R$string.voice_speed_times, new Object[] {((String) v5_2.next()).toString()}));
                v1_6.getClass();
                v0_2.add(Boolean.valueOf(v2.add(v1_6)));
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.setting.SettingActivity p1, Boolean p2)
    {
        if (p2.booleanValue()) {
            int v2_7 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p1.viewModel());
            if (v2_7 != 0) {
                z34 v0 = v2_7.f;
                if (v0 != null) {
                    v0.x0();
                }
                v2_7.e();
            }
            int v2_3 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p1.viewModel());
            if (v2_3 != 0) {
                v2_3.d(p1.getContext());
            }
            String v1_3 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("key_voice_id");
            if (v1_3 == null) {
                v1_3 = "";
            }
            o4.b(v1_3, 1);
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.setting.SettingActivity p1, boolean p2)
    {
        com.yunke.aioutbound.view.setting.SettingViewModel v2_2 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p1.viewModel());
        if (v2_2 != null) {
            z34 v0 = v2_2.f;
            if (v0 != null) {
                v0.y0();
            }
            v2_2.e();
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v2_1 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p1.viewModel());
        if (v2_1 != null) {
            v2_1.d(p1.getContext());
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.setting.SettingActivity p0, boolean p1)
    {
        com.yunke.aioutbound.view.setting.SettingViewModel v1_1 = ((com.yunke.aioutbound.view.setting.SettingViewModel) p0.viewModel());
        if (v1_1 != null) {
            v1_1.d(p0.getContext());
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setSwitch(u34 p11)
    {
        com.yunke.aioutbound.view.setting.SettingViewModel v0_0 = p11.h();
        boolean v2_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.automatic_ai_dialogue_after_calling_and_connecting))) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.automatic_ai_dialogue_after_incoming_call_connection))) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.hang_up_after_playing))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.switch_to_manual_answering_after_default_reply_script))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_open_listen_friendly_script))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.customer_feedback_timeout_switch_to_manual_answering))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.customer_hung_up_after_the_timeout_due_to_no_feedback))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_open_ai_dialogue))) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_open_glm))) {
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_use_doubao_ai))) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_open_doubao_knowledge_base))) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.is_open_volc_websearch))) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.enable_record_external_sound))) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.enable_ai_ambient_sound))) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.enable_call_assist_unmanaged))) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.allow_answer_during_task_gap))) {
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.whether_to_call_the_risk_number))) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(v0_0, this.getString(com.yunke.lib_common.R$string.sync_wechat_notification))) {
                                                                                com.yunke.aioutbound.view.setting.SettingViewModel v0_3 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                                                if (v0_3 != null) {
                                                                                    int v11_1 = p11.g();
                                                                                    if (v11_1 != 0) {
                                                                                        v2_0 = v11_1.booleanValue();
                                                                                    }
                                                                                    z34 v1_7 = v0_3.f;
                                                                                    if (v1_7 != null) {
                                                                                        v1_7.z0((v2_0 ^ 1));
                                                                                    }
                                                                                    v0_3.e();
                                                                                }
                                                                            }
                                                                        } else {
                                                                            com.yunke.aioutbound.view.setting.SettingViewModel v0_5 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                                            if (v0_5 != null) {
                                                                                int v11_3 = p11.g();
                                                                                if (v11_3 != 0) {
                                                                                    v2_0 = v11_3.booleanValue();
                                                                                }
                                                                                z34 v1_8 = v0_5.f;
                                                                                if (v1_8 != null) {
                                                                                    v1_8.j0((v2_0 ^ 1));
                                                                                }
                                                                                v0_5.e();
                                                                            }
                                                                        }
                                                                    } else {
                                                                        com.yunke.aioutbound.view.setting.SettingViewModel v0_7 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                                        if (v0_7 != null) {
                                                                            int v11_5 = p11.g();
                                                                            if (v11_5 != 0) {
                                                                                v2_0 = v11_5.booleanValue();
                                                                            }
                                                                            z34 v1_10 = v0_7.f;
                                                                            if (v1_10 != null) {
                                                                                v1_10.e0((v2_0 ^ 1));
                                                                            }
                                                                            v0_7.e();
                                                                        }
                                                                    }
                                                                } else {
                                                                    int v11_7 = p11.g();
                                                                    if (v11_7 != 0) {
                                                                        v2_0 = v11_7.booleanValue();
                                                                    }
                                                                    com.yunke.lib_common.util.SharedManage.INSTANCE.putBoolean("call_assist_user_enabled", (v2_0 ^ 1));
                                                                }
                                                            } else {
                                                                int v11_9 = p11.g();
                                                                if (v11_9 != 0) {
                                                                    v2_0 = v11_9.booleanValue();
                                                                }
                                                                com.yunke.aioutbound.view.setting.SettingViewModel v0_10 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                                if (v0_10 != null) {
                                                                    z34 v1_13 = v0_10.f;
                                                                    if (v1_13 != null) {
                                                                        v1_13.m0((v2_0 ^ 1));
                                                                    }
                                                                    v0_10.e();
                                                                }
                                                            }
                                                        } else {
                                                            int v11_11 = p11.g();
                                                            if (v11_11 != 0) {
                                                                v2_0 = v11_11.booleanValue();
                                                            }
                                                            com.yunke.aioutbound.view.setting.SettingViewModel v0_12 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                            if (v0_12 != null) {
                                                                z34 v1_15 = v0_12.f;
                                                                if (v1_15 != null) {
                                                                    v1_15.v0((v2_0 ^ 1));
                                                                }
                                                                v0_12.e();
                                                            }
                                                        }
                                                    } else {
                                                        com.yunke.aioutbound.view.setting.SettingViewModel v0_14 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                        if (v0_14 != null) {
                                                            int v11_13 = p11.g();
                                                            if (v11_13 != 0) {
                                                                v2_0 = v11_13.booleanValue();
                                                            }
                                                            z34 v1_18 = v0_14.f;
                                                            if (v1_18 != null) {
                                                                v1_18.D0((v2_0 ^ 1));
                                                            }
                                                            v0_14.e();
                                                        }
                                                    }
                                                } else {
                                                    com.yunke.aioutbound.view.setting.SettingViewModel v0_16 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                    if (v0_16 != null) {
                                                        int v11_15 = p11.g();
                                                        if (v11_15 != 0) {
                                                            v2_0 = v11_15.booleanValue();
                                                        }
                                                        z34 v1_19 = v0_16.f;
                                                        if (v1_19 != null) {
                                                            v1_19.l0((v2_0 ^ 1));
                                                        }
                                                        v0_16.e();
                                                    }
                                                }
                                            } else {
                                                com.yunke.aioutbound.view.setting.SettingViewModel v0_18 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                if (v0_18 != null) {
                                                    int v11_17 = p11.g();
                                                    if (v11_17 != 0) {
                                                        v2_0 = v11_17.booleanValue();
                                                    }
                                                    z34 v1_21 = v0_18.f;
                                                    if (v1_21 != null) {
                                                        v1_21.B0((v2_0 ^ 1));
                                                    }
                                                    if (!v2_0) {
                                                        int v11_19 = com.yunke.lib_common.util.SharedManage.INSTANCE;
                                                        if (v11_19.getString("glm_text_voice_type", "").length() == 0) {
                                                            v11_19.putString("glm_text_voice_type", "zh_female_xiaohe_jupiter_bigtts");
                                                        }
                                                    }
                                                    v0_18.e();
                                                }
                                            }
                                        } else {
                                            if (!v2.b()) {
                                                com.yunke.aioutbound.view.setting.SettingViewModel v0_21 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                                if (v0_21 != null) {
                                                    int v11_20 = p11.g();
                                                    if (v11_20 != 0) {
                                                        v2_0 = v11_20.booleanValue();
                                                    }
                                                    z34 v1_27 = v0_21.f;
                                                    if (v1_27 != null) {
                                                        v1_27.q0((v2_0 ^ 1));
                                                    }
                                                    v0_21.e();
                                                }
                                            } else {
                                                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                            }
                                        }
                                    } else {
                                        if (!v2.b()) {
                                            com.yunke.aioutbound.view.setting.SettingViewModel v0_24 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                            if (v0_24 != null) {
                                                int v11_23 = p11.g();
                                                if (v11_23 != 0) {
                                                    v2_0 = v11_23.booleanValue();
                                                }
                                                z34 v1_30 = v0_24.f;
                                                if ((v1_30 == null) || ((v1_30.P() != 1) || (!v2.c()))) {
                                                    z34 v1_33 = v0_24.f;
                                                    if (v1_33 != null) {
                                                        v1_33.p0((v2_0 ^ 1));
                                                    }
                                                    v0_24.e();
                                                } else {
                                                    com.yunke.aioutbound.view.setting.SettingViewModel v0_26;
                                                    int v11_25 = v0_24.getToastLd();
                                                    com.yunke.aioutbound.view.setting.SettingViewModel v0_25 = v0_24.getContext();
                                                    if (v0_25 == null) {
                                                        v0_26 = 0;
                                                    } else {
                                                        v0_26 = v0_25.getString(com.yunke.lib_common.R$string.close_llm_dialog_first);
                                                    }
                                                    v11_25.postValue(v0_26);
                                                }
                                            }
                                        } else {
                                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                        }
                                    }
                                } else {
                                    if (!v2.b()) {
                                        com.yunke.aioutbound.view.setting.SettingViewModel v0_29 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                        if (v0_29 != null) {
                                            int v11_27 = p11.g();
                                            if (v11_27 != 0) {
                                                v2_0 = v11_27.booleanValue();
                                            }
                                            z34 v1_37 = v0_29.f;
                                            if (v1_37 != null) {
                                                v1_37.g0((v2_0 ^ 1));
                                            }
                                            v0_29.e();
                                        }
                                    } else {
                                        com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                    }
                                }
                            } else {
                                if (!v2.b()) {
                                    com.yunke.aioutbound.view.setting.SettingViewModel v0_32 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                                    if (v0_32 != null) {
                                        int v11_30 = p11.g();
                                        if (v11_30 != 0) {
                                            v2_0 = v11_30.booleanValue();
                                        }
                                        z34 v1_39 = v0_32.f;
                                        if (v1_39 != null) {
                                            v1_39.f0((v2_0 ^ 1));
                                        }
                                        v0_32.e();
                                    }
                                } else {
                                    com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                                }
                            }
                        } else {
                            com.yunke.aioutbound.view.setting.SettingViewModel v0_34 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                            if (v0_34 != null) {
                                int v11_33 = p11.g();
                                if (v11_33 != 0) {
                                    v2_0 = v11_33.booleanValue();
                                }
                                z34 v1_42 = v0_34.f;
                                if (v1_42 != null) {
                                    v1_42.r0((v2_0 ^ 1));
                                }
                                v0_34.e();
                            }
                        }
                    } else {
                        if (!v2.b()) {
                            com.yunke.aioutbound.view.setting.SettingViewModel v0_37 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                            if (v0_37 != null) {
                                int v11_35 = p11.g();
                                if (v11_35 != 0) {
                                    v2_0 = v11_35.booleanValue();
                                }
                                z34 v1_43 = v0_37.f;
                                if (v1_43 != null) {
                                    v1_43.w0((v2_0 ^ 1));
                                }
                                v0_37.e();
                            }
                        } else {
                            com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, this.getContext(), this.getString(com.yunke.lib_common.R$string.upgrade_product_package), 0, 4, 0);
                        }
                    }
                } else {
                    com.yunke.aioutbound.view.setting.SettingViewModel v0_39 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                    if (v0_39 != null) {
                        int v11_39;
                        int v11_38 = p11.g();
                        if (v11_38 == 0) {
                            v11_39 = 1;
                        } else {
                            v11_39 = v11_38.booleanValue();
                        }
                        z34 v1_47 = v0_39.f;
                        if (v1_47 != null) {
                            v1_47.n0((v11_39 ^ 1));
                        }
                        v0_39.e();
                    }
                }
            } else {
                com.yunke.aioutbound.view.setting.SettingViewModel v0_41 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
                if (v0_41 != null) {
                    int v11_41 = p11.g();
                    if (v11_41 != 0) {
                        v2_0 = v11_41.booleanValue();
                    }
                    z34 v1_48 = v0_41.f;
                    if (v1_48 != null) {
                        v1_48.h0((v2_0 ^ 1));
                    }
                    v0_41.e();
                }
            }
        } else {
            com.yunke.aioutbound.view.setting.SettingViewModel v0_43 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
            if (v0_43 != null) {
                int v11_43 = p11.g();
                if (v11_43 != 0) {
                    v2_0 = v11_43.booleanValue();
                }
                z34 v1_50 = v0_43.f;
                if (v1_50 != null) {
                    v1_50.i0((v2_0 ^ 1));
                }
                v0_43.e();
                wy3.P();
            }
        }
        int v11_46 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v11_46 != 0) {
            v11_46.d(this.getContext());
        }
        return;
    }

    public static synthetic void t(androidx.activity.result.ActivityResult p0)
    {
        com.yunke.aioutbound.view.setting.SettingActivity.fileChooserLauncher$lambda$0(p0);
        return;
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.setting.SettingActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    private final void updateItem(String p13, String p14)
    {
        java.util.Iterator v0_3 = ((Iterable) this.getMAdapter().getList());
        java.util.ArrayList v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_3));
        java.util.Iterator v0_1 = v0_3.iterator();
        int v3 = 0;
        int v4 = 0;
        while (v0_1.hasNext()) {
            java.util.ArrayList v5_1 = v0_1.next();
            int v6 = (v4 + 1);
            if (v4 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            java.util.ArrayList v5_3 = ((c44) v5_1).a();
            java.util.ArrayList v7_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v5_3));
            int v8_1 = v5_3.size();
            int v9 = 0;
            while (v9 < v8_1) {
                kotlin.Unit v10_0 = v5_3.get(v9);
                v9++;
                kotlin.Unit v10_1 = ((u34) v10_0);
                if (kotlin.jvm.internal.Intrinsics.areEqual(v10_1.h(), p13)) {
                    v10_1.p(p14);
                    v3 = v4;
                }
                v7_1.add(kotlin.Unit.INSTANCE);
            }
            v1_1.add(v7_1);
            v4 = v6;
        }
        this.getMAdapter().notifyItemChanged(v3);
        return;
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.setting.SettingActivity p0)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setDatePeriod$lambda$0(p0);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.setting.SettingActivity p0, Integer p1)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.setting.SettingActivity p0, String p1, int p2)
    {
        return com.yunke.aioutbound.view.setting.SettingActivity.setItemClick$lambda$0(p0, p1, p2);
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.setting.adapter.SettingListAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySettingBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.setting.SettingViewModel v0_14 = this.getToolBarView();
        if (v0_14 != null) {
            kotlinx.coroutines.CoroutineScope v1_25 = this.getString(com.yunke.lib_common.R$string.product_application_settings);
            v1_25.getClass();
            v0_14.setTitleText(v1_25);
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v0_11 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1084227584);
        kotlinx.coroutines.CoroutineScope v1_16 = ((com.yunke.aioutbound.databinding.ActivitySettingBinding) this.viewBinding());
        int v2_2 = 0;
        if (v1_16 != null) {
            kotlinx.coroutines.CoroutineScope v1_18 = v1_16.recyclerView;
            if (v1_18 != null) {
                ee.x(v0_11, 0, v0_11, 0, v1_18);
            }
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v0_13 = 5;
        kotlinx.coroutines.CoroutineScope v1_17 = 5;
        while (v1_17 < 301) {
            if ((v1_17 % 5) == 0) {
                this.mTimeList.add(Integer.valueOf(v1_17));
            }
            v1_17++;
        }
        kotlinx.coroutines.CoroutineScope v1_15 = 1;
        while (v1_15 < 11) {
            this.mLevelList.add(Integer.valueOf(v1_15));
            v1_15++;
        }
        while (v0_13 < 61) {
            this.mTimeOutList.add(Integer.valueOf(v0_13));
            this.mAITimeOutList.add(Integer.valueOf(v0_13));
            v0_13++;
        }
        this.mOutNoAnswerList.add(Integer.valueOf(0));
        this.mOutNoAnswerList.add(Integer.valueOf(10));
        this.mOutNoAnswerList.add(Integer.valueOf(15));
        this.mOutNoAnswerList.add(Integer.valueOf(30));
        this.mOutNoAnswerList.add(Integer.valueOf(45));
        this.mOutNoAnswerList.add(Integer.valueOf(60));
        com.yunke.aioutbound.view.setting.SettingViewModel v0_12 = "00:00";
        int v3_6 = 0;
        while(true) {
            a54 v4_13 = this.mTimePeriodList;
            if (v3_6 >= 96) {
                break;
            }
            v4_13.add(v0_12);
            v0_12 = com.yunke.lib_common.util.DateUtil.INSTANCE.getNextTimeInterval(this.TIME_PATTERN, v0_12, 15);
            v3_6++;
        }
        v4_13.add("23:59");
        com.yunke.aioutbound.view.setting.SettingViewModel v0_23 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_type", "glm-4.5-airx");
        kotlinx.coroutines.CoroutineScope v1_28 = ((Iterable) this.glmList);
        int v3_23 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_28));
        kotlinx.coroutines.CoroutineScope v1_29 = v1_28.iterator();
        a54 v4_9 = 0;
        while (v1_29.hasNext()) {
            int v5_2 = v1_29.next();
            int v6_1 = (v4_9 + 1);
            if (v4_9 < null) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v5_2), v0_23)) {
                this.glmPosition = v4_9;
            }
            v3_23.add(kotlin.Unit.INSTANCE);
            v4_9 = v6_1;
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v0 = i61.a;
        com.yunke.aioutbound.view.setting.SettingViewModel v0_24 = i61.f();
        if (!((java.util.Collection) v0_24).isEmpty()) {
            this.doubaoVoiceValues.clear();
            this.doubaoVoiceNames.clear();
            com.yunke.aioutbound.view.setting.SettingViewModel v0_2 = ((Iterable) v0_24).iterator();
            while (v0_2.hasNext()) {
                kotlinx.coroutines.CoroutineScope v1_3 = ((com.yunke.module_api.bean.SpeakerItem) v0_2.next());
                this.doubaoVoiceValues.add(v1_3.getVoiceKey());
                this.doubaoVoiceNames.add(v1_3.getVoiceValue());
            }
        }
        kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        com.yunke.aioutbound.view.setting.SettingViewModel v0_7 = com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_text_voice_type", "zh_female_xiaohe_jupiter_bigtts");
        kotlinx.coroutines.CoroutineScope v1_8 = ((Iterable) this.doubaoVoiceValues);
        int v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_8));
        kotlinx.coroutines.CoroutineScope v1_9 = v1_8.iterator();
        while (v1_9.hasNext()) {
            a54 v4_5 = v1_9.next();
            int v5_1 = (v2_2 + 1);
            if (v2_2 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(((String) v4_5), v0_7)) {
                this.doubaoVoicePos = v2_2;
            }
            v3_4.add(kotlin.Unit.INSTANCE);
            v2_2 = v5_1;
        }
        com.yunke.aioutbound.view.setting.SettingViewModel v0_9 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_9 != null) {
            android.content.Context v7_1 = this.getContext();
            v7_1.getClass();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_9), 0, 0, new a54(v0_9, v7_1, 0), 3, 0);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onDestroy()
    {
        super.onDestroy();
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p1, int p2, u34 p3)
    {
        p1.getClass();
        p3.getClass();
        String v1_2 = p1.getId();
        if (v1_2 != jo3.rootView) {
            if (v1_2 == jo3.mSwitch) {
                this.setSwitch(p3);
            }
            return;
        } else {
            this.setItemClick(p3.h());
            return;
        }
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.aioutbound.view.setting.SettingViewModel v0_1 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_1 != null) {
            v0_1.d(this.getContext());
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_14 = v0_6.a;
            if (v0_14 != null) {
                v0_14.observe(this, new k04(4, new n34(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(4, new n34(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.d;
            if (v0_7 != null) {
                v0_7.observe(this, new k04(4, new n34(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_9 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_9 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_9.c;
            if (v0_10 != null) {
                v0_10.observe(this, new k04(4, new n34(this, 3)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_12 = ((com.yunke.aioutbound.view.setting.SettingViewModel) this.viewModel());
        if (v0_12 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_13 = v0_12.e;
            if (v0_13 != null) {
                v0_13.observe(this, new k04(4, new n34(this, 4)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_15 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_15.with("event_sound_cloning").observe(this, new k04(4, new n34(this, 5)));
        v0_15.with("event_glm").observe(this, new k04(4, new n34(this, 6)));
        return;
    }
}
