package com.yunke.aioutbound.view.setup;
public final class SetupWizardViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public kotlinx.coroutines.Job g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public SetupWizardViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData(Integer.valueOf(0));
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static java.util.List d()
    {
        String v2 = "预约邀请";
        return kotlin.collections.CollectionsKt.listOf(new String[] {"产品推广", "信息通知"}));
    }

    public static java.util.List e()
    {
        String v2 = "教育";
        String v4 = "电商";
        String v6 = "美容";
        String v8 = "汽车";
        return kotlin.collections.CollectionsKt.listOf(new String[] {"科技", "通用"}));
    }

    public static java.util.List f()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(java.util.Locale.getDefault().getLanguage(), "zh")) {
            String v3 = "Chris";
            String v5 = "David";
            return kotlin.collections.CollectionsKt.listOf(new String[] {"Alex", "Amy"}));
        } else {
            v3 = "小陈";
            v5 = "小林";
            return kotlin.collections.CollectionsKt.listOf(new String[] {"小李", "小吴"}));
        }
    }

    public static java.util.List g()
    {
        String v2 = "商务助理";
        return kotlin.collections.CollectionsKt.listOf(new String[] {"销售经理", "催收专员"}));
    }

    public static java.util.List h()
    {
        return kotlin.collections.CollectionsKt.listOf(new y54[] {new y54("台湾女声", "zh_female_xiaohe_jupiter_bigtts", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lm_hz_ihsph/ljhwZthlaukjlkulzlp/portal/bigtts/湾湾小何.mp3"), new y54("活泼女声", "zh_female_vv_jupiter_bigtts", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lm_hz_ihsph/ljhwZthlaukjlkulzlp/portal/bigtts/zh_female_vv_uranus_bigtts.wav"), new y54("沉稳男声", "zh_male_yunzhou_jupiter_bigtts", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lm_hz_ihsph/ljhwZthlaukjlkulzlp/portal/bigtts/%E6%B5%A9%E5%AE%87%E5%B0%8F%E5%93%A5.mp3"), new y54("磁性男声", "zh_male_xiaotian_jupiter_bigtts", "https://lf3-static.bytednsdoc.com/obj/eden-cn/lm_hz_ihsph/ljhwZthlaukjlkulzlp/portal/bigtts/%E6%B9%BE%E5%8C%BA%E5%A4%A7%E5%8F%94.mp3")}));
    }

    public static void m()
    {
        com.yunke.lib_common.util.SharedManage v0_0 = b44.b();
        v0_0.i0(1);
        v0_0.s0();
        com.yunke.lib_common.util.SharedManage.INSTANCE.putBoolean("key_setup_wizard_completed", 1);
        return;
    }

    public final void b()
    {
        String v0_0 = this.d;
        String v2_1 = Boolean.TRUE;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0.getValue(), v2_1)) {
            String v1_9 = this.b;
            String v3_0 = ((CharSequence) v1_9.getValue());
            if ((v3_0 == null) || (v3_0.length() == 0)) {
                v0_0.setValue(v2_1);
                String v2_0 = Boolean.FALSE;
                this.c.setValue(v2_0);
                v1_9.setValue(0);
                if (!this.j()) {
                    String v0_3 = ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.f().get(this.i));
                    ((y54) com.yunke.aioutbound.view.setup.SetupWizardViewModel.h().get(this.j)).getClass();
                    String v2_6 = ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.e().get(this.l));
                    kotlinx.coroutines.CoroutineScope v4_4 = ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.d().get(this.m));
                    int v5_5 = ((String) kotlin.collections.CollectionsKt.listOf(new String[] {"热情开朗", "专业稳重", "温柔亲切", "干练直接"})).get(this.n));
                    String v0_4 = qq0.m("请根据以下配置生成AI电话提示词：\n\n- AI名字：", v0_3, "\n- 角色定位：", ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.g().get(this.k)), "\n- 所属行业：");
                    qq0.x(v0_4, v2_6, "\n- 业务目标：", v4_4, "\n- 性格风格：");
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new z54("你是一个专业的AI电话助手提示词生成器。请根据用户提供的配置信息，生成一份完整的、可直接使用的AI电话提示词。\n\n要求：\n1. 明确AI的身份（名字、角色）\n2. 明确所属行业和业务目标\n3. 体现指定的性格风格\n4. 包含通话策略、注意事项和结束语规则\n5. 保持专业、实用\n6. 输出纯文本，不使用markdown格式", ee.k(v0_4, v5_5, "\n\n请生成一份完整的提示词，包括角色设定、注意事项、核心规则、话术风格和结束语。"), this, 0), 3, 0);
                    return;
                } else {
                    String v3_7 = tm2.x(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), "");
                    v1_9.postValue(v3_7);
                    v0_0.postValue(v2_0);
                    this.o(v3_7);
                    return;
                }
            }
        }
        return;
    }

    public final void c()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE)) {
            kotlinx.coroutines.Job v0_8 = this.b;
            String v1_0 = ((CharSequence) v0_8.getValue());
            if ((v1_0 == null) || (v1_0.length() == 0)) {
                if (!this.j()) {
                    int v2_3 = ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.e().get(this.l));
                    int v3_3 = ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.d().get(this.m));
                    kotlinx.coroutines.CoroutineScope v4_5 = ((String) kotlin.collections.CollectionsKt.listOf(new String[] {"热情开朗", "专业稳重", "温柔亲切", "干练直接"})).get(this.n));
                    kotlinx.coroutines.Job v0_6 = qq0.m("请根据以下配置生成AI电话提示词：\n\n- AI名字：", ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.f().get(this.i)), "\n- 角色定位：", ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.g().get(this.k)), "\n- 所属行业：");
                    qq0.x(v0_6, v2_3, "\n- 业务目标：", v3_3, "\n- 性格风格：");
                    kotlinx.coroutines.Job v0_7 = ee.k(v0_6, v4_5, "\n\n请生成一份完整的提示词，包括角色设定、注意事项、核心规则、话术风格和结束语。");
                    String v1_10 = this.g;
                    if (v1_10 != null) {
                        kotlinx.coroutines.Job$DefaultImpls.cancel$default(v1_10, 0, 1, 0);
                    }
                    this.g = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new d64("你是一个专业的AI电话助手提示词生成器。请根据用户提供的配置信息，生成一份完整的、可直接使用的AI电话提示词。\n\n要求：\n1. 明确AI的身份（名字、角色）\n2. 明确所属行业和业务目标\n3. 体现指定的性格风格\n4. 包含通话策略、注意事项和结束语规则\n5. 保持专业、实用\n6. 输出纯文本，不使用markdown格式", v0_7, this, 0), 3, 0);
                    return;
                } else {
                    String v1_14 = tm2.x(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), "");
                    v0_8.setValue(v1_14);
                    this.o(v1_14);
                    return;
                }
            }
        }
        return;
    }

    public final void i()
    {
        int v1_4;
        androidx.lifecycle.MutableLiveData v0 = this.a;
        int v1_1 = ((Integer) v0.getValue());
        if (v1_1 == 0) {
            v1_4 = 0;
        } else {
            v1_4 = v1_1.intValue();
        }
        kotlinx.coroutines.CoroutineDispatcher v4_0 = this.b;
        if (v1_4 != 5) {
            if (v1_4 == 7) {
                String v2_1 = ((CharSequence) v4_0.getValue());
                if ((v2_1 != null) && (v2_1.length() != 0)) {
                    String v2_4 = ((String) v4_0.getValue());
                    if (v2_4 != null) {
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new f64(v2_4, this, 0), 2, 0);
                    }
                }
            }
            if (v1_4 < 8) {
                v0.setValue(Integer.valueOf((v1_4 + 1)));
            }
            return;
        } else {
            if (this.j()) {
                v4_0.setValue(tm2.x(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), ""));
            }
            v0.setValue(Integer.valueOf(7));
            return;
        }
    }

    public final boolean j()
    {
        if ((this.h != 0) || ((this.i != 0) || ((this.j != 0) || ((this.k != 0) || ((this.l != 0) || ((this.m != 0) || (this.n != 0))))))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void k()
    {
        Boolean v0_0 = this.g;
        if (v0_0 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_0, 0, 1, 0);
        }
        this.e.setValue("");
        this.b.setValue(0);
        Boolean v0_1 = Boolean.FALSE;
        this.c.setValue(v0_1);
        this.f.setValue(v0_1);
        return;
    }

    public final void l()
    {
        com.yunke.module_api.bean.DirectionConfigBean v0_0 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
        com.yunke.module_api.bean.DirectionConfigBean v1_3 = tm2.t(v0_0.getType());
        com.yunke.module_api.bean.DirectionConfigBean v0_13 = tm2.t(v0_0.getType());
        int v2_0 = this.h;
        if (v2_0 == 0) {
            if (v1_3 != null) {
                int v2_1 = v1_3.getDirectionConfig();
                if (v2_1 != 0) {
                    v2_1.setAutoAiDialog(1);
                }
            }
            if (v0_13 != null) {
                com.yunke.module_api.bean.DirectionConfigBean v0_1 = v0_13.getDirectionConfig();
                if (v0_1 != null) {
                    v0_1.setAutoAiDialog(0);
                }
            }
            if (v1_3 != null) {
                com.yunke.module_api.bean.DirectionConfigBean v0_2 = v1_3.getDirectionConfig();
                if (v0_2 != null) {
                    v0_2.setTakeoverEnabled(1);
                }
            }
        } else {
            if (v2_0 == 1) {
                if (v1_3 != null) {
                    com.yunke.module_api.bean.DirectionConfigBean v1_1 = v1_3.getDirectionConfig();
                    if (v1_1 != null) {
                        v1_1.setAutoAiDialog(0);
                    }
                }
                if (v0_13 != null) {
                    com.yunke.module_api.bean.DirectionConfigBean v1_2 = v0_13.getDirectionConfig();
                    if (v1_2 != null) {
                        v1_2.setAutoAiDialog(1);
                    }
                }
                if (v0_13 != null) {
                    com.yunke.module_api.bean.DirectionConfigBean v0_3 = v0_13.getDirectionConfig();
                    if (v0_3 != null) {
                        v0_3.setTakeoverEnabled(1);
                    }
                }
            } else {
                if (v2_0 == 2) {
                    if (v1_3 != null) {
                        int v2_2 = v1_3.getDirectionConfig();
                        if (v2_2 != 0) {
                            v2_2.setAutoAiDialog(1);
                        }
                    }
                    if (v0_13 != null) {
                        int v2_3 = v0_13.getDirectionConfig();
                        if (v2_3 != 0) {
                            v2_3.setAutoAiDialog(1);
                        }
                    }
                    if (v1_3 != null) {
                        com.yunke.module_api.bean.DirectionConfigBean v1_4 = v1_3.getDirectionConfig();
                        if (v1_4 != null) {
                            v1_4.setTakeoverEnabled(1);
                        }
                    }
                    if (v0_13 != null) {
                        com.yunke.module_api.bean.DirectionConfigBean v0_4 = v0_13.getDirectionConfig();
                        if (v0_4 != null) {
                            v0_4.setTakeoverEnabled(1);
                        }
                    }
                }
            }
        }
        com.yunke.module_api.bean.DirectionConfigBean v1_6 = com.yunke.lib_common.util.SharedManage.INSTANCE;
        v1_6.putString("glm_text_voice_type", ((y54) com.yunke.aioutbound.view.setup.SetupWizardViewModel.h().get(this.j)).b);
        com.yunke.module_api.bean.DirectionConfigBean v0_12 = ((String) this.b.getValue());
        if ((v0_12 != null) && (v0_12.length() != 0)) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new e64(v0_12, this, 0), 2, 0);
        }
        v1_6.putBoolean("key_setup_wizard_completed", 1);
        return;
    }

    public final void n(int p11, String p12)
    {
        g64 v1_3;
        eo v3_1 = ec4.c(((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.f().get(this.i)), "·", ((String) com.yunke.aioutbound.view.setup.SetupWizardViewModel.g().get(this.k)));
        if (p11 != com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType()) {
            v1_3 = "key_script_id";
        } else {
            v1_3 = "key_script_id_in";
        }
        g64 v1_6;
        int v7_0 = v1_3;
        g64 v1_5 = com.yunke.lib_common.util.SharedManage.INSTANCE.getLong(v7_0, 0);
        if (v1_5 <= 0) {
            v1_6 = 0;
        } else {
            v1_6 = Long.valueOf(v1_5);
        }
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new g64(v1_6, v3_1, p11, p12, 0), new yq0(p11, 6, v7_0, this), new eo(this, p11), 0, 0, 0, 0, 56, 0);
        return;
    }

    public final void o(String p3)
    {
        if (p3.length() != 0) {
            int v0_7 = this.h;
            if (v0_7 == 0) {
                this.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), p3);
                return;
            } else {
                if (v0_7 == 1) {
                    this.n(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType(), p3);
                    return;
                } else {
                    if (v0_7 == 2) {
                        this.n(com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType(), p3);
                        this.n(com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType(), p3);
                        return;
                    } else {
                        return;
                    }
                }
            }
        } else {
            return;
        }
    }
}
