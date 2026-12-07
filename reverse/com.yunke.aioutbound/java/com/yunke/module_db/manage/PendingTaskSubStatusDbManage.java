package com.yunke.module_db.manage;
public final class PendingTaskSubStatusDbManage {
    public static final com.yunke.module_db.manage.PendingTaskSubStatusDbManage INSTANCE;

    static PendingTaskSubStatusDbManage()
    {
        com.yunke.module_db.manage.PendingTaskSubStatusDbManage.INSTANCE = new com.yunke.module_db.manage.PendingTaskSubStatusDbManage();
        return;
    }

    private PendingTaskSubStatusDbManage()
    {
        return;
    }

    public static synthetic long upsert$default(com.yunke.module_db.manage.PendingTaskSubStatusDbManage p7, String p8, String p9, int p10, boolean p11, long p12, int p14, Object p15)
    {
        if ((p14 & 4) != 0) {
            p10 = 1;
        }
        if ((p14 & 8) != 0) {
            p11 = 0;
        }
        if ((p14 & 16) != 0) {
            p12 = 0;
        }
        return p7.upsert(p8, p9, p10, p11, p12);
    }

    public final int delete(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if ((p2.length() != 0) && (p3.length() != 0)) {
            try {
                int v1_1 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            } catch (int v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return 0;
            }
            if (v1_1 != 0) {
                int v1_2 = v1_1.pendingTaskSubStatusDao();
                if (v1_2 != 0) {
                    return v1_2.deleteByTaskSubAndPhone(p2, p3);
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final int deleteAll()
    {
        try {
            Object v0_2 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
        } catch (Object v0_4) {
            kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_4));
            return 0;
        }
        if (v0_2 != null) {
            Object v0_3 = v0_2.pendingTaskSubStatusDao();
            if (v0_3 != null) {
                return v0_3.deleteAll();
            }
        }
        return 0;
    }

    public final int deleteByKind(String p2, int p3)
    {
        p2.getClass();
        if (p2.length() != 0) {
            try {
                int v1_6 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            } catch (int v1_1) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_1));
                return 0;
            }
            if (v1_6 != 0) {
                int v1_0 = v1_6.pendingTaskSubStatusDao();
                if (v1_0 != 0) {
                    return v1_0.deleteByTaskSubAndKind(p2, p3);
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final boolean exists(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if ((p2.length() != 0) && (p3.length() != 0)) {
            try {
                int v1_5;
                int v1_1 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            } catch (int v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return 0;
            }
            if (v1_1 == 0) {
                v1_5 = 0;
            } else {
                int v1_2 = v1_1.pendingTaskSubStatusDao();
                if (v1_2 == 0) {
                } else {
                    v1_5 = v1_2.queryByTaskSubAndPhone(p2, p3);
                }
            }
            if (v1_5 == 0) {
                return 0;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public final com.yunke.module_db.bean.PendingTaskSubStatusRecord query(String p2, String p3)
    {
        p2.getClass();
        p3.getClass();
        if ((p2.length() != 0) && (p3.length() != 0)) {
            try {
                com.yunke.module_db.bean.PendingTaskSubStatusRecord v1_1 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            } catch (com.yunke.module_db.bean.PendingTaskSubStatusRecord v1_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v1_3));
                return 0;
            }
            if (v1_1 != null) {
                com.yunke.module_db.bean.PendingTaskSubStatusRecord v1_2 = v1_1.pendingTaskSubStatusDao();
                if (v1_2 != null) {
                    return v1_2.queryByTaskSubAndPhone(p2, p3);
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    public final com.yunke.module_db.bean.PendingTaskSubStatusRecord strongest(String p10)
    {
        p10.getClass();
        if (p10.length() != 0) {
            java.util.NoSuchElementException v9_3;
            java.util.NoSuchElementException v9_8 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            if (v9_8 == null) {
                v9_3 = 0;
            } else {
                java.util.NoSuchElementException v9_0 = v9_8.pendingTaskSubStatusDao();
                if (v9_0 == null) {
                } else {
                    v9_3 = v9_0.queryByTaskSubId(p10);
                }
            }
            if (v9_3 == null) {
                v9_3 = kotlin.collections.CollectionsKt.emptyList();
            }
            if (!v9_3.isEmpty()) {
                Object v10_3 = ((Iterable) v9_3);
                int v1_1 = new java.util.ArrayList();
                Object v10_4 = v10_3.iterator();
                while (v10_4.hasNext()) {
                    boolean v2_0 = v10_4.next();
                    int v5_1 = ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) v2_0);
                    if ((v5_1.getKind() == 1) || (v5_1.getKind() == 2)) {
                        v1_1.add(v2_0);
                    }
                }
                if (!v1_1.isEmpty()) {
                    java.util.NoSuchElementException v9_5 = v1_1.iterator();
                    if (!v9_5.hasNext()) {
                        java.util.NoSuchElementException v9_6 = new java.util.NoSuchElementException;
                        v9_6();
                        throw v9_6;
                    } else {
                        Object v10_7 = v9_5.next();
                        if (v9_5.hasNext()) {
                            int v1_6;
                            int v1_4 = ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) v10_7);
                            if ((v1_4.getKind() != 2) || (!v1_4.getConnected())) {
                                if (v1_4.getKind() != 1) {
                                    if (v1_4.getKind() != 2) {
                                        v1_6 = 0;
                                    } else {
                                        v1_6 = 1;
                                    }
                                } else {
                                    v1_6 = 2;
                                }
                            } else {
                                v1_6 = 3;
                            }
                            do {
                                int v7_3;
                                boolean v2_5 = v9_5.next();
                                int v7_1 = ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) v2_5);
                                if ((v7_1.getKind() != 2) || (!v7_1.getConnected())) {
                                    if (v7_1.getKind() != 1) {
                                        if (v7_1.getKind() != 2) {
                                            v7_3 = 0;
                                        } else {
                                            v7_3 = 1;
                                        }
                                    } else {
                                        v7_3 = 2;
                                    }
                                } else {
                                    v7_3 = 3;
                                }
                                if (v1_6 < v7_3) {
                                    v10_7 = v2_5;
                                    v1_6 = v7_3;
                                }
                            } while(v9_5.hasNext());
                        } else {
                        }
                        return ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) v10_7);
                    }
                } else {
                    return ((com.yunke.module_db.bean.PendingTaskSubStatusRecord) kotlin.collections.CollectionsKt.first(v9_3));
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final long upsert(String p22, String p23, int p24, boolean p25, long p26)
    {
        long v9_0 = p24;
        p22.getClass();
        p23.getClass();
        if ((p22.length() != 0) && (p23.length() != 0)) {
            long v5_0 = System.currentTimeMillis();
            long v0_5 = com.yunke.module_db.ReportRetryDatabase.Companion.getINSTANCE();
            if (v0_5 != 0) {
                long v0_6 = v0_5.pendingTaskSubStatusDao();
                if (v0_6 != 0) {
                    int v11_0 = v0_6.queryByTaskSubAndPhone(p22, p23);
                    long v1_1 = 0;
                    long v4_1 = 1;
                    if (v11_0 != 0) {
                        String v2_2 = v0_6;
                        if ((v11_0.getKind() != 2) || (p24 == 2)) {
                            String v3_3;
                            long v0_8 = p26 cmp 0;
                            if ((v0_8 <= 0) || (v11_0.getLastCallTime() != p26)) {
                                v3_3 = 0;
                            } else {
                                v3_3 = 1;
                            }
                            if (p24 != 2) {
                                v1_1 = v11_0.getConnected();
                            } else {
                                if ((v11_0.getConnected()) || (p25)) {
                                    v1_1 = 1;
                                }
                            }
                            if ((p24 != 2) || ((p25) || ((v1_1 != 0) || ((v0_8 <= 0) || (v3_3 != null))))) {
                                if ((p24 != 2) || ((p25) || (v11_0.getUnconnectedTimes() != 0))) {
                                    v4_1 = v11_0.getUnconnectedTimes();
                                } else {
                                }
                            } else {
                                v4_1 = (1 + v11_0.getUnconnectedTimes());
                            }
                            if (p24 == 0) {
                                v9_0 = v11_0.getKind();
                            }
                            int v6;
                            long v9_1;
                            long v4_2;
                            long v7_2;
                            if (v0_8 <= 0) {
                                v7_2 = v11_0.getLastCallTime();
                                v6 = v4_1;
                                v4_2 = v9_0;
                                v9_1 = v5_0;
                            } else {
                                v6 = v4_1;
                                v4_2 = v9_0;
                                v9_1 = v5_0;
                                v7_2 = p26;
                            }
                            v2_2.updateOutcome(p22, p23, v4_2, v1_1, v6, v7_2, v9_1);
                            return v11_0.getId();
                        } else {
                            return v11_0.getId();
                        }
                    } else {
                        if ((p24 != 2) || (p25)) {
                            int v11_1 = 0;
                        } else {
                            v11_1 = 1;
                        }
                        return v0_6.insert(new com.yunke.module_db.bean.PendingTaskSubStatusRecord(0, p22, p23, v5_0, v5_0, p24, p25, v11_1, p26, 1, 0));
                    }
                } else {
                }
            }
            return 0;
        } else {
            return 0;
        }
    }
}
