package com.yunke.aioutbound.view.timbre;
public class DouBaoTimbreViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public static final java.util.List q;
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public boolean e;
    public dt2 f;
    public final java.util.List g;
    public final java.util.ArrayList h;
    public int i;
    public kotlinx.coroutines.Job j;
    public com.yunke.lib_call.window.CloneWindow k;
    public int l;
    public com.yunke.lib_call.window.CloneWindow m;
    public boolean n;
    public String o;
    public String p;

    static DouBaoTimbreViewModel()
    {
        v71 v1_6 = new v71("ICL_zh_female_aojiaonvyou_tob", "傲娇女友", "Tsundere Girlfriend");
        new v71("ICL_zh_female_bingjiaojiejie_tob", "冰娇姐姐", "Frosty Big Sis");
        v71 v3_3 = new v71("ICL_zh_female_chengshujiejie_tob", "成熟姐姐", "Mature Big Sis");
        new v71("ICL_zh_female_keainvsheng_tob", "可爱女声", "Adorable Girl");
        new v71("ICL_zh_female_nuanxinxuejie_tob", "暖心学姐", "Warm Senior");
        new v71("ICL_zh_female_tiexinnvyou_tob", "贴心女友", "Caring Girlfriend");
        new v71("ICL_zh_female_wenrouwenya_tob", "温柔文雅", "Graceful Lady");
        new v71("ICL_zh_female_wumeiyujie_tob", "妩媚御姐", "Enchanting Queen");
        new v71("ICL_zh_female_xingganyujie_tob", "性感御姐", "Sultry Queen");
        new v71("ICL_zh_male_aiqilingren_tob", "深情恋人", "Devoted Lover");
        new v71("ICL_zh_male_aojiaogongzi_tob", "傲娇公子", "Proud Young Master");
        new v71("ICL_zh_male_aojiaojingying_tob", "傲娇精英", "Proud Elite");
        new v71("ICL_zh_male_aomanshaoye_tob", "傲慢少爷", "Arrogant Heir");
        v71 v16 = v1_6;
        new v71("ICL_zh_male_badaoshaoye_tob", "霸道少爷", "Bossy Heir");
        new v71("ICL_zh_male_bingjiaobailian_tob", "冰娇白领", "Cool Professional");
        v71 v18 = v3_3;
        new v71("ICL_zh_male_bujiqingnian_tob", "不羁青年", "Free-Spirited Youth");
        new v71("ICL_zh_male_cixingnansang_tob", "磁性男嗓", "Magnetic Voice");
        v71 v3 = v18;
        v71 v17 = new v71("ICL_zh_male_chengshuzongcai_tob", "成熟总裁", "Mature CEO");
        v71 v20 = new v71("ICL_zh_male_fengfashaonian_tob", "风发少年", "Energetic Teen");
        v71 v19 = new v71("ICL_zh_male_cujingnanyou_tob", "粗犷男友", "Rugged Boyfriend");
        com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel.q = kotlin.collections.CollectionsKt.listOf(new v71[] {v16, new v71("ICL_zh_male_fuheigongzi_tob", "腹黑公子", "Scheming Noble")}));
        return;
    }

    public DouBaoTimbreViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        int v0_3 = com.yunke.lib_common.R$string.timbre_voice_type_zh_en_mixed;
        w71 v2_0 = com.yunke.lib_common.R$string.timbre_voice_remark_cs_news_chat_audiobook;
        w71 v1_1 = new w71("ic_longwan_v2", v0_3, v2_0);
        w71 v3_1 = v2_0;
        w71 v4_0 = com.yunke.lib_common.R$string.timbre_voice_remark_cs_news_chat_audiobook_nav;
        new w71("ic_loongbella_v2", v0_3, v4_0);
        w71 v5_1 = v3_1;
        new w71("ic_longxiaochun_v2", v0_3, v4_0);
        w71 v6_1 = v4_0;
        w71 v7_0 = com.yunke.lib_common.R$string.timbre_voice_remark_news_audiobook;
        new w71("ic_longshu_v2", v0_3, v7_0);
        new w71("ic_longhua_v2", v0_3, v5_1);
        int v8_2 = v6_1;
        new w71("ic_longcheng_v2", v0_3, v7_0);
        this.g = kotlin.collections.CollectionsKt.listOf(new w71[] {v1_1, new w71("ic_longxiaoxia_v2", v0_3, v8_2)}));
        this.h = new java.util.ArrayList();
        this.i = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        return;
    }

    public static final void b(com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel p10)
    {
        p10.getClass();
        String v2 = 0;
        q40.H(6, "action_get_data", 0, 0);
        p10.getDismissLoading().postValue(0);
        androidx.lifecycle.MutableLiveData v0_2 = p10.getTipMsgLd();
        android.content.Context v10_1 = p10.getContext();
        if (v10_1 != null) {
            v2 = v10_1.getString(com.yunke.lib_common.R$string.voice_clone_asr_failed_retry);
        }
        v0_2.postValue(new com.yunke.module_base.view.activity.bean.TipMsgBean(0, v2, 0, 0, 13, 0));
        return;
    }

    public static final Object c(com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel p5, kotlin.coroutines.jvm.internal.ContinuationImpl p6)
    {
        com.yunke.aioutbound.view.timbre.b v0_1;
        p5.getClass();
        if (!(p6 instanceof com.yunke.aioutbound.view.timbre.b)) {
            v0_1 = new com.yunke.aioutbound.view.timbre.b(p5, p6);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.timbre.b) p6);
            Object v1_2 = ((com.yunke.aioutbound.view.timbre.b) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.timbre.b) p6).label = (v1_2 - -2147483648);
            }
        }
        android.content.Context v4_0;
        int v2_1;
        Object v6_1 = v0_1.result;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_1.label;
        if (v2_0 == 0) {
            kotlin.ResultKt.throwOnFailure(v6_1);
            if (p5.f == null) {
                p5.f = new dt2();
            }
            v2_1 = 1;
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                v2_1 = v0_1.I$0;
                kotlin.ResultKt.throwOnFailure(v6_1);
                v4_0 = ((Boolean) v6_1).booleanValue();
                if (v4_0 == null) {
                    v2_1++;
                } else {
                    return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(1);
                }
            }
        }
        v4_0 = 0;
        if (v2_1 >= 4) {
            return kotlin.coroutines.jvm.internal.Boxing.boxBoolean(0);
        } else {
            Object v6_7 = p5.f;
            if (v6_7 == null) {
            } else {
                android.content.Context v4_1 = p5.getContext();
                v4_1.getClass();
                v0_1.I$0 = v2_1;
                v0_1.label = 1;
                v6_1 = v6_7.b(v4_1, v0_1);
                if (v6_1 != v1_1) {
                } else {
                    return v1_1;
                }
            }
        }
    }

    public static final Object d(com.yunke.aioutbound.view.timbre.DouBaoTimbreViewModel p10, com.yunke.module_db.bean.ScriptRecordDbBean p11, String p12, kotlin.coroutines.jvm.internal.ContinuationImpl p13)
    {
        kotlin.Result$Companion v0_1;
        p10.getClass();
        if (!(p13 instanceof com.yunke.aioutbound.view.timbre.c)) {
            v0_1 = new com.yunke.aioutbound.view.timbre.c(p10, p13);
        } else {
            v0_1 = ((com.yunke.aioutbound.view.timbre.c) p13);
            String v1_3 = ((com.yunke.aioutbound.view.timbre.c) p13).label;
            if ((v1_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.timbre.c) p13).label = (v1_3 - -2147483648);
            }
        }
        boolean v13_10 = v0_1.result;
        String v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v2_0 = v0_1.label;
        Boolean v4 = 0;
        if (v2_0 == null) {
            kotlin.ResultKt.throwOnFailure(v13_10);
            String v2_3 = com.yunke.module_api.bean.ProviderEnum.DOUBAO.getType();
            String v5_0 = p11.getTextContent();
            v0_1.L$0 = p11;
            v0_1.L$1 = p12;
            v0_1.label = 1;
            v13_10 = qe.a.A0(v2_3, v5_0, p12, v0_1);
            if (v13_10 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                p12 = ((String) v0_1.L$1);
                p11 = ((com.yunke.module_db.bean.ScriptRecordDbBean) v0_1.L$0);
                kotlin.ResultKt.throwOnFailure(v13_10);
            }
        }
        boolean v13_17 = ((com.yunke.lib_http.bean.ResultBean) v13_10);
        if (v13_17.getSuccess()) {
            kotlin.Result$Companion v0_8;
            kotlin.Result$Companion v0_7 = ((com.yunke.module_api.bean.VoiceTtsBean) v13_17.getData());
            if (v0_7 == null) {
                v0_8 = 0;
            } else {
                v0_8 = v0_7.getVoiceBase64();
            }
            if ((v0_8 != null) && (v0_8.length() != 0)) {
                String v2_8 = xs3.j().k().getAbsolutePath();
                String v5_1 = p11.getId();
                long v7 = System.currentTimeMillis();
                com.yunke.module_db.manage.ScriptRecordDbManage v3_3 = xr3.b.a();
                StringBuilder v9_1 = new StringBuilder();
                v9_1.append(v2_8);
                v9_1.append("/");
                v9_1.append(v5_1);
                v9_1.append("_");
                String v2_11 = ax3.q(v9_1, v7, v3_3);
                com.yunke.lib_common.util.Base64Util.INSTANCE.base64ToFileAndroid(v0_8, v2_11);
                kotlin.Result$Companion v0_10 = new java.io.File(v2_11);
                if (v0_10.exists()) {
                    long v8 = 0;
                    if (v0_10.length() != 0) {
                        kotlin.Result$Companion v0_13 = p11.getClonePath();
                        long v6_0 = p11.getId();
                        boolean v13_2 = ((com.yunke.module_api.bean.VoiceTtsBean) v13_17.getData());
                        if (v13_2) {
                            boolean v13_3 = v13_2.getDuration();
                            if (v13_3) {
                                v8 = v13_3.longValue();
                            }
                        }
                        com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE.updateClonePath(v6_0, v2_11, ((int) v8));
                        if ((v0_13.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v0_13, v2_11))) {
                            boolean v13_8 = new java.io.File(v0_13);
                            if (!v13_8.exists()) {
                                v13_8 = 0;
                            } else {
                            }
                            if (v13_8) {
                                v4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(v13_8.delete());
                            }
                            kotlin.Result.constructor-impl(v4);
                        }
                        kotlin.Unit v10_1 = p10.getTAG();
                        v10_1.getClass();
                        ec4.t(qq0.m("本地话术tts 生成语音文件 text=", p11.getTextContent(), "  voiceId=", p12, "  path="), v2_11, v10_1);
                        return kotlin.Unit.INSTANCE;
                    }
                }
                kotlin.Unit v10_3 = p10.getTAG();
                v10_3.getClass();
                qq0.s("本地话术tts 写文件失败 text=", p11.getTextContent(), "  path=", v2_11, v10_3);
                return kotlin.Unit.INSTANCE;
            } else {
                kotlin.Unit v10_5 = p10.getTAG();
                v10_5.getClass();
                qq0.s("本地话术tts 返回空音频 text=", p11.getTextContent(), "  voiceId=", p12, v10_5);
                return kotlin.Unit.INSTANCE;
            }
        } else {
            kotlin.Unit v10_7 = p10.getTAG();
            v10_7.getClass();
            ec4.t(qq0.m("本地话术tts 接口失败 text=", p11.getTextContent(), "  voiceId=", p12, "  message="), v13_17.getMessage(), v10_7);
            return kotlin.Unit.INSTANCE;
        }
    }

    public final void e(String p27, String p28)
    {
        p27.getClass();
        p28.getClass();
        if (p27.length() != 0) {
            String v4_0;
            String v1_0;
            int v12_1 = tm2.t(this.i);
            if (v12_1 != 0) {
                String v1_4;
                String v1_1 = v12_1.getVoiceConfig();
                if (v1_1 == null) {
                    v1_4 = new com.yunke.module_api.bean.VoiceConfigBean(v12_1.getWorkModel(), p27, p28, 0, 0, 0, 0, 0, 128, 0);
                } else {
                    v1_4 = v1_1.getByWorkModel(v12_1.getWorkModel());
                    if (v1_4 == null) {
                    }
                }
                String v2_6;
                int v13_0 = v12_1.getVoiceConfig();
                if (v13_0 == 0) {
                    v2_6 = com.yunke.module_api.bean.VoiceConfigTypeBean.Companion.empty();
                } else {
                    v2_6 = com.yunke.module_api.bean.VoiceConfigTypeBean.copy$default(v13_0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1023, 0);
                    if (v2_6 == null) {
                    }
                }
                int v13_1 = v2_6;
                v13_1.setByWorkModel(v12_1.getWorkModel(), com.yunke.module_api.bean.VoiceConfigBean.copy$default(v1_4, 0, p27, p28, 0, 0, 0, 0, 0, 249, 0));
                v1_0 = p27;
                tm2.E0(com.yunke.module_api.bean.ModelConfigBean.copy$default(v12_1, 0, 0, 0, 0, 0, v13_1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 131039, 0));
                String v2_11 = this.getTAG();
                v2_11.getClass();
                v4_0 = p28;
                ec4.t(ax3.t("本地话术tts 已保存音色 callType=", this.i, " voiceId=", p27, " name="), p28, v2_11);
            } else {
                v1_0 = p27;
                v4_0 = p28;
            }
            if (!this.n) {
                this.n = 1;
                this.o = 0;
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new l81(this, v1_0, 0), 2, 0);
                return;
            } else {
                this.o = v1_0;
                this.p = v4_0;
                String v0_1 = this.getTAG();
                v0_1.getClass();
                com.yunke.lib_common.util.LogUtil.w(v0_1, "本地话术tts 正在合成中，排队最新音色 voiceId=".concat(v1_0));
                return;
            }
        } else {
            String v0_2 = this.getTAG();
            v0_2.getClass();
            com.yunke.lib_common.util.LogUtil.w(v0_2, "本地话术tts 跳过：音色id为空");
            return;
        }
    }

    public final void f()
    {
        String v0_0 = this.m;
        if ((v0_0 != null) && (v0_0.isShowing() == 1)) {
            String v0_3 = this.m;
            if (v0_3 != null) {
                v0_3.dismiss();
            }
            q40.H(6, "action_get_script_list", 0, 0);
        }
        this.m = 0;
        return;
    }

    public final void g()
    {
        dt2 v0 = this.f;
        if (v0 != null) {
            this.f = 0;
            kotlinx.coroutines.BuildersKt.launch$default(ax3.y(kotlinx.coroutines.SupervisorKt.SupervisorJob$default(0, 1, 0)), 0, 0, new f81(v0, this, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public final void loadData(android.content.Context p7)
    {
        p7.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new a81(this, 0), 2, 0);
        return;
    }

    public final void onCleared()
    {
        this.g();
        com.yunke.lib_call.window.CloneWindow v0_0 = this.k;
        if ((v0_0 != null) && (v0_0.isShowing() == 1)) {
            com.yunke.lib_call.window.CloneWindow v0_3 = this.k;
            if (v0_3 != null) {
                v0_3.dismiss();
            }
        }
        this.k = 0;
        this.f();
        super.onCleared();
        return;
    }
}
