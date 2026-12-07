package com.yunke.module_db.manage;
public final class NoAICallDbManage {
    public static final com.yunke.module_db.manage.NoAICallDbManage INSTANCE = None;
    private static final String TAG = "NoAICallDbManage";

    static NoAICallDbManage()
    {
        com.yunke.module_db.manage.NoAICallDbManage.INSTANCE = new com.yunke.module_db.manage.NoAICallDbManage();
        return;
    }

    private NoAICallDbManage()
    {
        return;
    }

    public final long insert(com.yunke.module_db.bean.NoAICallDbBean p4)
    {
        p4.getClass();
        long v3_3;
        long v3_0;
        long v3_8 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v3_8 == 0) {
            v3_0 = 0;
        } else {
            long v3_9 = v3_8.noAICallDao();
            if (v3_9 == 0) {
            } else {
                v3_0 = v3_9.insert(p4);
            }
        }
        v3_3 = kotlin.Result.constructor-impl(Long.valueOf(v3_0));
        Long v4_1 = kotlin.Result.exceptionOrNull-impl(v3_3);
        if (v4_1 != null) {
            com.yunke.lib_common.util.LogUtil.w("NoAICallDbManage", kotlin.ExceptionsKt.stackTraceToString(v4_1));
        }
        Long v4_3 = Long.valueOf(0);
        if (kotlin.Result.isFailure-impl(v3_3)) {
            v3_3 = v4_3;
        }
        return ((Number) v3_3).longValue();
    }

    public final boolean isNoAICall(String p8, long p9, long p11)
    {
        p8.getClass();
        boolean v0_1 = 0;
        if (p9 > 0) {
            try {
                boolean v7_3;
                boolean v7_8 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            } catch (boolean v0_2) {
                v7_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_2));
                Boolean v8_1 = kotlin.Result.exceptionOrNull-impl(v7_3);
                if (v8_1 != null) {
                    com.yunke.lib_common.util.LogUtil.w("NoAICallDbManage", kotlin.ExceptionsKt.stackTraceToString(v8_1));
                }
                if (kotlin.Result.isFailure-impl(v7_3)) {
                    v7_3 = Boolean.FALSE;
                }
                return ((Boolean) v7_3).booleanValue();
            }
            if (v7_8) {
                com.yunke.module_db.dao.NoAICallDao v1 = v7_8.noAICallDao();
                if (v1 != null) {
                    v0_1 = v1.existsByCallTime(p8, p9, p11);
                }
            }
            v7_3 = kotlin.Result.constructor-impl(Boolean.valueOf(v0_1));
        } else {
            return 0;
        }
    }

    public final int updateEndTime(long p2, long p4)
    {
        Number v2_1;
        Number v2_4;
        com.yunke.module_db.dao.NoAICallDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.NoAICallDao v0_2 = v0_1.noAICallDao();
            if (v0_2 == null) {
            } else {
                v2_1 = v0_2.updateEndTime(p2, p4);
            }
        }
        v2_4 = kotlin.Result.constructor-impl(Integer.valueOf(v2_1));
        boolean v3_0 = kotlin.Result.exceptionOrNull-impl(v2_4);
        if (v3_0) {
            com.yunke.lib_common.util.LogUtil.w("NoAICallDbManage", kotlin.ExceptionsKt.stackTraceToString(v3_0));
        }
        int v1_1 = Integer.valueOf(0);
        if (kotlin.Result.isFailure-impl(v2_4)) {
            v2_4 = v1_1;
        }
        return ((Number) v2_4).intValue();
    }
}
