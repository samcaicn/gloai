package com.yunke.aioutbound.view.main.task;
public final class StatisticsReportActivity extends com.yunke.module_base.view.activity.web.BaseWebActivity {
    private static final String ANDROID_JS_LENGTH_POLYFILL = "(function(){\n  var native = window.androidJs;\n  if (!native || native.__ykBridgePatched) return;\n  function wrap3(raw){\n    return function(a,b,c){\n      return raw.call(native,\n        a==null?'':String(a),\n        b==null?'':String(b),\n        c==null?'':String(c));\n    };\n  }\n  window.androidJs = {\n    onBack: function(){ return native.onBack(); },\n    openIntentionCount: wrap3(native.openIntentionCount),\n    openOutboundCount: wrap3(native.openOutboundCount),\n    openConnectedCount: wrap3(native.openConnectedCount),\n    openAiAnswerCount: wrap3(native.openAiAnswerCount),\n    openTransferManualCount: wrap3(native.openTransferManualCount),\n    openNotConnectedCount: wrap3(native.openNotConnectedCount),\n    __ykBridgePatched: true\n  };\n})();";
    public static final qd4 Companion = None;
    private static final String DEFAULT_DATE_START = "2023-01-01";
    public String taskId;

    static StatisticsReportActivity()
    {
        com.yunke.aioutbound.view.main.task.StatisticsReportActivity.Companion = new qd4();
        return;
    }

    public StatisticsReportActivity()
    {
        this.taskId = "";
        return;
    }

