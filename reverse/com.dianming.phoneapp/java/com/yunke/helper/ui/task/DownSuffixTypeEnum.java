package com.yunke.helper.ui.task;
public final enum class DownSuffixTypeEnum extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.task.DownSuffixTypeEnum c;
    public static final enum com.yunke.helper.ui.task.DownSuffixTypeEnum d;
    public static final enum com.yunke.helper.ui.task.DownSuffixTypeEnum e;
    private static final synthetic com.yunke.helper.ui.task.DownSuffixTypeEnum[] f;
    private int a;
    private String b;

    static DownSuffixTypeEnum()
    {
        com.yunke.helper.ui.task.DownSuffixTypeEnum.c = new com.yunke.helper.ui.task.DownSuffixTypeEnum("IMAGE", 0, 2, "image");
        com.yunke.helper.ui.task.DownSuffixTypeEnum.d = new com.yunke.helper.ui.task.DownSuffixTypeEnum("VIDEO", 1, 3, "video");
        com.yunke.helper.ui.task.DownSuffixTypeEnum.e = new com.yunke.helper.ui.task.DownSuffixTypeEnum("FILE", 2, 5, "file");
        com.yunke.helper.ui.task.DownSuffixTypeEnum.f = com.yunke.helper.ui.task.DownSuffixTypeEnum.a();
        return;
    }

    private DownSuffixTypeEnum(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static synthetic com.yunke.helper.ui.task.DownSuffixTypeEnum[] a()
    {
        return new com.yunke.helper.ui.task.DownSuffixTypeEnum[] {com.yunke.helper.ui.task.DownSuffixTypeEnum.c, com.yunke.helper.ui.task.DownSuffixTypeEnum.d, com.yunke.helper.ui.task.DownSuffixTypeEnum.e});
    }

    public static com.yunke.helper.ui.task.DownSuffixTypeEnum valueOf(String p1)
    {
        return ((com.yunke.helper.ui.task.DownSuffixTypeEnum) Enum.valueOf(com.yunke.helper.ui.task.DownSuffixTypeEnum, p1));
    }

    public static com.yunke.helper.ui.task.DownSuffixTypeEnum[] values()
    {
        return ((com.yunke.helper.ui.task.DownSuffixTypeEnum[]) com.yunke.helper.ui.task.DownSuffixTypeEnum.f.clone());
    }

    public int b()
    {
        return this.a;
    }

    public String c()
    {
        return this.b;
    }

    public void d(int p1)
    {
        this.a = p1;
        return;
    }

    public void e(String p1)
    {
        this.b = p1;
        return;
    }
}
