package com.yunke.helper.script;
final enum class TiktokScriptSend$a extends java.lang.Enum {
    public static final enum com.yunke.helper.script.TiktokScriptSend$a b;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a c;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a d;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a e;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a f;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a g;
    public static final enum com.yunke.helper.script.TiktokScriptSend$a h;
    private static final synthetic com.yunke.helper.script.TiktokScriptSend$a[] i;
    private final String a;

    static TiktokScriptSend$a()
    {
        com.yunke.helper.script.TiktokScriptSend$a.b = new com.yunke.helper.script.TiktokScriptSend$a("NO_PERMISSION", 0, "账号无推广权限");
        com.yunke.helper.script.TiktokScriptSend$a.c = new com.yunke.helper.script.TiktokScriptSend$a("NO_PERMISSION_STILL_ON_PAGE", 1, "账号无推广权限");
        com.yunke.helper.script.TiktokScriptSend$a.d = new com.yunke.helper.script.TiktokScriptSend$a("SEARCH_NO_RESULT", 2, "搜索无结果");
        com.yunke.helper.script.TiktokScriptSend$a.e = new com.yunke.helper.script.TiktokScriptSend$a("TITLE_MISMATCH", 3, "推广标题不匹配");
        com.yunke.helper.script.TiktokScriptSend$a.f = new com.yunke.helper.script.TiktokScriptSend$a("ADD_FAILED", 4, "推广添加失败");
        com.yunke.helper.script.TiktokScriptSend$a.g = new com.yunke.helper.script.TiktokScriptSend$a("TASK_ERROR", 5, "任务执行异常");
        com.yunke.helper.script.TiktokScriptSend$a.h = new com.yunke.helper.script.TiktokScriptSend$a("INTERRUPT", 6, "主动中断");
        com.yunke.helper.script.TiktokScriptSend$a.i = com.yunke.helper.script.TiktokScriptSend$a.a();
        return;
    }

    private TiktokScriptSend$a(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.script.TiktokScriptSend$a[] a()
    {
        com.yunke.helper.script.TiktokScriptSend$a v2 = com.yunke.helper.script.TiktokScriptSend$a.d;
        com.yunke.helper.script.TiktokScriptSend$a v4 = com.yunke.helper.script.TiktokScriptSend$a.f;
        return new com.yunke.helper.script.TiktokScriptSend$a[] {com.yunke.helper.script.TiktokScriptSend$a.b, com.yunke.helper.script.TiktokScriptSend$a.h});
    }

    public static com.yunke.helper.script.TiktokScriptSend$a valueOf(String p1)
    {
        return ((com.yunke.helper.script.TiktokScriptSend$a) Enum.valueOf(com.yunke.helper.script.TiktokScriptSend$a, p1));
    }

    public static com.yunke.helper.script.TiktokScriptSend$a[] values()
    {
        return ((com.yunke.helper.script.TiktokScriptSend$a[]) com.yunke.helper.script.TiktokScriptSend$a.i.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
