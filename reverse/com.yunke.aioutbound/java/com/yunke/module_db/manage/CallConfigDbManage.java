package com.yunke.module_db.manage;
public final class CallConfigDbManage {
    public static final com.yunke.module_db.manage.CallConfigDbManage INSTANCE;

    static CallConfigDbManage()
    {
        com.yunke.module_db.manage.CallConfigDbManage.INSTANCE = new com.yunke.module_db.manage.CallConfigDbManage();
        return;
    }

    private CallConfigDbManage()
    {
        return;
    }

    public final long insert(com.yunke.module_db.bean.CallConfigDbBean p10)
    {
        p10.getClass();
        try {
            Object v9_3 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v9_0) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v9_0));
            return 0;
        }
        if (v9_3 != null) {
            Object v9_4 = v9_3.callConfigDao();
            if (v9_4 != null) {
                com.yunke.module_db.bean.CallConfigDbBean v2 = v9_4.queryLatest();
                long v3 = v9_4.insert(p10);
                if (v2 == null) {
                    return v3;
                } else {
                    v9_4.updateEndTime(v2.getId(), p10.getCreateTime());
                    return v3;
                }
            } else {
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallConfigDbBean query(long p2)
    {
        try {
            com.yunke.module_db.dao.CallConfigDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallConfigDao v0_2 = v0_1.callConfigDao();
            if (v0_2 != null) {
                return v0_2.query(p2);
            }
        }
        return 0;
    }

    public final java.util.List query()
    {
        try {
            Object v0_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v0_4) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
            return 0;
        }
        if (v0_2 != null) {
            Object v0_3 = v0_2.callConfigDao();
            if (v0_3 != null) {
                return v0_3.query();
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p2)
    {
        try {
            com.yunke.module_db.dao.CallConfigDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallConfigDao v0_2 = v0_1.callConfigDao();
            if (v0_2 != null) {
                return v0_2.queryByTime(p2);
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallConfigDbBean queryByTime(long p2, int p4)
    {
        try {
            com.yunke.module_db.dao.CallConfigDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallConfigDao v0_2 = v0_1.callConfigDao();
            if (v0_2 != null) {
                return v0_2.queryByTime(p2, p4);
            }
        }
        return 0;
    }
}
