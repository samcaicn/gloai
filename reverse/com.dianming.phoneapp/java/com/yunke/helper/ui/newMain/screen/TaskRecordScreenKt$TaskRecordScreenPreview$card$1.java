package com.yunke.helper.ui.newMain.screen;
final class TaskRecordScreenKt$TaskRecordScreenPreview$card$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreenPreview$card$1 a;

    static TaskRecordScreenKt$TaskRecordScreenPreview$card$1()
    {
        com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreenPreview$card$1.a = new com.yunke.helper.ui.newMain.screen.TaskRecordScreenKt$TaskRecordScreenPreview$card$1();
        return;
    }

    TaskRecordScreenKt$TaskRecordScreenPreview$card$1()
    {
        super(1);
        return;
    }

    public final com.yunke.helper.ui.newMain.model.TaskCardUiModel a(int p7)
    {
        String v1_1 = new StringBuilder();
        v1_1.append("key_");
        v1_1.append(p7);
        return new com.yunke.helper.ui.newMain.model.TaskCardUiModel(v1_1.toString(), "七夕客户关怀", "素材快捷群发", "今日09:00", "李经理");
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((Number) p1).intValue());
    }
}
