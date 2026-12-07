package com.yunke.helper.ui.newMain.model;
public final enum class TimelineStatus extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus b;
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus c;
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus d;
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus e;
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus f;
    public static final enum com.yunke.helper.ui.newMain.model.TimelineStatus g;
    private static final synthetic com.yunke.helper.ui.newMain.model.TimelineStatus[] h;
    private final String a;

    static TimelineStatus()
    {
        com.yunke.helper.ui.newMain.model.TimelineStatus.b = new com.yunke.helper.ui.newMain.model.TimelineStatus("IN_PROGRESS", 0, "进行中");
        com.yunke.helper.ui.newMain.model.TimelineStatus.c = new com.yunke.helper.ui.newMain.model.TimelineStatus("COMPLETED", 1, "已完成");
        com.yunke.helper.ui.newMain.model.TimelineStatus.d = new com.yunke.helper.ui.newMain.model.TimelineStatus("FAILED", 2, "任务中断");
        com.yunke.helper.ui.newMain.model.TimelineStatus.e = new com.yunke.helper.ui.newMain.model.TimelineStatus("EXPIRED", 3, "已过期");
        com.yunke.helper.ui.newMain.model.TimelineStatus.f = new com.yunke.helper.ui.newMain.model.TimelineStatus("NOT_STARTED", 4, "未开始");
        com.yunke.helper.ui.newMain.model.TimelineStatus.g = new com.yunke.helper.ui.newMain.model.TimelineStatus("NOT_EXECUTED", 5, "未执行");
        com.yunke.helper.ui.newMain.model.TimelineStatus.h = com.yunke.helper.ui.newMain.model.TimelineStatus.a();
        return;
    }

    private TimelineStatus(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.TimelineStatus[] a()
    {
        com.yunke.helper.ui.newMain.model.TimelineStatus v2 = com.yunke.helper.ui.newMain.model.TimelineStatus.d;
        com.yunke.helper.ui.newMain.model.TimelineStatus v4 = com.yunke.helper.ui.newMain.model.TimelineStatus.f;
        return new com.yunke.helper.ui.newMain.model.TimelineStatus[] {com.yunke.helper.ui.newMain.model.TimelineStatus.b, com.yunke.helper.ui.newMain.model.TimelineStatus.g});
    }

    public static com.yunke.helper.ui.newMain.model.TimelineStatus valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.TimelineStatus) Enum.valueOf(com.yunke.helper.ui.newMain.model.TimelineStatus, p1));
    }

    public static com.yunke.helper.ui.newMain.model.TimelineStatus[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.TimelineStatus[]) com.yunke.helper.ui.newMain.model.TimelineStatus.h.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
