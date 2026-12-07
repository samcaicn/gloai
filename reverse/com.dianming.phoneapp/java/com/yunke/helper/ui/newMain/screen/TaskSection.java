package com.yunke.helper.ui.newMain.screen;
public final enum class TaskSection extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.screen.TaskSection a;
    public static final enum com.yunke.helper.ui.newMain.screen.TaskSection b;
    public static final enum com.yunke.helper.ui.newMain.screen.TaskSection c;
    private static final synthetic com.yunke.helper.ui.newMain.screen.TaskSection[] d;

    static TaskSection()
    {
        com.yunke.helper.ui.newMain.screen.TaskSection.a = new com.yunke.helper.ui.newMain.screen.TaskSection("PENDING", 0);
        com.yunke.helper.ui.newMain.screen.TaskSection.b = new com.yunke.helper.ui.newMain.screen.TaskSection("TODO", 1);
        com.yunke.helper.ui.newMain.screen.TaskSection.c = new com.yunke.helper.ui.newMain.screen.TaskSection("DONE", 2);
        com.yunke.helper.ui.newMain.screen.TaskSection.d = com.yunke.helper.ui.newMain.screen.TaskSection.a();
        return;
    }

    private TaskSection(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.screen.TaskSection[] a()
    {
        return new com.yunke.helper.ui.newMain.screen.TaskSection[] {com.yunke.helper.ui.newMain.screen.TaskSection.a, com.yunke.helper.ui.newMain.screen.TaskSection.b, com.yunke.helper.ui.newMain.screen.TaskSection.c});
    }

    public static com.yunke.helper.ui.newMain.screen.TaskSection valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.screen.TaskSection) Enum.valueOf(com.yunke.helper.ui.newMain.screen.TaskSection, p1));
    }

    public static com.yunke.helper.ui.newMain.screen.TaskSection[] values()
    {
        return ((com.yunke.helper.ui.newMain.screen.TaskSection[]) com.yunke.helper.ui.newMain.screen.TaskSection.d.clone());
    }
}
