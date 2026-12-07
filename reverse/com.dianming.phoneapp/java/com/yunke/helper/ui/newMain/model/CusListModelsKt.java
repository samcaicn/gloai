package com.yunke.helper.ui.newMain.model;
public final class CusListModelsKt {

    public static final String formatApiTime(String p5)
    {
        String v5_4;
        long v2_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        if (p5 == null) {
            p5 = "";
        }
        long v2_0;
        String v5_1 = v2_2.parse(p5);
        if (v5_1 == null) {
            v2_0 = 0;
        } else {
            v2_0 = v5_1.getTime();
        }
        v5_4 = kotlin.Result.constructor-impl(Long.valueOf(v2_0));
        long v0_1 = Long.valueOf(0);
        if (kotlin.Result.isFailure-impl(v5_4)) {
            v5_4 = v0_1;
        }
        return com.yunke.helper.ui.newMain.model.CusListModelsKt.formatLastChatTime(((Number) v5_4).longValue());
    }

    public static final String formatLastChatTime(long p6)
    {
        String v1_0 = "";
        if (p6 > 0) {
            java.util.Date v0_3;
            java.util.Date v0_6 = java.time.LocalDate.now();
            java.text.SimpleDateFormat v2_4 = java.util.Calendar.getInstance();
            v2_4.setTimeInMillis(p6);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(java.time.LocalDate.of(v2_4.get(1), (v2_4.get(2) + 1), v2_4.get(5)), v0_6)) {
                v0_3 = "M月d日HH:mm";
            } else {
                v0_3 = "今天HH:mm";
            }
            Object v6_3 = kotlin.Result.constructor-impl(new java.text.SimpleDateFormat(v0_3, java.util.Locale.getDefault()).format(new java.util.Date(p6)));
            if (!kotlin.Result.isFailure-impl(v6_3)) {
                v1_0 = v6_3;
            }
            return ((String) v1_0);
        } else {
            return "";
        }
    }

    public static final com.yunke.helper.ui.newMain.model.CusUiModel fromEntity(com.yunke.common.net.entity.NoReplyCusEntity p12, com.yunke.helper.ui.newMain.model.CusTag p13)
    {
        String v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "e");
        String v0_2 = p12.getCusWxRemark();
        com.yunke.helper.ui.newMain.model.CusUiModel v1_0 = 0;
        if (v0_2 == null) {
            String v0_1 = p12.getCusWxNickName();
            if ((v0_1 != null) && (!kotlin.text.StringsKt.isBlank(v0_1))) {
                v1_0 = v0_1;
            }
            if (v1_0 != null) {
                v3 = v1_0;
            } else {
                v0_2 = "微信客户";
                v3 = v0_2;
            }
        } else {
            if (kotlin.text.StringsKt.isBlank(v0_2)) {
                v0_2 = 0;
            }
            if (v0_2 != null) {
            }
        }
        String v0_4 = com.yunke.helper.ui.newMain.model.CusListModelsKt.formatLastChatTime(p12.getLastChatTime());
        com.yunke.helper.ui.newMain.model.CusUiModel v1_1 = p12.getNoReplyDurationText();
        if (v1_1 == null) {
            v1_1 = "";
        }
        String v4_1 = new StringBuilder();
        if (v0_4.length() > 0) {
            v4_1.append("最后触达：");
            v4_1.append(v0_4);
        }
        if (v1_1.length() > 0) {
            if (v4_1.length() > 0) {
                v4_1.append("  ");
            }
            v4_1.append(v1_1);
        }
        String v7 = v4_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "StringBuilder().apply(builderAction).toString()");
        String v0_9 = p12.getCusWxId();
        if (v0_9 == null) {
            v0_9 = "";
        }
        String v6;
        String v4_3 = String.valueOf(kotlin.text.StringsKt.first(v3));
        String v12_1 = p12.getCusWxAlias();
        if (v12_1 != null) {
            v6 = v12_1;
        } else {
            v6 = "";
        }
        return new com.yunke.helper.ui.newMain.model.CusUiModel(v0_9, v3, v4_3, 0, v6, v7, 0, p13, 8, 0);
    }

    public static final com.yunke.helper.ui.newMain.model.CusUiModel fromTodayFriend(com.yunke.common.net.entity.TodayFriendEntity p11, com.yunke.helper.ui.newMain.model.CusListType p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "e");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "type");
        String v0_2 = p11.getRemark();
        if (v0_2 == null) {
            v0_2 = p11.getNickName();
            if ((v0_2 == null) || (kotlin.text.StringsKt.isBlank(v0_2))) {
                v0_2 = 0;
            }
            if (v0_2 == null) {
                v0_2 = p11.getAlias();
                if ((v0_2 == null) || (kotlin.text.StringsKt.isBlank(v0_2))) {
                    v0_2 = 0;
                }
                if (v0_2 == null) {
                    v0_2 = "微信客户";
                }
            }
        } else {
            if (kotlin.text.StringsKt.isBlank(v0_2)) {
                v0_2 = 0;
            }
            if (v0_2 == null) {
            }
        }
        int v4 = v0_2;
        String v0_7;
        if (com.yunke.helper.ui.newMain.model.CusListModelsKt$WhenMappings.a[p12.ordinal()] != 1) {
            v0_7 = kotlin.TuplesKt.to("添加时间：", p11.getAddTime());
        } else {
            v0_7 = kotlin.TuplesKt.to("最近沟通：", p11.getLastChatTime());
        }
        String v3_2;
        com.yunke.helper.ui.newMain.model.CusUiModel v2_11 = ((String) v0_7.component1());
        String v0_11 = com.yunke.helper.ui.newMain.model.CusListModelsKt.formatApiTime(((String) v0_7.component2()));
        if (p12 != com.yunke.helper.ui.newMain.model.CusListType.f) {
            v3_2 = 0;
        } else {
            v3_2 = com.yunke.helper.ui.newMain.model.CusListModelsKt.noReplyDurationText(p11.getAddTime());
        }
        String v5_1 = p11.getFriendWxId();
        int v6_1 = "";
        if (v5_1 == null) {
            v5_1 = "";
        }
        String v7_2 = String.valueOf(kotlin.text.StringsKt.first(v4));
        String v8_1 = p11.getHeadUrl();
        if ((v8_1 == null) || (kotlin.text.StringsKt.isBlank(v8_1))) {
            v8_1 = 0;
        }
        String v9_2 = p11.getAlias();
        if (v9_2 != null) {
            v6_1 = v9_2;
        }
        String v9_4 = new StringBuilder();
        if (v0_11.length() > 0) {
            v9_4.append(v2_11);
            v9_4.append(v0_11);
        }
        if ((v3_2 != null) && (v3_2.length() != 0)) {
            if (v9_4.length() > 0) {
                v9_4.append("  ");
            }
            v9_4.append(v3_2);
        }
        String v9_0;
        String v0_1 = v9_4.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "StringBuilder().apply(builderAction).toString()");
        if (!p12.c()) {
            v9_0 = 0;
        } else {
            String v12_2 = p11.getApplyMsg();
            if ((v12_2 == null) || (kotlin.text.StringsKt.isBlank(v12_2))) {
            } else {
                v9_0 = v12_2;
            }
        }
        return new com.yunke.helper.ui.newMain.model.CusUiModel(v5_1, v4, v7_2, v8_1, v6_1, v0_1, v9_0, com.yunke.helper.ui.newMain.model.CusListModelsKt.mapLabelsToCusTag(p11.getLabels()));
    }

    public static final com.yunke.helper.ui.newMain.model.CusTag mapLabelsToCusTag(String p8)
    {
        if (p8 != null) {
            int v3_0 = new char[2];
            v3_0 = {44, -244};
            java.util.Iterator v8_1 = kotlin.text.StringsKt.split$default(p8, v3_0, 0, 0, 6, 0);
            if (v8_1 != null) {
                String v1_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_1, 10));
                java.util.Iterator v8_2 = v8_1.iterator();
                while (v8_2.hasNext()) {
                    v1_1.add(kotlin.text.StringsKt.trim(((String) v8_2.next())).toString());
                }
                java.util.Iterator v8_3 = v1_1.iterator();
                while (v8_3.hasNext()) {
                    String v1_5 = ((String) v8_3.next());
                    com.yunke.helper.ui.newMain.model.CusTag[] v2_3 = com.yunke.helper.ui.newMain.model.CusTag.values();
                    int v4_0 = 0;
                    while (v4_0 < v2_3.length) {
                        int v5_0 = v2_3[v4_0];
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(v5_0.b(), v1_5)) {
                            v4_0++;
                        }
                        if (v5_0 != 0) {
                            return v5_0;
                        }
                    }
                    v5_0 = 0;
                }
            }
        }
        return 0;
    }

    public static final String noReplyDurationText(String p6)
    {
        if ((p6 != null) && (!kotlin.text.StringsKt.isBlank(p6))) {
            try {
                String v6_4;
                String v6_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p6);
            } catch (String v6_2) {
                v6_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_2));
                long v3_0 = Long.valueOf(0);
                if (kotlin.Result.isFailure-impl(v6_4)) {
                    v6_4 = v3_0;
                }
                long v3_1 = ((Number) v6_4).longValue();
                if (v3_1 > 0) {
                    StringBuilder v0_4 = kotlin.ranges.RangesKt.coerceAtLeast(((System.currentTimeMillis() - v3_1) / java.util.concurrent.TimeUnit.MINUTES.toMillis(1)), 1);
                    String v6_10 = ((int) (v0_4 / ((long) 60)));
                    StringBuilder v0_6 = ((int) (v0_4 % ((long) 60)));
                    String v1_5 = new StringBuilder();
                    if (v6_10 > null) {
                        v1_5.append(v6_10);
                        v1_5.append("小时");
                    }
                    if ((v0_6 > null) || (v6_10 == null)) {
                        v1_5.append(v0_6);
                        v1_5.append("分钟");
                    }
                    String v6_12 = v1_5.toString();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "StringBuilder().apply(builderAction).toString()");
                    StringBuilder v0_9 = new StringBuilder();
                    v0_9.append("未回复·");
                    v0_9.append(v6_12);
                    return v0_9.toString();
                } else {
                    return 0;
                }
            }
            if (v6_1 == null) {
                return 0;
            } else {
                v6_4 = kotlin.Result.constructor-impl(Long.valueOf(v6_1.getTime()));
            }
        } else {
            return 0;
        }
    }

    public static final com.yunke.helper.ui.newMain.model.CusTag placeholderCusTag(int p0)
    {
        if ((p0 % 2) != 0) {
            return com.yunke.helper.ui.newMain.model.CusTag.c;
        } else {
            return com.yunke.helper.ui.newMain.model.CusTag.b;
        }
    }
}
