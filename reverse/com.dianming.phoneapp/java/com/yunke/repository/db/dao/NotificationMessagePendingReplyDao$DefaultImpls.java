package com.yunke.repository.db.dao;
public final class NotificationMessagePendingReplyDao$DefaultImpls {

    public static synthetic Object bumpByKey$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p10, String p11, String p12, boolean p13, boolean p14, long p15, kotlin.coroutines.Continuation p17, int p18, Object p19)
    {
        if (p19 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bumpByKey");
        } else {
            long v7;
            if ((p18 & 16) == 0) {
                v7 = p15;
            } else {
                v7 = System.currentTimeMillis();
            }
            return p10.bumpByKey(p11, p12, p13, p14, v7, p17);
        }
    }

    public static synthetic Object bumpTimeAndCount$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p7, String p8, String p9, boolean p10, long p11, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bumpTimeAndCount");
        } else {
            if ((p14 & 8) != 0) {
                p11 = System.currentTimeMillis();
            }
            return p7.bumpTimeAndCount(p8, p9, p10, p11, p13);
        }
    }

    public static synthetic Object findOlderThanCount$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p7, String p8, long p9, long p11, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findOlderThanCount");
        } else {
            if ((p14 & 2) != 0) {
                p9 = System.currentTimeMillis();
            }
            return p7.findOlderThanCount(p8, p9, p11, p13);
        }
    }

    public static synthetic Object findOlderThanMinutes$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p8, String p9, boolean p10, long p11, long p13, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if (p17 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findOlderThanMinutes");
        } else {
            if ((p16 & 4) != 0) {
                p11 = System.currentTimeMillis();
            }
            return p8.findOlderThanMinutes(p9, p10, p11, p13, p15);
        }
    }

    public static synthetic Object findOneOlderThanMinutes$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p8, String p9, boolean p10, long p11, long p13, kotlin.coroutines.Continuation p15, int p16, Object p17)
    {
        if (p17 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findOneOlderThanMinutes");
        } else {
            if ((p16 & 4) != 0) {
                p11 = System.currentTimeMillis();
            }
            return p8.findOneOlderThanMinutes(p9, p10, p11, p13, p15);
        }
    }

    public static synthetic Object updateMsgCount$default(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p6, int p7, boolean p8, long p9, kotlin.coroutines.Continuation p11, int p12, Object p13)
    {
        if (p13 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateMsgCount");
        } else {
            if ((p12 & 4) != 0) {
                p9 = System.currentTimeMillis();
            }
            return p6.updateMsgCount(p7, p8, p9, p11);
        }
    }

    public static Object upsertPending(com.yunke.repository.db.dao.NotificationMessagePendingReplyDao p34, String p35, String p36, boolean p37, boolean p38, String p39, String p40, String p41, String p42, kotlin.coroutines.Continuation p43)
    {
        com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1 v2_1;
        if (!(p43 instanceof com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1)) {
            v2_1 = new com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1(p43);
        } else {
            v2_1 = ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1) p43);
            Object v3_2 = ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1) p43).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$upsertPending$1) p43).label = (v3_2 - -2147483648);
            }
        }
        int v13_3;
        int v11_13;
        int v4_15;
        Object v0_1;
        boolean v7_1;
        java.util.Set v15_2;
        int v11_0;
        int v13_0;
        int v12_6;
        int v14_0;
        int v12_0;
        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v9_0;
        int v4_0;
        int v14_3;
        int v1_1 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v4_6 = v2_1.label;
        if (v4_6 == 0) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            int v23_1 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$DefaultImpls.upsertPending$toSet(p39);
            int v22_1 = com.yunke.repository.db.dao.NotificationMessagePendingReplyDao$DefaultImpls.upsertPending$toSet(p40);
            int v24_1 = System.currentTimeMillis();
            int v11_11 = new com.yunke.repository.db.table.NotificationMessagePendingReplyModel(0, p35, p36, p37, p38, v22_1, v23_1, v24_1, v24_1, 1, p41, p42, 1, 0);
            int v4_14 = v22_1;
            int v1_4 = v23_1;
            v9_0 = v24_1;
            v2_1.L$0 = p34;
            v12_6 = p35;
            v2_1.L$1 = p35;
            v13_3 = p36;
            v2_1.L$2 = p36;
            v2_1.L$3 = v1_4;
            v2_1.L$4 = v4_14;
            v14_3 = p37;
            v2_1.Z$0 = p37;
            v2_1.Z$1 = p38;
            v2_1.J$0 = v9_0;
            v2_1.label = 1;
            int v11_12 = p34.insertIgnore(v11_11, v2_1);
            if (v11_12 != v3_1) {
                v15_2 = p34;
                v0_1 = p38;
                v4_15 = v1_4;
                v1_1 = v11_12;
                v11_13 = v4_14;
                if (((Number) v1_1).longValue() != -1) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    v2_1.L$0 = v15_2;
                    v2_1.L$1 = v12_6;
                    v2_1.L$2 = v13_3;
                    v2_1.L$3 = v4_15;
                    v2_1.L$4 = v11_13;
                    v2_1.Z$0 = v14_3;
                    v2_1.Z$1 = v0_1;
                    v2_1.J$0 = v9_0;
                    v2_1.label = 2;
                    v1_1 = v15_2.findByKey(v12_6, v13_3, v14_3, v2_1);
                    if (v1_1 != v3_1) {
                        v13_0 = v12_6;
                        v12_0 = v13_3;
                        v7_1 = v11_13;
                        v11_0 = v4_15;
                        v4_0 = v14_3;
                        v14_0 = v15_2;
                        long v19_0 = v9_0;
                        com.yunke.repository.db.table.NotificationMessagePendingReplyModel v9_2 = ((com.yunke.repository.db.table.NotificationMessagePendingReplyModel) v1_1);
                        if (v9_2 == null) {
                            boolean v7_3 = v14_0;
                            v2_1.L$0 = 0;
                            v2_1.L$1 = 0;
                            v2_1.L$2 = 0;
                            v2_1.L$3 = 0;
                            v2_1.L$4 = 0;
                            v2_1.label = 4;
                            if (v7_3.bumpByKey(v13_0, v12_0, v4_0, v0_1, v19_0, v2_1) == v3_1) {
                                return v3_1;
                            }
                        } else {
                            int v4_2 = kotlin.collections.SetsKt.plus(v9_2.getExactKeywords(), v11_0);
                            java.util.Iterator v5_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_2, 10));
                            int v4_3 = v4_2.iterator();
                            while (v4_3.hasNext()) {
                                v5_1.add(kotlin.text.StringsKt.trim(((String) v4_3.next())).toString());
                            }
                            int v4_5 = new java.util.ArrayList();
                            java.util.Iterator v5_2 = v5_1.iterator();
                            while (v5_2.hasNext()) {
                                int v11_6 = v5_2.next();
                                if (((String) v11_6).length() > 0) {
                                    v4_5.add(v11_6);
                                }
                            }
                            java.util.Set v16_0 = kotlin.collections.CollectionsKt.toSet(v4_5);
                            int v4_8 = kotlin.collections.SetsKt.plus(v9_2.getFuzzyKeywords(), v7_1);
                            java.util.Iterator v5_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_8, 10));
                            int v4_9 = v4_8.iterator();
                            while (v4_9.hasNext()) {
                                v5_5.add(kotlin.text.StringsKt.trim(((String) v4_9.next())).toString());
                            }
                            int v4_11 = new java.util.ArrayList();
                            java.util.Iterator v5_6 = v5_5.iterator();
                            while (v5_6.hasNext()) {
                                boolean v7_9 = v5_6.next();
                                if (((String) v7_9).length() > 0) {
                                    v4_11.add(v7_9);
                                }
                            }
                            Object v0_3;
                            java.util.Set v15_0 = kotlin.collections.CollectionsKt.toSet(v4_11);
                            if ((!v9_2.isMatchKeyword()) && (v0_1 == null)) {
                                v0_3 = 0;
                            } else {
                                v0_3 = 1;
                            }
                            boolean v7_8 = v14_0;
                            Object v0_4 = com.yunke.repository.db.table.NotificationMessagePendingReplyModel.copy$default(v9_2, 0, 0, 0, 0, v0_3, v15_0, v16_0, 0, v19_0, (v9_2.getMsgCount() + 1), 0, 0, 3215, 0);
                            v2_1.L$0 = 0;
                            v2_1.L$1 = 0;
                            v2_1.L$2 = 0;
                            v2_1.L$3 = 0;
                            v2_1.L$4 = 0;
                            v2_1.label = 3;
                            if (v7_8.update(v0_4, v2_1) != v3_1) {
                                return kotlin.Unit.INSTANCE;
                            }
                        }
                    }
                }
            }
        } else {
            if (v4_6 == 1) {
                v9_0 = v2_1.J$0;
                v0_1 = v2_1.Z$1;
                int v4_17 = v2_1.Z$0;
                v11_13 = ((java.util.Set) v2_1.L$4);
                int v12_8 = ((java.util.Set) v2_1.L$3);
                v13_3 = ((String) v2_1.L$2);
                int v14_5 = ((String) v2_1.L$1);
                v15_2 = ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v14_3 = v4_17;
                v4_15 = v12_8;
                v12_6 = v14_5;
            } else {
                if (v4_6 == 2) {
                    v9_0 = v2_1.J$0;
                    v0_1 = v2_1.Z$1;
                    v4_0 = v2_1.Z$0;
                    v7_1 = ((java.util.Set) v2_1.L$4);
                    v11_0 = ((java.util.Set) v2_1.L$3);
                    v12_0 = ((String) v2_1.L$2);
                    v13_0 = ((String) v2_1.L$1);
                    v14_0 = ((com.yunke.repository.db.dao.NotificationMessagePendingReplyDao) v2_1.L$0);
                    kotlin.ResultKt.throwOnFailure(v1_1);
                } else {
                    if (v4_6 == 3) {
                        kotlin.ResultKt.throwOnFailure(v1_1);
                        return kotlin.Unit.INSTANCE;
                    } else {
                        if (v4_6 != 4) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        } else {
                            kotlin.ResultKt.throwOnFailure(v1_1);
                        }
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static java.util.Set upsertPending$toSet(String p7)
    {
        int v2_0 = new char[1];
        v2_0[0] = 44;
        java.util.Set v7_1 = kotlin.text.StringsKt.split$default(p7, v2_0, 0, 0, 6, 0);
        java.util.Iterator v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_1, 10));
        java.util.Set v7_2 = v7_1.iterator();
        while (v7_2.hasNext()) {
            v0_2.add(kotlin.text.StringsKt.trim(((String) v7_2.next())).toString());
        }
        java.util.Set v7_4 = new java.util.ArrayList();
        java.util.Iterator v0_4 = v0_2.iterator();
        while (v0_4.hasNext()) {
            Object v1_5 = v0_4.next();
            if (((String) v1_5).length() > 0) {
                v7_4.add(v1_5);
            }
        }
        return kotlin.collections.CollectionsKt.toSet(v7_4);
    }
}
