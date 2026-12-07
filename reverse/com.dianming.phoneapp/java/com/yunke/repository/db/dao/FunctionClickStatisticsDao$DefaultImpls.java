package com.yunke.repository.db.dao;
public final class FunctionClickStatisticsDao$DefaultImpls {

    public static synthetic Object incrementCancelCount$default(com.yunke.repository.db.dao.FunctionClickStatisticsDao p7, int p8, String p9, long p10, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementCancelCount");
        } else {
            if ((p14 & 4) != 0) {
                p10 = System.currentTimeMillis();
            }
            return p7.incrementCancelCount(p8, p9, p10, p12, p13);
        }
    }

    public static Object incrementClickCount(com.yunke.repository.db.dao.FunctionClickStatisticsDao p25, int p26, String p27, long p28, String p30, kotlin.coroutines.Continuation p31)
    {
        com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1 v2_1;
        if (!(p31 instanceof com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1)) {
            v2_1 = new com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1(p31);
        } else {
            v2_1 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1) p31);
            Object v3_2 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1) p31).label;
            if ((v3_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.repository.db.dao.FunctionClickStatisticsDao$incrementClickCount$1) p31).label = (v3_2 - -2147483648);
            }
        }
        long v6_1;
        int v12;
        String v13;
        String v14;
        int v9_0;
        Number v1_1 = v2_1.result;
        Object v3_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v4_0 = v2_1.label;
        if (v4_0 == null) {
            kotlin.ResultKt.throwOnFailure(v1_1);
            v12 = p26;
            v14 = p27;
            v13 = p30;
            long v10_1 = new com.yunke.repository.db.table.FunctionClickStatisticsModel(0, p26, p30, p27, 1, 0, 0, 0, p28, p28, 225, 0);
            v2_1.L$0 = p25;
            v2_1.L$1 = p27;
            v2_1.L$2 = p30;
            v2_1.I$0 = p26;
            v2_1.J$0 = p28;
            v2_1.label = 1;
            v1_1 = p25.insertIfAbsent(v10_1, v2_1);
            if (v1_1 != v3_1) {
                v9_0 = p25;
                v6_1 = p28;
                if (((Number) v1_1).longValue() != -1) {
                    return kotlin.Unit.INSTANCE;
                } else {
                    v2_1.L$0 = 0;
                    v2_1.L$1 = 0;
                    v2_1.L$2 = 0;
                    v2_1.label = 2;
                    if (v9_0.incrementClickCountUpdate(v12, v14, v6_1, v13, v2_1) == v3_1) {
                        return v3_1;
                    }
                }
            }
        } else {
            if (v4_0 == 1) {
                v6_1 = v2_1.J$0;
                kotlin.Unit v0_1 = v2_1.I$0;
                String v4_2 = ((String) v2_1.L$2);
                String v8_1 = ((String) v2_1.L$1);
                v9_0 = ((com.yunke.repository.db.dao.FunctionClickStatisticsDao) v2_1.L$0);
                kotlin.ResultKt.throwOnFailure(v1_1);
                v12 = v0_1;
                v13 = v4_2;
                v14 = v8_1;
            } else {
                if (v4_0 != 2) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v1_1);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic Object incrementClickCount$default(com.yunke.repository.db.dao.FunctionClickStatisticsDao p7, int p8, String p9, long p10, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementClickCount");
        } else {
            if ((p14 & 4) != 0) {
                p10 = System.currentTimeMillis();
            }
            return p7.incrementClickCount(p8, p9, p10, p12, p13);
        }
    }

    public static synthetic Object incrementClickCountUpdate$default(com.yunke.repository.db.dao.FunctionClickStatisticsDao p7, int p8, String p9, long p10, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementClickCountUpdate");
        } else {
            if ((p14 & 4) != 0) {
                p10 = System.currentTimeMillis();
            }
            return p7.incrementClickCountUpdate(p8, p9, p10, p12, p13);
        }
    }

    public static synthetic Object incrementErrorCount$default(com.yunke.repository.db.dao.FunctionClickStatisticsDao p7, int p8, String p9, long p10, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementErrorCount");
        } else {
            if ((p14 & 4) != 0) {
                p10 = System.currentTimeMillis();
            }
            return p7.incrementErrorCount(p8, p9, p10, p12, p13);
        }
    }

    public static synthetic Object incrementSuccessCount$default(com.yunke.repository.db.dao.FunctionClickStatisticsDao p7, int p8, String p9, long p10, String p12, kotlin.coroutines.Continuation p13, int p14, Object p15)
    {
        if (p15 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementSuccessCount");
        } else {
            if ((p14 & 4) != 0) {
                p10 = System.currentTimeMillis();
            }
            return p7.incrementSuccessCount(p8, p9, p10, p12, p13);
        }
    }
}
