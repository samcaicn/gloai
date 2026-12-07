package com.yunke.helper.ui.newMain.model;
public final class TaskCardUiModelKt {

    public static final String formatTaskTime(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "time");
        String v2_0 = "";
        if (p5.length() >= 16) {
            boolean v0_3;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(kotlin.text.StringsKt.substringBefore$default(p5, 84, 0, 2, 0), java.time.LocalDate.now().toString())) {
                v0_3 = "M月d日HH:mm";
                Object v5_1 = new java.text.SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", java.util.Locale.getDefault()).parse(p5);
                if (v5_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "SimpleDateFormat(\"yyyy-M….parse(time) ?: return \"\"");
                    Object v5_3 = kotlin.Result.constructor-impl(new java.text.SimpleDateFormat(v0_3, java.util.Locale.getDefault()).format(v5_1));
                } else {
                    return "";
                }
            } else {
                v0_3 = "今日HH:mm";
            }
            if (!kotlin.Result.isFailure-impl(v5_3)) {
                v2_0 = v5_3;
            }
            return ((String) v2_0);
        } else {
            return "";
        }
    }

    public static final com.yunke.common.net.entity.TaskStatPageEntity listOfSection(com.yunke.common.net.entity.TaskStatListEntity p1, com.yunke.helper.ui.newMain.model.TaskStatSection p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "section");
        int v2_2 = com.yunke.helper.ui.newMain.model.TaskCardUiModelKt$WhenMappings.a[p2.ordinal()];
        if (v2_2 == 1) {
            return p1.getPendingHandleList();
        } else {
            if (v2_2 != 2) {
                throw new kotlin.NoWhenBranchMatchedException();
            } else {
                return p1.getTodayTodoList();
            }
        }
    }

    public static final com.yunke.helper.ui.newMain.model.TaskCardUiModel toCardUiModel(com.yunke.common.net.entity.TaskStatItemEntity p17)
    {
        String v4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "e");
        java.util.Iterator v0_6 = p17.getTaskKey();
        int v2_0 = "";
        if (v0_6 != null) {
            v4 = v0_6;
        } else {
            v4 = "";
        }
        String v5;
        java.util.Iterator v0_1 = p17.getTaskName();
        if (v0_1 != null) {
            v5 = v0_1;
        } else {
            v5 = "";
        }
        String v6_1 = com.yunke.helper.ui.task.TaskDataUtils.B(com.yunke.helper.ui.task.TaskDataUtils.a, String.valueOf(p17.getType()), String.valueOf(p17.getTaskTypeQ()), 0, 0, 12, 0);
        java.util.Iterator v0_4 = p17.getEndTime();
        if (v0_4 == null) {
            v0_4 = "";
        }
        String v7_1 = com.yunke.helper.ui.newMain.model.TaskCardUiModelKt.formatTaskTime(v0_4);
        java.util.Iterator v0_5 = p17.getCreateUserRoleName();
        if (v0_5 == null) {
            v0_5 = "";
        }
        Object v1_1 = p17.getCreateUserName();
        if (v1_1 != null) {
            v2_0 = v1_1;
        }
        java.util.Iterator v0_8 = kotlin.collections.CollectionsKt.listOf(new String[] {v0_5, v2_0}));
        String v8_2 = new java.util.ArrayList();
        java.util.Iterator v0_9 = v0_8.iterator();
        while (v0_9.hasNext()) {
            Object v1_3 = v0_9.next();
            if (((String) v1_3).length() > 0) {
                v8_2.add(v1_3);
            }
        }
        return new com.yunke.helper.ui.newMain.model.TaskCardUiModel(v4, v5, v6_1, v7_1, kotlin.collections.CollectionsKt.joinToString$default(v8_2, "·", 0, 0, 0, 0, 0, 62, 0));
    }
}
