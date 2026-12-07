package com.yunke.aioutbound.view.main.model;
public final class ModelSettingActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final java.util.List mAITimeOutList;
    public int mCallType;
    private int mGlmPosition;
    private final java.util.List mLevelList;
    private final java.util.List mOutNoAnswerList;
    private final java.util.List mSoundSensitivityList;
    private final java.util.List mSoundSensitivityMsList;
    private final java.util.List mTimeList;
    public String mTitle;

    public ModelSettingActivity()
    {
        this.mTitle = "";
        this.mCallType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.mTimeList = new java.util.ArrayList();
        this.mOutNoAnswerList = new java.util.ArrayList();
        this.mAITimeOutList = new java.util.ArrayList();
        this.mLevelList = new java.util.ArrayList();
        Integer v3 = "1.5";
        this.mSoundSensitivityList = kotlin.collections.CollectionsKt.listOf(new String[] {"0.5", "3.0"}));
        Integer v1_1 = Integer.valueOf(500);
        Integer.valueOf(1000);
        Integer.valueOf(1500);
        Integer.valueOf(2000);
        Integer.valueOf(2500);
        this.mSoundSensitivityMsList = kotlin.collections.CollectionsKt.listOf(new Integer[] {v1_1, Integer.valueOf(3000)}));
        return;
    }

    public static synthetic kotlin.Unit A(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, java.util.List p1, int p2)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.showMaxCallDurationDialog$lambda$1(p0, p1, p2);
    }

    public static synthetic kotlin.Unit B(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit C(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$5(p0, p1);
    }

    public static synthetic kotlin.Unit D(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit E(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit F(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$9(p0, p1);
    }

    public static synthetic kotlin.Unit G(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.HangupTaskConfigBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$7(p0, p1);
    }

    public static synthetic kotlin.Unit H(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$10(p0, p1);
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic java.util.List access$getMAITimeOutList$p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return p0.mAITimeOutList;
    }

    public static final synthetic java.util.List access$getMOutNoAnswerList$p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return p0.mOutNoAnswerList;
    }

    public static final synthetic java.util.List access$getMSoundSensitivityMsList$p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return p0.mSoundSensitivityMsList;
    }

    public static final synthetic java.util.List access$getMTimeList$p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return p0.mTimeList;
    }

    public static final synthetic void access$setMGlmPosition$p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, int p1)
    {
        p0.mGlmPosition = p1;
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.model.ModelSettingViewModel access$viewModel(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p0.viewModel());
    }

    private final android.os.Bundle callTypeBundle()
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("type", this.mCallType);
        return v0_1;
    }

    private final void handleHangupTaskUpdated(com.yunke.module_api.bean.HangupTaskConfigBean p23)
    {
        if ((p23 != null) && (p23.getEditCallType() == this.mCallType)) {
            com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
            if (v1_2 != null) {
                com.yunke.module_api.bean.ModelConfigBean v2_0 = v1_2.k();
                if (v2_0 != null) {
                    int v3_2;
                    int v3_0 = v2_0.getHangupTaskConfig();
                    if (v3_0 == 0) {
                        v3_2 = tm2.p();
                    } else {
                        if (((java.util.Collection) v3_0).isEmpty()) {
                            v3_0 = 0;
                        }
                        if (v3_0 == 0) {
                        } else {
                            v3_2 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) v3_0));
                            if (v3_2 == 0) {
                            }
                        }
                    }
                    int v11 = v3_2;
                    int v3_3 = v11.iterator();
                    int v4_3 = 0;
                    while (v3_3.hasNext()) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.module_api.bean.HangupTaskConfigBean) v3_3.next()).getType(), p23.getType())) {
                            v4_3++;
                        }
                        if (v4_3 < 0) {
                            v11.add(p23);
                        } else {
                            v11.set(v4_3, p23);
                        }
                        v1_2.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v2_0, 0, 0, 0, 0, 0, 0, 0, 0, v11, 0, 0, 0, 0, 0, 0, 0, 0, 130815, 0);
                        v1_2.o();
                        v1_2.r();
                    }
                    v4_3 = -1;
                }
            }
        }
        return;
    }

    private final void handleSpeechStyleUpdated(com.yunke.module_api.bean.SpeechStyleEvent p29)
    {
        if ((p29 != null) && (p29.getCallType() == this.mCallType)) {
            com.yunke.aioutbound.view.main.model.ModelSettingViewModel v0_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
            if (v0_2 != null) {
                int v1_0;
                ro2 v7_2 = p29.getStyle();
                v7_2.getClass();
                int v12_0 = v0_2.k();
                if (v12_0 != 0) {
                    int v1_2;
                    int v1_1 = v12_0.getVoiceConfig();
                    if (v1_1 == 0) {
                        v1_2 = 0;
                    } else {
                        v1_2 = v1_1.getByWorkModel(v12_0.getWorkModel());
                    }
                    if (v1_2 == 0) {
                        v1_2 = new com.yunke.module_api.bean.VoiceConfigBean(v12_0.getWorkModel(), "", "", 0, 0, 0, 0, 0, 128, 0);
                    }
                    com.yunke.module_api.bean.ModelConfigBean v2_3;
                    int v1_4 = com.yunke.module_api.bean.VoiceConfigBean.copy$default(v1_2, 0, 0, 0, 0, 0, v7_2, 0, 0, 223, 0);
                    com.yunke.module_api.bean.VoiceConfigTypeBean v14_2 = v12_0.getVoiceConfig();
                    if (v14_2 == null) {
                        v2_3 = com.yunke.module_api.bean.VoiceConfigTypeBean.Companion.empty();
                    } else {
                        v2_3 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v14_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                        if (v2_3 == null) {
                        }
                    }
                    com.yunke.module_api.bean.VoiceConfigTypeBean v14_3 = v2_3;
                    v14_3.setByWorkModel(v12_0.getWorkModel(), v1_4);
                    v1_0 = 0;
                    com.yunke.module_api.bean.ModelConfigBean v2_6 = com.yunke.module_api.bean.ModelConfigBean.copy$default(v12_0, 0, 0, 0, 0, 0, v14_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0);
                    v0_2.g = v2_6;
                    if (v2_6 != null) {
                        tm2.E0(v2_6);
                    }
                } else {
                    v1_0 = 0;
                }
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ro2(v1_0, v0_2, v1_0), 2, 0);
                v0_2.r();
            }
        }
        return;
    }

    private final void handleVoiceSelected(com.yunke.module_api.bean.TimbreBean p28)
    {
        if ((p28 != null) && (p28.getCallType() == this.mCallType)) {
            com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
            if (v1_2 != null) {
                String v2_1 = tm2.E(v1_2.e);
                if (com.yunke.module_api.bean.WorkModelEnum.Companion.isXiaoOuFamily(tm2.F(v1_2.e))) {
                    String v3_3 = p28.getVoiceId();
                    if (v3_3 != null) {
                        if (v3_3.length() <= 0) {
                            v3_3 = 0;
                        }
                        if (v3_3 != null) {
                            g55.k(v1_2.e, v3_3, p28.getName());
                        }
                    }
                }
                kotlinx.coroutines.CoroutineDispatcher v7_1 = v1_2.k();
                String v3_1 = "";
                if (v7_1 != null) {
                    com.yunke.module_api.bean.ModelConfigBean v5_4;
                    com.yunke.module_api.bean.ModelConfigBean v5_3 = v7_1.getVoiceConfig();
                    if (v5_3 == null) {
                        v5_4 = 0;
                    } else {
                        v5_4 = v5_3.getByWorkModel(v7_1.getWorkModel());
                    }
                    int v9_3;
                    if (v5_4 != null) {
                        v9_3 = v5_4;
                    } else {
                        int v10_2;
                        int v9_4 = v7_1.getWorkModel();
                        com.yunke.module_api.bean.ModelConfigBean v5_5 = p28.getVoiceId();
                        if (v5_5 != null) {
                            v10_2 = v5_5;
                        } else {
                            v10_2 = "";
                        }
                        int v11_2;
                        com.yunke.module_api.bean.ModelConfigBean v5_6 = p28.getName();
                        if (v5_6 != null) {
                            v11_2 = v5_6;
                        } else {
                            v11_2 = "";
                        }
                        v9_3 = new com.yunke.module_api.bean.VoiceConfigBean(v9_4, v10_2, v11_2, 0, 0, 0, 0, 0, 128, 0);
                    }
                    int v11_3;
                    com.yunke.module_api.bean.ModelConfigBean v5_7 = p28.getVoiceId();
                    if (v5_7 != null) {
                        v11_3 = v5_7;
                    } else {
                        v11_3 = "";
                    }
                    int v12_3;
                    com.yunke.module_api.bean.ModelConfigBean v5_8 = p28.getName();
                    if (v5_8 != null) {
                        v12_3 = v5_8;
                    } else {
                        v12_3 = "";
                    }
                    String v6_0;
                    com.yunke.module_api.bean.ModelConfigBean v5_9 = com.yunke.module_api.bean.VoiceConfigBean.copy$default(v9_3, 0, v11_3, v12_3, 0, 0, 0, 0, 0, 249, 0);
                    int v8_4 = v7_1.getVoiceConfig();
                    if (v8_4 == 0) {
                        v6_0 = com.yunke.module_api.bean.VoiceConfigTypeBean.Companion.empty();
                    } else {
                        v6_0 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v8_4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                        if (v6_0 == null) {
                        }
                    }
                    com.yunke.module_api.bean.VoiceConfigTypeBean v13_1 = v6_0;
                    v13_1.setByWorkModel(v7_1.getWorkModel(), v5_9);
                    com.yunke.module_api.bean.ModelConfigBean v5_0 = com.yunke.module_api.bean.ModelConfigBean.copy$default(v7_1, 0, 0, 0, 0, 0, v13_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0);
                    v1_2.g = v5_0;
                    if (v5_0 != null) {
                        tm2.E0(v5_0);
                    }
                }
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v1_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ro2(p28, v1_2, 0), 2, 0);
                int v4_0 = v1_2.e;
                android.content.Context v0_1 = p28.getVoiceId();
                if (v0_1 != null) {
                    v3_1 = v0_1;
                }
                sk.a(v4_0, v1_2.getContext(), v2_1, v3_1);
                v1_2.r();
            }
        }
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.onNoiseReductionLevel$lambda$1(p0, p1);
    }

    private final void onAiAmbientSoundType(String p7)
    {
        java.util.List v0 = tm2.l;
        java.util.List v1_2 = ((Iterable) v0);
        int v2_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_2));
        java.util.List v1_3 = v1_2.iterator();
        while (v1_3.hasNext()) {
            String v3_5 = ((String) v1_3.next());
            android.content.Context v4_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
            if (v4_2 != null) {
                v3_5 = v4_2.f(v3_5);
            }
            v2_4.add(v3_5);
        }
        java.util.List v1_1 = kotlin.collections.CollectionsKt.toMutableList(v2_4);
        int v2_2 = kotlin.ranges.RangesKt.coerceAtLeast(v0.indexOf(tm2.f()), 0);
        String v3_3 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new vn2(this, v0));
        v3_3.d();
        v3_3.f(p7);
        v3_3.e(v1_1, v2_2);
        return;
    }

    private static final kotlin.Unit onAiAmbientSoundType$lambda$1(java.util.List p28, com.yunke.aioutbound.view.main.model.ModelSettingActivity p29, int p30)
    {
        if ((p30 >= 0) && (p30 < ((java.util.Collection) p28).size())) {
            com.yunke.aioutbound.view.main.model.ModelSettingViewModel v2_0 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p29.viewModel());
            if (v2_0 != null) {
                String v7_1 = ((String) p28.get(p30));
                v7_1.getClass();
                com.yunke.module_api.bean.ModelConfigBean v0_2 = v2_0.k();
                if (v0_2 != null) {
                    com.yunke.module_api.bean.CommonConfigBean v3 = v0_2.getCommonConfig();
                    v3.getClass();
                    v2_0.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v0_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v3, 0, 0, 0, v7_1, 0, 0, 0, 0, 247, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
                }
                v2_0.o();
                v2_0.r();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void onAiStartDelay(String p3)
    {
        com.yunke.aioutbound.dialog.AiStartDelayDialog v3_1 = new com.yunke.aioutbound.dialog.AiStartDelayDialog(this.getContext());
        v3_1.f(kotlin.ranges.RangesKt.coerceAtLeast(tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()).getAiStartDelaySec(), 0));
        v3_1.c = new un2(this, 4);
        v3_1.setWindow();
        return;
    }

    private static final kotlin.Unit onAiStartDelay$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p21, int p22)
    {
        kotlin.Unit v0_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p21.viewModel());
        if (v0_1 != null) {
            com.yunke.module_api.bean.ModelConfigBean v1_1 = v0_1.k();
            if (v1_1 != null) {
                int v2_1 = v1_1.getDirectionConfig();
                v2_1.getClass();
                v0_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_1, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, 0, 0, 0, 0, 0, 0, 0, 0, kotlin.ranges.RangesKt.coerceAtLeast(p22, 0), 0, 0, 0, 3839, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
            }
            v0_1.o();
            v0_1.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void onAskWaitingTime()
    {
        wn2 v0_1 = new java.util.ArrayList();
        int v2_1 = 1;
        int v3 = 0;
        while (v2_1 < 31) {
            v0_1.add(this.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(v2_1)})));
            if (v2_1 == tm2.h(this.mCallType)) {
                v3 = (v2_1 - 1);
            }
            v2_1++;
        }
        int v2_0 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v2_0.show();
        v2_0.c(v0_1, v3);
        v2_0.b = new wn2(this, 0);
        return;
    }

    private final void onAutoHangUpWaitTime(String p9)
    {
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_1 = ((Iterable) this.mAITimeOutList);
        android.content.Context v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_1));
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_4 = v0_1.iterator();
        int v3 = 0;
        int v4_0 = 0;
        while (v0_4.hasNext()) {
            int v5_1 = v0_4.next();
            int v6 = (v4_0 + 1);
            if (v4_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (((Number) v5_1).intValue() == tm2.e(this.mCallType)) {
                v3 = v4_0;
            }
            v1_2.add(kotlin.Unit.INSTANCE);
            v4_0 = v6;
        }
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_3 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
        v0_3.c();
        v0_3.e(p9);
        v0_3.d(this.mAITimeOutList, v3);
        v0_3.b = new xn2(this, 0);
        return;
    }

    private final void onDelayedInterruption()
    {
        yn2 v1_1 = new java.util.ArrayList();
        java.util.ArrayList v2 = i61.e();
        com.yunke.aioutbound.dialog.DataWheelDialog v3_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2));
        android.content.Context v4_0 = v2.size();
        int v6 = 0;
        int v7_0 = 0;
        int v8 = 0;
        while (v8 < v4_0) {
            long v9_0 = v2.get(v8);
            v8++;
            int v10 = (v7_0 + 1);
            if (v7_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            long v11 = ((Number) v9_0).longValue();
            v1_1.add(this.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {String.valueOf(v11)})));
            if (v11 == (tm2.k(this.mCallType) / 1000)) {
                v6 = v7_0;
            }
            v3_3.add(kotlin.Unit.INSTANCE);
            v7_0 = v10;
        }
        com.yunke.aioutbound.dialog.DataWheelDialog v3_1 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v3_1.show();
        v3_1.c(v1_1, v6);
        v3_1.b = new yn2(v2, this, 0);
        return;
    }

    private final void onDialInterval(String p9)
    {
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_1 = ((Iterable) this.mTimeList);
        android.content.Context v1_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_1));
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_4 = v0_1.iterator();
        int v3 = 0;
        int v4_0 = 0;
        while (v0_4.hasNext()) {
            int v5_1 = v0_4.next();
            int v6 = (v4_0 + 1);
            if (v4_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v5_3 = ((Number) v5_1).intValue();
            int v7_1 = tm2.t(this.mCallType);
            if (v7_1 != 0) {
                int v7_2 = v7_1.getDirectionConfig();
                if ((v7_2 != 0) && (v5_3 == v7_2.getDialInterval())) {
                    v3 = v4_0;
                }
            }
            v1_2.add(kotlin.Unit.INSTANCE);
            v4_0 = v6;
        }
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_3 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
        v0_3.c();
        v0_3.e(p9);
        v0_3.d(this.mTimeList, v3);
        v0_3.b = new zn2(this, 0);
        return;
    }

    private final void onDoubaoDialect()
    {
        kotlin.enums.EnumEntries v0 = z81.e;
        fj2 v1_7 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0));
        int v2_4 = v0.iterator();
        while (v2_4.hasNext()) {
            v1_7.add(((z81) v2_4.next()).a(this.getContext()));
        }
        int v2_1 = new java.util.ArrayList(v1_7);
        com.yunke.aioutbound.dialog.DataWheelDialog v3_2 = tm2.i(this.mCallType).getDoubaoDialect();
        z81.a.getClass();
        fj2 v1_4 = kotlin.ranges.RangesKt.coerceAtLeast(v0.indexOf(b3.k(v3_2)), 0);
        com.yunke.aioutbound.dialog.DataWheelDialog v3_5 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v3_5.show();
        v3_5.c(v2_1, v1_4);
        v3_5.b = new fj2(5, this, v0);
        return;
    }

    private final void onEditPersonaInfo(String p7)
    {
        String v0_10 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        String v1_0 = "";
        if (v0_10 != null) {
            int v3_1;
            p7.getClass();
            String v2_3 = da3.a();
            int v3_25 = v0_10.getContext();
            String v4 = 0;
            if (v3_25 == 0) {
                v3_1 = 0;
            } else {
                v3_1 = v3_25.getString(com.yunke.lib_common.R$string.name);
            }
            String v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_1)) {
                int v3_5;
                int v3_4 = v0_10.getContext();
                if (v3_4 == 0) {
                    v3_5 = 0;
                } else {
                    v3_5 = v3_4.getString(com.yunke.lib_common.R$string.nick_name);
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_5)) {
                    int v3_8;
                    int v3_7 = v0_10.getContext();
                    if (v3_7 == 0) {
                        v3_8 = 0;
                    } else {
                        v3_8 = v3_7.getString(com.yunke.lib_common.R$string.wx_no);
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_8)) {
                        int v3_11;
                        int v3_10 = v0_10.getContext();
                        if (v3_10 == 0) {
                            v3_11 = 0;
                        } else {
                            v3_11 = v3_10.getString(com.yunke.lib_common.R$string.phone_number);
                        }
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_11)) {
                            int v3_14;
                            int v3_13 = v0_10.getContext();
                            if (v3_13 == 0) {
                                v3_14 = 0;
                            } else {
                                v3_14 = v3_13.getString(com.yunke.lib_common.R$string.position);
                            }
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_14)) {
                                int v3_17;
                                int v3_16 = v0_10.getContext();
                                if (v3_16 == 0) {
                                    v3_17 = 0;
                                } else {
                                    v3_17 = v3_16.getString(com.yunke.lib_common.R$string.personal_skills);
                                }
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_17)) {
                                    int v3_20;
                                    int v3_19 = v0_10.getContext();
                                    if (v3_19 == 0) {
                                        v3_20 = 0;
                                    } else {
                                        v3_20 = v3_19.getString(com.yunke.lib_common.R$string.remark1);
                                    }
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_20)) {
                                        int v3_23;
                                        int v3_22 = v0_10.getContext();
                                        if (v3_22 == 0) {
                                            v3_23 = 0;
                                        } else {
                                            v3_23 = v3_22.getString(com.yunke.lib_common.R$string.remark2);
                                        }
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_23)) {
                                            int v3_27;
                                            int v3_26 = v0_10.getContext();
                                            if (v3_26 == 0) {
                                                v3_27 = 0;
                                            } else {
                                                v3_27 = v3_26.getString(com.yunke.lib_common.R$string.remark3);
                                            }
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v3_27)) {
                                                String v0_1 = v0_10.getContext();
                                                if (v0_1 != null) {
                                                    v4 = v0_1.getString(com.yunke.lib_common.R$string.remark4);
                                                }
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, v4)) {
                                                    v0_3 = "";
                                                } else {
                                                    v0_3 = v2_3.getRemark4();
                                                }
                                            } else {
                                                v0_3 = v2_3.getRemark3();
                                            }
                                        } else {
                                            v0_3 = v2_3.getRemark2();
                                        }
                                    } else {
                                        v0_3 = v2_3.getRemark1();
                                    }
                                } else {
                                    v0_3 = v2_3.getSkills();
                                }
                            } else {
                                v0_3 = v2_3.getPosition();
                            }
                        } else {
                            v0_3 = v2_3.getCellphone();
                        }
                    } else {
                        v0_3 = v2_3.getWechat();
                    }
                } else {
                    v0_3 = v2_3.getNickname();
                }
            } else {
                v0_3 = v2_3.getName();
            }
            if (v0_3 != null) {
                v1_0 = v0_3;
            }
        }
        new com.yunke.module_base.view.dialog.EditDialog(this.getContext()).onShow().setTitle(p7).setHide(this.getString(com.yunke.lib_common.R$string.please_enter_s, new Object[] {p7}))).setContent(v1_0).setOnClickListener(new ao2(this, p7));
        return;
    }

    private final void onGlmType()
    {
        com.yunke.aioutbound.dialog.DataWheelDialog v0_1 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v0_1.show();
        v0_1.c(ip1.a(), this.mGlmPosition);
        v0_1.b = new bo2(this);
        return;
    }

    private final void onNoiseReductionLevel(String p9)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.aioutbound.dialog.DataSelectWindow v1_3 = ((Iterable) this.mLevelList);
        android.content.Context v2_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_3));
        com.yunke.aioutbound.dialog.DataSelectWindow v1_4 = v1_3.iterator();
        un2 v3_0 = 0;
        int v4_0 = 0;
        while (v1_4.hasNext()) {
            int v5_2 = v1_4.next();
            int v6 = (v4_0 + 1);
            if (v4_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v5_4 = ((Number) v5_2).intValue();
            if (v5_4 == tm2.k0()) {
                v3_0 = v4_0;
            }
            int v4_4 = this.getString(com.yunke.lib_common.R$string.noise_reduction_level_unit);
            StringBuilder v7_2 = new StringBuilder();
            v7_2.append(v5_4);
            v7_2.append(v4_4);
            v2_2.add(Boolean.valueOf(v0_1.add(v7_2.toString())));
            v4_0 = v6;
        }
        com.yunke.aioutbound.dialog.DataSelectWindow v1_2 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new un2(this, 2));
        v1_2.d();
        v1_2.f(p9);
        v1_2.e(v0_1, v3_0);
        return;
    }

    private static final kotlin.Unit onNoiseReductionLevel$lambda$1(com.yunke.aioutbound.view.main.model.ModelSettingActivity p26, int p27)
    {
        kotlin.Unit v0_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p26.viewModel());
        if (v0_1 != null) {
            int v5 = ((Number) p26.mLevelList.get(p27)).intValue();
            com.yunke.module_api.bean.ModelConfigBean v1_0 = v0_1.k();
            if (v1_0 != null) {
                com.yunke.module_api.bean.CommonConfigBean v2_0 = v1_0.getCommonConfig();
                v2_0.getClass();
                v0_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v2_0, 0, 0, v5, 0, 0, 0, 0, 0, 251, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
            }
            v0_1.o();
            v0_1.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void onOpenAIAsrLanguage()
    {
        co2 v1_0;
        java.util.List v0 = w43.c;
        co2 v1_4 = tm2.t(this.mCallType);
        if (v1_4 == null) {
            v1_0 = 0;
        } else {
            co2 v1_7 = v1_4.getCallConfig();
            if (v1_7 == null) {
            } else {
                v1_0 = v1_7.getAsrLanguage();
            }
        }
        co2 v1_1 = w43.i(v1_0);
        java.util.List v2_0 = v0.iterator();
        com.yunke.aioutbound.dialog.DataWheelDialog v4_0 = 0;
        while (v2_0.hasNext()) {
            if (!kotlin.text.StringsKt.v(((t43) v2_0.next()).a, v1_1)) {
                v4_0++;
            }
            co2 v1_3 = kotlin.ranges.RangesKt.coerceAtLeast(v4_0, 0);
            java.util.List v2_2 = ((Iterable) v0);
            com.yunke.aioutbound.dialog.DataWheelDialog v4_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_2));
            java.util.List v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                v4_2.add(((t43) v2_3.next()).a(this.getContext()));
            }
            java.util.List v2_4 = kotlin.collections.CollectionsKt.toMutableList(v4_2);
            com.yunke.aioutbound.dialog.DataWheelDialog v4_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v4_4.show();
            v4_4.c(v2_4, v1_3);
            v4_4.b = new co2(this, v0, 0);
            return;
        }
        v4_0 = -1;
    }

    private final void onOpenAIVadPrefixPadding()
    {
        co2 v1_0;
        java.util.List v0 = w43.d();
        co2 v1_7 = tm2.t(this.mCallType);
        if (v1_7 == null) {
            v1_0 = 0;
        } else {
            co2 v1_8 = v1_7.getCallConfig();
            if (v1_8 == null) {
            } else {
                v1_0 = Integer.valueOf(v1_8.getLeadingFillMs());
            }
        }
        co2 v1_3 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.CollectionsKt.m(v0, v1_0), 0);
        com.yunke.aioutbound.dialog.DataWheelDialog v2_2 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v2_2.show();
        int v3_2 = ((Iterable) v0);
        java.util.ArrayList v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_2));
        int v3_3 = v3_2.iterator();
        while (v3_3.hasNext()) {
            v4_1.add(this.getString(com.yunke.lib_common.R$string.milliseconds_format, new Object[] {String.valueOf(((Number) v3_3.next()).intValue())})));
        }
        v2_2.c(kotlin.collections.CollectionsKt.toMutableList(v4_1), v1_3);
        v2_2.b = new co2(this, v0, 1);
        return;
    }

    private final void onOpenAIVadSilenceDuration()
    {
        co2 v1_0;
        java.util.List v0 = w43.e();
        co2 v1_7 = tm2.t(this.mCallType);
        if (v1_7 == null) {
            v1_0 = 0;
        } else {
            co2 v1_8 = v1_7.getCallConfig();
            if (v1_8 == null) {
            } else {
                v1_0 = Integer.valueOf(v1_8.getSilenceDetectMs());
            }
        }
        co2 v1_3 = kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.CollectionsKt.m(v0, v1_0), 0);
        com.yunke.aioutbound.dialog.DataWheelDialog v2_2 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v2_2.show();
        int v3_2 = ((Iterable) v0);
        java.util.ArrayList v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_2));
        int v3_3 = v3_2.iterator();
        while (v3_3.hasNext()) {
            v4_1.add(this.getString(com.yunke.lib_common.R$string.milliseconds_format, new Object[] {String.valueOf(((Number) v3_3.next()).intValue())})));
        }
        v2_2.c(kotlin.collections.CollectionsKt.toMutableList(v4_1), v1_3);
        v2_2.b = new co2(this, v0, 2);
        return;
    }

    private final void onOpenAIVadThreshold()
    {
        co2 v1_0;
        java.util.List v0 = w43.f();
        co2 v1_6 = tm2.t(this.mCallType);
        if (v1_6 == null) {
            v1_0 = 0;
        } else {
            co2 v1_7 = v1_6.getCallConfig();
            if (v1_7 == null) {
            } else {
                v1_0 = Float.valueOf(v1_7.getVoiceSensitivity());
            }
        }
        com.yunke.aioutbound.dialog.DataWheelDialog v2_0 = v0.iterator();
        java.util.ArrayList v4_0 = 0;
        while (v2_0.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((Number) v2_0.next()).floatValue(), v1_0)) {
                v4_0++;
            }
            co2 v1_2 = kotlin.ranges.RangesKt.coerceAtLeast(v4_0, 0);
            com.yunke.aioutbound.dialog.DataWheelDialog v2_2 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v2_2.show();
            int v3_3 = ((Iterable) v0);
            java.util.ArrayList v4_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_3));
            int v3_4 = v3_3.iterator();
            while (v3_4.hasNext()) {
                v4_2.add(String.valueOf(((Number) v3_4.next()).floatValue()));
            }
            v2_2.c(kotlin.collections.CollectionsKt.toMutableList(v4_2), v1_2);
            v2_2.b = new co2(this, v0, 3);
            return;
        }
        v4_0 = -1;
    }

    private final void onOutgoingNoAnswerTimeout(String p8)
    {
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_1 = ((Iterable) this.mOutNoAnswerList);
        int v1_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_1));
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_4 = v0_1.iterator();
        int v2_1 = 0;
        int v3_1 = 0;
        while (v0_4.hasNext()) {
            int v4_1 = v0_4.next();
            int v5 = (v3_1 + 1);
            if (v3_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (((Number) v4_1).intValue() == tm2.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()).getNoAnswerTimeout()) {
                v2_1 = v3_1;
            }
            v1_3.add(kotlin.Unit.INSTANCE);
            v3_1 = v5;
        }
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_3 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
        v0_3.c();
        v0_3.e(p8);
        v0_3.d(this.mOutNoAnswerList, v2_1);
        v0_3.b = new wn2(this, 1);
        return;
    }

    private final void onSoundSensitivity()
    {
        xn2 v0_4;
        xn2 v0_8 = tm2.F(this.mCallType);
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU.getCode())) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_8, com.yunke.module_api.bean.WorkModelEnum.XIAO_OU_2.getCode()))) {
            v0_4 = tm2.i(this.mCallType).getAiVoiceSensitivityMs();
        } else {
            v0_4 = tm2.i(this.mCallType).getAiVoiceSensitivityMs();
        }
        xn2 v0_9 = this.mSoundSensitivityMsList.indexOf(Integer.valueOf(v0_4));
        if (v0_9 < null) {
            v0_9 = 1;
        }
        java.util.List v2_1 = ((Iterable) this.mSoundSensitivityList);
        com.yunke.aioutbound.dialog.DataWheelDialog v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_1));
        java.util.List v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            v3_1.add(this.getString(com.yunke.lib_common.R$string.seconds_format, new Object[] {((String) v2_2.next())})));
        }
        java.util.List v2_3 = kotlin.collections.CollectionsKt.toMutableList(v3_1);
        com.yunke.aioutbound.dialog.DataWheelDialog v3_3 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v3_3.show();
        v3_3.c(v2_3, v0_9);
        v3_3.b = new xn2(this, 1);
        return;
    }

    private final void onSpeakingSpeed(String p12)
    {
        java.util.List v2_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(tm2.F(this.mCallType), com.yunke.module_api.bean.WorkModelEnum.XIAO_MI.getCode())) {
            co2 v12_5 = new java.util.ArrayList();
            yn2 v0_1 = 0;
            while (v0_1 < 13) {
                v12_5.add(Float.valueOf((((float) ((v0_1 * 5) + 90)) / 1120403456)));
                v0_1++;
            }
            yn2 v0_3 = new java.util.ArrayList();
            com.yunke.aioutbound.dialog.DataWheelDialog v1_2 = tm2.A(this.mCallType);
            android.content.Context v3_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v12_5));
            android.widget.TextView v4_14 = v12_5.size();
            int v5_0 = 0;
            int v6 = 0;
            while (v6 < v4_14) {
                float v7_0 = v12_5.get(v6);
                v6++;
                int v8 = (v5_0 + 1);
                if (v5_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                float v7_2 = ((Number) v7_0).floatValue();
                v0_3.add(this.getString(com.yunke.lib_common.R$string.multiple, new Object[] {String.valueOf(v7_2)})));
                if (Math.abs((v7_2 - v1_2)) < 981668463) {
                    v2_0 = v5_0;
                }
                v3_3.add(kotlin.Unit.INSTANCE);
                v5_0 = v8;
            }
            com.yunke.aioutbound.dialog.DataWheelDialog v1_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v1_4.show();
            v1_4.c(v0_3, v2_0);
            v1_4.b = new yn2(this, v12_5);
            return;
        } else {
            yn2 v0_10 = kotlin.collections.CollectionsKt.toList(new kotlin.ranges.IntRange(1, 13));
            com.yunke.aioutbound.dialog.DataWheelDialog v1_11 = kotlin.ranges.RangesKt.coerceAtLeast(v0_10.indexOf(Integer.valueOf(j45.c())), 0);
            java.util.List v2_3 = ((Iterable) v0_10);
            android.content.Context v3_12 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_3));
            java.util.List v2_4 = v2_3.iterator();
            while (v2_4.hasNext()) {
                v3_12.add(String.valueOf(j45.d(((Number) v2_4.next()).intValue())));
            }
            java.util.List v2_1 = kotlin.collections.CollectionsKt.toMutableList(v3_12);
            android.content.Context v3_1 = new com.yunke.aioutbound.dialog.SpeechRateWheelDialog(this.getContext());
            v3_1.c();
            p12.getClass();
            android.widget.TextView v4_3 = ((com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding) v3_1.getMViewBinding());
            if (v4_3 != null) {
                android.widget.TextView v4_4 = v4_3.tvTitle;
                if (v4_4 != null) {
                    v4_4.setText(p12);
                }
            }
            co2 v12_2 = this.getString(com.yunke.lib_common.R$string.speaking_speed_unit);
            v12_2.getClass();
            android.widget.TextView v4_6 = ((com.yunke.aioutbound.databinding.DialogWheelSpeechRateBinding) v3_1.getMViewBinding());
            if (v4_6 != null) {
                android.widget.TextView v4_7 = v4_6.tvUnit;
                if (v4_7 != null) {
                    v4_7.setText(v12_2);
                }
            }
            v3_1.d(v2_1, v1_11);
            v3_1.b = new co2(this, v0_10, 4);
            return;
        }
    }

    private final void onTantanLanguage()
    {
        java.util.List v0_1 = uh4.b(uh4.f());
        co2 v1_4 = tm2.q(this.mCallType);
        int v2_0 = v0_1.iterator();
        android.content.Context v4_0 = 0;
        while (v2_0.hasNext()) {
            if (!kotlin.text.StringsKt.v(((th4) v2_0.next()).a, v1_4)) {
                v4_0++;
            }
            co2 v1_0 = kotlin.ranges.RangesKt.coerceAtLeast(v4_0, 0);
            int v2_2 = ((Iterable) v0_1);
            com.yunke.aioutbound.dialog.DataWheelDialog v3_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_2));
            int v2_3 = v2_2.iterator();
            while (v2_3.hasNext()) {
                v3_2.add(((th4) v2_3.next()).a(this.getContext()));
            }
            int v2_4 = kotlin.collections.CollectionsKt.toMutableList(v3_2);
            com.yunke.aioutbound.dialog.DataWheelDialog v3_4 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v3_4.show();
            v3_4.c(v2_4, v1_0);
            v3_4.b = new co2(this, v0_1, 5);
            return;
        }
        v4_0 = -1;
    }

    private final void onTantanLlmProfile()
    {
        int v0_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"flash", "plus"}));
        java.util.List v1_3 = kotlin.collections.CollectionsKt.listOf(new String[] {this.getString(com.yunke.lib_common.R$string.tantan_model_option_format, new Object[] {this.getString(com.yunke.lib_common.R$string.tantan_model_flash_name), this.getString(com.yunke.lib_common.R$string.tantan_model_flash_desc)})), this.getString(com.yunke.lib_common.R$string.tantan_model_option_format, new Object[] {this.getString(com.yunke.lib_common.R$string.tantan_model_plus_name), this.getString(com.yunke.lib_common.R$string.tantan_model_plus_desc)}))}));
        int v2_6 = kotlin.ranges.RangesKt.coerceAtLeast(v0_3.indexOf(tm2.B(this.mCallType)), 0);
        com.yunke.aioutbound.dialog.DataSelectWindow v4_3 = new com.yunke.aioutbound.dialog.DataSelectWindow(this, new vn2(this, v0_3, 0));
        v4_3.d();
        String v6_1 = this.getString(com.yunke.lib_common.R$string.tantan_model_selection);
        v6_1.getClass();
        v4_3.f(v6_1);
        v4_3.e(v1_3, v2_6);
        return;
    }

    private static final kotlin.Unit onTantanLlmProfile$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p1, java.util.List p2, int p3)
    {
        kotlin.Unit v1_3 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p1.viewModel());
        if (v1_3 != null) {
            String v2_3 = ((String) p2.get(p3));
            v2_3.getClass();
            v1_3.m(new k9(uh4.e(v2_3), 22));
            v1_3.o();
            v1_3.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void onTimeoutDuration(String p8)
    {
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_1 = ((Iterable) this.mAITimeOutList);
        int v1_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v0_1));
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_4 = v0_1.iterator();
        int v2_1 = 0;
        int v3_1 = 0;
        while (v0_4.hasNext()) {
            int v4_1 = v0_4.next();
            int v5 = (v3_1 + 1);
            if (v3_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            if (((Number) v4_1).intValue() == tm2.i(this.mCallType).getNoResponseTimeoutSeconds()) {
                v2_1 = v3_1;
            }
            v1_3.add(kotlin.Unit.INSTANCE);
            v3_1 = v5;
        }
        com.yunke.aioutbound.dialog.TimeWheelDialog v0_3 = new com.yunke.aioutbound.dialog.TimeWheelDialog(this.getContext());
        v0_3.c();
        v0_3.e(p8);
        v0_3.d(this.mAITimeOutList, v2_1);
        v0_3.b = new zn2(this, 1);
        return;
    }

    private final void onToneAndStyle()
    {
        yn2 v1_5 = x14.b;
        java.util.ArrayList v0_2 = kotlin.collections.CollectionsKt.arrayListOf(new String[] {x14.a.a(this.getContext()), v1_5.a(this.getContext())}));
        yn2 v1_2 = kotlin.jvm.internal.Intrinsics.areEqual(tm2.D(this.mCallType), v1_5.b());
        com.yunke.aioutbound.dialog.DataWheelDialog v2_3 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
        v2_3.show();
        v2_3.c(v0_2, v1_2);
        v2_3.b = new yn2(v0_2, this, 2);
        return;
    }

    private final void onXiaoouAsrLanguage()
    {
        java.util.List v0 = g55.b;
        co2 v1_2 = tm2.K(this.mCallType);
        int v2_5 = v0.iterator();
        android.content.Context v4_0 = 0;
        while (v2_5.hasNext()) {
            if (!kotlin.text.StringsKt.v(((e55) v2_5.next()).a, v1_2)) {
                v4_0++;
            }
            co2 v1_1 = kotlin.ranges.RangesKt.coerceAtLeast(v4_0, 0);
            int v2_1 = ((Iterable) v0);
            com.yunke.aioutbound.dialog.DataWheelDialog v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_1));
            int v2_2 = v2_1.iterator();
            while (v2_2.hasNext()) {
                v3_1.add(((e55) v2_2.next()).a(this.getContext()));
            }
            int v2_3 = kotlin.collections.CollectionsKt.toMutableList(v3_1);
            com.yunke.aioutbound.dialog.DataWheelDialog v3_3 = new com.yunke.aioutbound.dialog.DataWheelDialog(this.getContext());
            v3_3.show();
            v3_3.c(v2_3, v1_1);
            v3_3.b = new co2(this, v0, 6);
            return;
        }
        v4_0 = -1;
    }

    private final void openBaiRongAgentSelectDialog(boolean p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new eo2(this, p7, 0), 3, 0);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.showTantanHotwordsDialog$lambda$0(p0, p1);
    }

    public static synthetic void q(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, uo2 p1)
    {
        com.yunke.aioutbound.view.main.model.ModelSettingActivity.showIntentionTemplateDialog$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.showTakeoverDialog$lambda$0(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$8(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p2, java.util.List p3)
    {
        androidx.recyclerview.widget.RecyclerView v0 = p2.getRecyclerView();
        if (v0 != null) {
            v0.setVisibility(0);
        }
        kotlin.Unit v2_1 = p2.getMAdapter();
        p3.getClass();
        v2_1.setList(p3);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        p1.getClass();
        p0.handleVoiceSelected(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$10(com.yunke.aioutbound.view.main.model.ModelSettingActivity p2, boolean p3)
    {
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v3_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p2.viewModel());
        if (v3_1 != null) {
            android.content.Context v0 = p2.getContext();
            int v1 = p2.mCallType;
            kotlin.Unit v2_2 = p2.mTitle;
            v0.getClass();
            v2_2.getClass();
            v3_1.loadData(v0);
            v3_1.e = v1;
            v3_1.f = v2_2;
            v3_1.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        p1.getClass();
        p0.handleVoiceSelected(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        p1.getClass();
        p0.handleVoiceSelected(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$4(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        p1.getClass();
        p0.handleVoiceSelected(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$5(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        p1.getClass();
        p0.handleVoiceSelected(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$6(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.SpeechStyleEvent p1)
    {
        p1.getClass();
        p0.handleSpeechStyleUpdated(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$7(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.HangupTaskConfigBean p1)
    {
        p1.getClass();
        p0.handleHangupTaskUpdated(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$8(com.yunke.aioutbound.view.main.model.ModelSettingActivity p21, boolean p22)
    {
        kotlin.Unit v0_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p21.viewModel());
        if (v0_1 != null) {
            com.yunke.module_api.bean.ModelConfigBean v1_1 = v0_1.k();
            if (v1_1 != null) {
                int v2_1 = v1_1.getDirectionConfig();
                v2_1.getClass();
                v0_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_1, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v2_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, tm2.l(), 0, 3071, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
            }
            v0_1.o();
            v0_1.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$9(com.yunke.aioutbound.view.main.model.ModelSettingActivity p1, int p2)
    {
        if (p2 == p1.mCallType) {
            kotlin.Unit v1_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p1.viewModel());
            if (v1_2 != null) {
                v1_2.r();
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showCustomTemplateDialog()
    {
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog v0_1 = new com.yunke.aioutbound.dialog.ModelTemplateSelectDialog(this.getContext());
        tn2 v1_12 = this.getString(com.yunke.lib_common.R$string.business_field_config);
        v1_12.getClass();
        v0_1.d = v1_12;
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) v0_1.getMViewBinding());
        if (v2_1 != 0) {
            int v2_2 = v2_1.tvTitle;
            if (v2_2 != 0) {
                v2_2.setText(v1_12);
            }
        }
        v0_1.e = 2;
        tn2 v1_3 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        int v2_3 = 0;
        if (v1_3 != null) {
            tn2 v1_4 = v1_3.g;
            if (v1_4 != null) {
                tn2 v1_5 = v1_4.getCustomTemplateId();
                if (v1_5 != null) {
                    v2_3 = v1_5.longValue();
                }
            }
        }
        tn2 v1_8;
        v0_1.f = v2_3;
        tn2 v1_7 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.i;
        }
        v0_1.m = v1_8;
        v0_1.k = new tn2(this, 1);
        v0_1.show();
        return;
    }

    private static final void showCustomTemplateDialog$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p25, uo2 p26)
    {
        p26.getClass();
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p25.viewModel());
        if (v1_1 != null) {
            com.yunke.module_api.bean.ModelConfigBean v5_0;
            long v2_1 = p26.a;
            if (v2_1 == 0) {
                v5_0 = 0;
            } else {
                v5_0 = v2_1.longValue();
            }
            com.yunke.module_api.bean.ModelConfigBean v0_1 = p26.b;
            long v2_0 = kotlin.ranges.RangesKt.coerceAtLeast(v5_0, 0);
            v1_1.j(2, v0_1, v2_0);
            com.yunke.module_api.bean.ModelConfigBean v5_1 = v1_1.k();
            if (v5_1 != null) {
                v1_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v5_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(1), 0, Long.valueOf(v2_0), 0, 0, 0, 0, 125951, 0);
                v1_1.o();
                v1_1.r();
            }
        }
        return;
    }

    private final void showIntentionTemplateDialog()
    {
        com.yunke.aioutbound.dialog.ModelTemplateSelectDialog v0_1 = new com.yunke.aioutbound.dialog.ModelTemplateSelectDialog(this.getContext());
        tn2 v1_12 = this.getString(com.yunke.lib_common.R$string.personalized_intention_config);
        v1_12.getClass();
        v0_1.d = v1_12;
        int v2_1 = ((com.yunke.aioutbound.databinding.DialogModelTemplateSelectBinding) v0_1.getMViewBinding());
        if (v2_1 != 0) {
            int v2_2 = v2_1.tvTitle;
            if (v2_2 != 0) {
                v2_2.setText(v1_12);
            }
        }
        v0_1.e = 1;
        tn2 v1_3 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        int v2_3 = 0;
        if (v1_3 != null) {
            tn2 v1_4 = v1_3.g;
            if (v1_4 != null) {
                tn2 v1_5 = v1_4.getIntentionTemplateId();
                if (v1_5 != null) {
                    v2_3 = v1_5.longValue();
                }
            }
        }
        tn2 v1_8;
        v0_1.f = v2_3;
        tn2 v1_7 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        if (v1_7 == null) {
            v1_8 = 0;
        } else {
            v1_8 = v1_7.h;
        }
        v0_1.m = v1_8;
        v0_1.k = new tn2(this, 0);
        v0_1.show();
        return;
    }

    private static final void showIntentionTemplateDialog$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p25, uo2 p26)
    {
        p26.getClass();
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v1_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p25.viewModel());
        if (v1_1 != null) {
            com.yunke.module_api.bean.ModelConfigBean v5_0;
            long v2_1 = p26.a;
            if (v2_1 == 0) {
                v5_0 = 0;
            } else {
                v5_0 = v2_1.longValue();
            }
            com.yunke.module_api.bean.ModelConfigBean v0_1 = p26.b;
            long v2_0 = kotlin.ranges.RangesKt.coerceAtLeast(v5_0, 0);
            v1_1.j(1, v0_1, v2_0);
            com.yunke.module_api.bean.ModelConfigBean v5_1 = v1_1.k();
            if (v5_1 != null) {
                v1_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v5_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(1), Long.valueOf(v2_0), 0, 0, 0, 0, 0, 127999, 0);
                v1_1.o();
                v1_1.r();
            }
        }
        return;
    }

    private final void showMaxCallDurationDialog(String p11)
    {
        java.util.List v0_2 = kotlin.collections.CollectionsKt.toMutableList(((java.util.Collection) tm2.j));
        com.yunke.aioutbound.dialog.DataSelectWindow v1_2 = tm2.i0();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        android.content.Context v3_0 = ((Iterable) v0_2);
        vn2 v4_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v3_0));
        android.content.Context v3_1 = v3_0.iterator();
        int v5_1 = 0;
        int v6_0 = 0;
        while (v3_1.hasNext()) {
            int v7_1 = v3_1.next();
            int v8 = (v6_0 + 1);
            if (v6_0 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v7_3 = ((Number) v7_1).intValue();
            if ((v7_3 * 60) == v1_2) {
                v5_1 = v6_0;
            }
            int v6_3 = this.getString(com.yunke.lib_common.R$string.minutes);
            StringBuilder v9_2 = new StringBuilder();
            v9_2.append(v7_3);
            v9_2.append(v6_3);
            v4_1.add(Boolean.valueOf(v2_1.add(v9_2.toString())));
            v6_0 = v8;
        }
        com.yunke.aioutbound.dialog.DataSelectWindow v1_1 = new com.yunke.aioutbound.dialog.DataSelectWindow(this.getContext(), new vn2(this, v0_2, 1));
        v1_1.d();
        v1_1.f(p11);
        v1_1.e(v2_1, v5_1);
        return;
    }

    private static final kotlin.Unit showMaxCallDurationDialog$lambda$1(com.yunke.aioutbound.view.main.model.ModelSettingActivity p28, java.util.List p29, int p30)
    {
        kotlin.Unit v0_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p28.viewModel());
        if (v0_1 != null) {
            int v7 = tm2.m0(Integer.valueOf((((Number) p29.get(p30)).intValue() * 60)));
            com.yunke.module_api.bean.ModelConfigBean v1_2 = v0_1.k();
            if (v1_2 != null) {
                com.yunke.module_api.bean.CommonConfigBean v2 = v1_2.getCommonConfig();
                v2.getClass();
                v0_1.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_2, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v2, 0, 0, 0, 0, v7, 0, 0, 0, 239, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
            }
            v0_1.o();
            v0_1.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showMaxCallHangupScriptDialog()
    {
        bo2 v0_8;
        if (((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel()) == null) {
            v0_8 = "";
        } else {
            v0_8 = tm2.j0();
            if (v0_8 == null) {
            }
        }
        com.yunke.aioutbound.view.main.script.ScriptEditDialog v1_0 = new com.yunke.aioutbound.view.main.script.ScriptEditDialog(this.getContext());
        v1_0.setWindow();
        v1_0.g(200);
        v1_0.e(v0_8);
        v1_0.h(this.getString(com.yunke.lib_common.R$string.max_call_hangup_script_hint));
        bo2 v0_5 = this.getString(com.yunke.lib_common.R$string.max_call_hangup_script_title);
        v0_5.getClass();
        v1_0.i(v0_5);
        v1_0.a = new bo2(this);
        return;
    }

    private final void showTakeoverDialog(String p5)
    {
        com.yunke.aioutbound.dialog.TakeoverTimeDialog v0_1 = new com.yunke.aioutbound.dialog.TakeoverTimeDialog(this.getContext(), new ef2(this, 4));
        v0_1.show();
        v0_1.g(p5);
        return;
    }

    private static final kotlin.Unit showTakeoverDialog$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p7)
    {
        kotlin.Unit v7_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p7.viewModel());
        if (v7_2 != null) {
            v7_2.g = tm2.t(v7_2.e);
            v7_2.t();
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v7_2), kotlinx.coroutines.Dispatchers.getIO(), 0, new ro2(0, v7_2, 0), 2, 0);
            v7_2.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showTantanHotwordsDialog()
    {
        com.yunke.aioutbound.dialog.HotwordsDialog v0_1 = new com.yunke.aioutbound.dialog.HotwordsDialog(this.getContext());
        un2 v1_8 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        java.util.List v2_0 = 0;
        if (v1_8 != null) {
            un2 v1_0 = v1_8.g;
            if (v1_0 != null) {
                un2 v1_1 = v1_0.getCallConfig();
                if (v1_1 != null) {
                    v2_0 = v1_1.getHotwords();
                }
            }
            v2_0 = uh4.c(v2_0);
        }
        un2 v1_2 = v0_1.a;
        v1_2.clear();
        v1_2.addAll(((java.util.Collection) uh4.c(v2_0)));
        if (v0_1.getMViewBinding() != null) {
            v0_1.c();
        }
        v0_1.b = new un2(this, 3);
        v0_1.setWindow();
        return;
    }

    private static final kotlin.Unit showTantanHotwordsDialog$lambda$0(com.yunke.aioutbound.view.main.model.ModelSettingActivity p2, java.util.List p3)
    {
        p3.getClass();
        kotlin.Unit v2_3 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) p2.viewModel());
        if (v2_3 != null) {
            v2_3.m(new kn2(p3, 1));
            v2_3.o();
            v2_3.r();
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void showTransferHumanCustomerKeywordDialog()
    {
        String v0_4 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        String v1_0 = "";
        if (v0_4 != null) {
            String v0_13 = v0_4.g;
            if (v0_13 != null) {
                String v0_14 = v0_13.getCallConfig();
                if (v0_14 != null) {
                    String v0_1 = v0_14.getAiTransferHumanKeywords();
                    if (v0_1 != null) {
                        v1_0 = v0_1;
                    }
                }
            }
        }
        String v0_6 = kotlin.text.StringsKt.O(kotlin.text.StringsKt.O(kotlin.text.StringsKt.O(v1_0, 65292, 10), 12289, 10), 44, 10);
        String v1_4 = new com.yunke.aioutbound.view.main.script.ScriptEditDialog(this.getContext());
        v1_4.setWindow();
        v1_4.g(500);
        v1_4.e(v0_6);
        v1_4.h(this.getString(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword_hint));
        String v0_10 = this.getString(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword_title);
        v0_10.getClass();
        v1_4.i(v0_10);
        v1_4.a = new wn2(this, 2);
        return;
    }

    private final void showTransferHumanKeywordDialog()
    {
        String v0_4 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        String v1_0 = "";
        if (v0_4 != null) {
            String v0_13 = v0_4.g;
            if (v0_13 != null) {
                String v0_14 = v0_13.getCallConfig();
                if (v0_14 != null) {
                    String v0_1 = v0_14.getAiTransferHumanScript();
                    if (v0_1 != null) {
                        v1_0 = v0_1;
                    }
                }
            }
        }
        String v0_6 = kotlin.text.StringsKt.O(kotlin.text.StringsKt.O(kotlin.text.StringsKt.O(v1_0, 65292, 10), 12289, 10), 44, 10);
        String v1_4 = new com.yunke.aioutbound.view.main.script.ScriptEditDialog(this.getContext());
        v1_4.setWindow();
        v1_4.g(500);
        v1_4.e(v0_6);
        v1_4.h(this.getString(com.yunke.lib_common.R$string.ai_transfer_human_keyword_hint));
        String v0_10 = this.getString(com.yunke.lib_common.R$string.ai_transfer_human_keyword_title);
        v0_10.getClass();
        v1_4.i(v0_10);
        v1_4.a = new xn2(this, 2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.SpeechStyleEvent p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$6(p0, p1);
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, java.util.List p1, int p2)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.onAiAmbientSoundType$lambda$1(p1, p0, p2);
    }

    public static synthetic kotlin.Unit v(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, java.util.List p1, int p2)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.onTantanLlmProfile$lambda$0(p0, p1, p2);
    }

    public static synthetic kotlin.Unit w(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.onAiStartDelay$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit x(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$4(p0, p1);
    }

    public static synthetic kotlin.Unit y(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, com.yunke.module_api.bean.TimbreBean p1)
    {
        return com.yunke.aioutbound.view.main.model.ModelSettingActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    public static synthetic void z(com.yunke.aioutbound.view.main.model.ModelSettingActivity p0, uo2 p1)
    {
        com.yunke.aioutbound.view.main.model.ModelSettingActivity.showCustomTemplateDialog$lambda$0(p0, p1);
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.model.ModelSettingSectionAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityModelSettingBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        int v0_2 = this.getToolBarView();
        if (v0_2 != 0) {
            v0_2.setTitleText(this.mTitle);
        }
        int v0_10 = this.getToolBarView();
        if (v0_10 != 0) {
            v0_10.setMenuLayoutVisibility(8);
        }
        int v0_0 = 5;
        while (v0_0 < 301) {
            if ((v0_0 % 5) == 0) {
                this.mTimeList.add(Integer.valueOf(v0_0));
            }
            v0_0++;
        }
        int v0_1 = this.mOutNoAnswerList;
        java.util.ArrayList v2_0 = Integer.valueOf(0);
        Integer.valueOf(10);
        Integer.valueOf(15);
        Integer.valueOf(30);
        Integer.valueOf(45);
        v0_1.addAll(((java.util.Collection) kotlin.collections.CollectionsKt.listOf(new Integer[] {v2_0, Integer.valueOf(60)}))));
        int v0_3 = 12;
        while (v0_3 < 61) {
            this.mAITimeOutList.add(Integer.valueOf(v0_3));
            v0_3++;
        }
        int v0_4 = 1;
        while (v0_4 < 11) {
            this.mLevelList.add(Integer.valueOf(v0_4));
            v0_4++;
        }
        this.mGlmPosition = kotlin.ranges.RangesKt.coerceAtLeast(ip1.a().indexOf(tm2.i(this.mCallType).getAiMatchModel()), 0);
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((u34) p3));
        return;
    }

    public void onItemClick(android.view.View p36, int p37, u34 p38)
    {
        p36.getClass();
        p38.getClass();
        r94.a.c();
        if (!r94.b.a) {
            if ((!tm2.Q(this.mCallType)) || ((kotlin.jvm.internal.Intrinsics.areEqual(this.mTitle, this.getString(com.yunke.lib_common.R$string.timbre_setting))) || (kotlin.jvm.internal.Intrinsics.areEqual(p38.h(), this.getString(com.yunke.lib_common.R$string.outbound_dialing_method))))) {
                boolean v1_59 = p38.h();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.timbre_library))) {
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.doubao_ai_voice))) {
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.tantan_ai_voice))) {
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaoou_ai_voice))) {
                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaomi_ai_voice))) {
                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaotian_ai_voice))) {
                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.outbound_staff))) {
                                            boolean v4_0 = 0;
                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.reception_staff))) {
                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.speaking_speed))) {
                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.tone_and_style))) {
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.opening_interrupt_delay))) {
                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.is_open_communication_care_mode))) {
                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.tantan_model_selection))) {
                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.tantan_conversation_language))) {
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.tantan_asr_hotwords))) {
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.open_call_history_memory))) {
                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.is_open_doubao_opening_delay_interrupt))) {
                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_proactive_inquiry_wait))) {
                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_transfer_human_switch))) {
                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_transfer_human_keyword))) {
                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_transfer_human_customer_keyword))) {
                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ask_proactively_and_wait_time))) {
                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.the_waiting_time_for_automatic_hanging_up))) {
                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_sound_sensitivity))) {
                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.backchannel))) {
                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.doubao_dialect))) {
                                                                                                                        if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.opening_vernacular_technique))) && ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.default_reply_script))) && (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.listen_friendly_script))))) {
                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_call_script))) {
                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.is_open_listen_friendly_script))) {
                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.is_open_ai_dialogue))) {
                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_matching_model_selection))) {
                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.hang_up_after_playing))) {
                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.manual_after_opening_script))) {
                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.switch_to_manual_answering_after_default_reply_script))) {
                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.customer_hung_up_after_the_timeout_due_to_no_feedback))) {
                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.customer_feedback_timeout_switch_to_manual_answering))) {
                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.timeout_duration))) {
                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaotian_vad_threshold))) {
                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaotian_vad_prefix_padding))) {
                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaotian_vad_silence_duration))) {
                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaotian_asr_language))) {
                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.xiaoou_asr_language))) {
                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_inbound_connect))) {
                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.automatic_takeover_in_time))) {
                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.auto_ai_takeover_after_outbound_connect))) {
                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.automatic_takeover_out_time))) {
                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.allow_answer_during_task_gap))) {
                                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.outbound_dialing_method))) {
                                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_dialing_interval))) {
                                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_outgoing_no_answer_timeout))) {
                                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_ai_start_delay))) {
                                                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.whether_to_call_the_risk_number))) {
                                                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_personalized_config))) {
                                                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.personalized_intention_config))) {
                                                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.business_field_config))) {
                                                                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_up_whatsapp))) {
                                                                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_up_automatic_wechat_addition))) {
                                                                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_up_automatic_qy_wechat_addition))) {
                                                                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.set_up_automatic_sms_sending))) {
                                                                                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_record_external_sound))) {
                                                                                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_ai_ambient_sound))) {
                                                                                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_unanswered_call_recording))) {
                                                                                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.enable_background_operation))) {
                                                                                                                                                                                                                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.ai_ambient_sound_type))) {
                                                                                                                                                                                                                                                                                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.noise_reduction_level))) {
                                                                                                                                                                                                                                                                                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.max_call_duration))) {
                                                                                                                                                                                                                                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.max_call_hangup_script))) {
                                                                                                                                                                                                                                                                                            if ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.name))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.nick_name))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.wx_no))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.phone_number))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.position))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.personal_skills))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.other_information))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.remark1))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.remark2))) || ((kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.remark3))) || (kotlin.jvm.internal.Intrinsics.areEqual(v1_59, this.getString(com.yunke.lib_common.R$string.remark4))))))))))))) {
                                                                                                                                                                                                                                                                                                this.onEditPersonaInfo(p38.h());
                                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                                            this.showMaxCallHangupScriptDialog();
                                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                                        this.showMaxCallDurationDialog(p38.h());
                                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                                    this.onNoiseReductionLevel(p38.h());
                                                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                this.onAiAmbientSoundType(p38.h());
                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                            void v0_43 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                                                            if (v0_43 != 0) {
                                                                                                                                                                                                                                                                                boolean v1_66 = p38.g();
                                                                                                                                                                                                                                                                                if (v1_66) {
                                                                                                                                                                                                                                                                                    v4_0 = v1_66.booleanValue();
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                int v13_2 = (v4_0 ^ 1);
                                                                                                                                                                                                                                                                                boolean v1_67 = v0_43.k();
                                                                                                                                                                                                                                                                                if (v1_67) {
                                                                                                                                                                                                                                                                                    com.yunke.module_api.bean.CommonConfigBean v5_2 = v1_67.getCommonConfig();
                                                                                                                                                                                                                                                                                    v5_2.getClass();
                                                                                                                                                                                                                                                                                    v0_43.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_67, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v5_2, 0, 0, 0, 0, 0, 0, 0, v13_2, 127, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                v0_43.o();
                                                                                                                                                                                                                                                                                v0_43.r();
                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                                        void v0_45 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                                                        if (v0_45 != 0) {
                                                                                                                                                                                                                                                                            boolean v1_69 = p38.g();
                                                                                                                                                                                                                                                                            if (v1_69) {
                                                                                                                                                                                                                                                                                v4_0 = v1_69.booleanValue();
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            int v11_3 = (v4_0 ^ 1);
                                                                                                                                                                                                                                                                            boolean v1_70 = v0_45.k();
                                                                                                                                                                                                                                                                            if (v1_70) {
                                                                                                                                                                                                                                                                                com.yunke.module_api.bean.CommonConfigBean v5_3 = v1_70.getCommonConfig();
                                                                                                                                                                                                                                                                                v5_3.getClass();
                                                                                                                                                                                                                                                                                v0_45.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_70, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v5_3, 0, 0, 0, 0, 0, v11_3, 0, 0, 223, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            v0_45.o();
                                                                                                                                                                                                                                                                            v0_45.r();
                                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                                    void v0_47 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                                                    if (v0_47 != 0) {
                                                                                                                                                                                                                                                                        boolean v1_74;
                                                                                                                                                                                                                                                                        boolean v1_73 = p38.g();
                                                                                                                                                                                                                                                                        if (!v1_73) {
                                                                                                                                                                                                                                                                            v1_74 = 1;
                                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                                            v1_74 = v1_73.booleanValue();
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        int v6_4 = (v1_74 ^ 1);
                                                                                                                                                                                                                                                                        boolean v1_75 = v0_47.k();
                                                                                                                                                                                                                                                                        if (v1_75) {
                                                                                                                                                                                                                                                                            boolean v4_1 = v1_75.getCommonConfig();
                                                                                                                                                                                                                                                                            v4_1.getClass();
                                                                                                                                                                                                                                                                            v0_47.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_75, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v4_1, 0, v6_4, 0, 0, 0, 0, 0, 0, 253, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        v0_47.o();
                                                                                                                                                                                                                                                                        v0_47.r();
                                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                void v0_49 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                                                if (v0_49 != 0) {
                                                                                                                                                                                                                                                                    boolean v1_77 = p38.g();
                                                                                                                                                                                                                                                                    if (v1_77) {
                                                                                                                                                                                                                                                                        v4_0 = v1_77.booleanValue();
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    int v6_5 = (v4_0 ^ 1);
                                                                                                                                                                                                                                                                    boolean v1_78 = v0_49.k();
                                                                                                                                                                                                                                                                    if (v1_78) {
                                                                                                                                                                                                                                                                        com.yunke.module_api.bean.CommonConfigBean v5_5 = v1_78.getCommonConfig();
                                                                                                                                                                                                                                                                        v5_5.getClass();
                                                                                                                                                                                                                                                                        v0_49.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_78, 0, 0, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.CommonConfigBean.copy$default(v5_5, v6_5, 0, 0, 0, 0, 0, 0, 0, 254, 0), 0, 0, 0, 0, 0, 0, 0, 130559, 0);
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    v0_49.o();
                                                                                                                                                                                                                                                                    v0_49.r();
                                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                                            boolean v1_81 = this.getContext();
                                                                                                                                                                                                                                                            String v2_267 = new android.os.Bundle();
                                                                                                                                                                                                                                                            v2_267.putInt("type", this.mCallType);
                                                                                                                                                                                                                                                            ee.z(v1_81, "/App/SettingSmsActivity", v2_267, v1_81);
                                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                                        boolean v1_82 = this.getContext();
                                                                                                                                                                                                                                                        String v2_270 = new android.os.Bundle();
                                                                                                                                                                                                                                                        v2_270.putInt("type", this.mCallType);
                                                                                                                                                                                                                                                        ee.z(v1_82, "/App/SettingQYWechatActivity", v2_270, v1_82);
                                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                                    boolean v1_83 = this.getContext();
                                                                                                                                                                                                                                                    String v2_272 = new android.os.Bundle();
                                                                                                                                                                                                                                                    v2_272.putInt("type", this.mCallType);
                                                                                                                                                                                                                                                    ee.z(v1_83, "/App/SettingWechatActivity", v2_272, v1_83);
                                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                boolean v1_84 = this.getContext();
                                                                                                                                                                                                                                                String v2_275 = new android.os.Bundle();
                                                                                                                                                                                                                                                v2_275.putInt("type", this.mCallType);
                                                                                                                                                                                                                                                ee.z(v1_84, "/App/SettingWhatsAppActivity", v2_275, v1_84);
                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                            this.showCustomTemplateDialog();
                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                        this.showIntentionTemplateDialog();
                                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                    void v0_59 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                    if (v0_59 != 0) {
                                                                                                                                                                                                                                        boolean v1_85 = p38.g();
                                                                                                                                                                                                                                        if (v1_85) {
                                                                                                                                                                                                                                            v4_0 = v1_85.booleanValue();
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        boolean v1_86 = (v4_0 ^ 1);
                                                                                                                                                                                                                                        String v2_277 = v0_59.k();
                                                                                                                                                                                                                                        if (v2_277 != null) {
                                                                                                                                                                                                                                            v0_59.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v2_277, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, Integer.valueOf(v1_86), 0, 0, 0, 0, 0, 0, 130047, 0);
                                                                                                                                                                                                                                            v0_59.o();
                                                                                                                                                                                                                                            v0_59.r();
                                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                void v0_61 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                                                if (v0_61 != 0) {
                                                                                                                                                                                                                                    boolean v1_89;
                                                                                                                                                                                                                                    boolean v1_88 = p38.g();
                                                                                                                                                                                                                                    if (!v1_88) {
                                                                                                                                                                                                                                        v1_89 = 1;
                                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                                        v1_89 = v1_88.booleanValue();
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    String v14_10 = (v1_89 ^ 1);
                                                                                                                                                                                                                                    boolean v1_90 = v0_61.k();
                                                                                                                                                                                                                                    if (v1_90) {
                                                                                                                                                                                                                                        boolean v4_3 = v1_90.getDirectionConfig();
                                                                                                                                                                                                                                        v4_3.getClass();
                                                                                                                                                                                                                                        v0_61.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_90, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v4_3, 0, 0, 0, 0, 0, 0, 0, 0, 0, v14_10, 0, 0, 3583, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    v0_61.o();
                                                                                                                                                                                                                                    v0_61.r();
                                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                            this.onAiStartDelay(p38.h());
                                                                                                                                                                                                                            return;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                    } else {
                                                                                                                                                                                                                        this.onOutgoingNoAnswerTimeout(p38.h());
                                                                                                                                                                                                                        return;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                    this.onDialInterval(p38.h());
                                                                                                                                                                                                                    return;
                                                                                                                                                                                                                }
                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                ee.z(this.getContext(), "/App/OutboundDialMethodActivity", 0, this.getContext());
                                                                                                                                                                                                                return;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            void v0_64 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                            if (v0_64 != 0) {
                                                                                                                                                                                                                boolean v1_96 = p38.g();
                                                                                                                                                                                                                if (v1_96) {
                                                                                                                                                                                                                    v4_0 = v1_96.booleanValue();
                                                                                                                                                                                                                }
                                                                                                                                                                                                                int v11_9 = (v4_0 ^ 1);
                                                                                                                                                                                                                boolean v1_98 = v0_64.k();
                                                                                                                                                                                                                if (v1_98) {
                                                                                                                                                                                                                    com.yunke.module_api.bean.CommonConfigBean v5_8 = v1_98.getDirectionConfig();
                                                                                                                                                                                                                    v5_8.getClass();
                                                                                                                                                                                                                    v0_64.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_98, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v5_8, 0, 0, 0, 0, 0, v11_9, 0, 0, 0, 0, 0, 0, 4063, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
                                                                                                                                                                                                                }
                                                                                                                                                                                                                v0_64.o();
                                                                                                                                                                                                                v0_64.r();
                                                                                                                                                                                                                return;
                                                                                                                                                                                                            }
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        boolean v1_101 = this.getString(com.yunke.lib_common.R$string.automatic_takeover_out_time);
                                                                                                                                                                                                        v1_101.getClass();
                                                                                                                                                                                                        this.showTakeoverDialog(v1_101);
                                                                                                                                                                                                        return;
                                                                                                                                                                                                    }
                                                                                                                                                                                                } else {
                                                                                                                                                                                                    void v0_66 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                                    if (v0_66 != 0) {
                                                                                                                                                                                                        boolean v1_102 = p38.g();
                                                                                                                                                                                                        if (v1_102) {
                                                                                                                                                                                                            v4_0 = v1_102.booleanValue();
                                                                                                                                                                                                        }
                                                                                                                                                                                                        int v6_9 = (v4_0 ^ 1);
                                                                                                                                                                                                        boolean v1_103 = v0_66.k();
                                                                                                                                                                                                        if (v1_103) {
                                                                                                                                                                                                            com.yunke.module_api.bean.CommonConfigBean v5_9 = v1_103.getDirectionConfig();
                                                                                                                                                                                                            v5_9.getClass();
                                                                                                                                                                                                            v0_66.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_103, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v5_9, v6_9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4094, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
                                                                                                                                                                                                        }
                                                                                                                                                                                                        v0_66.o();
                                                                                                                                                                                                        wy3.P();
                                                                                                                                                                                                        v0_66.t();
                                                                                                                                                                                                        v0_66.r();
                                                                                                                                                                                                        return;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                            } else {
                                                                                                                                                                                                boolean v1_1 = this.getString(com.yunke.lib_common.R$string.automatic_takeover_in_time);
                                                                                                                                                                                                v1_1.getClass();
                                                                                                                                                                                                this.showTakeoverDialog(v1_1);
                                                                                                                                                                                                return;
                                                                                                                                                                                            }
                                                                                                                                                                                        } else {
                                                                                                                                                                                            void v0_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                                            if (v0_2 != 0) {
                                                                                                                                                                                                boolean v1_2 = p38.g();
                                                                                                                                                                                                if (v1_2) {
                                                                                                                                                                                                    v4_0 = v1_2.booleanValue();
                                                                                                                                                                                                }
                                                                                                                                                                                                int v6_0 = (v4_0 ^ 1);
                                                                                                                                                                                                boolean v1_3 = v0_2.k();
                                                                                                                                                                                                if (v1_3) {
                                                                                                                                                                                                    com.yunke.module_api.bean.CommonConfigBean v5_0 = v1_3.getDirectionConfig();
                                                                                                                                                                                                    v5_0.getClass();
                                                                                                                                                                                                    v0_2.g = com.yunke.module_api.bean.ModelConfigBean.copy$default(v1_3, 0, 0, 0, 0, 0, 0, 0, com.yunke.module_api.bean.DirectionConfigBean.copy$default(v5_0, v6_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4094, 0), 0, 0, 0, 0, 0, 0, 0, 0, 0, 130943, 0);
                                                                                                                                                                                                }
                                                                                                                                                                                                v0_2.o();
                                                                                                                                                                                                v0_2.t();
                                                                                                                                                                                                v0_2.r();
                                                                                                                                                                                                return;
                                                                                                                                                                                            }
                                                                                                                                                                                        }
                                                                                                                                                                                    } else {
                                                                                                                                                                                        this.onXiaoouAsrLanguage();
                                                                                                                                                                                        return;
                                                                                                                                                                                    }
                                                                                                                                                                                } else {
                                                                                                                                                                                    this.onOpenAIAsrLanguage();
                                                                                                                                                                                    return;
                                                                                                                                                                                }
                                                                                                                                                                            } else {
                                                                                                                                                                                this.onOpenAIVadSilenceDuration();
                                                                                                                                                                                return;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            this.onOpenAIVadPrefixPadding();
                                                                                                                                                                            return;
                                                                                                                                                                        }
                                                                                                                                                                    } else {
                                                                                                                                                                        this.onOpenAIVadThreshold();
                                                                                                                                                                        return;
                                                                                                                                                                    }
                                                                                                                                                                } else {
                                                                                                                                                                    this.onTimeoutDuration(p38.h());
                                                                                                                                                                    return;
                                                                                                                                                                }
                                                                                                                                                            } else {
                                                                                                                                                                void v0_4 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                                if (v0_4 != 0) {
                                                                                                                                                                    boolean v1_7;
                                                                                                                                                                    boolean v1_6 = p38.g();
                                                                                                                                                                    if (!v1_6) {
                                                                                                                                                                        v1_7 = 1;
                                                                                                                                                                    } else {
                                                                                                                                                                        v1_7 = v1_6.booleanValue();
                                                                                                                                                                    }
                                                                                                                                                                    v0_4.m(new r9(19, (v1_7 ^ 1)));
                                                                                                                                                                    v0_4.o();
                                                                                                                                                                    v0_4.r();
                                                                                                                                                                    return;
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } else {
                                                                                                                                                            void v0_6 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                            if (v0_6 != 0) {
                                                                                                                                                                boolean v1_11;
                                                                                                                                                                boolean v1_10 = p38.g();
                                                                                                                                                                if (!v1_10) {
                                                                                                                                                                    v1_11 = 1;
                                                                                                                                                                } else {
                                                                                                                                                                    v1_11 = v1_10.booleanValue();
                                                                                                                                                                }
                                                                                                                                                                v0_6.m(new r9(21, (v1_11 ^ 1)));
                                                                                                                                                                v0_6.o();
                                                                                                                                                                v0_6.r();
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    } else {
                                                                                                                                                        void v0_8 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                        if (v0_8 != 0) {
                                                                                                                                                            boolean v1_14;
                                                                                                                                                            boolean v1_13 = p38.g();
                                                                                                                                                            if (!v1_13) {
                                                                                                                                                                v1_14 = 1;
                                                                                                                                                            } else {
                                                                                                                                                                v1_14 = v1_13.booleanValue();
                                                                                                                                                            }
                                                                                                                                                            v0_8.m(new r9(20, (v1_14 ^ 1)));
                                                                                                                                                            v0_8.o();
                                                                                                                                                            v0_8.r();
                                                                                                                                                            return;
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                } else {
                                                                                                                                                    void v0_10 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                    if (v0_10 != 0) {
                                                                                                                                                        boolean v1_16 = p38.g();
                                                                                                                                                        if (v1_16) {
                                                                                                                                                            v4_0 = v1_16.booleanValue();
                                                                                                                                                        }
                                                                                                                                                        v0_10.m(new r9(28, (v4_0 ^ 1)));
                                                                                                                                                        v0_10.o();
                                                                                                                                                        v0_10.r();
                                                                                                                                                        return;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            } else {
                                                                                                                                                void v0_12 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                                if (v0_12 != 0) {
                                                                                                                                                    boolean v1_18 = p38.g();
                                                                                                                                                    if (v1_18) {
                                                                                                                                                        v4_0 = v1_18.booleanValue();
                                                                                                                                                    }
                                                                                                                                                    v0_12.m(new r9(27, (v4_0 ^ 1)));
                                                                                                                                                    v0_12.o();
                                                                                                                                                    v0_12.r();
                                                                                                                                                    return;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            this.onGlmType();
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                    } else {
                                                                                                                                        void v0_14 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                        if (v0_14 != 0) {
                                                                                                                                            boolean v1_21;
                                                                                                                                            boolean v1_20 = p38.g();
                                                                                                                                            if (!v1_20) {
                                                                                                                                                v1_21 = 1;
                                                                                                                                            } else {
                                                                                                                                                v1_21 = v1_20.booleanValue();
                                                                                                                                            }
                                                                                                                                            v0_14.m(new r9(18, (v1_21 ^ 1)));
                                                                                                                                            v0_14.o();
                                                                                                                                            v0_14.r();
                                                                                                                                            return;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    void v0_16 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                                                                    if (v0_16 != 0) {
                                                                                                                                        boolean v1_24;
                                                                                                                                        boolean v1_23 = p38.g();
                                                                                                                                        if (!v1_23) {
                                                                                                                                            v1_24 = 1;
                                                                                                                                        } else {
                                                                                                                                            v1_24 = v1_23.booleanValue();
                                                                                                                                        }
                                                                                                                                        v0_16.m(new r9(24, (v1_24 ^ 1)));
                                                                                                                                        v0_16.o();
                                                                                                                                        v0_16.r();
                                                                                                                                        return;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            } else {
                                                                                                                                boolean v1_26 = this.getContext();
                                                                                                                                String v2_25 = new android.os.Bundle();
                                                                                                                                v2_25.putInt("callType", this.mCallType);
                                                                                                                                ee.z(v1_26, "/App/ScriptGroupActivity", v2_25, v1_26);
                                                                                                                                return;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            boolean v1_27 = this.getContext();
                                                                                                                            String v2_28 = new android.os.Bundle();
                                                                                                                            v2_28.putString("type", p38.h());
                                                                                                                            v2_28.putInt("callType", this.mCallType);
                                                                                                                            ee.z(v1_27, "/App/RecordListActivity", v2_28, v1_27);
                                                                                                                            return;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        this.onDoubaoDialect();
                                                                                                                        return;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    boolean v1_28 = this.getContext();
                                                                                                                    String v2_31 = new android.os.Bundle();
                                                                                                                    v2_31.putInt("callType", this.mCallType);
                                                                                                                    ee.z(v1_28, "/App/BackchannelActivity", v2_31, v1_28);
                                                                                                                    return;
                                                                                                                }
                                                                                                            } else {
                                                                                                                this.onSoundSensitivity();
                                                                                                                return;
                                                                                                            }
                                                                                                        } else {
                                                                                                            this.onAutoHangUpWaitTime(p38.h());
                                                                                                            return;
                                                                                                        }
                                                                                                    } else {
                                                                                                        this.onAskWaitingTime();
                                                                                                        return;
                                                                                                    }
                                                                                                } else {
                                                                                                    this.showTransferHumanCustomerKeywordDialog();
                                                                                                    return;
                                                                                                }
                                                                                            } else {
                                                                                                this.showTransferHumanKeywordDialog();
                                                                                                return;
                                                                                            }
                                                                                        } else {
                                                                                            void v0_24 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                            if (v0_24 != 0) {
                                                                                                boolean v1_31;
                                                                                                boolean v1_30 = p38.g();
                                                                                                if (!v1_30) {
                                                                                                    v1_31 = 1;
                                                                                                } else {
                                                                                                    v1_31 = v1_30.booleanValue();
                                                                                                }
                                                                                                v0_24.m(new r9(26, (v1_31 ^ 1)));
                                                                                                v0_24.o();
                                                                                                v0_24.r();
                                                                                                return;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        void v0_26 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                        if (v0_26 != 0) {
                                                                                            boolean v1_34;
                                                                                            boolean v1_33 = p38.g();
                                                                                            if (!v1_33) {
                                                                                                v1_34 = 1;
                                                                                            } else {
                                                                                                v1_34 = v1_33.booleanValue();
                                                                                            }
                                                                                            v0_26.m(new r9(17, (v1_34 ^ 1)));
                                                                                            v0_26.o();
                                                                                            v0_26.r();
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    void v0_28 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                    if (v0_28 != 0) {
                                                                                        boolean v1_36 = p38.g();
                                                                                        if (v1_36) {
                                                                                            v4_0 = v1_36.booleanValue();
                                                                                        }
                                                                                        v0_28.m(new r9(23, (v4_0 ^ 1)));
                                                                                        v0_28.o();
                                                                                        v0_28.r();
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                void v0_30 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                                if (v0_30 != 0) {
                                                                                    boolean v1_39 = p38.g();
                                                                                    if (v1_39) {
                                                                                        v4_0 = v1_39.booleanValue();
                                                                                    }
                                                                                    v0_30.m(new r9(25, (v4_0 ^ 1)));
                                                                                    v0_30.o();
                                                                                    v0_30.r();
                                                                                    return;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            this.showTantanHotwordsDialog();
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        this.onTantanLanguage();
                                                                        return;
                                                                    }
                                                                } else {
                                                                    this.onTantanLlmProfile();
                                                                    return;
                                                                }
                                                            } else {
                                                                void v0_32 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                                                                if (v0_32 != 0) {
                                                                    boolean v1_41 = p38.g();
                                                                    if (v1_41) {
                                                                        v4_0 = v1_41.booleanValue();
                                                                    }
                                                                    v0_32.m(new r9(22, (v4_0 ^ 1)));
                                                                    v0_32.o();
                                                                    v0_32.r();
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            this.onDelayedInterruption();
                                                            return;
                                                        }
                                                    } else {
                                                        this.onToneAndStyle();
                                                        return;
                                                    }
                                                } else {
                                                    this.onSpeakingSpeed(p38.h());
                                                    return;
                                                }
                                            } else {
                                                this.openBaiRongAgentSelectDialog(0);
                                                return;
                                            }
                                        } else {
                                            this.openBaiRongAgentSelectDialog(1);
                                            return;
                                        }
                                    } else {
                                        ee.z(this.getContext(), "/App/XiaotianTimbreActivity", this.callTypeBundle(), this.getContext());
                                        return;
                                    }
                                } else {
                                    ee.z(this.getContext(), "/App/XiaomiTimbreActivity", this.callTypeBundle(), this.getContext());
                                    return;
                                }
                            } else {
                                ee.z(this.getContext(), "/App/XiaoouTimbreActivity", this.callTypeBundle(), this.getContext());
                                return;
                            }
                        } else {
                            ee.z(this.getContext(), "/App/DouBaoTimbreActivity", this.callTypeBundle(), this.getContext());
                            return;
                        }
                    } else {
                        ee.z(this.getContext(), "/App/DouBaoTimbreActivity", this.callTypeBundle(), this.getContext());
                        return;
                    }
                } else {
                    ee.z(this.getContext(), "/App/TimbreActivity", this.callTypeBundle(), this.getContext());
                    return;
                }
            } else {
                boolean v1_51 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
                if (v1_51) {
                    boolean v1_52 = v1_51.getToastLd();
                    if (v1_52) {
                        v1_52.postValue(tm2.s(this.mCallType, this.getContext()));
                        return;
                    }
                }
            }
        } else {
            boolean v1_54 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
            if (v1_54) {
                boolean v1_55 = v1_54.getToastLd();
                if (v1_55) {
                    v1_55.postValue(this.getString(com.yunke.lib_common.R$string.sip_bridge_config_locked));
                    return;
                }
            }
        }
        return;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.aioutbound.view.main.model.ModelSettingViewModel v0_1 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        if (v0_1 != null) {
            android.content.Context v1 = this.getContext();
            int v2 = this.mCallType;
            String v3_1 = this.mTitle;
            v1.getClass();
            v3_1.getClass();
            v0_1.loadData(v1);
            v0_1.e = v2;
            v0_1.f = v3_1;
            v0_1.r();
        }
        return;
    }

    public void setListener()
    {
        super.setListener();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = ((com.yunke.aioutbound.view.main.model.ModelSettingViewModel) this.viewModel());
        if (v0_2 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_3 = v0_2.b;
            if (v0_3 != null) {
                v0_3.observe(this, new l32(9, new un2(this, 5)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_0 = com.yunke.lib_common.livedata.KLiveData.INSTANCE;
        v0_0.with("event_update_local_voice").observe(this, new l32(9, new un2(this, 7)));
        v0_0.with("event_update_doubao_voice").observe(this, new l32(9, new un2(this, 8)));
        v0_0.with("event_update_xiaoou_voice").observe(this, new l32(9, new un2(this, 9)));
        v0_0.with("event_update_xiaomi_voice").observe(this, new l32(9, new un2(this, 10)));
        v0_0.with("event_update_xiaotian_voice").observe(this, new l32(9, new un2(this, 11)));
        v0_0.with("event_update_speech_style").observe(this, new l32(9, new un2(this, 12)));
        v0_0.with("event_update_hangup_task_config").observe(this, new l32(9, new un2(this, 13)));
        v0_0.with("event_sip_mode_changed").observe(this, new l32(9, new un2(this, 0)));
        v0_0.with("event_backchannel_source_updated").observe(this, new l32(9, new un2(this, 1)));
        v0_0.with("event_refresh_model_list").observe(this, new l32(9, new un2(this, 6)));
        return;
    }
}
