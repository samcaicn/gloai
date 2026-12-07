package com.yunke.module_db.manage;
public final class PromptManage {
    public static final com.yunke.module_db.manage.PromptManage INSTANCE;

    static PromptManage()
    {
        com.yunke.module_db.manage.PromptManage.INSTANCE = new com.yunke.module_db.manage.PromptManage();
        return;
    }

    private PromptManage()
    {
        return;
    }

    public final declared_synchronized void delete(long p2)
    {
        Throwable v2_1;
        com.yunke.module_db.dao.PromptDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v2_1 = 0;
        } else {
            com.yunke.module_db.dao.PromptDao v0_2 = v0_1.promptDao();
            if (v0_2 == null) {
            } else {
                v0_2.delete(p2);
                v2_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v2_1);
        return;
    }

    public final declared_synchronized long insert(com.yunke.module_db.bean.PromptDbBean p13)
    {
        p13.getClass();
        long v2 = -1;
        try {
            String v13_1 = com.yunke.module_db.bean.PromptDbBean.copy$default(p13, 0, com.yunke.lib_common.util.PromptTextSanitizer.INSTANCE.stripRsChars(p13.getContent()), 0, 5, 0);
            v13_1.setId(p13.getId());
            v13_1.setRemark(p13.getRemark());
            v13_1.setDataSource(p13.getDataSource());
            String v0_3 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (String v0_5) {
            String v13_5 = kotlin.Result.exceptionOrNull-impl(kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_5)));
            if (v13_5 != null) {
                String v13_7 = v13_5.getMessage();
                StringBuilder v4_1 = new StringBuilder("insert: ");
                v4_1.append(v13_7);
                com.yunke.lib_common.util.LogUtil.e("PromptManage", v4_1.toString());
            }
            return -1;
        }
        if (v0_3 != null) {
            String v0_4 = v0_3.promptDao();
            if (v0_4 != null) {
                v2 = v0_4.insert(v13_1);
            }
        }
        return v2;
    }

    public final declared_synchronized com.yunke.module_db.bean.PromptDbBean query(long p3)
    {
        com.yunke.module_db.bean.PromptDbBean v0 = 0;
        try {
            com.yunke.module_db.dao.PromptDao v1_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v3_3) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            return 0;
        }
        if (v1_1 != null) {
            com.yunke.module_db.dao.PromptDao v1_2 = v1_1.promptDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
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
            Object v1_3 = v1_2.promptDao();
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
            kotlin.Result$Companion v1_2 = v1_1.promptDao();
            if (v1_2 != null) {
                v0 = v1_2.query(p3);
            }
        }
        return v0;
    }

    public final declared_synchronized void update(long p3, String p5)
    {
        p5.getClass();
        kotlin.Unit v3_1;
        com.yunke.module_db.dao.PromptDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        if (v0_1 == null) {
            v3_1 = 0;
        } else {
            com.yunke.module_db.dao.PromptDao v0_2 = v0_1.promptDao();
            if (v0_2 == null) {
            } else {
                v0_2.update(p3, com.yunke.lib_common.util.PromptTextSanitizer.INSTANCE.stripRsChars(p5));
                v3_1 = kotlin.Unit.INSTANCE;
            }
        }
        kotlin.Result.constructor-impl(v3_1);
        return;
    }
}