    public static final synthetic void access$showCalendar(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0)
    {
        p0.showCalendar();
        return;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding access$viewBinding(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) p0.viewBinding());
    }

    private final String getCurrentLocaleTag()
    {
        String v1_6 = this.getResources().getConfiguration().getLocales().get(0);
        if (v1_6 != null) {
            String v1_2 = v1_6.toLanguageTag();
            if (v1_2 != null) {
                return v1_2;
            }
        }
        return "zh-CN";
    }

    private final void hideCalendar()
    {
        int v2_2;
        com.yunke.lib_common.animation.AnimationUtil v0_1 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1 = this.getContext();
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.calendarView;
        }
        v0_1.endAnimation(v1, v2_2, com.yunke.module_base.R$anim.view_out_from_top, new rd4(this));
        return;
    }

    private final void jumpFilterTaskList(String p3, java.util.ArrayList p4, String p5, String p6, Integer p7, Integer p8)
    {
        String v5_1 = this.resolveDrillDates(p5, p6, p7);
        String v6_2 = ((String) v5_1.component1());
        String v5_3 = ((String) v5_1.component2());
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("title", p3);
        v0_1.putIntegerArrayList("callStatusList", p4);
        v0_1.putString("callDateStart", v6_2);
        v0_1.putString("callDateEnd", v5_3);
        if (com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(p7)) {
            p7.getClass();
            v0_1.putInt("callSource", p7.intValue());
        }
        if (((p8 != null) && (p8.intValue() == 0)) || ((p8 != null) && (p8.intValue() == 1))) {
            v0_1.putInt("isAiAnswer", p8.intValue());
        }
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/IntentionActivity").with(v0_1).navigation(this);
        return;
    }

    public static synthetic void jumpFilterTaskList$default(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p1, String p2, java.util.ArrayList p3, String p4, String p5, Integer p6, Integer p7, int p8, Object p9)
    {
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        p1.jumpFilterTaskList(p2, p3, p4, p5, p6, p7);
        return;
    }

    private final void jumpInboundDrill(String p8, java.util.ArrayList p9, String p10, String p11, Integer p12, Integer p13)
    {
        int v12_1;
        if (p12 == 0) {
            v12_1 = 3;
        } else {
            if (!com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(Integer.valueOf(p12.intValue()))) {
                p12 = 0;
            }
            if (p12 == 0) {
            } else {
                v12_1 = p12.intValue();
            }
        }
        this.jumpFilterTaskList(p8, p9, p10, p11, Integer.valueOf(v12_1), p13);
        return;
    }

    private final void jumpIntentionFilterList(String p4, String p5, Integer p6)
    {
        com.alibaba.android.arouter.facade.Postcard v4_1 = this.resolveDrillDates(p4, p5, p6);
        String v5_5 = ((String) v4_1.component1());
        com.alibaba.android.arouter.facade.Postcard v4_9 = ((String) v4_1.component2());
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putString("title", this.getString(com.yunke.lib_common.R$string.intention_customer));
        v0_1.putString("callDateStart", v5_5);
        v0_1.putString("callDateEnd", v4_9);
        if (com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(p6)) {
            p6.getClass();
            v0_1.putInt("callSource", p6.intValue());
        }
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/IntentionActivity").with(v0_1).navigation(this);
        return;
    }

    public static synthetic void jumpIntentionFilterList$default(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0, String p1, String p2, Integer p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        p0.jumpIntentionFilterList(p1, p2, p3);
        return;
    }

    public static synthetic void l(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0, String p1, String[] p2)
    {
        com.yunke.aioutbound.view.main.task.StatisticsReportActivity.onJsInterface$lambda$0(p0, p1, p2);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0)
    {
        return com.yunke.aioutbound.view.main.task.StatisticsReportActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit n()
    {
        return com.yunke.aioutbound.view.main.task.StatisticsReportActivity.setListener$lambda$1();
    }

    private static final void onJsInterface$lambda$0(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p9, String p10, String[] p11)
    {
        String v3_0 = p9.getTAG();
        v3_0.getClass();
        boolean v4_8 = java.util.Arrays.toString(p11);
        v4_8.getClass();
        com.yunke.module_api.bean.FilterCallSource v5_13 = new StringBuilder("onJsInterface:");
        v5_13.append(p10);
        v5_13.append(", ");
        v5_13.append(v4_8);
        com.yunke.lib_common.util.LogUtil.i(v3_0, v5_13.toString());
        String v7_0 = 0;
        switch (p10.hashCode()) {
            case -1463702513:
                if (p10.equals("openNotConnectedCount")) {
                    String v1_11 = p9.getString(com.yunke.lib_common.R$string.not_connected);
                    v1_11.getClass();
                    String v3_23 = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus())}));
                    int v6_7 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 0));
                    com.yunke.module_api.bean.FilterCallSource v5_7 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1));
                    String v2_9 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v2_9 != null) {
                        v7_0 = kotlin.text.StringsKt.toIntOrNull(v2_9);
                    }
                    p9.jumpInboundDrill(v1_11, v3_23, v6_7, v5_7, v7_0, 0);
                    return;
                } else {
                }
            case -1325100691:
                if (p10.equals("openIntentionCount")) {
                    String v1_8;
                    String v1_7 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v1_7 == null) {
                        v1_8 = 0;
                    } else {
                        v1_8 = kotlin.text.StringsKt.toIntOrNull(v1_7);
                    }
                    if ((v1_8 != null) && (com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(Integer.valueOf(v1_8.intValue())))) {
                        v7_0 = v1_8;
                    }
                    p9.jumpIntentionFilterList(((String) kotlin.collections.ArraysKt.getOrNull(p11, 0)), ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1)), v7_0);
                    return;
                } else {
                }
            case 818105471:
                if (p10.equals("openAiAnswerCount")) {
                    String v1_4 = p9.getString(com.yunke.lib_common.R$string.ai_answer);
                    v1_4.getClass();
                    String v3_12 = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus())}));
                    int v6_3 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 0));
                    int v8_3 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1));
                    String v2_4 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v2_4 != null) {
                        v7_0 = kotlin.text.StringsKt.toIntOrNull(v2_4);
                    }
                    p9.jumpInboundDrill(v1_4, v3_12, v6_3, v8_3, v7_0, Integer.valueOf(1));
                    return;
                } else {
                }
            case 971414868:
                if (p10.equals("openTransferManualCount")) {
                    String v1_1 = p9.getString(com.yunke.lib_common.R$string.transfer_manual);
                    v1_1.getClass();
                    String v3_5 = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus())}));
                    int v8_1 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 0));
                    com.yunke.module_api.bean.FilterCallSource v5_1 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1));
                    String v2_1 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v2_1 != null) {
                        v7_0 = kotlin.text.StringsKt.toIntOrNull(v2_1);
                    }
                    p9.jumpInboundDrill(v1_1, v3_5, v8_1, v5_1, v7_0, Integer.valueOf(0));
                    return;
                } else {
                }
            case 1202918512:
                if (p10.equals("openConnectedCount")) {
                    String v1_19 = p9.getString(com.yunke.lib_common.R$string.task_stat_connected_call);
                    v1_19.getClass();
                    String v3_33 = kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus())}));
                    int v6_12 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 0));
                    com.yunke.module_api.bean.FilterCallSource v5_12 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1));
                    String v2_15 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v2_15 != null) {
                        v7_0 = kotlin.text.StringsKt.toIntOrNull(v2_15);
                    }
                    com.yunke.aioutbound.view.main.task.StatisticsReportActivity.jumpFilterTaskList$default(p9, v1_19, v3_33, v6_12, v5_12, v7_0, 0, 32, 0);
                    return;
                } else {
                }
            case 1908399573:
                if (p10.equals("openOutboundCount")) {
                    String v1_14 = ((String) kotlin.collections.ArraysKt.getOrNull(p11, 2));
                    if (v1_14 != null) {
                        v7_0 = kotlin.text.StringsKt.toIntOrNull(v1_14);
                    }
                    String v1_16 = p9.getString(com.yunke.lib_common.R$string.task_stat_outbound_call);
                    v1_16.getClass();
                    com.yunke.aioutbound.view.main.task.StatisticsReportActivity.jumpFilterTaskList$default(p9, v1_16, p9.outboundStatusList(v7_0), ((String) kotlin.collections.ArraysKt.getOrNull(p11, 0)), ((String) kotlin.collections.ArraysKt.getOrNull(p11, 1)), v7_0, 0, 32, 0);
                    return;
                } else {
                }
            default:
        }
        p9.onBackPressed();
        return;
    }

    private final java.util.ArrayList outboundStatusList(Integer p3)
    {
        if (!com.yunke.module_api.bean.FilterCallSource.INSTANCE.isNonTask(p3)) {
            return kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_SUBMITTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.SUBMITTED.getStatus())}));
        } else {
            return kotlin.collections.CollectionsKt.arrayListOf(new Integer[] {Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.NOT_CONNECTED.getStatus()), Integer.valueOf(com.yunke.module_api.bean.TaskCallStatusEnum.CONNECTED.getStatus())}));
        }
    }

    private final kotlin.Pair resolveDrillDates(String p2, String p3, Integer p4)
    {
        int v1_0 = new java.text.SimpleDateFormat;
        v1_0("yyyy-MM-dd", java.util.Locale.getDefault());
        int v1_1 = v1_0.format(new java.util.Date());
        if (p2 == 0) {
            p2 = "2023-01-01";
        } else {
            if (kotlin.text.StringsKt.isBlank(p2)) {
                p2 = 0;
            }
            if (p2 == 0) {
            }
        }
        if (p3 != 0) {
            if (kotlin.text.StringsKt.isBlank(p3)) {
                p3 = 0;
            }
            if (p3 != 0) {
                v1_1 = p3;
            }
        }
        return kotlin.TuplesKt.to(p2, v1_1);
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.task.StatisticsReportActivity p0)
    {
        p0.hideCalendar();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1()
    {
        return kotlin.Unit.INSTANCE;
    }

    private final void showCalendar()
    {
        com.yunke.lib_common.animation.AnimationUtil v0_6 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v0_6 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_10 = v0_6.calendarLayout;
            if ((v0_10 != null) && (v0_10.getVisibility() == 0)) {
                this.hideCalendar();
                return;
            }
        }
        com.yunke.lib_common.animation.AnimationUtil v0_2 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_3 = v0_2.calendarLayout;
            if (v0_3 != null) {
                v0_3.setVisibility(0);
            }
        }
        com.yunke.lib_common.animation.AnimationUtil v0_5 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v0_5 != null) {
            com.yunke.lib_common.animation.AnimationUtil v0_7 = v0_5.calendarView;
            if (v0_7 != null) {
                v0_7.setVisibility(0);
            }
        }
        int v4_3;
        com.yunke.lib_common.animation.AnimationUtil v0_9 = new com.yunke.lib_common.animation.AnimationUtil();
        android.content.Context v1_1 = this.getContext();
        int v4_2 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v4_2 == 0) {
            v4_3 = 0;
        } else {
            v4_3 = v4_2.calendarView;
        }
        v0_9.startAnimation(v1_1, v4_3, com.yunke.module_base.R$anim.view_in_from_up, 0);
        return;
    }

    public android.webkit.WebView getWebView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.webView;
        }
    }

    public void initData()
    {
        String v1_0 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        String v0_1 = new StringBuilder(this.removePathSegment(kotlin.text.StringsKt.P(v1_0.getUrl(), "http://", "https://"), "yunkeCellPhone/"));
        v0_1.append("/work-phone/statistical-report?");
        StringBuilder v2_2 = v1_0.getUserId();
        String v3_1 = new StringBuilder("userId=");
        v3_1.append(v2_2);
        v0_1.append(v3_1.toString());
        String v1_1 = v1_0.getToken();
        StringBuilder v2_5 = new StringBuilder("&token=");
        v2_5.append(v1_1);
        v0_1.append(v2_5.toString());
        String v1_3 = this.getCurrentLocaleTag();
        StringBuilder v2_8 = new StringBuilder("&locale=");
        v2_8.append(v1_3);
        v0_1.append(v2_8.toString());
        if (this.taskId.length() > 0) {
            String v1_7 = this.taskId;
            StringBuilder v2_10 = new StringBuilder("&taskId=");
            v2_10.append(v1_7);
            v0_1.append(v2_10.toString());
        }
        this.setMUrl(v0_1.toString());
        super.initData();
        String v0_3 = this.getTAG();
        v0_3.getClass();
        ec4.w("统计报表 url=", this.getMUrl(), v0_3);
        return;
    }

    public boolean isDefaultTitle()
    {
        return 0;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public varargs void onJsInterface(String p3, String[] p4)
    {
        p3.getClass();
        p4.getClass();
        this.runOnUiThread(new br(this, p3, p4, 13));
        return;
    }

    public void onWebPageFinished(android.webkit.WebView p2, String p3)
    {
        super.onWebPageFinished(p2, p3);
        if (p2 != null) {
            p2.evaluateJavascript(com.yunke.aioutbound.view.main.task.StatisticsReportActivity.ANDROID_JS_LENGTH_POLYFILL, 0);
        }
        String v1_1 = this.getTAG();
        v1_1.getClass();
        com.yunke.lib_common.util.LogUtil.i(v1_1, "injected androidJs length polyfill");
        return;
    }

    public final String removePathSegment(String p11, String p12)
    {
        p11.getClass();
        p12.getClass();
        try {
            String v1_0;
            String v1_2 = new java.net.URL(p11);
            String v2 = v1_2.getPath();
            v2.getClass();
            String v3_0 = new StringBuilder("/");
            v3_0.append(p12);
            v3_0.append("/");
        } catch (Exception) {
            return kotlin.text.StringsKt.P(p11, p12.concat("/"), "");
        }
        if (kotlin.text.StringsKt.q(v2, v3_0.toString())) {
            v1_0 = new java.net.URI(v1_2.getProtocol(), v1_2.getAuthority(), kotlin.text.StringsKt.P(v2, "/".concat(p12), ""), v1_2.getQuery(), v1_2.getRef()).toString();
        } else {
            if (!kotlin.text.StringsKt.u(v2, "/".concat(p12))) {
                v1_0 = p11;
            } else {
            }
        }
        v1_0.getClass();
        return v1_0;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.lib_common.listener.ViewClick v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setSettingListener(new b0(this, 24));
        }
        int v2_2;
        com.yunke.lib_common.listener.ViewClick v0_1 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        int v2_1 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        com.yunke.lib_common.calendar.CalendarView v3 = 0;
        if (v2_1 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.calendarLayout;
        }
        v0_1.setOnClickListener(v2_2, new ef2(this, 24));
        yo1 v5_2 = ((com.yunke.aioutbound.databinding.ActivityStatisticsReportBinding) this.viewBinding());
        if (v5_2 != null) {
            v3 = v5_2.calendarView;
        }
        yo1 v5_3 = new yo1;
        v5_3(23);
        v0_1.setOnClickListener(v3, v5_3);
        return;
    }
}
