package com.yunke.common.util;
public final class DateUtils {
    public static final com.yunke.common.util.DateUtils a;

    static DateUtils()
    {
        com.yunke.common.util.DateUtils.a = new com.yunke.common.util.DateUtils();
        return;
    }

    private DateUtils()
    {
        return;
    }

    private final int a(String p2)
    {
        switch (p2.hashCode()) {
            case 689816:
                if (p2.equals("周一")) {
                    return 2;
                } else {
                }
            case 689825:
                if (p2.equals("周三")) {
                    return 4;
                } else {
                }
            case 689956:
                if (p2.equals("周二")) {
                    return 3;
                } else {
                }
            case 689964:
                if (p2.equals("周五")) {
                    return 6;
                } else {
                }
            case 690693:
                if (p2.equals("周六")) {
                    return 7;
                } else {
                }
            case 692083:
                if (p2.equals("周四")) {
                    return 5;
                } else {
                }
            case 695933:
                if (p2.equals("周日")) {
                    return 1;
                } else {
                }
            case 25961760:
                if (p2.equals("星期一")) {
                    return 2;
                } else {
                }
            case 25961769:
                if (p2.equals("星期三")) {
                    return 4;
                } else {
                }
            case 25961900:
                if (p2.equals("星期二")) {
                    return 3;
                } else {
                }
            case 25961908:
                if (p2.equals("星期五")) {
                    return 6;
                } else {
                }
            case 25962637:
                if (p2.equals("星期六")) {
                    return 7;
                } else {
                }
            case 25964027:
                if (p2.equals("星期四")) {
                    return 5;
                } else {
                }
            case 25967877:
                if (p2.equals("星期日")) {
                    return 1;
                } else {
                }
            default:
        }
        return -1;
    }

