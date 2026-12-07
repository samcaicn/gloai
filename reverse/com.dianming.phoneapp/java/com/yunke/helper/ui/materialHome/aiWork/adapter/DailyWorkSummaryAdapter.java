package com.yunke.helper.ui.materialHome.aiWork.adapter;
public final class DailyWorkSummaryAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static DailyWorkSummaryAdapter()
    {
        return;
    }

    public DailyWorkSummaryAdapter()
    {
        super(2131559580, 0, 2, 0);
        return;
    }

    private final java.util.Date parseDate(String p5)
    {
        java.util.Iterator v0_3 = kotlin.collections.CollectionsKt.listOf(new String[] {"yyyy年MM月dd日", "yyyy-MM-dd", "yyyy/MM/dd"})).iterator();
        while (v0_3.hasNext()) {
            p5 = new java.text.SimpleDateFormat(((String) v0_3.next()), java.util.Locale.getDefault()).parse(p5);
            return p5;
        }
        return 0;
    }

    private final void setNumberHighlight(android.widget.TextView p14, java.util.List p15)
    {
        int v0_1 = android.graphics.Color.parseColor("#1677FF");
        android.text.SpannableStringBuilder v1_1 = new android.text.SpannableStringBuilder();
        java.util.Iterator v2 = p15.iterator();
        int v4_1 = 0;
        while (v2.hasNext()) {
            int v5_1 = v2.next();
            int v6 = (v4_1 + 1);
            if (v4_1 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v5_2 = ((String) v5_1);
            String v7_2 = java.util.regex.Pattern.compile("(\\d+)").matcher(v5_2);
            int v8_0 = 0;
            while (v7_2.find()) {
                int v9_1 = v7_2.start();
                int v10 = v7_2.end();
                int v8_1 = v5_2.substring(v8_0, v9_1);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "this as java.lang.String…ing(startIndex, endIndex)");
                v1_1.append(v8_1);
                int v8_2 = v5_2.substring(v9_1, v10);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "this as java.lang.String…ing(startIndex, endIndex)");
                int v9_2 = v1_1.length();
                v1_1.append(v8_2);
                v1_1.setSpan(new android.text.style.ForegroundColorSpan(v0_1), v9_2, (v8_2.length() + v9_2), 33);
                v8_0 = v10;
            }
            int v5_3 = v5_2.substring(v8_0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "this as java.lang.String).substring(startIndex)");
            v1_1.append(v5_3);
            if (v4_1 != kotlin.collections.CollectionsKt.getLastIndex(p15)) {
                v1_1.append("\n");
            }
            v4_1 = v6;
        }
        p14.setText(v1_1);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p17, com.yunke.repository.model.DailyWorkSummaryModel p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "item");
        int v4_6 = 1;
        p17.setGone(2131366255, 1);
        boolean v2_0 = com.yunke.helper.utils.DateTimeFormatterUtil.a;
        java.util.Iterator v5_3 = v2_0.m(p18.getDate());
        String v6_5 = v2_0.e();
        if (v5_3 == null) {
            p17.setText(2131366082, "--");
            p17.setText(2131366083, "--月");
            p17.setText(2131366084, "--");
            p17.getView(2131366084).setVisibility(8);
        } else {
            String v12_2 = v5_3.get(1);
            if (v12_2 != v6_5) {
                v4_6 = 0;
            }
            int v4_7;
            String v6_14 = v2_0.i(v5_3);
            p17.setText(2131366082, v2_0.f(v5_3));
            boolean v2_23 = new StringBuilder();
            v2_23.append(v6_14);
            v2_23.append("月");
            p17.setText(2131366083, v2_23.toString());
            p17.setText(2131366084, String.valueOf(v12_2));
            boolean v2_26 = p17.getView(2131366084);
            if (v4_6 == 0) {
                v4_7 = 0;
            } else {
                v4_7 = 8;
            }
            v2_26.setVisibility(v4_7);
        }
        boolean v2_29;
        java.util.Iterator v5_4 = "";
        if ((p18.getPrivateMsgTotal() <= 0) && (p18.getPrivateMsgReplyTotal() <= 0)) {
            v2_29 = "";
        } else {
            boolean v2_30 = p18.getPrivateMsgTotal();
            String v6_15 = p18.getPrivateMsgReplyTotal();
            String v7_6 = new StringBuilder();
            v7_6.append("今日总接待私信人数");
            v7_6.append(v2_30);
            v7_6.append("个，并且回复私信总数：");
            v7_6.append(v6_15);
            v7_6.append("条");
            v2_29 = v7_6.toString();
        }
        String v7_8;
        String v6_18 = ((android.widget.TextView) p17.getView(2131364938));
        if (kotlin.text.StringsKt.isBlank(v2_29)) {
            v7_8 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            v7_8 = kotlin.collections.CollectionsKt.listOf(v2_29);
        }
        boolean v2_34;
        void v0_3 = this.setNumberHighlight(v6_18, v7_8);
        if (kotlin.text.StringsKt.isBlank(v2_29)) {
            v2_34 = 8;
        } else {
            v2_34 = 0;
        }
        v6_18.setVisibility(v2_34);
        boolean v2_1 = p18.getPrivateMsgDetail();
        String v6_1 = new java.util.ArrayList();
        boolean v2_2 = v2_1.iterator();
        while (v2_2.hasNext()) {
            String v7_4 = v2_2.next();
            if (((com.yunke.repository.model.MsgChannelDetail) v7_4).getMsgCount() > 0) {
                v6_1.add(v7_4);
            }
        }
        boolean v2_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_1, 10));
        StringBuilder v8_1 = v6_1.iterator();
        while (v8_1.hasNext()) {
            String v9_3 = ((com.yunke.repository.model.MsgChannelDetail) v8_1.next());
            StringBuilder v13_1 = new StringBuilder();
            String v14 = v9_3.getChannel();
            int v15 = v9_3.getMsgCount();
            int v10_3 = new StringBuilder();
            v10_3.append(v14);
            v10_3.append("：");
            v10_3.append(v15);
            v10_3.append("条");
            v13_1.append(v10_3.toString());
            if (v9_3.getPersonCount() != null) {
                String v9_4 = v9_3.getPersonCount();
                int v10_7 = new StringBuilder();
                v10_7.append("，");
                v10_7.append(v9_4);
                v10_7.append("个人");
                v13_1.append(v10_7.toString());
            }
            String v9_7 = v13_1.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "StringBuilder().apply(builderAction).toString()");
            v2_4.add(v9_7);
        }
        boolean v2_6;
        int v4_2 = ((android.widget.TextView) p17.getView(2131364937));
        void v0_1 = v0_3.setNumberHighlight(v4_2, v2_4);
        if (v6_1.isEmpty()) {
            v2_6 = 8;
        } else {
            v2_6 = 0;
        }
        v4_2.setVisibility(v2_6);
        if (p18.getTaskTotal() > 0) {
            boolean v2_8 = p18.getTaskTotal();
            java.util.Iterator v5_2 = new StringBuilder();
            v5_2.append("今日处理工作任务总数：");
            v5_2.append(v2_8);
            v5_2.append("个");
            v5_4 = v5_2.toString();
        }
        String v6_4;
        boolean v2_11 = ((android.widget.TextView) p17.getView(2131364942));
        if (kotlin.text.StringsKt.isBlank(v5_4)) {
            v6_4 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            v6_4 = kotlin.collections.CollectionsKt.listOf(v5_4);
        }
        java.util.Iterator v5_6;
        void v0_2 = v0_1.setNumberHighlight(v2_11, v6_4);
        if (kotlin.text.StringsKt.isBlank(v5_4)) {
            v5_6 = 8;
        } else {
            v5_6 = 0;
        }
        v2_11.setVisibility(v5_6);
        boolean v2_12 = p18.getTaskDetail();
        java.util.ArrayList v3_1 = new java.util.ArrayList();
        boolean v2_13 = v2_12.iterator();
        while (v2_13.hasNext()) {
            java.util.Iterator v5_10 = v2_13.next();
            if (((com.yunke.repository.model.TaskTypeDetail) v5_10).getCount() > 0) {
                v3_1.add(v5_10);
            }
        }
        boolean v2_15 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_1, 10));
        java.util.Iterator v5_9 = v3_1.iterator();
        while (v5_9.hasNext()) {
            String v6_8 = ((com.yunke.repository.model.TaskTypeDetail) v5_9.next());
            String v7_3 = v6_8.getName();
            String v6_9 = v6_8.getCount();
            StringBuilder v8_4 = new StringBuilder();
            v8_4.append(v7_3);
            v8_4.append("：");
            v8_4.append(v6_9);
            v8_4.append("个");
            v2_15.add(v8_4.toString());
        }
        int v10_0;
        android.widget.TextView v1_2 = ((android.widget.TextView) p17.getView(2131364941));
        v0_2.setNumberHighlight(v1_2, v2_15);
        if (v3_1.isEmpty()) {
            v10_0 = 8;
        } else {
            v10_0 = 0;
        }
        v1_2.setVisibility(v10_0);
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.repository.model.DailyWorkSummaryModel) p2));
        return;
    }
}
