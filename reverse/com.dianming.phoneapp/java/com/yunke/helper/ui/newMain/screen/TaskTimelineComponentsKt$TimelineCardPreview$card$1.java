package com.yunke.helper.ui.newMain.screen;
final class TaskTimelineComponentsKt$TimelineCardPreview$card$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$card$1 a;

    static TaskTimelineComponentsKt$TimelineCardPreview$card$1()
    {
        com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$card$1.a = new com.yunke.helper.ui.newMain.screen.TaskTimelineComponentsKt$TimelineCardPreview$card$1();
        return;
    }

    TaskTimelineComponentsKt$TimelineCardPreview$card$1()
    {
        super(1);
        return;
    }

    public final com.yunke.helper.ui.newMain.model.TimelineCardUiModel a(com.yunke.helper.ui.newMain.model.TimelineStatus p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "status");
        String v0_1 = p9.name();
        String v2_2 = new StringBuilder();
        v2_2.append("key_");
        v2_2.append(v0_1);
        return new com.yunke.helper.ui.newMain.model.TimelineCardUiModel(v2_2.toString(), "七夕客户关怀", "素材快捷群发", "09:00", "个人创建", p9);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.helper.ui.newMain.model.TimelineStatus) p1));
    }
}
