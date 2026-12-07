package com.yunke.helper.ui.logsummary.fragment;
public final class HomeIntelligentAssistantImageFragment$updateTimeSelector$1 implements com.yunke.helper.ui.logsummary.view.WeekTimeSelectorView$OnMultiWeekSelectedListener {
    final synthetic com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment a;

    HomeIntelligentAssistantImageFragment$updateTimeSelector$1(com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p11, java.util.Map p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "selectedWeeks");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "selectedWeekRanges");
        com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_7 = kotlin.collections.CollectionsKt.joinToString$default(p11, ", ", 0, 0, 0, 0, 0, 62, 0);
        String v0_7 = new StringBuilder();
        v0_7.append("选中的周: ");
        v0_7.append(v11_7);
        com.yunke.util.j.a("多选周", v0_7.toString());
        if (!p11.isEmpty()) {
            int v2_11;
            com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_14 = p12.values();
            String v12_6 = v11_14.iterator();
            StringBuilder v3_1 = 0;
            if (v12_6.hasNext()) {
                v2_11 = v12_6.next();
                if (v12_6.hasNext()) {
                    long v4_6 = ((java.util.Calendar) ((kotlin.Pair) v2_11).getFirst()).getTimeInMillis();
                    do {
                        boolean v6_1 = v12_6.next();
                        java.util.Iterator v7_5 = ((java.util.Calendar) ((kotlin.Pair) v6_1).getFirst()).getTimeInMillis();
                        if (v4_6 > v7_5) {
                            v2_11 = v6_1;
                            v4_6 = v7_5;
                        }
                    } while(v12_6.hasNext());
                }
            } else {
                v2_11 = 0;
            }
            boolean v6_3;
            int v2_13 = ((kotlin.Pair) v2_11);
            if (v2_13 == 0) {
                v6_3 = 0;
            } else {
                v6_3 = ((java.util.Calendar) v2_13.getFirst());
            }
            com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_1;
            java.util.Iterator v7_6 = v11_14.iterator();
            if (v7_6.hasNext()) {
                v11_1 = v7_6.next();
                if (v7_6.hasNext()) {
                    long v4_0 = ((java.util.Calendar) ((kotlin.Pair) v11_1).getSecond()).getTimeInMillis();
                    do {
                        String v12_14 = v7_6.next();
                        long v8_1 = ((java.util.Calendar) ((kotlin.Pair) v12_14).getSecond()).getTimeInMillis();
                        if (v4_0 < v8_1) {
                            v11_1 = v12_14;
                            v4_0 = v8_1;
                        }
                    } while(v7_6.hasNext());
                }
            } else {
                v11_1 = 0;
            }
            com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_2 = ((kotlin.Pair) v11_1);
            if (v11_2 != null) {
                v3_1 = ((java.util.Calendar) v11_2.getSecond());
            }
            if ((v6_3) && (v3_1 != null)) {
                com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_5 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
                String v12_4 = v11_5.format(v6_3.getTime());
                com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v11_6 = v11_5.format(v3_1.getTime());
                int v2_3 = new StringBuilder();
                v2_3.append("日期范围: ");
                v2_3.append(v12_4);
                v2_3.append(" 至 ");
                v2_3.append(v11_6);
                com.yunke.util.j.a("多选周", v2_3.toString());
                String v0_2 = com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.r(this.a);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_4, "startDateStr");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_6, "endDateStr");
                v0_2.n(v12_4, v11_6);
                String v0_3 = p11.size();
                com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v1_2 = new StringBuilder();
                v1_2.append("已选择");
                v1_2.append(v0_3);
                v1_2.append("周");
                String v0_6 = v1_2.toString();
                com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.r(this.a).p(v0_6);
                if (com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.s(this.a)) {
                    com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment v1_7 = this.a;
                    StringBuilder v3_5 = new StringBuilder();
                    v3_5.append(v12_4);
                    v3_5.append(",");
                    v3_5.append(v11_6);
                    com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.A(v1_7, v3_5.toString());
                    com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.y(this.a, v0_6);
                    com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.z(this.a, 1);
                }
                com.yunke.helper.ui.logsummary.fragment.HomeIntelligentAssistantImageFragment.x(this.a, 1);
            }
        }
        return;
    }
}
