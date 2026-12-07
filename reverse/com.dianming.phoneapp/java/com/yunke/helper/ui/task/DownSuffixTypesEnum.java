package com.yunke.helper.ui.task;
public final enum class DownSuffixTypesEnum extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.task.DownSuffixTypesEnum b;
    public static final enum com.yunke.helper.ui.task.DownSuffixTypesEnum c;
    public static final enum com.yunke.helper.ui.task.DownSuffixTypesEnum d;
    private static final synthetic com.yunke.helper.ui.task.DownSuffixTypesEnum[] e;
    private final String a;

    static DownSuffixTypesEnum()
    {
        com.yunke.helper.ui.task.DownSuffixTypesEnum.b = new com.yunke.helper.ui.task.DownSuffixTypesEnum("IMAGE", 0, "image");
        com.yunke.helper.ui.task.DownSuffixTypesEnum.c = new com.yunke.helper.ui.task.DownSuffixTypesEnum("VIDEO", 1, "video");
        com.yunke.helper.ui.task.DownSuffixTypesEnum.d = new com.yunke.helper.ui.task.DownSuffixTypesEnum("FILE", 2, "file");
        com.yunke.helper.ui.task.DownSuffixTypesEnum.e = com.yunke.helper.ui.task.DownSuffixTypesEnum.a();
        return;
    }

    private DownSuffixTypesEnum(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.task.DownSuffixTypesEnum[] a()
    {
        return new com.yunke.helper.ui.task.DownSuffixTypesEnum[] {com.yunke.helper.ui.task.DownSuffixTypesEnum.b, com.yunke.helper.ui.task.DownSuffixTypesEnum.c, com.yunke.helper.ui.task.DownSuffixTypesEnum.d});
    }

    public static com.yunke.helper.ui.task.DownSuffixTypesEnum valueOf(String p1)
    {
        return ((com.yunke.helper.ui.task.DownSuffixTypesEnum) Enum.valueOf(com.yunke.helper.ui.task.DownSuffixTypesEnum, p1));
    }

    public static com.yunke.helper.ui.task.DownSuffixTypesEnum[] values()
    {
        return ((com.yunke.helper.ui.task.DownSuffixTypesEnum[]) com.yunke.helper.ui.task.DownSuffixTypesEnum.e.clone());
    }

    public final String b()
    {
        return this.a;
    }
}
