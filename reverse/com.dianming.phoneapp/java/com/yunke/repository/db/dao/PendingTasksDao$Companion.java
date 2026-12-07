package com.yunke.repository.db.dao;
public final class PendingTasksDao$Companion {
    static final synthetic com.yunke.repository.db.dao.PendingTasksDao$Companion $$INSTANCE = None;
    public static final String DEFAULT_TASK_TYPE_ORDER_CASE = "\n            CASE taskType\n                WHEN '3' THEN 1\n                WHEN '2' THEN 2\n                WHEN '17' THEN 3\n                WHEN '4' THEN 4\n                WHEN '1' THEN 5\n                WHEN '29' THEN 6\n                WHEN '15' THEN 7\n                WHEN '16' THEN 8\n                WHEN '22' THEN 9\n                WHEN '23' THEN 10\n                WHEN '24' THEN 11\n                ELSE 12\n            END\n        ";

    static PendingTasksDao$Companion()
    {
        com.yunke.repository.db.dao.PendingTasksDao$Companion.$$INSTANCE = new com.yunke.repository.db.dao.PendingTasksDao$Companion();
        return;
    }

    private PendingTasksDao$Companion()
    {
        return;
    }

    public static synthetic androidx.sqlite.db.SupportSQLiteQuery buildCustomOrderQuery$default(com.yunke.repository.db.dao.PendingTasksDao$Companion p13, String p14, Integer p15, java.util.List p16, String p17, java.util.Date p18, String p19, boolean p20, boolean p21, boolean p22, int p23, Object p24)
    {
        if ((p23 & 2) != 0) {
            p15 = Integer.valueOf(1);
        }
        java.util.List v6;
        if ((p23 & 4) == 0) {
            v6 = p16;
        } else {
            v6 = 0;
        }
        String v7;
        if ((p23 & 8) == 0) {
            v7 = p17;
        } else {
            v7 = "4";
        }
        String v9;
        if ((p23 & 32) == 0) {
            v9 = p19;
        } else {
            v9 = 0;
        }
        boolean v10;
        if ((p23 & 64) == 0) {
            v10 = p20;
        } else {
            v10 = 1;
        }
        boolean v11;
        if ((p23 & 128) == 0) {
            v11 = p21;
        } else {
            v11 = 0;
        }
        boolean v12;
        if ((p23 & 256) == 0) {
            v12 = p22;
        } else {
            v12 = 0;
        }
        return p13.buildCustomOrderQuery(p14, p15, v6, v7, p18, v9, v10, v11, v12);
    }

    private final String buildPlaceholders(int p10)
    {
        if (p10 <= null) {
            return "\'\'";
        } else {
            java.util.ArrayList v0_1 = new java.util.ArrayList(p10);
            String v1_0 = 0;
            while (v1_0 < p10) {
                v0_1.add("?");
                v1_0++;
            }
            return kotlin.collections.CollectionsKt.joinToString$default(v0_1, ",", 0, 0, 0, 0, 0, 62, 0);
        }
    }

    private final String orDefaultTaskTypeOrderCase(String p2)
    {
        if ((p2 != null) && (!kotlin.text.StringsKt.isBlank(p2))) {
            return p2;
        } else {
            return "CASE taskType\n    WHEN \'3\' THEN 1\n    WHEN \'2\' THEN 2\n    WHEN \'17\' THEN 3\n    WHEN \'4\' THEN 4\n    WHEN \'1\' THEN 5\n    WHEN \'29\' THEN 6\n    WHEN \'15\' THEN 7\n    WHEN \'16\' THEN 8\n    WHEN \'22\' THEN 9\n    WHEN \'23\' THEN 10\n    WHEN \'24\' THEN 11\n    ELSE 12\nEND";
        }
    }

