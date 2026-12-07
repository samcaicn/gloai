package com.yunke.module_db.manage;
public final class CallTaskCustomerDbManage {
    public static final com.yunke.module_db.manage.CallTaskCustomerDbManage INSTANCE;

    static CallTaskCustomerDbManage()
    {
        com.yunke.module_db.manage.CallTaskCustomerDbManage.INSTANCE = new com.yunke.module_db.manage.CallTaskCustomerDbManage();
        return;
    }

    private CallTaskCustomerDbManage()
    {
        return;
    }

    public final declared_synchronized void delete(String p2)
    {
        p2.getClass();
        kotlin.Unit v2_1;
        kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            kotlin.Result$Companion v0_2 = v0_1.callTaskCustomerDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.CallTaskCustomerDbBean p8)
    {
        p8.getClass();
        String v3_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v3_2 != null) {
            String v3_3 = v3_2.callTaskCustomerDao();
            if (v3_3 != null) {
                long v4_1 = v3_3.query(p8.getCellPhone());
                boolean v5_1 = ((java.util.Collection) v4_1);
                if (v5_1) {
                    if (!v5_1.isEmpty()) {
                        long v4_3 = ((com.yunke.module_db.bean.CallTaskCustomerDbBean) v4_1.get(0));
                        if (kotlin.jvm.internal.Intrinsics.areEqual(v4_3.getAdditionalNotes(), p8.getAdditionalNotes())) {
                            p8.setDbID(v4_3.getDbID());
                        }
                    } else {
                    }
                }
                return v3_3.insert(p8);
            } else {
            }
        }
        return -1;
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
            Object v1_3 = v1_2.callTaskCustomerDao();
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
            kotlin.Result$Companion v1_2 = v1_1.callTaskCustomerDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List query(String p3, String p4)
    {
        p3.getClass();
        p4.getClass();
        java.util.List v0 = 0;
        try {
            com.yunke.module_db.dao.CallTaskCustomerDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v3_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_1));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.CallTaskCustomerDao v1_2 = v1_1.callTaskCustomerDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3, p4);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryByTask(String p3)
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
            kotlin.Result$Companion v1_2 = v1_1.callTaskCustomerDao();
            if (v1_2 != null) {
                v0 = v1_2.queryByTask(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized void updateRemark(long p2, String p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        Integer v2_1;
        com.yunke.module_db.dao.CallTaskCustomerDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.CallTaskCustomerDao v0_2 = v0_1.callTaskCustomerDao();
            if (v0_2 == null) {
            } else {
                v2_1 = Integer.valueOf(v0_2.updateRemark(p2, p4, p5));
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized void updateTaskId(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        Integer v2_1;
        com.yunke.module_db.dao.CallTaskCustomerDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.CallTaskCustomerDao v0_2 = v0_1.callTaskCustomerDao();
            if (v0_2 == null) {
            } else {
                v2_1 = Integer.valueOf(v0_2.updateTaskId(p2, p3));
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }
}
