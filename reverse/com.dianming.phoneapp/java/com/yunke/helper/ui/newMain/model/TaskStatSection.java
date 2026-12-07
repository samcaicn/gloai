package com.yunke.helper.ui.newMain.model;
public final enum class TaskStatSection extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.model.TaskStatSection e;
    public static final enum com.yunke.helper.ui.newMain.model.TaskStatSection f;
    private static final synthetic com.yunke.helper.ui.newMain.model.TaskStatSection[] g;
    private final int a;
    private final String b;
    private final String c;
    private final boolean d;

    static TaskStatSection()
    {
        com.yunke.helper.ui.newMain.model.TaskStatSection.e = new com.yunke.helper.ui.newMain.model.TaskStatSection("PENDING", 0, 2, "需处理任务", "执行异常", 1);
        com.yunke.helper.ui.newMain.model.TaskStatSection.f = new com.yunke.helper.ui.newMain.model.TaskStatSection("TODO", 1, 3, "待办任务", "待执行", 0);
        com.yunke.helper.ui.newMain.model.TaskStatSection.g = com.yunke.helper.ui.newMain.model.TaskStatSection.a();
        return;
    }

    private TaskStatSection(String p1, int p2, int p3, String p4, String p5, boolean p6)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.model.TaskStatSection[] a()
    {
        return new com.yunke.helper.ui.newMain.model.TaskStatSection[] {com.yunke.helper.ui.newMain.model.TaskStatSection.e, com.yunke.helper.ui.newMain.model.TaskStatSection.f});
    }

    public static com.yunke.helper.ui.newMain.model.TaskStatSection valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.model.TaskStatSection) Enum.valueOf(com.yunke.helper.ui.newMain.model.TaskStatSection, p1));
    }

    public static com.yunke.helper.ui.newMain.model.TaskStatSection[] values()
    {
        return ((com.yunke.helper.ui.newMain.model.TaskStatSection[]) com.yunke.helper.ui.newMain.model.TaskStatSection.g.clone());
    }

    public final int b()
    {
        return this.a;
    }

    public final boolean c()
    {
        return this.d;
    }

    public final String d()
    {
        return this.c;
    }

    public final String e()
    {
        return this.b;
    }
}
