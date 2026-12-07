package com.yunke.helper.ui.wxWindows;
public final enum class FileBigEnum extends java.lang.Enum {
    public static final com.yunke.helper.ui.wxWindows.FileBigEnum$Companion c;
    private static final java.util.Map d;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum e;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum f;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum g;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum h;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum i;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum j;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum k;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum l;
    public static final enum com.yunke.helper.ui.wxWindows.FileBigEnum m;
    private static final synthetic com.yunke.helper.ui.wxWindows.FileBigEnum[] n;
    private final String a;
    private final int b;

    static FileBigEnum()
    {
        int v2 = 0;
        com.yunke.helper.ui.wxWindows.FileBigEnum.e = new com.yunke.helper.ui.wxWindows.FileBigEnum("DOC", 0, "doc", 2131232198);
        com.yunke.helper.ui.wxWindows.FileBigEnum.f = new com.yunke.helper.ui.wxWindows.FileBigEnum("DOCX", 1, "docx", 2131232198);
        com.yunke.helper.ui.wxWindows.FileBigEnum.g = new com.yunke.helper.ui.wxWindows.FileBigEnum("PDF", 2, "pdf", 2131232200);
        com.yunke.helper.ui.wxWindows.FileBigEnum.h = new com.yunke.helper.ui.wxWindows.FileBigEnum("PPT", 3, "ppt", 2131232201);
        com.yunke.helper.ui.wxWindows.FileBigEnum.i = new com.yunke.helper.ui.wxWindows.FileBigEnum("PPTX", 4, "pptx", 2131232201);
        com.yunke.helper.ui.wxWindows.FileBigEnum.j = new com.yunke.helper.ui.wxWindows.FileBigEnum("ZIP", 5, "zip", 2131232204);
        com.yunke.helper.ui.wxWindows.FileBigEnum.k = new com.yunke.helper.ui.wxWindows.FileBigEnum("TXT", 6, "txt", 2131232202);
        com.yunke.helper.ui.wxWindows.FileBigEnum.l = new com.yunke.helper.ui.wxWindows.FileBigEnum("XLS", 7, "xls", 2131232197);
        com.yunke.helper.ui.wxWindows.FileBigEnum.m = new com.yunke.helper.ui.wxWindows.FileBigEnum("XLSX", 8, "xlsx", 2131232197);
        com.yunke.helper.ui.wxWindows.FileBigEnum.n = com.yunke.helper.ui.wxWindows.FileBigEnum.a();
        com.yunke.helper.ui.wxWindows.FileBigEnum.c = new com.yunke.helper.ui.wxWindows.FileBigEnum$Companion(0);
        com.yunke.helper.ui.wxWindows.FileBigEnum[] v0_20 = com.yunke.helper.ui.wxWindows.FileBigEnum.values();
        java.util.LinkedHashMap v3_10 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(v0_20.length), 16));
        int v1_12 = v0_20.length;
        while (v2 < v1_12) {
            com.yunke.helper.ui.wxWindows.FileBigEnum v4_8 = v0_20[v2];
            v3_10.put(v4_8.a, v4_8);
            v2++;
        }
        com.yunke.helper.ui.wxWindows.FileBigEnum.d = v3_10;
        return;
    }

    private FileBigEnum(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.helper.ui.wxWindows.FileBigEnum[] a()
    {
        com.yunke.helper.ui.wxWindows.FileBigEnum v2 = com.yunke.helper.ui.wxWindows.FileBigEnum.g;
        com.yunke.helper.ui.wxWindows.FileBigEnum v4 = com.yunke.helper.ui.wxWindows.FileBigEnum.i;
        com.yunke.helper.ui.wxWindows.FileBigEnum v6 = com.yunke.helper.ui.wxWindows.FileBigEnum.k;
        return new com.yunke.helper.ui.wxWindows.FileBigEnum[] {com.yunke.helper.ui.wxWindows.FileBigEnum.e, com.yunke.helper.ui.wxWindows.FileBigEnum.m});
    }

    public static final synthetic java.util.Map b()
    {
        return com.yunke.helper.ui.wxWindows.FileBigEnum.d;
    }

    public static com.yunke.helper.ui.wxWindows.FileBigEnum valueOf(String p1)
    {
        return ((com.yunke.helper.ui.wxWindows.FileBigEnum) Enum.valueOf(com.yunke.helper.ui.wxWindows.FileBigEnum, p1));
    }

    public static com.yunke.helper.ui.wxWindows.FileBigEnum[] values()
    {
        return ((com.yunke.helper.ui.wxWindows.FileBigEnum[]) com.yunke.helper.ui.wxWindows.FileBigEnum.n.clone());
    }

    public final String c()
    {
        return this.a;
    }

    public final int d()
    {
        return this.b;
    }
}
