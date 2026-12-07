package com.yunke.module_db.manage;
public final class ScriptRecordDbManage {
    public static final com.yunke.module_db.manage.ScriptRecordDbManage INSTANCE;

    static ScriptRecordDbManage()
    {
        com.yunke.module_db.manage.ScriptRecordDbManage.INSTANCE = new com.yunke.module_db.manage.ScriptRecordDbManage();
        return;
    }

    private ScriptRecordDbManage()
    {
        return;
    }

    public final declared_synchronized void clear()
    {
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 != null) {
                v0_2.deleteAll();
            }
        }
        return;
    }

    public final declared_synchronized void delete(long p2)
    {
        Throwable v2_1;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void deleteFormScript(long p2)
    {
        Throwable v2_1;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v0_2.deleteFormScript(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void deleteFromType(int p2)
    {
        Throwable v2_1;
        kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            kotlin.Result$Companion v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v0_2.deleteFromType(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.ScriptRecordDbBean p4)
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
            kotlin.Result$Companion v2_2 = v2_1.scriptRecordDao();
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
            Object v1_3 = v1_2.scriptRecordDao();
            if (v1_3 != null) {
                v0_0 = v1_3.query();
            }
        }
        return v0_0;
    }

    public final declared_synchronized java.util.List query(int p3)
    {
        java.util.List v0 = 0;
        try {
            kotlin.Result$Companion v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            kotlin.Result$Companion v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(int p3, int p4)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptRecordDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3, p4);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(int p3, int p4, int p5)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptRecordDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3, p4, p5);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(long p3)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptRecordDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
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
            kotlin.Result$Companion v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryById(long p3)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptRecordDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.queryById(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryByScript(long p3)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptRecordDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptRecordDao v1_2 = v1_1.scriptRecordDao();
            if (v1_2 != null) {
                v0 = v1_2.queryByScript(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryPathIsNull()
    {
        Throwable v0_0 = 0;
        try {
            Object v1_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v1_4) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_4));
            return 0;
        }
        if (v1_2 != null) {
            Object v1_3 = v1_2.scriptRecordDao();
            if (v1_3 != null) {
                v0_0 = v1_3.queryPathIsNull();
            }
        }
        return v0_0;
    }

    public final declared_synchronized void update(long p2, long p4)
    {
        Throwable v2_2;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.update(p2, p4));
            }
        }
        kotlin.Result.constructor-impl(v2_2);
        return;
    }

    public final declared_synchronized void update(long p2, String p4, int p5)
    {
        p4.getClass();
        Integer v2_2;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.update(p2, p4, p5));
            }
        }
        kotlin.Result.constructor-impl(v2_2);
        return;
    }

    public final declared_synchronized void update(long p2, String p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        Integer v2_1;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_1 = Integer.valueOf(v0_2.update(p2, p4, p5));
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void updateClonePath(long p2, String p4, int p5)
    {
        p4.getClass();
        Integer v2_2;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.updateClonePath(p2, p4, p5));
            }
        }
        kotlin.Result.constructor-impl(v2_2);
        return;
    }

    public final declared_synchronized void updatePath(long p2, String p4)
    {
        p4.getClass();
        Integer v2_2;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.updatePath(p2, p4));
            }
        }
        kotlin.Result.constructor-impl(v2_2);
        return;
    }

    public final declared_synchronized void updateSort(long p2, int p4)
    {
        Throwable v2_2;
        com.yunke.module_db.dao.ScriptRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptRecordDao v0_2 = v0_1.scriptRecordDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.updateSort(p2, p4));
            }
        }
        kotlin.Result.constructor-impl(v2_2);
        return;
    }
}