    public static synthetic long e(com.yunke.common.util.DateUtils p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = "yyyy-MM-dd HH:mm:ss";
        }
        return p0.d(p1, p2);
    }

    public final String b(String p25)
    {
        String v0_0 = p25;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "relativeDate");
        if (!android.text.TextUtils.isEmpty(p25)) {
            String v3_0 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String v5_6 = new java.util.Date();
            java.util.Calendar v6 = java.util.Calendar.getInstance();
            v6.setTime(v5_6);
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(p25, "昨天")) && (!kotlin.text.StringsKt.contains$default(p25, "昨天", 0, 2, 0))) {
                if ((kotlin.jvm.internal.Intrinsics.areEqual(p25, "前天")) || (kotlin.text.StringsKt.contains$default(p25, "前天", 0, 2, 0))) {
                    v0_0 = "2天前";
                }
            } else {
                v0_0 = "1天前";
            }
            String v10_2 = v0_0;
            if (!new kotlin.text.Regex("刚刚").matches(v10_2)) {
                if (!new kotlin.text.Regex("\\d+周前").matches(v10_2)) {
                    if (!new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)\\s+\\d{1,2}:\\d{2}").matches(v10_2)) {
                        if (!new kotlin.text.Regex("(周一|周二|周三|周四|周五|周六|周日|星期一|星期二|星期三|星期四|星期五|星期六|星期日)").matches(v10_2)) {
                            if (!new kotlin.text.Regex("\\d+小时前").matches(v10_2)) {
                                if (!new kotlin.text.Regex("\\d+时前").matches(v10_2)) {
                                    if (!new kotlin.text.Regex("\\d+分前").matches(v10_2)) {
                                        if (!new kotlin.text.Regex("\\d+分钟前").matches(v10_2)) {
                                            if (!new kotlin.text.Regex("昨天\\d{2}:\\d{2}").matches(v10_2)) {
                                                String v8_0 = 1;
                                                if (!new kotlin.text.Regex("\\d{2}-\\d{2}").matches(v10_2)) {
                                                    if (!new kotlin.text.Regex("\\d{1,2}月\\d{1,2}日").matches(v10_2)) {
                                                        if (!new kotlin.text.Regex("一天前").matches(v10_2)) {
                                                            if (!new kotlin.text.Regex("\\d+天前").matches(v10_2)) {
                                                                if (!new kotlin.text.Regex("\\d{4}-\\d{2}-\\d{2}").matches(v10_2)) {
                                                                    if (!new kotlin.text.Regex("\\d{4}年\\d{2}月\\d{2}日").matches(v10_2)) {
                                                                        String v0_9 = new StringBuilder();
                                                                        v0_9.append("error -> 未知的日期格式: ");
                                                                        v0_9.append(v10_2);
                                                                        com.yunke.util.j.a("DateUtils", v0_9.toString());
                                                                        return "";
                                                                    } else {
                                                                        v6.setTime(new java.text.SimpleDateFormat("yyyy年MM月dd日", java.util.Locale.getDefault()).parse(v10_2));
                                                                    }
                                                                } else {
                                                                    v6.setTime(new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).parse(v10_2));
                                                                }
                                                            } else {
                                                                v6.add(6, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "天前", "", 0, 4, 0))));
                                                            }
                                                        } else {
                                                            v6.add(6, -1);
                                                        }
                                                    } else {
                                                        String v0_18 = new StringBuilder();
                                                        v0_18.append("匹配到月日格式: \'");
                                                        v0_18.append(v10_2);
                                                        v0_18.append("\'");
                                                        com.yunke.util.j.a("DateUtils", v0_18.toString());
                                                        String v0_20 = java.util.Calendar.getInstance();
                                                        java.util.Locale v7_13 = java.util.Calendar.getInstance();
                                                        v7_13.setTime(new java.text.SimpleDateFormat("M月d日", java.util.Locale.getDefault()).parse(v10_2));
                                                        v7_13.set(v8_0, v0_20.get(v8_0));
                                                        if (v7_13.after(v0_20)) {
                                                            v7_13.add(1, -1);
                                                        }
                                                        v6.setTime(v7_13.getTime());
                                                    }
                                                } else {
                                                    String v0_25 = new java.text.SimpleDateFormat("MM-dd").parse(v10_2);
                                                    if (v0_25 != null) {
                                                        java.util.Locale v7_16 = java.util.Calendar.getInstance();
                                                        int v9_7 = java.util.Calendar.getInstance();
                                                        v9_7.setTime(v0_25);
                                                        v9_7.set(1, v7_16.get(1));
                                                        if (v9_7.after(v7_16)) {
                                                            v9_7.add(1, -1);
                                                        }
                                                        v6.setTime(v9_7.getTime());
                                                    }
                                                }
                                            } else {
                                                String v0_33;
                                                String v10_0 = kotlin.text.StringsKt.replace$default(v10_2, "昨天", "", 0, 4, 0);
                                                v6.add(6, -1);
                                                String v0_32 = new kotlin.text.Regex(":").split(v10_0, 0);
                                                if (v0_32.isEmpty()) {
                                                    v0_33 = kotlin.collections.CollectionsKt.emptyList();
                                                } else {
                                                    String v5_17 = v0_32.listIterator(v0_32.size());
                                                    while (v5_17.hasPrevious()) {
                                                        if (((String) v5_17.previous()).length() != 0) {
                                                            v0_33 = kotlin.collections.CollectionsKt.take(v0_32, (v5_17.nextIndex() + 1));
                                                        } else {
                                                        }
                                                    }
                                                }
                                                String v5_20 = new String[0];
                                                String v0_35 = ((String[]) v0_33.toArray(v5_20));
                                                v6.set(11, Integer.parseInt(v0_35[0]));
                                                v6.set(12, Integer.parseInt(v0_35[1]));
                                                v6.set(13, 0);
                                            }
                                        } else {
                                            v6.add(12, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "分钟前", "", 0, 4, 0))));
                                        }
                                    } else {
                                        v6.add(12, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "分前", "", 0, 4, 0))));
                                    }
                                } else {
                                    v6.add(11, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "时前", "", 0, 4, 0))));
                                }
                            } else {
                                v6.add(11, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "小时前", "", 0, 4, 0))));
                            }
                        } else {
                            String v0_47 = new StringBuilder();
                            v0_47.append("匹配到不带时间的周几格式: \'");
                            v0_47.append(v10_2);
                            v0_47.append("\'");
                            com.yunke.util.j.a("DateUtils", v0_47.toString());
                            String v0_49 = this.a(v10_2);
                            if (v0_49 != -1) {
                                v6.add(6, (v0_49 - v6.get(7)));
                            }
                        }
                    } else {
                        String v0_52 = new StringBuilder();
                        v0_52.append("匹配到带时间的周几格式: \'");
                        v0_52.append(v10_2);
                        v0_52.append("\'");
                        com.yunke.util.j.a("DateUtils", v0_52.toString());
                        String v0_56 = new kotlin.text.Regex("\\s+").split(v10_2, 0);
                        if (v0_56.size() >= 2) {
                            String v18_1 = ((String) v0_56.get(1));
                            String v0_59 = this.a(((String) v0_56.get(0)));
                            if (v0_59 != -1) {
                                v6.add(6, (v0_59 - v6.get(7)));
                                String v0_61 = kotlin.text.StringsKt.split$default(v18_1, new String[] {":"}), 0, 0, 6, 0);
                                if (v0_61.size() >= 2) {
                                    v6.set(11, Integer.parseInt(((String) v0_61.get(0))));
                                    v6.set(12, Integer.parseInt(((String) v0_61.get(1))));
                                    v6.set(13, 0);
                                }
                            }
                        }
                    }
                } else {
                    v6.add(3, (- Integer.parseInt(kotlin.text.StringsKt.replace$default(v10_2, "周前", "", 0, 4, 0))));
                }
            }
            String v0_73 = v3_0.format(v6.getTime());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_73, "sdf.format(calendar.time)");
            return v0_73;
        } else {
            return "";
        }
    }

    public final long c(String p6)
    {
        long v0 = -1;
        try {
            if ((p6 != null) && (!kotlin.text.StringsKt.isBlank(p6))) {
                java.util.Date v6_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p6);
                if (v6_1 != null) {
                    v0 = v6_1.getTime();
                } else {
                    return -1;
                }
            }
        } catch (Exception) {
        }
        return v0;
    }

    public final long d(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "dateStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "format");
        return new java.text.SimpleDateFormat(p3).parse(p2).getTime();
    }

    public final java.util.Date f()
    {
        java.util.Date v0_3 = java.util.Calendar.getInstance(java.util.TimeZone.getTimeZone("UTC"));
        v0_3.set(11, 0);
        v0_3.set(12, 0);
        v0_3.set(13, 0);
        v0_3.set(14, 0);
        java.util.Date v0_1 = v0_3.getTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "calendar.time");
        return v0_1;
    }

    public final long g()
    {
        long v0_0 = java.util.Calendar.getInstance();
        v0_0.set(11, 0);
        v0_0.set(12, 0);
        v0_0.set(13, 0);
        v0_0.set(14, 0);
        return v0_0.getTimeInMillis();
    }

    public final String h(long p6)
    {
        long v0_2 = ((System.currentTimeMillis() - p6) / ((long) 60000));
        int v6_8 = 60;
        String v7_4 = 0;
        while (v0_2 >= 0) {
            if (v7_4 == null) {
                if (v0_2 >= 3) {
                    if ((3 <= v0_2) && (v0_2 < 60)) {
                        int v6_3 = new StringBuilder();
                        v6_3.append(v0_2);
                        v6_3.append("分钟前");
                        return v6_3.toString();
                    }
                } else {
                    return "刚刚";
                }
            } else {
                if (v7_4 == 1) {
                    if (v0_2 >= 24) {
                        v6_8 = 24;
                    } else {
                        int v6_10 = new StringBuilder();
                        v6_10.append(v0_2);
                        v6_10.append("小时前");
                        return v6_10.toString();
                    }
                } else {
                    if (v7_4 == 2) {
                        if (v0_2 >= 30) {
                            v6_8 = 30;
                        } else {
                            int v6_15 = new StringBuilder();
                            v6_15.append(v0_2);
                            v6_15.append("天前");
                            return v6_15.toString();
                        }
                    } else {
                        if (v7_4 == 3) {
                            if (v0_2 >= 12) {
                                v6_8 = 12;
                            } else {
                                int v6_19 = new StringBuilder();
                                v6_19.append(v0_2);
                                v6_19.append("个月前");
                                return v6_19.toString();
                            }
                        } else {
                            if (v7_4 == 4) {
                                int v6_22 = new StringBuilder();
                                v6_22.append(v0_2);
                                v6_22.append("年前");
                                return v6_22.toString();
                            }
                        }
                    }
                }
            }
            v0_2 /= ((long) v6_8);
            v7_4++;
        }
        return 0;
    }

    public final String i()
    {
        String v0_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(System.currentTimeMillis()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "dateFormat.format(date)");
        return v0_1;
    }

    public final String j(long p4)
    {
        String v4_1 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(new java.util.Date(p4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "dateFormat.format(date)");
        return v4_1;
    }
}
