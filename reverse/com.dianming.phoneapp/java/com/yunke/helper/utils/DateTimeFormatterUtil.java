package com.yunke.helper.utils;
public final class DateTimeFormatterUtil {
    public static final com.yunke.helper.utils.DateTimeFormatterUtil a;
    public static final int b;

    static DateTimeFormatterUtil()
    {
        com.yunke.helper.utils.DateTimeFormatterUtil.a = new com.yunke.helper.utils.DateTimeFormatterUtil();
        return;
    }

    private DateTimeFormatterUtil()
    {
        return;
    }

    public final boolean a(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "dateTimeString1");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "dateTimeString2");
        try {
            int v1_4 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
            java.util.Calendar v2_0 = java.util.Calendar.getInstance();
            java.util.Calendar v3_0 = java.util.Calendar.getInstance();
            int v5_1 = v1_4.parse(p5);
            int v6_1 = v1_4.parse(p6);
        } catch (Exception) {
            return 0;
        }
        if ((v5_1 == 0) || (v6_1 == 0)) {
            return 0;
        } else {
            v2_0.setTime(v5_1);
            v3_0.setTime(v6_1);
            if ((v2_0.get(1) != v3_0.get(1)) || ((v2_0.get(2) != v3_0.get(2)) || (v2_0.get(5) != v3_0.get(5)))) {
                return 0;
            } else {
                return 1;
            }
        }
    }

    public final String b(String p9)
    {
        if ((p9 != null) && (p9.length() != 0)) {
            try {
                String v9_4 = kotlin.text.StringsKt.substringAfterLast$default(((String) kotlin.text.StringsKt.split$default(p9, new String[] {"?"}), 0, 0, 6, 0).get(0)), "/", 0, 2, 0);
            } catch (Exception) {
                long v1_4 = System.currentTimeMillis();
                String v9_9 = new StringBuilder();
                v9_9.append("文件_");
                v9_9.append(v1_4);
                return v9_9.toString();
            }
            if ((v9_4.length() <= 0) || (!kotlin.text.StringsKt.contains$default(v9_4, ".", 0, 2, 0))) {
                long v1_3 = System.currentTimeMillis();
                String v9_6 = new StringBuilder();
                v9_6.append("文件_");
                v9_6.append(v1_3);
                return v9_6.toString();
            } else {
                return v9_4;
            }
        } else {
            return "未知文件";
        }
    }

    public final String c(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "dateTimeString");
        String v0_4 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        String v1_0 = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault());
        java.text.SimpleDateFormat v2_1 = new java.text.SimpleDateFormat("MM/dd HH:mm", java.util.Locale.getDefault());
        java.text.SimpleDateFormat v3_3 = new java.text.SimpleDateFormat("yyyy/MM/dd HH:mm", java.util.Locale.getDefault());
        try {
            String v0_2 = v0_4.parse(p10);
        } catch (Exception) {
            return p10;
        }
        if (v0_2 != null) {
            String v0_3;
            int v4_2 = java.util.Calendar.getInstance();
            java.util.Calendar v5_1 = java.util.Calendar.getInstance();
            v5_1.setTime(v0_2);
            if ((v4_2.get(1) != v5_1.get(1)) || (v4_2.get(6) != v5_1.get(6))) {
                if (v4_2.get(1) != v5_1.get(1)) {
                    v0_3 = v3_3.format(v0_2);
                } else {
                    v0_3 = v2_1.format(v0_2);
                }
            } else {
                v0_3 = v1_0.format(v0_2);
            }
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "{\n            // 解析输入字符串…}\n            }\n        }");
            return v0_3;
        } else {
            return p10;
        }
    }

    public final String d(int p3)
    {
        if (p3 >= 10) {
            return String.valueOf(p3);
        } else {
            StringBuilder v0_2 = new StringBuilder();
            v0_2.append("0");
            v0_2.append(p3);
            return v0_2.toString();
        }
    }

    public final int e()
    {
        return java.util.Calendar.getInstance().get(1);
    }

    public final String f(java.util.Calendar p2)
    {
        if (p2 != null) {
            return this.d(p2.get(5));
        } else {
            return "";
        }
    }

    public final String g(java.util.Calendar p3)
    {
        if (p3 != null) {
            String v0_3 = this.d(p3.get(11));
            String v3_1 = this.d(p3.get(12));
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v0_3);
            v1_1.append(":");
            v1_1.append(v3_1);
            return v1_1.toString();
        } else {
            return "";
        }
    }

    public final String h()
    {
        String v0_0 = java.util.Calendar.getInstance();
        String v1_4 = this.d((v0_0.get(2) + 1));
        String v0_2 = this.d(v0_0.get(5));
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append(v1_4);
        v2_1.append("-");
        v2_1.append(v0_2);
        return v2_1.toString();
    }

    public final String i(java.util.Calendar p2)
    {
        if (p2 != null) {
            return this.d((p2.get(2) + 1));
        } else {
            return "";
        }
    }

    public final String j(String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "dateStr");
        try {
            String[] v0_4 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
            String v1_1 = java.util.Calendar.getInstance();
            String v13_1 = v0_4.parse(p13);
        } catch (Exception) {
            return "";
        }
        if (v13_1 != null) {
            v1_1.setTime(v13_1);
        }
        String v2 = "03月";
        String v4 = "05月";
        String v6 = "07月";
        String v8 = "09月";
        String v10 = "11月";
        return new String[] {"01月", "12月"})[v1_1.get(2)];
    }

    public final long k(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "targetDateStr");
        try {
            return java.time.temporal.ChronoUnit.DAYS.between(java.time.LocalDate.now(), java.time.LocalDate.parse(p3, java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        } catch (Exception) {
            return 1000;
        }
    }

    public final int l(int p2)
    {
        if ((p2 != 30) && ((p2 != 7) && ((p2 != 3) && (p2 != 0)))) {
            if (p2 >= 0) {
                return 3;
            } else {
                return 2;
            }
        } else {
            return 1;
        }
    }

    public final java.util.Calendar m(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "dateStr");
        java.text.SimpleDateFormat v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
        java.util.Calendar v1_1 = java.util.Calendar.getInstance();
        try {
            java.util.Date v4_1 = v0_2.parse(p4);
        } catch (Exception) {
            return 0;
        }
        if (v4_1 == null) {
            return 0;
        } else {
            v1_1.setTime(v4_1);
            return v1_1;
        }
    }

    public final String n()
    {
        String v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "sdf.format(Date())");
        return v0_2;
    }

    public final boolean o(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "dateStr");
        try {
            String v0_5 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault());
            String v1_3 = java.util.Calendar.getInstance();
            int v3 = v1_3.get(1);
            int v5_1 = v0_5.parse(p5);
        } catch (Exception) {
            String v0_2 = new StringBuilder();
            v0_2.append("An operation is not implemented: ");
            v0_2.append("Not yet implemented");
            throw new kotlin.NotImplementedError(v0_2.toString());
        }
        if (v5_1 != 0) {
            v1_3.setTime(v5_1);
        }
        if (v1_3.get(1) != v3) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean p(String p4)
    {
        java.time.LocalDateTime.parse(p4, java.time.format.DateTimeFormatter.ofPattern("MM-dd HH:mm").withResolverStyle(java.time.format.ResolverStyle.STRICT));
        return 1;
    }
}
