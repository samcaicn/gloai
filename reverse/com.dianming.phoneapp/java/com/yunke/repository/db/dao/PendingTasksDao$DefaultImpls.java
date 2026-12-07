package com.yunke.repository.db.dao;
public final class PendingTasksDao$DefaultImpls {

    public static synthetic java.util.List getFailureTaskByUserId$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, java.util.List p9, String p10, java.util.Date p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFailureTaskByUserId");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 8) != 0) {
                p10 = "4";
            }
            return p6.getFailureTaskByUserId(p7, p8, p9, p10, p11);
        }
    }

    public static synthetic java.util.List getFailureTaskByUserIdAll$default(com.yunke.repository.db.dao.PendingTasksDao p0, String p1, Integer p2, String p3, java.util.Date p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFailureTaskByUserIdAll");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            if ((p5 & 4) != 0) {
                p3 = "4";
            }
            return p0.getFailureTaskByUserIdAll(p1, p2, p3, p4);
        }
    }

    public static java.util.List getFailureTaskByUserIdAllOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, String p16, java.util.Date p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, 0, p16, p17, v1.buildTaskTypeOrderCase(p18), 0, 1, 0, 256, 0));
    }

    public static synthetic java.util.List getFailureTaskByUserIdAllOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, String p9, java.util.Date p10, java.util.List p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFailureTaskByUserIdAllOrdered");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 4) != 0) {
                p9 = "4";
            }
            if ((p12 & 16) != 0) {
                p11 = 0;
            }
            return p6.getFailureTaskByUserIdAllOrdered(p7, p8, p9, p10, p11);
        }
    }

    public static java.util.List getFailureTaskByUserIdOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, java.util.List p16, String p17, java.util.Date p18, java.util.List p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, p16, p17, p18, v1.buildTaskTypeOrderCase(p19), 0, 1, 0, 256, 0));
    }

    public static synthetic java.util.List getFailureTaskByUserIdOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p7, String p8, Integer p9, java.util.List p10, String p11, java.util.Date p12, java.util.List p13, int p14, Object p15)
    {
        if (p15 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getFailureTaskByUserIdOrdered");
        } else {
            if ((p14 & 2) != 0) {
                p9 = Integer.valueOf(1);
            }
            if ((p14 & 8) != 0) {
                p11 = "4";
            }
            if ((p14 & 32) != 0) {
                p13 = 0;
            }
            return p7.getFailureTaskByUserIdOrdered(p8, p9, p10, p11, p12, p13);
        }
    }

    public static synthetic java.util.List getTaskTaskType$default(com.yunke.repository.db.dao.PendingTasksDao p0, String p1, java.util.List p2, Integer p3, int p4, Object p5)
    {
        if (p5 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTaskTaskType");
        } else {
            if ((p4 & 4) != 0) {
                p3 = Integer.valueOf(1);
            }
            return p0.getTaskTaskType(p1, p2, p3);
        }
    }

    public static synthetic java.util.List getTopPriorityTaskByUserId$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, java.util.List p9, String p10, java.util.Date p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserId");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 8) != 0) {
                p10 = "4";
            }
            return p6.getTopPriorityTaskByUserId(p7, p8, p9, p10, p11);
        }
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAll$default(com.yunke.repository.db.dao.PendingTasksDao p0, String p1, Integer p2, String p3, java.util.Date p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAll");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            if ((p5 & 4) != 0) {
                p3 = "4";
            }
            return p0.getTopPriorityTaskByUserIdAll(p1, p2, p3, p4);
        }
    }

    public static java.util.List getTopPriorityTaskByUserIdAllOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, String p16, java.util.Date p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, 0, p16, p17, v1.buildTaskTypeOrderCase(p18), 0, 0, 0, 448, 0));
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAllOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, String p9, java.util.Date p10, java.util.List p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAllOrdered");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 4) != 0) {
                p9 = "4";
            }
            if ((p12 & 16) != 0) {
                p11 = 0;
            }
            return p6.getTopPriorityTaskByUserIdAllOrdered(p7, p8, p9, p10, p11);
        }
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskName$default(com.yunke.repository.db.dao.PendingTasksDao p0, String p1, Integer p2, String p3, java.util.Date p4, int p5, Object p6)
    {
        if (p6 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAllRmEmptyTaskName");
        } else {
            if ((p5 & 2) != 0) {
                p2 = Integer.valueOf(1);
            }
            if ((p5 & 4) != 0) {
                p3 = "4";
            }
            return p0.getTopPriorityTaskByUserIdAllRmEmptyTaskName(p1, p2, p3, p4);
        }
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFind$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, java.util.List p9, String p10, java.util.Date p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFind");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 8) != 0) {
                p10 = "4";
            }
            return p6.getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFind(p7, p8, p9, p10, p11);
        }
    }

    public static java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, java.util.List p16, String p17, java.util.Date p18, java.util.List p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, p16, p17, p18, v1.buildTaskTypeOrderCase(p19), 0, 0, 1, 192, 0));
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p7, String p8, Integer p9, java.util.List p10, String p11, java.util.Date p12, java.util.List p13, int p14, Object p15)
    {
        if (p15 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered");
        } else {
            if ((p14 & 2) != 0) {
                p9 = Integer.valueOf(1);
            }
            if ((p14 & 8) != 0) {
                p11 = "4";
            }
            if ((p14 & 32) != 0) {
                p13 = 0;
            }
            return p7.getTopPriorityTaskByUserIdAllRmEmptyTaskNameHasFindOrdered(p8, p9, p10, p11, p12, p13);
        }
    }

    public static java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, String p16, java.util.Date p17, java.util.List p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, 0, p16, p17, v1.buildTaskTypeOrderCase(p18), 0, 0, 1, 192, 0));
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p6, String p7, Integer p8, String p9, java.util.Date p10, java.util.List p11, int p12, Object p13)
    {
        if (p13 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered");
        } else {
            if ((p12 & 2) != 0) {
                p8 = Integer.valueOf(1);
            }
            if ((p12 & 4) != 0) {
                p9 = "4";
            }
            if ((p12 & 16) != 0) {
                p11 = 0;
            }
            return p6.getTopPriorityTaskByUserIdAllRmEmptyTaskNameOrdered(p7, p8, p9, p10, p11);
        }
    }

    public static java.util.List getTopPriorityTaskByUserIdOrdered(com.yunke.repository.db.dao.PendingTasksDao p13, String p14, Integer p15, java.util.List p16, String p17, java.util.Date p18, java.util.List p19)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "superiorLimitTime");
        com.yunke.repository.db.dao.PendingTasksDao$Companion v1 = com.yunke.repository.db.dao.PendingTasksDao.Companion;
        return p13.queryPendingTasksWithCustomOrder(com.yunke.repository.db.dao.PendingTasksDao$Companion.buildCustomOrderQuery$default(v1, p14, p15, p16, p17, p18, v1.buildTaskTypeOrderCase(p19), 0, 0, 0, 448, 0));
    }

    public static synthetic java.util.List getTopPriorityTaskByUserIdOrdered$default(com.yunke.repository.db.dao.PendingTasksDao p7, String p8, Integer p9, java.util.List p10, String p11, java.util.Date p12, java.util.List p13, int p14, Object p15)
    {
        if (p15 != 0) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTopPriorityTaskByUserIdOrdered");
        } else {
            if ((p14 & 2) != 0) {
                p9 = Integer.valueOf(1);
            }
            if ((p14 & 8) != 0) {
                p11 = "4";
            }
            if ((p14 & 32) != 0) {
                p13 = 0;
            }
            return p7.getTopPriorityTaskByUserIdOrdered(p8, p9, p10, p11, p12, p13);
        }
    }
}
