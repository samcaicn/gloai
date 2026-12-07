package com.yunke.module_db.manage;
public final class CallRecordDbManage {
    public static final com.yunke.module_db.manage.CallRecordDbManage INSTANCE;

    static CallRecordDbManage()
    {
        com.yunke.module_db.manage.CallRecordDbManage.INSTANCE = new com.yunke.module_db.manage.CallRecordDbManage();
        return;
    }

    private CallRecordDbManage()
    {
        return;
    }

    public static synthetic java.util.List queryByDialFamily$default(com.yunke.module_db.manage.CallRecordDbManage p0, String p1, int p2, String p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.queryByDialFamily(p1, p2, p3);
    }

    public static synthetic java.util.List queryFailedReports$default(com.yunke.module_db.manage.CallRecordDbManage p0, int p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 50;
        }
        return p0.queryFailedReports(p1);
    }

    public final long insert(com.yunke.module_db.bean.CallRecordDbBean p3)
    {
        p3.getClass();
        try {
            long v2_4 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (long v2_0) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_0));
            return 0;
        }
        if (v2_4 != 0) {
            long v2_5 = v2_4.callRecordDao();
            if (v2_5 != 0) {
                return v2_5.insert(p3);
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallRecordDbBean query(long p2)
    {
        try {
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.query(p2);
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallRecordDbBean query(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        try {
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.query(p2, p3);
            }
        }
        return 0;
    }

    public final java.util.List query(String p2)
    {
        p2.getClass();
        try {
            kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            return 0;
        }
        if (v0_1 != null) {
            kotlin.Result$Companion v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.query(p2);
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallRecordDbBean queryByActionId(String p8)
    {
        p8.getClass();
        if (!kotlin.text.StringsKt.isBlank(p8)) {
            try {
                java.util.Iterator v7_8 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            } catch (java.util.Iterator v7_5) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v7_5));
                return 0;
            }
            if (v7_8 != null) {
                java.util.Iterator v7_0 = v7_8.callRecordDao();
                if (v7_0 != null) {
                    java.util.Iterator v7_1 = v7_0.queryCallActionId(p8);
                    if (v7_1 != null) {
                        Object v8_2;
                        java.util.Iterator v7_3 = ((Iterable) v7_1).iterator();
                        if (v7_3.hasNext()) {
                            v8_2 = v7_3.next();
                            if (v7_3.hasNext()) {
                                long v1_3 = ((com.yunke.module_db.bean.CallRecordDbBean) v8_2).getCreateTime();
                                do {
                                    boolean v3_0 = v7_3.next();
                                    long v4_2 = ((com.yunke.module_db.bean.CallRecordDbBean) v3_0).getCreateTime();
                                    if (v1_3 < v4_2) {
                                        v8_2 = v3_0;
                                        v1_3 = v4_2;
                                    }
                                } while(v7_3.hasNext());
                            } else {
                            }
                        } else {
                            v8_2 = 0;
                        }
                        return ((com.yunke.module_db.bean.CallRecordDbBean) v8_2);
                    }
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final java.util.List queryByDialFamily(String p10, int p11, String p12)
    {
        p10.getClass();
        if (p10.length() != 0) {
            String v3;
            java.util.List v9_4 = com.yunke.lib_common.util.PhoneUtil.INSTANCE.mainNumber(p10);
            if (v9_4.length() != 0) {
                v3 = v9_4;
            } else {
                v3 = p10;
            }
            java.util.List v9_0 = 0;
            StringBuilder v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            if (v0_1 != null) {
                com.yunke.module_db.dao.CallRecordDao v1 = v0_1.callRecordDao();
                if (v1 != null) {
                    StringBuilder v0_3 = new StringBuilder();
                    v0_3.append(v3);
                    v0_3.append(",%");
                    String v4 = v0_3.toString();
                    StringBuilder v0_5 = new StringBuilder();
                    v0_5.append(v3);
                    v0_5.append(";%");
                    String v5 = v0_5.toString();
                    if (p12 == null) {
                        p12 = "";
                    }
                    v9_0 = v1.queryByDialFamily(p10, v3, v4, v5, p11, p12, 6);
                }
            }
            return v9_0;
        } else {
            return kotlin.collections.CollectionsKt.emptyList();
        }
    }

    public final com.yunke.module_db.bean.CallRecordDbBean queryByPhoneCallId(String p2)
    {
        p2.getClass();
        this = 0;
        if (p2.length() <= 0) {
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_0 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            if (v0_0 != null) {
                com.yunke.module_db.dao.CallRecordDao v0_1 = v0_0.callRecordDao();
                if (v0_1 != null) {
                    this = v0_1.queryByPhoneCallId(p2);
                    return this;
                }
            }
            return 0;
        }
        return this;
    }

    public final java.util.Map queryByPhoneCallIds(java.util.Collection p9)
    {
        p9.getClass();
        kotlin.Unit v8_1 = new java.util.ArrayList;
        v8_1();
        java.util.HashMap v9_5 = ((Iterable) p9).iterator();
        while (v9_5.hasNext()) {
            kotlin.Result$Companion v0_4 = v9_5.next();
            if (((String) v0_4).length() > 0) {
                v8_1.add(v0_4);
            }
        }
        kotlin.Unit v8_0 = kotlin.collections.CollectionsKt.distinct(v8_1);
        if (!v8_0.isEmpty()) {
            java.util.HashMap v9_4 = new java.util.HashMap();
            kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            if (v0_1 != null) {
                kotlin.Result$Companion v0_2 = v0_1.callRecordDao();
                if (v0_2 != null) {
                    kotlin.Unit v8_5 = ((Iterable) kotlin.collections.CollectionsKt.chunked(((Iterable) v8_0), 400)).iterator();
                    while (v8_5.hasNext()) {
                        java.util.Iterator v1_6 = ((Iterable) v0_2.queryByPhoneCallIds(((java.util.List) v8_5.next()))).iterator();
                        while (v1_6.hasNext()) {
                            com.yunke.module_db.bean.CallRecordDbBean v2_2 = ((com.yunke.module_db.bean.CallRecordDbBean) v1_6.next());
                            String v3_2 = ((com.yunke.module_db.bean.CallRecordDbBean) v9_4.get(v2_2.getPhoneCallId()));
                            if (v3_2 != null) {
                                if (v2_2.getCreateTime() >= v3_2.getCreateTime()) {
                                }
                            }
                            v9_4.put(v2_2.getPhoneCallId(), v2_2);
                        }
                    }
                    kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    return v9_4;
                } else {
                }
            }
            return kotlin.collections.MapsKt.emptyMap();
        } else {
            return kotlin.collections.MapsKt.emptyMap();
        }
    }

    public final java.util.List queryFailedReports(int p4)
    {
        kotlin.Result$Companion v0 = com.yunke.lib_common.util.ReportRetryCutoff.INSTANCE.minCreateTime();
        try {
            com.yunke.module_db.dao.CallRecordDao v2_2 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v4_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_1));
            return 0;
        }
        if (v2_2 != null) {
            com.yunke.module_db.dao.CallRecordDao v2_0 = v2_2.callRecordDao();
            if (v2_0 != null) {
                return v2_0.queryFailedReports(p4, v0);
            }
        }
        return 0;
    }

    public final java.util.List queryFromPhone(String p2)
    {
        p2.getClass();
        try {
            kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            return 0;
        }
        if (v0_1 != null) {
            kotlin.Result$Companion v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.queryFromPhone(p2);
            }
        }
        return 0;
    }

    public final java.util.List queryFromPhone(String p2, int p3, String p4)
    {
        p2.getClass();
        this = 0;
        if (p3 != null) {
            if ((p4 == null) || (p4.length() <= 0)) {
                com.yunke.module_db.dao.CallRecordDao v4_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v4_1 != null) {
                    com.yunke.module_db.dao.CallRecordDao v4_2 = v4_1.callRecordDao();
                    if (v4_2 != null) {
                        this = v4_2.queryFromPhone(p2, p3);
                    }
                }
                return this;
            } else {
                com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
                if (v0_1 != null) {
                    com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
                    if (v0_2 != null) {
                        this = v0_2.queryFromPhone(p2, p3, p4);
                    }
                }
                return this;
            }
        } else {
            this = com.yunke.module_db.manage.CallRecordDbManage.INSTANCE.queryFromPhone(p2, p4);
            return this;
        }
    }

    public final java.util.List queryFromPhone(String p2, String p3)
    {
        p2.getClass();
        this = 0;
        if ((p3 == null) || (p3.length() <= 0)) {
            com.yunke.module_db.dao.CallRecordDao v3_3 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            if (v3_3 != null) {
                com.yunke.module_db.dao.CallRecordDao v3_1 = v3_3.callRecordDao();
                if (v3_1 != null) {
                    this = v3_1.queryFromPhone(p2);
                }
            }
            return this;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
            if (v0_1 != null) {
                com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
                if (v0_2 != null) {
                    this = v0_2.queryFromPhone(p2, p3);
                    return this;
                }
            }
            return 0;
        }
    }

    public final java.util.List queryFromTask(String p3)
    {
        p3.getClass();
        try {
            kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v3_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_1));
            return 0;
        }
        if (v0_1 != null) {
            kotlin.Result$Companion v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.queryFromTask(p3, 6);
            }
        }
        return 0;
    }

    public final java.util.List queryFromUpload(int p2, int p3)
    {
        try {
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_2) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_2));
            return 0;
        }
        if (v0_1 != null) {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.queryFromUpload(p2, p3);
            }
        }
        return 0;
    }

    public final com.yunke.module_db.bean.CallRecordDbBean queryIntention(String p2)
    {
        p2.getClass();
        try {
            kotlin.Result$Companion v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Object v2_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            return 0;
        }
        if (v0_1 != null) {
            kotlin.Result$Companion v0_2 = v0_1.callRecordDao();
            if (v0_2 != null) {
                return v0_2.queryIntention(p2);
            }
        }
        return 0;
    }

    public final declared_synchronized Integer updateAnalyzeFields(long p4, String p6, String p7, int p8, int p9, String p10, String p11)
    {
        Integer v0_1 = Integer.valueOf(0);
        p6.getClass();
        p7.getClass();
        p10.getClass();
        p11.getClass();
        try {
            com.yunke.module_db.AppRoomDataBase$Companion v1 = com.yunke.module_db.AppRoomDataBase.Companion;
            com.yunke.module_db.dao.CallRecordDao v2_0 = v1.getINSTANCE();
        } catch (Integer v4_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_5));
            return v0_1;
        }
        if (v2_0 != null) {
            com.yunke.module_db.dao.CallRecordDao v2_1 = v2_0.callRecordDao();
            if (v2_1 != null) {
                Integer v4_1 = v2_1.query(p4);
                if (v4_1 != null) {
                    Integer v4_2;
                    v4_1.setIntention(p6);
                    v4_1.setSummary(p7);
                    v4_1.setTipType(p8);
                    v4_1.setProgress(p9);
                    v4_1.setNextContactTime(p10);
                    v4_1.setNormalTag(p11);
                    com.yunke.module_db.dao.CallRecordDao v5_0 = v1.getINSTANCE();
                    if (v5_0 == null) {
                        v4_2 = 0;
                    } else {
                        com.yunke.module_db.dao.CallRecordDao v5_1 = v5_0.callRecordDao();
                        if (v5_1 == null) {
                        } else {
                            v4_2 = Integer.valueOf(((int) v5_1.upsert(v4_1)));
                        }
                    }
                    return v4_2;
                } else {
                }
            }
        }
        return v0_1;
    }

    public final declared_synchronized Integer updateIntention(long p2, String p4, String p5)
    {
        p4.getClass();
        p5.getClass();
        try {
            Integer v2_6;
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Integer v2_1) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_1));
            return Integer.valueOf(0);
        }
        if (v0_1 == null) {
            v2_6 = 0;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 == null) {
            } else {
                v2_6 = Integer.valueOf(v0_2.updateIntention(p2, p4, p5));
            }
        }
        return v2_6;
    }

    public final declared_synchronized Integer updatePath(long p2, String p4)
    {
        p4.getClass();
        try {
            Integer v2_5;
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Integer v2_7) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
            return Integer.valueOf(0);
        }
        if (v0_1 == null) {
            v2_5 = 0;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 == null) {
            } else {
                v2_5 = Integer.valueOf(v0_2.updatePath(p2, p4));
            }
        }
        return v2_5;
    }

    public final declared_synchronized Integer updateReceivedStatus(long p2, int p4)
    {
        try {
            Throwable v2_5;
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v2_7) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
            return Integer.valueOf(0);
        }
        if (v0_1 == null) {
            v2_5 = 0;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 == null) {
            } else {
                v2_5 = Integer.valueOf(v0_2.updateReceivedStatus(p2, p4));
            }
        }
        return v2_5;
    }

    public final declared_synchronized Integer updateSubmitStatus(long p2, int p4)
    {
        try {
            Throwable v2_5;
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v2_7) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
            return Integer.valueOf(0);
        }
        if (v0_1 == null) {
            v2_5 = 0;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 == null) {
            } else {
                v2_5 = Integer.valueOf(v0_2.updateSubmitStatus(p2, p4));
            }
        }
        return v2_5;
    }

    public final declared_synchronized Integer updateUploadStatus(long p2, int p4)
    {
        try {
            Throwable v2_5;
            com.yunke.module_db.dao.CallRecordDao v0_1 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Throwable v2_7) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_7));
            return Integer.valueOf(0);
        }
        if (v0_1 == null) {
            v2_5 = 0;
        } else {
            com.yunke.module_db.dao.CallRecordDao v0_2 = v0_1.callRecordDao();
            if (v0_2 == null) {
            } else {
                v2_5 = Integer.valueOf(v0_2.updateUploadStatus(p2, p4));
            }
        }
        return v2_5;
    }

    public final declared_synchronized Long upsert(com.yunke.module_db.bean.CallRecordDbBean p3)
    {
        p3.getClass();
        try {
            Long v3_4;
            long v0_3 = com.yunke.module_db.AppRoomDataBase.Companion.getINSTANCE();
        } catch (Long v3_5) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_5));
            return Long.valueOf(0);
        }
        if (v0_3 == 0) {
            v3_4 = 0;
        } else {
            long v0_4 = v0_3.callRecordDao();
            if (v0_4 == 0) {
            } else {
                v3_4 = Long.valueOf(v0_4.upsert(p3));
            }
        }
        return v3_4;
    }
}
