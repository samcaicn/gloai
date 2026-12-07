package com.yunke.module_db.manage;
public final class ScriptGroupDbManage {
    public static final com.yunke.module_db.manage.ScriptGroupDbManage INSTANCE;

    static ScriptGroupDbManage()
    {
        com.yunke.module_db.manage.ScriptGroupDbManage.INSTANCE = new com.yunke.module_db.manage.ScriptGroupDbManage();
        return;
    }

    private ScriptGroupDbManage()
    {
        return;
    }

    public final declared_synchronized void clear()
    {
        Throwable v0_1;
        Throwable v0_5 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_5 == null) {
            v0_1 = 0;
        } else {
            Throwable v0_6 = v0_5.scriptGroupDao();
            if (v0_6 == null) {
            } else {
                v0_6.deleteAll();
                v0_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v0_1);
        return;
    }

    public final declared_synchronized void delete(int p2)
    {
        Throwable v2_1;
        kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            kotlin.Result$Companion v0_2 = v0_1.scriptGroupDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void delete(long p2)
    {
        Throwable v2_1;
        com.yunke.module_db.dao.ScriptGroupDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptGroupDao v0_2 = v0_1.scriptGroupDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.ScriptGroupDbBean p4)
    {
        p4.getClass();
        long v0 = 0;
        try {
            kotlin.Result$Companion v2_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v4_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_1));
            return 0;
        }
        if (v2_1 != null) {
            kotlin.Result$Companion v2_2 = v2_1.scriptGroupDao();
            if (v2_2 != null) {
                v0 = v2_2.insert(p4);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query()
    {
        Throwable v0_0 = 0;
        try {
            Object v1_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v1_4) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_4));
            return 0;
        }
        if (v1_2 != null) {
            Object v1_3 = v1_2.scriptGroupDao();
            if (v1_3 != null) {
                v0_0 = v1_3.query();
            }
        }
        return v0_0;
    }

    public final declared_synchronized java.util.List query(String p3)
    {
        p3.getClass();
        java.util.List v0 = 0;
        try {
            kotlin.Result$Companion v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v3_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_1));
            return 0;
        }
        if (v1_1 != null) {
            kotlin.Result$Companion v1_2 = v1_1.scriptGroupDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized int updateName(long p3, String p5)
    {
        p5.getClass();
        int v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptGroupDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v3_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_1));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptGroupDao v1_2 = v1_1.scriptGroupDao();
            if (v1_2 != null) {
                v0 = v1_2.updateName(p3, p5);
            }
        }
        return v0;
    }

    public final declared_synchronized int updateServerId(long p3, long p5)
    {
        int v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptGroupDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptGroupDao v1_2 = v1_1.scriptGroupDao();
            if (v1_2 != null) {
                v0 = v1_2.updateServiceId(p3, p5);
            }
        }
        return v0;
    }
}
