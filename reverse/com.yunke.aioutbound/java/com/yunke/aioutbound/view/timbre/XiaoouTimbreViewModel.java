package com.yunke.aioutbound.view.timbre;
public final class XiaoouTimbreViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public boolean d;
    public final androidx.lifecycle.MutableLiveData e;
    public final java.util.Map f;

    public XiaoouTimbreViewModel()
    {
        com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel v0_1 = ;
v0_1.a = new androidx.lifecycle.MutableLiveData();
        v0_1.b = new androidx.lifecycle.MutableLiveData();
        v0_1.c = new androidx.lifecycle.MutableLiveData();
        v0_1.e = new androidx.lifecycle.MutableLiveData();
        kotlin.Pair v5_15 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_tina_name, com.yunke.lib_common.R$string.xiaoou_voice_tina_remark, "ic_longwan_v2", "Tina");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_cindy_name, com.yunke.lib_common.R$string.xiaoou_voice_cindy_remark, "ic_loongbella_v2", "Cindy");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_liora_mira_name, com.yunke.lib_common.R$string.xiaoou_voice_liora_mira_remark, "ic_longhua_v2", "Liora Mira");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_sunnybobi_name, com.yunke.lib_common.R$string.xiaoou_voice_sunnybobi_remark, "ic_longxiaoxia_v2", "Sunnybobi");
        kotlin.Pair v2_55 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_raymond_name, com.yunke.lib_common.R$string.xiaoou_voice_raymond_remark, "ic_longcheng_v2", "Raymond");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_ethan_name, com.yunke.lib_common.R$string.xiaoou_voice_ethan_remark, "ic_longshu_v2", "Ethan");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_theo_calm_name, com.yunke.lib_common.R$string.xiaoou_voice_theo_calm_remark, "ic_longxiaochun_v2", "Theo Calm");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_serena_name, com.yunke.lib_common.R$string.xiaoou_voice_serena_remark, "ic_loongbella_v2", "Serena");
        kotlin.Pair v18 = v2_55;
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_maia_name, com.yunke.lib_common.R$string.xiaoou_voice_maia_remark, "ic_longhua_v2", "Maia");
        kotlin.Pair v20 = v5_15;
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_momo_name, com.yunke.lib_common.R$string.xiaoou_voice_momo_remark, "ic_longxiaoxia_v2", "Momo");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_joyner_name, com.yunke.lib_common.R$string.xiaoou_voice_joyner_remark, "ic_longshu_v2", "Joyner");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_gold_name, com.yunke.lib_common.R$string.xiaoou_voice_gold_remark, "ic_longshu_v2", "Gold");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_sohee_name, com.yunke.lib_common.R$string.xiaoou_voice_sohee_remark, "ic_loongbella_v2", "Sohee");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_emilien_name, com.yunke.lib_common.R$string.xiaoou_voice_emilien_remark, "ic_longshu_v2", "Emilien");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_andre_name, com.yunke.lib_common.R$string.xiaoou_voice_andre_remark, "ic_longxiaochun_v2", "Andre");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_hana_name, com.yunke.lib_common.R$string.xiaoou_voice_hana_remark, "ic_longhua_v2", "Hana");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_marina_name, com.yunke.lib_common.R$string.xiaoou_voice_marina_remark, "ic_longwan_v2", "Marina");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_siiri_name, com.yunke.lib_common.R$string.xiaoou_voice_siiri_remark, "ic_loongbella_v2", "Siiri");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_dylan_name, com.yunke.lib_common.R$string.xiaoou_voice_dylan_remark, "ic_longcheng_v2", "Dylan");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_li_name, com.yunke.lib_common.R$string.xiaoou_voice_li_remark, "ic_longshu_v2", "Li");
        a65.b(com.yunke.lib_common.R$string.xiaoou_voice_rocky_name, com.yunke.lib_common.R$string.xiaoou_voice_rocky_remark, "ic_longcheng_v2", "Rocky");
        a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanfengyue_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanfengyue_remark, "ic_longhua_v2", "longanfengyue");
        java.util.Map v1_105 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanhuan_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanhuan_v3_6_remark, "ic_longxiaoxia_v2", "longanhuan_v3.6");
        kotlin.Pair v2_54 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longjielidou_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longjielidou_v3_6_remark, "ic_longcheng_v2", "longjielidou_v3.6");
        kotlin.Pair v73 = v1_105;
        java.util.Map v1_107 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longpaopao_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longpaopao_v3_6_remark, "ic_longwan_v2", "longpaopao_v3.6");
        a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longhuohuo_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longhuohuo_v3_6_remark, "ic_longcheng_v2", "longhuohuo_v3.6");
        kotlin.Pair v5_54 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longchuanshu_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longchuanshu_v3_6_remark, "ic_longshu_v2", "longchuanshu_v3.6");
        a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_loongmary_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_loongmary_remark, "ic_loongbella_v2", "loongmary");
        kotlin.Pair v9 = v18;
        kotlin.Pair v13 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_harvey_name, com.yunke.lib_common.R$string.xiaoou_voice_harvey_remark, "ic_longshu_v2", "Harvey");
        kotlin.Pair v15 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_evan_name, com.yunke.lib_common.R$string.xiaoou_voice_evan_remark, "ic_longcheng_v2", "Evan");
        v18 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_wil_name, com.yunke.lib_common.R$string.xiaoou_voice_wil_remark, "ic_longcheng_v2", "Wil");
        kotlin.Pair v19 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_angel_name, com.yunke.lib_common.R$string.xiaoou_voice_angel_remark, "ic_loongbella_v2", "Angel");
        kotlin.Pair v21 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_mia_name, com.yunke.lib_common.R$string.xiaoou_voice_mia_remark, "ic_longhua_v2", "Mia");
        kotlin.Pair v24 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_katerina_name, com.yunke.lib_common.R$string.xiaoou_voice_katerina_remark, "ic_longhua_v2", "Katerina");
        kotlin.Pair v25 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_ryan_name, com.yunke.lib_common.R$string.xiaoou_voice_ryan_remark, "ic_longcheng_v2", "Ryan");
        kotlin.Pair v27 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_aiden_name, com.yunke.lib_common.R$string.xiaoou_voice_aiden_remark, "ic_longcheng_v2", "Aiden");
        kotlin.Pair v30 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_lenn_name, com.yunke.lib_common.R$string.xiaoou_voice_lenn_remark, "ic_longxiaochun_v2", "Lenn");
        kotlin.Pair v31 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_ono_anna_name, com.yunke.lib_common.R$string.xiaoou_voice_ono_anna_remark, "ic_longxiaoxia_v2", "Ono Anna");
        kotlin.Pair v33 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_bodega_name, com.yunke.lib_common.R$string.xiaoou_voice_bodega_remark, "ic_longshu_v2", "Bodega");
        kotlin.Pair v36 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_radio_gol_name, com.yunke.lib_common.R$string.xiaoou_voice_radio_gol_remark, "ic_longshu_v2", "Radio Gol");
        kotlin.Pair v37 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_alek_name, com.yunke.lib_common.R$string.xiaoou_voice_alek_remark, "ic_longshu_v2", "Alek");
        kotlin.Pair v39 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_roya_name, com.yunke.lib_common.R$string.xiaoou_voice_roya_remark, "ic_longxiaoxia_v2", "Roya");
        kotlin.Pair v42 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_dolce_name, com.yunke.lib_common.R$string.xiaoou_voice_dolce_remark, "ic_longshu_v2", "Dolce");
        kotlin.Pair v43 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_jakub_name, com.yunke.lib_common.R$string.xiaoou_voice_jakub_remark, "ic_longxiaochun_v2", "Jakub");
        kotlin.Pair v45 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_eliska_name, com.yunke.lib_common.R$string.xiaoou_voice_eliska_remark, "ic_loongbella_v2", "Eliška");
        kotlin.Pair v48 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_ingrid_name, com.yunke.lib_common.R$string.xiaoou_voice_ingrid_remark, "ic_longxiaoxia_v2", "Ingrid");
        kotlin.Pair v49 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_sigga_name, com.yunke.lib_common.R$string.xiaoou_voice_sigga_remark, "ic_longhua_v2", "Sigga");
        kotlin.Pair v51 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_chloe_name, com.yunke.lib_common.R$string.xiaoou_voice_chloe_remark, "ic_loongbella_v2", "Chloe");
        kotlin.Pair v54 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_eric_name, com.yunke.lib_common.R$string.xiaoou_voice_eric_remark, "ic_longshu_v2", "Eric");
        kotlin.Pair v55 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_peter_name, com.yunke.lib_common.R$string.xiaoou_voice_peter_remark, "ic_longshu_v2", "Peter");
        kotlin.Pair v57 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_marcus_name, com.yunke.lib_common.R$string.xiaoou_voice_marcus_remark, "ic_longxiaochun_v2", "Marcus");
        kotlin.Pair v60 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanqian_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanqian_remark, "ic_longwan_v2", "longanqian");
        kotlin.Pair v61 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlingxin_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlingxin_remark, "ic_loongbella_v2", "longanlingxin");
        kotlin.Pair v63 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlingxi_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlingxi_remark, "ic_longxiaoxia_v2", "longanlingxi");
        kotlin.Pair v66 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanyuanfei_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanyuanfei_remark, "ic_longhua_v2", "longanyuanfei");
        kotlin.Pair v67 = v73;
        kotlin.Pair v69 = v1_107;
        kotlin.Pair v71 = v5_54;
        v73 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_loongeva_v3_6_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_loongeva_v3_6_remark, "ic_longhua_v2", "loongeva_v3.6");
        kotlin.Pair v5_55 = v20;
        kotlin.Pair v16 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_qiao_name, com.yunke.lib_common.R$string.xiaoou_voice_qiao_remark, "ic_longwan_v2", "Qiao");
        v20 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_li_cassian_name, com.yunke.lib_common.R$string.xiaoou_voice_li_cassian_remark, "ic_longxiaochun_v2", "Li Cassian");
        kotlin.Pair v26 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_jennifer_name, com.yunke.lib_common.R$string.xiaoou_voice_jennifer_remark, "ic_loongbella_v2", "Jennifer");
        kotlin.Pair v28 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_mione_name, com.yunke.lib_common.R$string.xiaoou_voice_mione_remark, "ic_longhua_v2", "Mione");
        kotlin.Pair v32 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_sonrisa_name, com.yunke.lib_common.R$string.xiaoou_voice_sonrisa_remark, "ic_longhua_v2", "Sonrisa");
        kotlin.Pair v38 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_rizky_name, com.yunke.lib_common.R$string.xiaoou_voice_rizky_remark, "ic_longcheng_v2", "Rizky");
        kotlin.Pair v40 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_arda_name, com.yunke.lib_common.R$string.xiaoou_voice_arda_remark, "ic_longcheng_v2", "Arda");
        kotlin.Pair v44 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_griet_name, com.yunke.lib_common.R$string.xiaoou_voice_griet_remark, "ic_longhua_v2", "Griet");
        kotlin.Pair v50 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_bea_name, com.yunke.lib_common.R$string.xiaoou_voice_bea_remark, "ic_longwan_v2", "Bea");
        kotlin.Pair v52 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_sunny_name, com.yunke.lib_common.R$string.xiaoou_voice_sunny_remark, "ic_longwan_v2", "Sunny");
        kotlin.Pair v56 = a65.b(com.yunke.lib_common.R$string.xiaoou_voice_joseph_chen_name, com.yunke.lib_common.R$string.xiaoou_voice_joseph_chen_remark, "ic_longshu_v2", "Joseph Chen");
        kotlin.Pair v62 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlufeng_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanlufeng_remark, "ic_longshu_v2", "longanlufeng");
        kotlin.Pair v64 = a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_longanxiaoxin_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_longanxiaoxin_remark, "ic_longwan_v2", "longanxiaoxin");
        kotlin.Pair v68 = v2_54;
        v0_1.f = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v5_55, a65.b(com.yunke.lib_common.R$string.xiaoou_audio_voice_loongjohn_name, com.yunke.lib_common.R$string.xiaoou_audio_voice_loongjohn_remark, "ic_longxiaochun_v2", "loongjohn")}));
        return;
    }

    public static final Object b(com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel p24, String p25, int p26, kotlin.coroutines.jvm.internal.ContinuationImpl p27)
    {
        String v3_0;
        int v2_3;
        String v1_0 = p25;
        p24.getClass();
        if (!(p27 instanceof com.yunke.aioutbound.view.timbre.f)) {
            v3_0 = p24;
            v2_3 = new com.yunke.aioutbound.view.timbre.f(p24, p27);
        } else {
            v2_3 = ((com.yunke.aioutbound.view.timbre.f) p27);
            String v3_3 = ((com.yunke.aioutbound.view.timbre.f) p27).label;
            if ((v3_3 & -2147483648) == 0) {
            } else {
                ((com.yunke.aioutbound.view.timbre.f) p27).label = (v3_3 - -2147483648);
                v3_0 = p24;
            }
        }
        boolean v7_1;
        boolean v10_0;
        int v13_0;
        String v5_0;
        String v0_14 = v2_3.result;
        boolean v4_5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v5_1 = v2_3.label;
        Object v6_0 = 0;
        String v8 = "";
        if (v5_1 == null) {
            kotlin.ResultKt.throwOnFailure(v0_14);
            String v0_19 = com.yunke.module_api.bean.WorkModelEnum.Companion;
            v5_0 = v0_19.isXiaoOu2(tm2.F(p26));
            String v0_20 = v0_19.isXiaoOuFamily(tm2.F(p26));
            if (v0_20 != null) {
                com.yunke.lib_common.util.SharedManage.INSTANCE.putString("glm_text_voice_type", p25);
                boolean v9_6 = v3_0.getTAG();
                v9_6.getClass();
                ec4.w("当前模型=小欧，同步 KEY_GLM_VOICE_TYPE=", p25, v9_6);
            }
            String v11_0;
            boolean v9_8 = new kotlin.jvm.internal.Ref$ObjectRef();
            v9_8.element = "";
            v10_0 = new kotlin.jvm.internal.Ref$ObjectRef();
            v10_0.element = "";
            if (v5_0 == null) {
                v11_0 = com.yunke.module_api.bean.ProviderEnum.QWEN;
                String v11_1 = v11_0.getType();
                v2_3.L$0 = p25;
                v2_3.L$1 = v9_8;
                v2_3.L$2 = v10_0;
                v2_3.L$3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(v11_1);
                v13_0 = p26;
                try {
                    v2_3.I$0 = p26;
                    v2_3.Z$0 = v5_0;
                    v2_3.Z$1 = v0_20;
                    v2_3.label = 1;
                    qe.a.getClass();
                    v0_14 = qe.t().getVoiceList(v11_1, v2_3);
                } catch (String v0_8) {
                }
                if (v0_14 != v4_5) {
                    v7_1 = v9_8;
                    String v0_3 = ((java.util.List) ((com.yunke.lib_http.bean.ResultBean) v0_14).getData());
                    if (v0_3 == null) {
                        v0_3 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    String v0_5 = ((Iterable) v0_3).iterator();
                    while (v0_5.hasNext()) {
                        int v2_2 = v0_5.next();
                        boolean v4_1 = ((com.yunke.module_api.bean.SpeakerItem) v2_2);
                        if ((kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel.e(v4_1), v1_0)) || ((kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getVoiceId(), v1_0)) || (kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getVoiceKey(), v1_0)))) {
                            v6_0 = v2_2;
                            break;
                        }
                    }
                    Object v6_1 = ((com.yunke.module_api.bean.SpeakerItem) v6_0);
                    if (v6_1 != null) {
                        String v0_6 = v6_1.getVoiceName();
                        if (v0_6.length() == 0) {
                            v0_6 = v6_1.getVoiceValue();
                        }
                        v7_1.element = v0_6;
                        String v0_7 = v6_1.getAudioUrl();
                        if (v0_7 != null) {
                            v8 = v0_7;
                        } else {
                        }
                        v10_0.element = v8;
                    }
                } else {
                    return v4_5;
                }
                String v15 = v1_0;
                g55.k(v13_0, v15, ((String) v7_1.element));
                com.yunke.module_api.bean.TimbreBean v14_1 = new com.yunke.module_api.bean.TimbreBean(v15, ((String) v7_1.element), "", "", "", ((String) v10_0.element), 0, 64, 0);
                v14_1.setCallType(v13_0);
                com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_update_xiaoou_voice").postLiveData(v14_1);
                String v0_17 = v3_0.getTAG();
                v0_17.getClass();
                String v1_2 = v7_1.element;
                int v2_7 = ax3.u("小欧克隆成功后自动选中 isAudioExp=", " voiceId=", v15, " name=", v5_0);
                v2_7.append(v1_2);
                com.yunke.lib_common.util.LogUtil.w(v0_17, v2_7.toString());
                return kotlin.Unit.INSTANCE;
            } else {
                v11_0 = com.yunke.module_api.bean.ProviderEnum.QWEN_AUDIO;
            }
            v7_1 = v9_8;
            int v2_5 = v3_0.getTAG();
            v2_5.getClass();
            ec4.w("拉取克隆音色展示名异常: ", v0_8.getMessage(), v2_5);
        } else {
            if (v5_1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                String v1_4 = v2_3.Z$0;
                boolean v4_8 = v2_3.I$0;
                String v5_5 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_3.L$2);
                v7_1 = ((kotlin.jvm.internal.Ref$ObjectRef) v2_3.L$1);
                int v2_11 = ((String) v2_3.L$0);
                try {
                    kotlin.ResultKt.throwOnFailure(v0_14);
                    v13_0 = v4_8;
                    v10_0 = v5_5;
                    v5_0 = v1_4;
                    v1_0 = v2_11;
                } catch (String v0_8) {
                    v13_0 = v4_8;
                    v10_0 = v5_0;
                    v5_0 = v1_0;
                    v1_0 = v2_11;
                }
            }
        }
    }

    public static final b65 c(com.yunke.aioutbound.view.timbre.XiaoouTimbreViewModel p6, String p7)
    {
        b65 v6_1 = p6.f;
        if (p7.length() != 0) {
            String v0_7 = ((b65) v6_1.get(p7));
            if (v0_7 == null) {
                String v0_8 = java.util.Locale.ROOT;
                v0_8.getClass();
                String v7_1 = p7.toLowerCase(v0_8);
                v7_1.getClass();
                String v0_1 = v6_1.entrySet().iterator();
                while (v0_1.hasNext()) {
                    String v2_1 = v0_1.next();
                    java.util.Map$Entry v3_3 = ((String) ((java.util.Map$Entry) v2_1).getKey());
                    boolean v4_0 = java.util.Locale.ROOT;
                    v4_0.getClass();
                    java.util.Map$Entry v3_4 = v3_3.toLowerCase(v4_0);
                    v3_4.getClass();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v3_4, v7_1)) {
                    }
                    String v2_2 = ((java.util.Map$Entry) v2_1);
                    if (v2_2 != null) {
                        String v0_4 = ((b65) v2_2.getValue());
                        if (v0_4 != null) {
                            return v0_4;
                        }
                    }
                    String v7_2 = kotlin.text.StringsKt.P(v7_1, " ", "");
                    b65 v6_3 = v6_1.entrySet().iterator();
                    while (v6_3.hasNext()) {
                        java.util.Map$Entry v3_7 = v6_3.next();
                        boolean v4_4 = ((String) ((java.util.Map$Entry) v3_7).getKey());
                        java.util.Locale v5 = java.util.Locale.ROOT;
                        v5.getClass();
                        boolean v4_5 = v4_4.toLowerCase(v5);
                        v4_5.getClass();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.P(v4_5, " ", ""), v7_2)) {
                        }
                        java.util.Map$Entry v3_8 = ((java.util.Map$Entry) v3_7);
                        if (v3_8 != null) {
                            return ((b65) v3_8.getValue());
                        }
                    }
                    v3_7 = 0;
                }
                v2_1 = 0;
            } else {
                return v0_7;
            }
        }
        return 0;
    }

    public static String e(com.yunke.module_api.bean.SpeakerItem p2)
    {
        if (!p2.isSys()) {
            String v0_2 = p2.getVoiceId();
            if (v0_2.length() != 0) {
                return v0_2;
            } else {
                return p2.getVoiceKey();
            }
        } else {
            String v0_1 = p2.getVoiceKey();
            if (v0_1.length() != 0) {
                return v0_1;
            } else {
                return p2.getVoiceId();
            }
        }
    }

    public final void d(int p7)
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new d65(p7, this, 0), 2, 0);
        return;
    }
}
