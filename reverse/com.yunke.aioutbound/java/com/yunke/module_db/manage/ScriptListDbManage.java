package com.yunke.module_db.manage;
public final class ScriptListDbManage {
    public static final com.yunke.module_db.manage.ScriptListDbManage INSTANCE;

    static ScriptListDbManage()
    {
        com.yunke.module_db.manage.ScriptListDbManage.INSTANCE = new com.yunke.module_db.manage.ScriptListDbManage();
        return;
    }

    private ScriptListDbManage()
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
            Throwable v0_6 = v0_5.scriptListDao();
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
            kotlin.Result$Companion v0_2 = v0_1.scriptListDao();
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
        com.yunke.module_db.dao.ScriptListDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptListDao v0_2 = v0_1.scriptListDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void deleteByGroup(long p2)
    {
        Throwable v2_1;
        com.yunke.module_db.dao.ScriptListDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.ScriptListDao v0_2 = v0_1.scriptListDao();
            if (v0_2 == null) {
            } else {
                v0_2.deleteByGroup(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.ScriptListDbBean p4)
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
            kotlin.Result$Companion v2_2 = v2_1.scriptListDao();
            if (v2_2 != null) {
                v0 = v2_2.insert(p4);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(long p3)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptListDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptListDao v1_2 = v1_1.scriptListDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryByGroup(long p3)
    {
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.ScriptListDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.ScriptListDao v1_2 = v1_1.scriptListDao();
            if (v1_2 != null) {
                v0 = v1_2.queryByGroup(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized void updateServerId(Long p4, long p5)
    {
        Integer v4_2;
        com.yunke.module_db.dao.ScriptListDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v4_2 = 0;
        } else {
            com.yunke.module_db.dao.ScriptListDao v0_2 = v0_1.scriptListDao();
            if (v0_2 == null) {
            } else {
                long v1;
                if (p4 == null) {
                    v1 = 0;
                } else {
                    v1 = p4.longValue();
                }
                v4_2 = Integer.valueOf(v0_2.updateServerId(v1, p5));
            }
        }
        kotlin.Result.constructor-impl(v4_2);
        return;
    }
}
