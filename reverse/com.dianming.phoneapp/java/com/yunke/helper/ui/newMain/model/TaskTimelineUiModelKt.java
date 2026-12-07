package com.yunke.helper.ui.newMain.model;
public final class TaskTimelineUiModelKt {

    public static final String formatTimelineTime(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "time");
        String v2_0 = "";
        if (p4.length() >= 16) {
            boolean v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p4);
            if (!v0_2) {
                v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(p4);
            }
            if (v0_2) {
                Object v4_4 = kotlin.Result.constructor-impl(new java.text.SimpleDateFormat("HH:mm", java.util.Locale.getDefault()).format(v0_2));
                if (!kotlin.Result.isFailure-impl(v4_4)) {
                    v2_0 = v4_4;
                }
                return ((String) v2_0);
            } else {
                return "";
            }
        } else {
            return "";
        }
    }

    private static final boolean isTimelineStarted(String p5)
    {
        try {
            int v5_4;
            long v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(p5);
        } catch (int v5_2) {
            v5_4 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2));
            if (kotlin.Result.isFailure-impl(v5_4)) {
                v5_4 = Boolean.TRUE;
            }
            return ((Boolean) v5_4).booleanValue();
        }
        if (v0_2 == 0) {
            v0_2 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(p5);
        }
        int v5_1 = 1;
        if (v0_2 != 0) {
            if (System.currentTimeMillis() < v0_2.getTime()) {
                v5_1 = 0;
            } else {
            }
        } else {
        }
        v5_4 = kotlin.Result.constructor-impl(Boolean.valueOf(v5_1));
    }

    public static final com.yunke.helper.ui.newMain.model.TimelineStatus resolveTimelineStatus(String p3, String p4, String p5)
    {
        com.yunke.helper.ui.newMain.model.TimelineStatus v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "startTime");
        int v1 = 1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "6")) {
            v3_1 = kotlin.jvm.internal.Intrinsics.areEqual(p3, "3");
        } else {
            v3_1 = 1;
        }
        if (v3_1 == null) {
            if (p4 != null) {
                com.yunke.helper.ui.newMain.model.TimelineStatus v3_2 = p4.hashCode();
                if (v3_2 == 1444) {
                    if (p4.equals("-1")) {
                        return com.yunke.helper.ui.newMain.model.TimelineStatus.d;
                    }
                } else {
                    switch (v3_2) {
                        case 49:
                            if (p4.equals("1")) {
                                if (p5.length() <= 0) {
                                    v1 = 0;
                                }
                                if ((v1 == 0) || (com.yunke.helper.ui.newMain.model.TaskTimelineUiModelKt.isTimelineStarted(p5))) {
                                    return com.yunke.helper.ui.newMain.model.TimelineStatus.g;
                                } else {
                                    return com.yunke.helper.ui.newMain.model.TimelineStatus.f;
                                }
                            }
                        case 50:
                            if (p4.equals("2")) {
                                return com.yunke.helper.ui.newMain.model.TimelineStatus.b;
                            }
                        case 51:
                            if (p4.equals("3")) {
                                return com.yunke.helper.ui.newMain.model.TimelineStatus.c;
                            }
                        default:
                    }
                }
            }
            return com.yunke.helper.ui.newMain.model.TimelineStatus.g;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "3")) {
                return com.yunke.helper.ui.newMain.model.TimelineStatus.e;
            } else {
                return com.yunke.helper.ui.newMain.model.TimelineStatus.c;
            }
        }
    }

    public static final com.yunke.helper.ui.newMain.model.TimelineCardUiModel toTimelineUiModel(com.yunke.common.net.entity.TaskEntity p15)
    {
        String v3;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "e");
        String v0_3 = p15.getTaskKey();
        String v1 = "";
        if (v0_3 != null) {
            v3 = v0_3;
        } else {
            v3 = "";
        }
        String v4;
        String v0_11 = p15.getTaskName();
        if (v0_11 != null) {
            v4 = v0_11;
        } else {
            v4 = "";
        }
        String v6_0;
        String v0_1 = p15.getTaskType();
        if (v0_1 != null) {
            v6_0 = v0_1;
        } else {
            v6_0 = "";
        }
        String v7_0;
        String v0_2 = p15.getTaskTypeQ();
        if (v0_2 != null) {
            v7_0 = v0_2;
        } else {
            v7_0 = "";
        }
        String v5_1 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, v6_0, v7_0, 0, 0, 12, 0);
        String v0_4 = p15.getCreateUserRoleName();
        if (v0_4 == null) {
            v0_4 = "";
        }
        com.yunke.helper.ui.newMain.model.TimelineCardUiModel v2_0 = p15.getCreateUserName();
        if (v2_0 == null) {
            v2_0 = "";
        }
        String v0_6 = kotlin.collections.CollectionsKt.listOf(new String[] {v0_4, v2_0}));
        String v6_2 = new java.util.ArrayList();
        String v0_7 = v0_6.iterator();
        while (v0_7.hasNext()) {
            com.yunke.helper.ui.newMain.model.TimelineCardUiModel v2_6 = v0_7.next();
            if (((String) v2_6).length() > 0) {
                v6_2.add(v2_6);
            }
        }
        String v0_8 = kotlin.collections.CollectionsKt.joinToString$default(v6_2, "·", 0, 0, 0, 0, 0, 62, 0);
        if (v0_8.length() == 0) {
            v0_8 = "个人创建";
        }
        String v7_2 = v0_8;
        String v0_9 = p15.getStartTime();
        if (v0_9 == null) {
            v0_9 = "";
        }
        String v6_3 = com.yunke.helper.ui.newMain.model.TaskTimelineUiModelKt.formatTimelineTime(v0_9);
        String v0_10 = p15.getTaskStatus();
        com.yunke.helper.ui.newMain.model.TimelineCardUiModel v2_3 = p15.getDoStatus();
        String v15_1 = p15.getStartTime();
        if (v15_1 != null) {
            v1 = v15_1;
        }
        return new com.yunke.helper.ui.newMain.model.TimelineCardUiModel(v3, v4, v5_1, v6_3, v7_2, com.yunke.helper.ui.newMain.model.TaskTimelineUiModelKt.resolveTimelineStatus(v0_10, v2_3, v1));
    }
}
