package com.yunke.aioutbound.view.glm;
public final class GLMActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private int currPosition;
    private int currSpeedPosition;
    private int noSpeakTimeOut;
    private java.util.List noSpeakTimeOutList;
    private java.util.List voiceList;
    private java.util.List voiceSpeedList;

    public GLMActivity()
    {
        com.yunke.aioutbound.view.glm.GLMActivity v0_1 = ;
java.util.List v1_42 = kotlin.TuplesKt.to("name", "小陈（高速）");
        String v3_13 = kotlin.TuplesKt.to("value", "xiaochen");
        String v6_46 = Integer.valueOf(10);
        java.util.List v1_21 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v1_42, v3_13, kotlin.TuplesKt.to("type", v6_46)}));
        String v3_11 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "彤彤（高速）"), kotlin.TuplesKt.to("value", "tongtong"), kotlin.TuplesKt.to("type", v6_46)}));
        String v6_214 = kotlin.TuplesKt.to("name", "云客雪婷");
        String v8_140 = kotlin.TuplesKt.to("value", "S_REWnrCji1");
        String v10_0 = Integer.valueOf(30);
        String v6_243 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v6_214, v8_140, kotlin.TuplesKt.to("type", v10_0)}));
        String v8_176 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "云客吴国辉"), kotlin.TuplesKt.to("value", "S_7lu8NHso1"), kotlin.TuplesKt.to("type", v10_0)}));
        String v10_3 = kotlin.TuplesKt.to("name", "东北老铁");
        String v11_19 = kotlin.TuplesKt.to("value", "BV021_streaming");
        Integer v13 = Integer.valueOf(20);
        String v10_5 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {v10_3, v11_19, kotlin.TuplesKt.to("type", v13)}));
        String v5_6 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔小哥"), kotlin.TuplesKt.to("value", "BV033_streaming"), kotlin.TuplesKt.to("type", v13)}));
        String v9_3 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "重庆小伙"), kotlin.TuplesKt.to("value", "BV019_streaming"), kotlin.TuplesKt.to("type", v13)}));
        String v12_2 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "广西表哥"), kotlin.TuplesKt.to("value", "BV213_streaming"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v19 = v1_21;
        java.util.Map v20 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "活泼女声"), kotlin.TuplesKt.to("value", "BV005_streaming"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v21 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "阳光男声"), kotlin.TuplesKt.to("value", "BV056_streaming"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v22 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "湾区大叔"), kotlin.TuplesKt.to("value", "zh_female_wanqudashu_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v23 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "呆萌川妹"), kotlin.TuplesKt.to("value", "zh_female_daimengchuanmei_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v24 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "广州德哥"), kotlin.TuplesKt.to("value", "zh_male_guozhoudege_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v25 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "北京小爷"), kotlin.TuplesKt.to("value", "zh_male_beijingxiaoye_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v26 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "少年梓辛/Brayan"), kotlin.TuplesKt.to("value", "zh_male_shaonianzixin_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v27 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "魅力女友"), kotlin.TuplesKt.to("value", "zh_female_meilinvyou_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v28 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "深夜播客"), kotlin.TuplesKt.to("value", "zh_male_shenyeboke_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v29 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "柔美女友"), kotlin.TuplesKt.to("value", "zh_female_sajiaonvyou_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v30 = v3_11;
        java.util.Map v31 = v5_6;
        java.util.Map v32 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "撒娇学妹"), kotlin.TuplesKt.to("value", "zh_female_yuanqinvyou_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v33 = v6_243;
        java.util.Map v34 = v8_176;
        java.util.Map v35 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "浩宇小哥"), kotlin.TuplesKt.to("value", "zh_male_haoyuxiaoge_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v36 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "广西远舟"), kotlin.TuplesKt.to("value", "zh_male_guangxiyuanzhou_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v37 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "妹坨洁儿"), kotlin.TuplesKt.to("value", "zh_female_meituojieer_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v38 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "豫州子轩"), kotlin.TuplesKt.to("value", "zh_male_yuzhouzixuan_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v39 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "邻家女孩"), kotlin.TuplesKt.to("value", "zh_female_linjianvhai_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v40 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "高冷御姐"), kotlin.TuplesKt.to("value", "zh_female_gaolengyujie_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v41 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "渊博小叔"), kotlin.TuplesKt.to("value", "zh_male_yuanboxiaoshu_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v42 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "阳光青年"), kotlin.TuplesKt.to("value", "zh_male_yangguangqingnian_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v43 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "傲娇霸总"), kotlin.TuplesKt.to("value", "zh_male_aojiaobazong_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v44 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "京腔侃爷/Harmony"), kotlin.TuplesKt.to("value", "zh_male_jingqiangkanye_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v45 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "爽快思思/Skye"), kotlin.TuplesKt.to("value", "zh_female_shuangkuaisisi_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v46 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温暖阿虎/Alvin"), kotlin.TuplesKt.to("value", "zh_male_wennuanahu_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v47 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "湾湾小何"), kotlin.TuplesKt.to("value", "zh_female_wanwanxiaohe_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v48 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "はるこ/Esmeralda"), kotlin.TuplesKt.to("value", "multi_female_shuangkuaisisi_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v49 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "かずね/Javier or Álvaro"), kotlin.TuplesKt.to("value", "multi_male_jingqiangkanye_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v50 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "あけみ"), kotlin.TuplesKt.to("value", "multi_female_gaolengyujie_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v51 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "ひろし/Roberto"), kotlin.TuplesKt.to("value", "multi_male_wanqudashu_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v52 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病弱少女"), kotlin.TuplesKt.to("value", "ICL_zh_female_bingruoshaonv_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v53 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "活泼女孩"), kotlin.TuplesKt.to("value", "ICL_zh_female_huoponvhai_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v54 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "和蔼奶奶"), kotlin.TuplesKt.to("value", "ICL_zh_female_heainainai_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v55 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "邻居阿姨"), kotlin.TuplesKt.to("value", "ICL_zh_female_linjuayi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v56 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔小雅"), kotlin.TuplesKt.to("value", "zh_female_wenrouxiaoya_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v57 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "甜美小源"), kotlin.TuplesKt.to("value", "zh_female_tianmeixiaoyuan_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v58 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "清澈梓梓"), kotlin.TuplesKt.to("value", "zh_female_qingchezizi_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v59 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "东方浩然"), kotlin.TuplesKt.to("value", "zh_male_dongfanghaoran_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v60 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "解说小明"), kotlin.TuplesKt.to("value", "zh_male_jieshuoxiaoming_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v61 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "开朗姐姐"), kotlin.TuplesKt.to("value", "zh_female_kailangjiejie_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v62 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "邻家男孩"), kotlin.TuplesKt.to("value", "zh_male_linjiananhai_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v63 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "甜美悦悦"), kotlin.TuplesKt.to("value", "zh_female_tianmeiyueyue_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v64 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "心灵鸡汤"), kotlin.TuplesKt.to("value", "zh_female_xinlingjitang_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v65 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "灿灿"), kotlin.TuplesKt.to("value", "zh_female_cancan_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v66 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Anna"), kotlin.TuplesKt.to("value", "en_female_anna_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v67 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "天才童声"), kotlin.TuplesKt.to("value", "zh_male_tiancaitongsheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v68 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "奶气萌娃"), kotlin.TuplesKt.to("value", "zh_male_naiqimengwa_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v69 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "猴哥"), kotlin.TuplesKt.to("value", "zh_male_sunwukong_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v70 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "熊二"), kotlin.TuplesKt.to("value", "zh_male_xionger_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v71 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "佩奇猪"), kotlin.TuplesKt.to("value", "zh_female_peiqi_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v72 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "知性女声"), kotlin.TuplesKt.to("value", "zh_female_zhixingnvsheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v73 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "清新女声"), kotlin.TuplesKt.to("value", "zh_female_qingxinnvsheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v74 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "悬疑解说"), kotlin.TuplesKt.to("value", "zh_male_changtianyi_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v75 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "婆婆"), kotlin.TuplesKt.to("value", "zh_female_popo_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v76 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "武则天"), kotlin.TuplesKt.to("value", "zh_female_wuzetian_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v77 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "少儿故事"), kotlin.TuplesKt.to("value", "zh_female_shaoergushi_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v78 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "四郎"), kotlin.TuplesKt.to("value", "zh_male_silang_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v79 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "顾姐"), kotlin.TuplesKt.to("value", "zh_female_gujie_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v80 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "樱桃丸子"), kotlin.TuplesKt.to("value", "zh_female_yingtaowanzi_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v81 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "磁性解说男声"), kotlin.TuplesKt.to("value", "zh_male_jieshuonansheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v82 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "鸡汤妹妹"), kotlin.TuplesKt.to("value", "zh_female_jitangmeimei_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v83 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "广告解说"), kotlin.TuplesKt.to("value", "zh_male_chunhui_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v84 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "清爽男大"), kotlin.TuplesKt.to("value", "zh_male_qingshuangnanda_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v85 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "贴心女声"), kotlin.TuplesKt.to("value", "zh_female_tiexinnvsheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v86 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "俏皮女声"), kotlin.TuplesKt.to("value", "zh_female_qiaopinvsheng_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v87 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "萌丫头"), kotlin.TuplesKt.to("value", "zh_female_mengyatou_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v88 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Adam"), kotlin.TuplesKt.to("value", "en_male_adam_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v89 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Sarah"), kotlin.TuplesKt.to("value", "en_female_sarah_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v90 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Dryw"), kotlin.TuplesKt.to("value", "en_male_dryw_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v91 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Smith"), kotlin.TuplesKt.to("value", "en_male_smith_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v92 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "儒雅青年"), kotlin.TuplesKt.to("value", "zh_male_ruyaqingnian_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v93 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "霸气青叔"), kotlin.TuplesKt.to("value", "zh_male_baqiqingshu_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v94 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "擎苍"), kotlin.TuplesKt.to("value", "zh_male_qingcang_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v95 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "活力小哥"), kotlin.TuplesKt.to("value", "zh_male_yangguangqingnian_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v96 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "古风少御"), kotlin.TuplesKt.to("value", "zh_female_gufengshaoyu_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v97 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔淑女"), kotlin.TuplesKt.to("value", "zh_female_wenroushunv_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v98 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "知性温婉"), kotlin.TuplesKt.to("value", "ICL_zh_female_zhixingwenwan_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v99 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "绿茶小哥"), kotlin.TuplesKt.to("value", "ICL_zh_male_lvchaxiaoge_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v100 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "娇弱萝莉"), kotlin.TuplesKt.to("value", "ICL_zh_female_jiaoruoluoli_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v101 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "冷淡疏离"), kotlin.TuplesKt.to("value", "ICL_zh_male_lengdanshuli_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v102 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "暖心体贴"), kotlin.TuplesKt.to("value", "ICL_zh_male_nuanxintitie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v103 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "憨厚敦实"), kotlin.TuplesKt.to("value", "ICL_zh_male_hanhoudunshi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v104 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔文雅"), kotlin.TuplesKt.to("value", "ICL_zh_female_wenrouwenya_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v105 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "傲气凌人"), kotlin.TuplesKt.to("value", "ICL_zh_male_aiqilingren_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v106 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "开朗轻快"), kotlin.TuplesKt.to("value", "ICL_zh_male_kailangqingkuai_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v107 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "活泼刁蛮"), kotlin.TuplesKt.to("value", "ICL_zh_female_huopodiaoman_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v108 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "固执病娇"), kotlin.TuplesKt.to("value", "ICL_zh_male_guzhibingjiao_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v109 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "活泼爽朗"), kotlin.TuplesKt.to("value", "ICL_zh_male_huoposhuanglang_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v110 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "撒娇粘人"), kotlin.TuplesKt.to("value", "ICL_zh_male_sajiaonianren_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v111 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "傲慢娇声"), kotlin.TuplesKt.to("value", "ICL_zh_female_aomanjiaosheng_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v112 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "潇洒随性"), kotlin.TuplesKt.to("value", "ICL_zh_male_xiaosasuixing_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v113 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "腹黑公子"), kotlin.TuplesKt.to("value", "ICL_zh_male_fuheigongzi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v114 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "诡异神秘"), kotlin.TuplesKt.to("value", "ICL_zh_male_guiyishenmi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v115 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "儒雅才俊"), kotlin.TuplesKt.to("value", "ICL_zh_male_ruyacaijun_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v116 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病娇白莲"), kotlin.TuplesKt.to("value", "ICL_zh_male_bingjiaobailian_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v117 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "正直青年"), kotlin.TuplesKt.to("value", "ICL_zh_male_zhengzhiqingnian_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v118 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "率真小伙"), kotlin.TuplesKt.to("value", "ICL_zh_male_shuaizhenxiaohuo_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v119 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "娇憨女王"), kotlin.TuplesKt.to("value", "ICL_zh_female_jiaohannvwang_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v120 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病娇萌妹"), kotlin.TuplesKt.to("value", "ICL_zh_female_bingjiaomengmei_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v121 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "青涩小生"), kotlin.TuplesKt.to("value", "ICL_zh_male_qingsenaigou_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v122 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "纯真学弟"), kotlin.TuplesKt.to("value", "ICL_zh_male_chunzhenxuedi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v123 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "暖心学姐"), kotlin.TuplesKt.to("value", "ICL_zh_female_nuanxinxuejie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v124 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "可爱女生"), kotlin.TuplesKt.to("value", "ICL_zh_female_keainvsheng_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v125 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "成熟姐姐"), kotlin.TuplesKt.to("value", "ICL_zh_female_chengshujiejie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v126 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病娇姐姐"), kotlin.TuplesKt.to("value", "ICL_zh_female_bingjiaojiejie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v127 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "优柔帮主"), kotlin.TuplesKt.to("value", "ICL_zh_male_youroubangzhu_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v128 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "优柔公子"), kotlin.TuplesKt.to("value", "ICL_zh_male_yourougongzi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v129 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "妩媚御姐"), kotlin.TuplesKt.to("value", "ICL_zh_female_wumeiyujie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v130 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "调皮公主"), kotlin.TuplesKt.to("value", "ICL_zh_female_tiaopigongzhu_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v131 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "傲娇女友"), kotlin.TuplesKt.to("value", "ICL_zh_female_aojiaonvyou_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v132 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "贴心男友"), kotlin.TuplesKt.to("value", "ICL_zh_male_tiexinnanyou_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v133 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "少年将军"), kotlin.TuplesKt.to("value", "ICL_zh_male_shaonianjiangjun_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v134 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "贴心女友"), kotlin.TuplesKt.to("value", "ICL_zh_female_tiexinnvyou_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v135 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病娇哥哥"), kotlin.TuplesKt.to("value", "ICL_zh_male_bingjiaogege_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v136 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "学霸男同桌"), kotlin.TuplesKt.to("value", "ICL_zh_male_xuebanantongzhuo_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v137 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "幽默叔叔"), kotlin.TuplesKt.to("value", "ICL_zh_male_youmoshushu_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v138 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "性感御姐"), kotlin.TuplesKt.to("value", "ICL_zh_female_xingganyujie_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v139 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "假小子"), kotlin.TuplesKt.to("value", "ICL_zh_female_jiaxiaozi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v140 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "冷峻上司"), kotlin.TuplesKt.to("value", "ICL_zh_male_lengjunshangsi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v141 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔男同桌"), kotlin.TuplesKt.to("value", "ICL_zh_male_wenrounantongzhuo_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v142 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "病娇弟弟"), kotlin.TuplesKt.to("value", "ICL_zh_male_bingjiaodidi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v143 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "幽默大爷"), kotlin.TuplesKt.to("value", "ICL_zh_male_youmodaye_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v144 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "傲慢少爷"), kotlin.TuplesKt.to("value", "ICL_zh_male_aomanshaoye_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v145 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "神秘法师"), kotlin.TuplesKt.to("value", "ICL_zh_male_shenmifashi_tob"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v146 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "反卷青年"), kotlin.TuplesKt.to("value", "zh_male_fanjuanqingnian_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v147 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Jackson"), kotlin.TuplesKt.to("value", "en_male_jackson_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v148 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "Amanda"), kotlin.TuplesKt.to("value", "en_female_amanda_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        String v6_175 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "亮嗓萌仔"), kotlin.TuplesKt.to("value", "zh_male_dongmanhaimian_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        String v8_119 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "温柔小哥"), kotlin.TuplesKt.to("value", "zh_male_wenrouxiaoge_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v149 = v6_175;
        java.util.Map v150 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "懒音绵宝"), kotlin.TuplesKt.to("value", "zh_male_lanxiaoyang_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v151 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "北京小爷（多情感）"), kotlin.TuplesKt.to("value", "zh_male_beijingxiaoye_emo_v2_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v152 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "柔美女友（多情感）"), kotlin.TuplesKt.to("value", "zh_female_roumeinvyou_emo_v2_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v153 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "阳光青年（多情感）"), kotlin.TuplesKt.to("value", "zh_male_yangguangqingnian_emo_v2_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.Map v154 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "魅力女友（多情感）"), kotlin.TuplesKt.to("value", "zh_female_meilinvyou_emo_v2_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        String v6_193 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "爽快思思（多情感）"), kotlin.TuplesKt.to("value", "zh_female_shuangkuaisisi_emo_v2_mars_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        String v3_2 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "浩宇小哥"), kotlin.TuplesKt.to("value", "zh_male_haoyuxiaoge_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        java.util.List v1_19 = kotlin.collections.MapsKt.mapOf(new kotlin.Pair[] {kotlin.TuplesKt.to("name", "撒娇学妹"), kotlin.TuplesKt.to("value", "zh_female_yuanqinvyou_moon_bigtts"), kotlin.TuplesKt.to("type", v13)}));
        String v2_2 = new java.util.Map[143];
        v2_2[0] = v19;
        v2_2[1] = v30;
        v2_2[2] = v33;
        v2_2[3] = v34;
        v2_2[4] = v10_5;
        v2_2[5] = v31;
        v2_2[6] = v9_3;
        v2_2[7] = v12_2;
        v2_2[8] = v20;
        v2_2[9] = v21;
        v2_2[10] = v22;
        v2_2[11] = v23;
        v2_2[12] = v24;
        v2_2[13] = v25;
        v2_2[14] = v26;
        v2_2[15] = v27;
        v2_2[16] = v28;
        v2_2[17] = v29;
        v2_2[18] = v32;
        v2_2[19] = v35;
        v2_2[20] = v36;
        v2_2[21] = v37;
        v2_2[22] = v38;
        v2_2[23] = v39;
        v2_2[24] = v40;
        v2_2[25] = v41;
        v2_2[26] = v42;
        v2_2[27] = v43;
        v2_2[28] = v44;
        v2_2[29] = v45;
        v2_2[30] = v46;
        v2_2[31] = v47;
        v2_2[32] = v48;
        v2_2[33] = v49;
        v2_2[34] = v50;
        v2_2[35] = v51;
        v2_2[36] = v52;
        v2_2[37] = v53;
        v2_2[38] = v54;
        v2_2[39] = v55;
        v2_2[40] = v56;
        v2_2[41] = v57;
        v2_2[42] = v58;
        v2_2[43] = v59;
        v2_2[44] = v60;
        v2_2[45] = v61;
        v2_2[46] = v62;
        v2_2[47] = v63;
        v2_2[48] = v64;
        v2_2[49] = v65;
        v2_2[50] = v66;
        v2_2[51] = v67;
        v2_2[52] = v68;
        v2_2[53] = v69;
        v2_2[54] = v70;
        v2_2[55] = v71;
        v2_2[56] = v72;
        v2_2[57] = v73;
        v2_2[58] = v74;
        v2_2[59] = v75;
        v2_2[60] = v76;
        v2_2[61] = v77;
        v2_2[62] = v78;
        v2_2[63] = v79;
        v2_2[64] = v80;
        v2_2[65] = v81;
        v2_2[66] = v82;
        v2_2[67] = v83;
        v2_2[68] = v84;
        v2_2[69] = v85;
        v2_2[70] = v86;
        v2_2[71] = v87;
        v2_2[72] = v88;
        v2_2[73] = v89;
        v2_2[74] = v90;
        v2_2[75] = v91;
        v2_2[76] = v92;
        v2_2[77] = v93;
        v2_2[78] = v94;
        v2_2[79] = v95;
        v2_2[80] = v96;
        v2_2[81] = v97;
        v2_2[82] = v98;
        v2_2[83] = v99;
        v2_2[84] = v100;
        v2_2[85] = v101;
        v2_2[86] = v102;
        v2_2[87] = v103;
        v2_2[88] = v104;
        v2_2[89] = v105;
        v2_2[90] = v106;
        v2_2[91] = v107;
        v2_2[92] = v108;
        v2_2[93] = v109;
        v2_2[94] = v110;
        v2_2[95] = v111;
        v2_2[96] = v112;
        v2_2[97] = v113;
        v2_2[98] = v114;
        v2_2[99] = v115;
        v2_2[100] = v116;
        v2_2[101] = v117;
        v2_2[102] = v118;
        v2_2[103] = v119;
        v2_2[104] = v120;
        v2_2[105] = v121;
        v2_2[106] = v122;
        v2_2[107] = v123;
        v2_2[108] = v124;
        v2_2[109] = v125;
        v2_2[110] = v126;
        v2_2[111] = v127;
        v2_2[112] = v128;
        v2_2[113] = v129;
        v2_2[114] = v130;
        v2_2[115] = v131;
        v2_2[116] = v132;
        v2_2[117] = v133;
        v2_2[118] = v134;
        v2_2[119] = v135;
        v2_2[120] = v136;
        v2_2[121] = v137;
        v2_2[122] = v138;
        v2_2[123] = v139;
        v2_2[124] = v140;
        v2_2[125] = v141;
        v2_2[126] = v142;
        v2_2[127] = v143;
        v2_2[128] = v144;
        v2_2[129] = v145;
        v2_2[130] = v146;
        v2_2[131] = v147;
        v2_2[132] = v148;
        v2_2[133] = v149;
        v2_2[134] = v8_119;
        v2_2[135] = v150;
        v2_2[136] = v151;
        v2_2[137] = v152;
        v2_2[138] = v153;
        v2_2[139] = v154;
        v2_2[140] = v6_193;
        v2_2[141] = v3_2;
        v2_2[142] = v1_19;
        v0_1.voiceList = kotlin.collections.CollectionsKt.mutableListOf(v2_2);
        String v4 = "0.7倍";
        String v6 = "0.9倍";
        String v8 = "1.1倍";
        String v10 = "1.3倍";
        v0_1.voiceSpeedList = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"0.5倍", "1.5倍"}));
        v4 = "30";
        v0_1.noSpeakTimeOutList = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"10", "60"}));
        return;
    }

    public static final synthetic int access$getCurrSpeedPosition$p(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return p0.currSpeedPosition;
    }

    public static final synthetic java.util.List access$getNoSpeakTimeOutList$p(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return p0.noSpeakTimeOutList;
    }

    public static final synthetic java.util.List access$getVoiceSpeedList$p(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return p0.voiceSpeedList;
    }

    public static final synthetic void access$setCurrPosition$p(com.yunke.aioutbound.view.glm.GLMActivity p0, int p1)
    {
        p0.currPosition = p1;
        return;
    }

    public static final synthetic void access$setCurrSpeedPosition$p(com.yunke.aioutbound.view.glm.GLMActivity p0, int p1)
    {
        p0.currSpeedPosition = p1;
        return;
    }

    public static final synthetic void access$setVoice(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        p0.setVoice();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityGlmBinding access$viewBinding(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityGlmBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.glm.GLMViewModel access$viewModel(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return ((com.yunke.aioutbound.view.glm.GLMViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.glm.GLMActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.glm.GLMActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$1(p0);
    }

    public static synthetic void o(com.yunke.aioutbound.view.glm.GLMActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$5(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$4(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        return com.yunke.aioutbound.view.glm.GLMActivity.setListener$lambda$2(p0);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.glm.GLMActivity p1)
    {
        com.yunke.aioutbound.view.glm.GLMViewModel v0_4 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) p1.viewBinding());
        if (v0_4 != null) {
            com.yunke.aioutbound.view.glm.GLMViewModel v0_5 = v0_4.etContent;
            if (v0_5 != null) {
                com.yunke.aioutbound.view.glm.GLMViewModel v0_6 = v0_5.getText();
                if ((v0_6 != null) && (v0_6.length() > 0)) {
                    com.yunke.aioutbound.view.glm.GLMViewModel v0_3 = ((com.yunke.aioutbound.view.glm.GLMViewModel) p1.viewModel());
                    if (v0_3 != null) {
                        String v1_5;
                        String v1_2 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) p1.viewBinding());
                        if (v1_2 == null) {
                            v1_5 = 0;
                        } else {
                            String v1_3 = v1_2.etContent;
                            if (v1_3 == null) {
                            } else {
                                String v1_4 = v1_3.getText();
                                if (v1_4 == null) {
                                } else {
                                    v1_5 = v1_4.toString();
                                }
                            }
                        }
                        v0_3.b(v1_5);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.glm.GLMActivity p0)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.view.glm.GLMViewModel) p0.viewModel());
        if (v0_2 != null) {
            v0_2.clear();
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.glm.GLMActivity p5)
    {
        com.yunke.aioutbound.dialog.DataWheelDialog v0_1 = new com.yunke.aioutbound.dialog.DataWheelDialog(p5.getContext());
        v0_1.show();
        fs2 v1_6 = ((Iterable) p5.voiceList);
        int v2_0 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v1_6));
        fs2 v1_0 = v1_6.iterator();
        while (v1_0.hasNext()) {
            String v3_3 = ((java.util.Map) v1_0.next()).get("name");
            v3_3.getClass();
            v2_0.add(((String) v3_3));
        }
        v0_1.c(kotlin.collections.CollectionsKt.toMutableList(v2_0), p5.currPosition);
        v0_1.b = new fs2(p5, 17);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.glm.GLMActivity p3)
    {
        com.yunke.aioutbound.dialog.DataWheelDialog v0_1 = new com.yunke.aioutbound.dialog.DataWheelDialog(p3.getContext());
        v0_1.show();
        v0_1.c(p3.voiceSpeedList, p3.currSpeedPosition);
        v0_1.b = new xs3(p3, 18);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.glm.GLMActivity p3)
    {
        com.yunke.aioutbound.dialog.DataWheelDialog v0_1 = new com.yunke.aioutbound.dialog.DataWheelDialog(p3.getContext());
        v0_1.show();
        v0_1.c(p3.noSpeakTimeOutList, 0);
        v0_1.b = new cs1(p3, 19);
        return kotlin.Unit.INSTANCE;
    }

    private static final void setListener$lambda$5(com.yunke.aioutbound.view.glm.GLMActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v2_4 = ((com.yunke.aioutbound.view.glm.GLMViewModel) p2.viewModel());
        if (v2_4 != null) {
            Boolean v3_2 = v2_4.getTAG();
            v3_2.getClass();
            String v0_2 = new StringBuilder("是否开启GLM:");
            v0_2.append(p4);
            com.yunke.lib_common.util.LogUtil.i(v3_2, v0_2.toString());
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v2_2 = v2_4.d;
            if (v2_2 != null) {
                v2_2.q0(p4);
            }
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_glm").postLiveData(Boolean.TRUE);
        }
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.glm.GLMActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.etContent;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.glm.GLMActivity p0, Boolean p1)
    {
        kotlin.Unit v0_3 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) p0.viewBinding());
        if (v0_3 != null) {
            kotlin.Unit v0_4 = v0_3.mSwitch;
            if (v0_4 != null) {
                p1.getClass();
                v0_4.setChecked(p1.booleanValue());
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setVoice()
    {
        com.yunke.lib_common.util.SharedManage v0_3 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v0_3 != null) {
            com.yunke.lib_common.util.SharedManage v0_8 = v0_3.tvVoice;
            if (v0_8 != null) {
                String v1_1 = ((java.util.Map) this.voiceList.get(this.currPosition)).get("name");
                v1_1.getClass();
                v0_8.setText(((String) v1_1));
            }
        }
        com.yunke.lib_common.util.SharedManage v0_2 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_2 != null) {
            String v1_3 = this.currPosition;
            com.yunke.lib_common.util.SharedManage v0_4 = v0_2.getTAG();
            v0_4.getClass();
            String v2_2 = new StringBuilder("设置声音ID:  ");
            v2_2.append(v1_3);
            com.yunke.lib_common.util.LogUtil.i(v0_4, v2_2.toString());
            com.yunke.lib_common.util.SharedManage.INSTANCE.putInt("glm_text_voice_pos", v1_3);
        }
        com.yunke.lib_common.util.SharedManage v0_7 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_7 != null) {
            String v1_7 = ((java.util.Map) this.voiceList.get(this.currPosition)).get("value");
            v1_7.getClass();
            String v1_8 = ((String) v1_7);
            v1_8.getClass();
            com.yunke.lib_common.util.SharedManage v0_9 = v0_7.getTAG();
            v0_9.getClass();
            com.yunke.lib_common.util.LogUtil.i(v0_9, "设置声音:  ".concat(v1_8));
            com.yunke.lib_common.util.SharedManage.INSTANCE.putString("glm_text_voice_type", v1_8);
        }
        com.yunke.lib_common.util.SharedManage v0_12 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_12 != null) {
            int v4_4 = ((java.util.Map) this.voiceList.get(this.currPosition)).get("type");
            v4_4.getClass();
            int v4_6 = ((Integer) v4_4).intValue();
            com.yunke.lib_common.util.SharedManage v0_13 = v0_12.getTAG();
            v0_13.getClass();
            String v1_13 = new StringBuilder("设置声音效果类型:  ");
            v1_13.append(v4_6);
            com.yunke.lib_common.util.LogUtil.i(v0_13, v1_13.toString());
            com.yunke.lib_common.util.SharedManage.INSTANCE.putInt("glm_text_voice_kind", v4_6);
        }
        return;
    }

    public void initData()
    {
        android.widget.TextView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        android.widget.TextView v0_18 = this.getToolBarView();
        if (v0_18 != null) {
            CharSequence v1_0 = this.getString(com.yunke.lib_common.R$string.glm_setting);
            v1_0.getClass();
            v0_18.setTitleText(v1_0);
        }
        android.widget.TextView v0_6 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_6 != null) {
            android.widget.TextView v0_8;
            v0_6.d = b44.b();
            v0_6.b.postValue(com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_text_voice_type", "xiaochen"));
            CharSequence v1_6 = v0_6.c;
            android.widget.TextView v0_7 = v0_6.d;
            if (v0_7 == null) {
                v0_8 = 1;
            } else {
                v0_8 = v0_7.P();
            }
            v1_6.postValue(Boolean.valueOf(v0_8));
        }
        android.widget.TextView v0_11 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_11 != null) {
            v0_11.a.postValue(com.yunke.lib_common.util.SharedManage.INSTANCE.getString("glm_text", v0_11.e));
        }
        CharSequence v1_10 = 0;
        if (((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel()) != null) {
            v1_10 = com.yunke.lib_common.util.SharedManage.INSTANCE.getInt("glm_text_voice_pos", 0);
        }
        android.widget.TextView v0_19;
        this.currPosition = v1_10;
        if (((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel()) == null) {
            v0_19 = 2;
        } else {
            v0_19 = com.yunke.lib_common.util.SharedManage.INSTANCE.getInt("glm_text_voice_speed_pos", 5);
        }
        android.widget.TextView v0_23;
        this.currSpeedPosition = v0_19;
        if (((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel()) == null) {
            v0_23 = 10;
        } else {
            v0_23 = com.yunke.lib_common.util.SharedManage.INSTANCE.getInt("glm_text_no_speak_timeout", 20);
        }
        this.noSpeakTimeOut = v0_23;
        android.widget.TextView v0_26 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v0_26 != null) {
            android.widget.TextView v0_27 = v0_26.tvVoice;
            if (v0_27 != null) {
                CharSequence v1_17 = ((java.util.Map) this.voiceList.get(this.currPosition)).get("name");
                v1_17.getClass();
                v0_27.setText(((String) v1_17));
            }
        }
        android.widget.TextView v0_29 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v0_29 != null) {
            android.widget.TextView v0_1 = v0_29.tvSpeedValue;
            if (v0_1 != null) {
                v0_1.setText(((CharSequence) this.voiceSpeedList.get(this.currSpeedPosition)));
            }
        }
        android.widget.TextView v0_3 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.tvNoSpeakTimeOutValue;
            if (v0_4 != null) {
                v0_4.setText(String.valueOf(this.noSpeakTimeOut));
            }
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        xj v1_17;
        android.widget.Switch v0_0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        xj v1_7 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_7 == null) {
            v1_17 = 0;
        } else {
            v1_17 = v1_7.btSave;
        }
        xj v1_2;
        v0_0.setOnTouchListener(v1_17, new go1(this, 0));
        xj v1_1 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.btClear;
        }
        xj v1_6;
        v0_0.setOnTouchListener(v1_2, new go1(this, 1));
        xj v1_5 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.tvVoice;
        }
        xj v1_10;
        v0_0.setOnTouchListener(v1_6, new go1(this, 2));
        xj v1_9 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v1_9 == null) {
            v1_10 = 0;
        } else {
            v1_10 = v1_9.tvSpeedValue;
        }
        v0_0.setOnTouchListener(v1_10, new go1(this, 3));
        xj v1_12 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v1_12 != null) {
            v2 = v1_12.tvNoSpeakTimeOutValue;
        }
        v0_0.setOnTouchListener(v2, new go1(this, 4));
        android.widget.Switch v0_2 = ((com.yunke.aioutbound.databinding.ActivityGlmBinding) this.viewBinding());
        if (v0_2 != null) {
            android.widget.Switch v0_3 = v0_2.mSwitch;
            if (v0_3 != null) {
                v0_3.setOnCheckedChangeListener(new xj(this, 3));
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(26, new fo1(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.glm.GLMViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new z(26, new fo1(this, 1)));
            }
        }
        return;
    }
}
