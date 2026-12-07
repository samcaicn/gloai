package com.yunke.module_db.manage;
public final class CustomerDbManage {
    public static final com.yunke.module_db.manage.CustomerDbManage INSTANCE;

    static CustomerDbManage()
    {
        com.yunke.module_db.manage.CustomerDbManage.INSTANCE = new com.yunke.module_db.manage.CustomerDbManage();
        return;
    }

    private CustomerDbManage()
    {
        return;
    }

    public static synthetic java.util.List queryFormEditorID$default(com.yunke.module_db.manage.CustomerDbManage p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.queryFormEditorID(p1, p2, p3);
    }

    public static synthetic java.util.List queryFormUserId$default(com.yunke.module_db.manage.CustomerDbManage p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.queryFormUserId(p1, p2, p3);
    }

    public final declared_synchronized void delete(String p4)
    {
        p4.getClass();
        String v4_1;
        String v1_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v1_2 == null) {
            v4_1 = 0;
        } else {
            String v1_3 = v1_2.customerDao();
            if (v1_3 == null) {
            } else {
                v1_3.delete(p4);
                v4_1 = kotlin.Unit.INSTANCE;
            }
        }
        String v4_4 = kotlin.Result.constructor-impl(v4_1);
        String v4_5 = kotlin.Result.exceptionOrNull-impl(v4_4);
        if (v4_5 != null) {
            String v4_7 = v4_5.getMessage();
            StringBuilder v2_1 = new StringBuilder("delete: ");
            v2_1.append(v4_7);
            com.yunke.lib_common.util.LogUtil.e("CustomerDbManage", v2_1.toString());
        }
        return;
    }

    public final declared_synchronized void deleteAll()
    {
        String v1_0;
        String v1_7 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v1_7 == null) {
            v1_0 = 0;
        } else {
            String v1_8 = v1_7.customerDao();
            if (v1_8 == null) {
            } else {
                v1_8.delete();
                v1_0 = kotlin.Unit.INSTANCE;
            }
        }
        String v1_3 = kotlin.Result.constructor-impl(v1_0);
        String v1_5 = kotlin.Result.exceptionOrNull-impl(v1_3);
        if (v1_5 != null) {
            String v1_6 = v1_5.getMessage();
            StringBuilder v3_1 = new StringBuilder("deleteAll: ");
            v3_1.append(v1_6);
            com.yunke.lib_common.util.LogUtil.e("CustomerDbManage", v3_1.toString());
        }
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.CustomerDbBean p6)
    {
        p6.getClass();
        long v1 = -1;
        try {
            String v3_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v6_1) {
            String v6_4 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_1)));
            if (v6_4 != null) {
                String v6_6 = v6_4.getMessage();
                StringBuilder v4_1 = new StringBuilder("insert: ");
                v4_1.append(v6_6);
                com.yunke.lib_common.util.LogUtil.e("CustomerDbManage", v4_1.toString());
            }
            return -1;
        }
        if (v3_2 != null) {
            String v3_3 = v3_2.customerDao();
            if (v3_3 != null) {
                v1 = v3_3.insert(p6);
            }
        }
        return v1;
    }

    public final declared_synchronized void insert(java.util.List p2)
    {
        p2.getClass();
        kotlin.Unit v2_1;
        kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            kotlin.Result$Companion v0_2 = v0_1.customerDao();
            if (v0_2 == null) {
            } else {
                v0_2.insert(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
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
            Object v1_3 = v1_2.customerDao();
            if (v1_3 != null) {
                v0_0 = v1_3.queryAll();
            }
        }
        return v0_0;
    }

    public final declared_synchronized java.util.List query(int p4)
    {
        java.util.List v0 = 0;
        try {
            kotlin.Result$Companion v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v4_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_5));
            return 0;
        }
        if (v1_1 != null) {
            kotlin.Result$Companion v1_2 = v1_1.customerDao();
            if (v1_2 != null) {
                v0 = v1_2.query(((p4 - 1) * 50), 50);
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
            kotlin.Result$Companion v1_2 = v1_1.customerDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryById(String p3)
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
            kotlin.Result$Companion v1_2 = v1_1.customerDao();
            if (v1_2 != null) {
                v0 = v1_2.queryById(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized java.util.List queryFormEditorID(String p4, int p5, String p6)
    {
        p4.getClass();
        java.util.List v0 = 0;
        try {
            if ((p6 == null) || (p6.length() <= 0)) {
                com.yunke.module_db.dao.CustomerDao v6_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v6_1 != null) {
                    com.yunke.module_db.dao.CustomerDao v6_2 = v6_1.customerDao();
                    if (v6_2 != null) {
                        v0 = v6_2.queryFormEditorID(p4, ((p5 - 1) * 50), 50);
                    }
                }
                return v0;
            } else {
                com.yunke.module_db.dao.CustomerDao v2_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v2_1 != null) {
                    com.yunke.module_db.dao.CustomerDao v2_2 = v2_1.customerDao();
                    if (v2_2 != null) {
                        v0 = v2_2.queryFormEditorID(p4, ((p5 - 1) * 50), 50, p6);
                    }
                }
                return v0;
            }
        } catch (Object v4_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_1));
            return v0;
        }
    }

    public final declared_synchronized java.util.List queryFormUserId(String p4, int p5, String p6)
    {
        p4.getClass();
        java.util.List v0 = 0;
        try {
            if ((p6 == null) || (p6.length() <= 0)) {
                com.yunke.module_db.dao.CustomerDao v6_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v6_1 != null) {
                    com.yunke.module_db.dao.CustomerDao v6_2 = v6_1.customerDao();
                    if (v6_2 != null) {
                        v0 = v6_2.queryFormUserId(p4, ((p5 - 1) * 50), 50);
                    }
                }
                return v0;
            } else {
                com.yunke.module_db.dao.CustomerDao v2_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v2_1 != null) {
                    com.yunke.module_db.dao.CustomerDao v2_2 = v2_1.customerDao();
                    if (v2_2 != null) {
                        v0 = v2_2.queryFormUserId(p4, ((p5 - 1) * 50), 50, p6);
                    }
                }
                return v0;
            }
        } catch (Object v4_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_1));
            return v0;
        }
    }

    public final declared_synchronized java.util.List queryTimeDesc(int p4)
    {
        java.util.List v0 = 0;
        try {
            kotlin.Result$Companion v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v4_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_5));
            return 0;
        }
        if (v1_1 != null) {
            kotlin.Result$Companion v1_2 = v1_1.customerDao();
            if (v1_2 != null) {
                v0 = v1_2.queryTimeDesc(((p4 - 1) * 50), 50);
            }
        }
        return v0;
    }
}
