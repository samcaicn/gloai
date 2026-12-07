package com.yunke.module_db.manage;
public final class WxQueueDbManage {
    public static final com.yunke.module_db.manage.WxQueueDbManage INSTANCE;
    private static final String TAG;

    static WxQueueDbManage()
    {
        com.yunke.module_db.manage.WxQueueDbManage.INSTANCE = new com.yunke.module_db.manage.WxQueueDbManage();
        com.yunke.module_db.manage.WxQueueDbManage.TAG = "WxQueueDbManage";
        return;
    }

    private WxQueueDbManage()
    {
        return;
    }

    public final declared_synchronized int countPendingByTask(String p5)
    {
        p5.getClass();
        try {
            String v2_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v5_2) {
            String v5_5 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2)));
            if (v5_5 != null) {
                String v5_7 = v5_5.getMessage();
                StringBuilder v3_1 = new StringBuilder("countPendingByTask: ");
                v3_1.append(v5_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v3_1.toString());
            }
            return 0;
        }
        if (v2_2 != null) {
            String v2_3 = v2_2.wxQueueItemDao();
            if (v2_3 != null) {
                return v2_3.countPendingByTask(p5);
            } else {
            }
        }
        return 0;
    }

    public final declared_synchronized int deleteByTask(String p5)
    {
        p5.getClass();
        try {
            String v2_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v5_2) {
            String v5_5 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2)));
            if (v5_5 != null) {
                String v5_7 = v5_5.getMessage();
                StringBuilder v3_1 = new StringBuilder("deleteByTask: ");
                v3_1.append(v5_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v3_1.toString());
            }
            return 0;
        }
        if (v2_2 != null) {
            String v2_3 = v2_2.wxQueueItemDao();
            if (v2_3 != null) {
                return v2_3.deleteByTask(p5);
            } else {
            }
        }
        return 0;
    }

    public final declared_synchronized int deleteCompleted()
    {
        try {
            String v2_6 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v2_0) {
            String v2_3 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_0)));
            if (v2_3 != null) {
                String v2_4 = v2_3.getMessage();
                StringBuilder v4_1 = new StringBuilder("deleteCompleted: ");
                v4_1.append(v2_4);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v4_1.toString());
            }
            return 0;
        }
        if (v2_6 != null) {
            String v2_7 = v2_6.wxQueueItemDao();
            if (v2_7 != null) {
                return v2_7.deleteCompleted();
            } else {
            }
        }
        return 0;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.WxQueueItemDbBean p6)
    {
        p6.getClass();
        try {
            String v3_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v6_1) {
            String v6_4 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_1)));
            if (v6_4 != null) {
                String v6_6 = v6_4.getMessage();
                StringBuilder v4_1 = new StringBuilder("insert: ");
                v4_1.append(v6_6);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v4_1.toString());
            }
            return -1;
        }
        if (v3_2 != null) {
            String v3_3 = v3_2.wxQueueItemDao();
            if (v3_3 != null) {
                return v3_3.insert(p6);
            } else {
            }
        }
        return -1;
    }

    public final declared_synchronized java.util.List queryByTask(String p4)
    {
        p4.getClass();
        try {
            String v1_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (java.util.List v4_3) {
            java.util.List v4_6 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_3)));
            if (v4_6 != null) {
                java.util.List v4_7 = v4_6.getMessage();
                StringBuilder v2_1 = new StringBuilder("queryByTask: ");
                v2_1.append(v4_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v2_1.toString());
            }
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (v1_2 != null) {
            String v1_3 = v1_2.wxQueueItemDao();
            if (v1_3 != null) {
                return v1_3.queryByTask(p4);
            } else {
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final declared_synchronized java.util.List queryPendingByTask(String p4)
    {
        p4.getClass();
        try {
            String v1_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (java.util.List v4_3) {
            java.util.List v4_6 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_3)));
            if (v4_6 != null) {
                java.util.List v4_7 = v4_6.getMessage();
                StringBuilder v2_1 = new StringBuilder("queryPendingByTask: ");
                v2_1.append(v4_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v2_1.toString());
            }
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (v1_2 != null) {
            String v1_3 = v1_2.wxQueueItemDao();
            if (v1_3 != null) {
                return v1_3.queryPendingByTask(p4);
            } else {
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    public final declared_synchronized int resetStuckByTask(String p5)
    {
        p5.getClass();
        try {
            String v2_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v5_2) {
            String v5_5 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2)));
            if (v5_5 != null) {
                String v5_7 = v5_5.getMessage();
                StringBuilder v3_1 = new StringBuilder("resetStuckByTask: ");
                v3_1.append(v5_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v3_1.toString());
            }
            return 0;
        }
        if (v2_2 != null) {
            String v2_3 = v2_2.wxQueueItemDao();
            if (v2_3 != null) {
                return v2_3.resetStuckByTask(p5);
            } else {
            }
        }
        return 0;
    }

    public final declared_synchronized int updateStatus(long p4, int p6, int p7)
    {
        try {
            com.yunke.module_db.dao.WxQueueItemDao v2_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v4_2) {
            String v4_5 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_2)));
            if (v4_5 != null) {
                String v4_7 = v4_5.getMessage();
                StringBuilder v6_2 = new StringBuilder("updateStatus: ");
                v6_2.append(v4_7);
                com.yunke.lib_common.util.LogUtil.e(com.yunke.module_db.manage.WxQueueDbManage.TAG, v6_2.toString());
            }
            return 0;
        }
        if (v2_1 != null) {
            com.yunke.module_db.dao.WxQueueItemDao v2_2 = v2_1.wxQueueItemDao();
            if (v2_2 != null) {
                return v2_2.updateStatus(p4, p6, p7);
            } else {
            }
        }
        return 0;
    }
}
