package com.yunke.helper.ui.newMain.aiHosting.model;
public final enum class ReplyCheckInterval extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval b;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval c;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval d;
    public static final enum com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval e;
    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval[] f;
    private final String a;

    static ReplyCheckInterval()
    {
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.b = new com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval("FIVE", 0, "5分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.c = new com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval("TEN", 1, "10分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.d = new com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval("FIFTEEN", 2, "15分钟");
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.e = new com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval("CUSTOM", 3, "自定义");
        com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.f = com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.a();
        return;
    }

    private ReplyCheckInterval(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval[] a()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval[] {com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.b, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.c, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.d, com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.e});
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval) Enum.valueOf(com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval, p1));
    }

    public static com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval[] values()
    {
        return ((com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval[]) com.yunke.helper.ui.newMain.aiHosting.model.ReplyCheckInterval.f.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