    public final androidx.sqlite.db.SupportSQLiteQuery buildCustomOrderQuery(String p4, Integer p5, java.util.List p6, String p7, java.util.Date p8, String p9, boolean p10, boolean p11, boolean p12)
    {
        long v10_3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "superiorLimitTime");
        String v9_2 = this.orDefaultTaskTypeOrderCase(p9);
        if (p10 == 0) {
            v10_3 = "taskStatus == \'-2\'";
        } else {
            v10_3 = "taskStatus != \'-2\'";
        }
        if ((p6 != null) && (!p6.isEmpty())) {
            String v0_3 = this.buildPlaceholders(p6.size());
            String v1_1 = new StringBuilder();
            v1_1.append("\nAND taskType IN (");
            v1_1.append(v0_3);
            v1_1.append(")");
            String v0_6 = v1_1.toString();
        } else {
            v0_6 = "";
        }
        String v1_3 = new StringBuilder();
        if (p11 != null) {
            v1_3.append("\nAND failCount > 0");
        }
        if (p12 != null) {
            v1_3.append("\nAND taskName IS NOT NULL\nAND taskName != \'\'");
        }
        String v11_3 = v1_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_3, "StringBuilder().apply(builderAction).toString()");
        StringBuilder v12_3 = new StringBuilder();
        v12_3.append("\n                SELECT * FROM pending_tasks_table\n                WHERE userId = ?\n                AND ");
        v12_3.append(v10_3);
        v12_3.append(v0_6);
        v12_3.append(v11_3);
        v12_3.append("\n                AND (superiorLimitTime IS NULL OR superiorLimitTime != ?)\n                AND isGetComment = 0\n                ORDER BY\n                    CASE\n                        WHEN DATE(updateTime / 1000, \'unixepoch\', \'localtime\') = DATE(\'now\', \'localtime\') THEN 0\n                        ELSE 1\n                    END,\n                    ");
        v12_3.append(v9_2);
        v12_3.append(",\n                    CASE\n                        WHEN taskType = \'16\' THEN\n                            CASE WHEN taskTypeQ = ? THEN 0 ELSE 1 END\n                        ELSE 2\n                    END,\n                    updateTime ASC\n                LIMIT ?\n            ");
        String v9_4 = kotlin.text.StringsKt.trimIndent(v12_3.toString());
        Object[] v4_2 = kotlin.collections.CollectionsKt.mutableListOf(new Object[] {p4}));
        if (p6 != null) {
            v4_2.addAll(p6);
        }
        v4_2.add(Long.valueOf(p8.getTime()));
        if (p7 == null) {
            p7 = "4";
        }
        androidx.sqlite.db.SimpleSQLiteQuery v5_1;
        v4_2.add(p7);
        if (p5 == null) {
            v5_1 = 1;
        } else {
            v5_1 = p5.intValue();
        }
        v4_2.add(Integer.valueOf(v5_1));
        Object[] v6_3 = new Object[0];
        return new androidx.sqlite.db.SimpleSQLiteQuery(v9_4, v4_2.toArray(v6_3));
    }

    public final String buildTaskTypeOrderCase(java.util.List p8)
    {
        if ((p8 != null) && (!p8.isEmpty())) {
            String v0_3 = new StringBuilder();
            v0_3.append("CASE taskType\n");
            StringBuilder v1_3 = p8.iterator();
            int v2_0 = 0;
            while (v1_3.hasNext()) {
                String v3_1 = v1_3.next();
                int v5 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                String v3_2 = ((String) v3_1);
                int v2_3 = new StringBuilder();
                v2_3.append("    WHEN \'");
                v2_3.append(v3_2);
                v2_3.append("\' THEN ");
                v2_3.append(v5);
                v2_3.append("\n");
                v0_3.append(v2_3.toString());
                v2_0 = v5;
            }
            String v8_2 = (p8.size() + 1);
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("    ELSE ");
            v1_1.append(v8_2);
            v1_1.append("\n");
            v0_3.append(v1_1.toString());
            v0_3.append("END");
            String v8_5 = v0_3.toString();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_5, "StringBuilder().apply(builderAction).toString()");
            return v8_5;
        } else {
            return 0;
        }
    }
}
