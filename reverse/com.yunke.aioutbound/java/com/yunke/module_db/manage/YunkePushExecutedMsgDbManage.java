package com.yunke.module_db.manage;
public final class YunkePushExecutedMsgDbManage {
    public static final com.yunke.module_db.manage.YunkePushExecutedMsgDbManage INSTANCE;

    static YunkePushExecutedMsgDbManage()
    {
        com.yunke.module_db.manage.YunkePushExecutedMsgDbManage.INSTANCE = new com.yunke.module_db.manage.YunkePushExecutedMsgDbManage();
        return;
    }

    private YunkePushExecutedMsgDbManage()
    {
        return;
    }

    public final int deleteOlderThan(String p2, long p3)
    {
        p2.getClass();
        Number v2_4;
        Number v2_1;
        com.yunke.module_db.dao.YunkePushExecutedMsgDao v0_1 = com.yunke.module_db.YunkePushMsgDatabase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.YunkePushExecutedMsgDao v0_2 = v0_1.executedMsgDao();
            if (v0_2 == null) {
            } else {
                v2_1 = v0_2.deleteOlderThan(p2, p3);
            }
        }
        v2_4 = kotlin.Result.constructor-impl(Integer.valueOf(v2_1));
        int v1_1 = Integer.valueOf(0);
        if (kotlin.Result.isFailure-impl(v2_4)) {
            v2_4 = v1_1;
        }
        return ((Number) v2_4).intValue();
    }

    public final java.util.List loadByUser(String p1, int p2)
    {
        p1.getClass();
        try {
            java.util.List v0_3;
            java.util.List v0_0;
            java.util.List v0_6 = com.yunke.module_db.YunkePushMsgDatabase.Companion.getINSTANCE();
        } catch (java.util.List v0_1) {
            v0_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_1));
            java.util.List v1_1 = kotlin.collections.CollectionsKt.emptyList();
            if (kotlin.Result.isFailure-impl(v0_3)) {
                v0_3 = v1_1;
            }
            return ((java.util.List) v0_3);
        }
        if (v0_6 == null) {
            v0_0 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            java.util.List v0_7 = v0_6.executedMsgDao();
            if (v0_7 == null) {
            } else {
                v0_0 = v0_7.loadByUser(p1, p2);
                if (v0_0 == null) {
                }
            }
        }
        v0_3 = kotlin.Result.constructor-impl(v0_0);
    }

    public final int trimToLimit(String p3, int p4)
    {
        p3.getClass();
        Object v3_3;
        com.yunke.module_db.dao.YunkePushExecutedMsgDao v0_1 = com.yunke.module_db.YunkePushMsgDatabase.Companion.getINSTANCE();
        if (v0_1 != null) {
            com.yunke.module_db.dao.YunkePushExecutedMsgDao v0_2 = v0_1.executedMsgDao();
            if (v0_2 != null) {
                Object v3_1;
                int v1_1 = (v0_2.countByUser(p3) - p4);
                if (v1_1 <= 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = v0_2.deleteOldest(p3, v1_1);
                }
                v3_3 = kotlin.Result.constructor-impl(Integer.valueOf(v3_1));
                int v2_1 = Integer.valueOf(0);
                if (kotlin.Result.isFailure-impl(v3_3)) {
                    v3_3 = v2_1;
                }
                return ((Number) v3_3).intValue();
            } else {
            }
        }
        return 0;
    }

    public final boolean upsertAll(java.util.List p2)
    {
        p2.getClass();
        if (!p2.isEmpty()) {
            try {
                boolean v1_3;
                boolean v1_10 = com.yunke.module_db.YunkePushMsgDatabase.Companion.getINSTANCE();
            } catch (boolean v1_1) {
                v1_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_1));
                if (kotlin.Result.isFailure-impl(v1_3)) {
                    v1_3 = Boolean.FALSE;
                }
                return ((Boolean) v1_3).booleanValue();
            }
            if (v1_10) {
                boolean v1_0 = v1_10.executedMsgDao();
                if (v1_0) {
                    v1_0.upsertAll(p2);
                }
            }
            v1_3 = kotlin.Result.constructor-impl(Boolean.TRUE);
        } else {
            return 1;
        }
    }
}
