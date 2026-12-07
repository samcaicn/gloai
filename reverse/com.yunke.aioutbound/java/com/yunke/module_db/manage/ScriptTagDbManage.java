package com.yunke.module_db.manage;
public final class ScriptTagDbManage {
    public static final com.yunke.module_db.manage.ScriptTagDbManage INSTANCE;

    static ScriptTagDbManage()
    {
        com.yunke.module_db.manage.ScriptTagDbManage.INSTANCE = new com.yunke.module_db.manage.ScriptTagDbManage();
        return;
    }

    private ScriptTagDbManage()
    {
        return;
    }

    public final declared_synchronized void clear()
    {
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 != null) {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 != null) {
                v0_2.deleteAll();
            }
        }
        return;
    }

    public final declared_synchronized kotlin.Unit delete(int p2)
    {
        kotlin.Unit v2_1;
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        return v2_1;
    }

    public final declared_synchronized kotlin.Unit delete(com.yunke.module_db.bean.ScriptTagDbBean p2)
    {
        kotlin.Unit v2_1;
        p2.getClass();
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        return v2_1;
    }

    public final declared_synchronized kotlin.Unit deleteAll()
    {
        kotlin.Unit v0_1;
        kotlin.Unit v0_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_2 == null) {
            v0_1 = 0;
        } else {
            kotlin.Unit v0_3 = v0_2.scriptTagDao();
            if (v0_3 == null) {
            } else {
                v0_3.deleteAll();
                v0_1 = kotlin.Unit.INSTANCE;
            }
        }
        return v0_1;
    }

    public final declared_synchronized kotlin.Unit deleteScript(long p2)
    {
        kotlin.Unit v2_1;
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v0_2.deleteScript(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        return v2_1;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.ScriptTagDbBean p4)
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
            kotlin.Result$Companion v2_2 = v2_1.scriptTagDao();
            if (v2_2 != null) {
                v0 = v2_2.insert(p4);
            }
        }
        return v0;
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
            kotlin.Result$Companion v1_2 = v1_1.scriptTagDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(int p2, int p3)
    {
        return this.query(p2, ((p3 - 1) * 50), (p3 * 50));
    }

    public final declared_synchronized java.util.List query(int p3, int p4, int p5)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptTagDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptTagDao v1_2 = v1_1.scriptTagDao();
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
            com.yunke.module_db.dao.ScriptTagDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptTagDao v1_2 = v1_1.scriptTagDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(long p3, int p5)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptTagDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptTagDao v1_2 = v1_1.scriptTagDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3, p5);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(String p2)
    {
        java.util.List v2_1;
        p2.getClass();
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v2_1 = v0_2.query(p2);
            }
        }
        return v2_1;
    }

    public final declared_synchronized Integer update(long p2, int p4)
    {
        Integer v2_2;
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v2_2 = Integer.valueOf(v0_2.updateStatus(p2, p4));
            }
        }
        return v2_2;
    }

    public final declared_synchronized Integer updateName(long p2, String p4)
    {
        Integer v2_1;
        p4.getClass();
        com.yunke.module_db.dao.ScriptTagDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptTagDao v0_2 = v0_1.scriptTagDao();
            if (v0_2 == null) {
            } else {
                v2_1 = Integer.valueOf(v0_2.updateName(p2, p4));
            }
        }
        return v2_1;
    }
}
