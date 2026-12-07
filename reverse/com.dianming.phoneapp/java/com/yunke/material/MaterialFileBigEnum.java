package com.yunke.material;
public final enum class MaterialFileBigEnum extends java.lang.Enum {
    public static final com.yunke.material.MaterialFileBigEnum$Companion c;
    private static final java.util.Map d;
    public static final enum com.yunke.material.MaterialFileBigEnum e;
    public static final enum com.yunke.material.MaterialFileBigEnum f;
    public static final enum com.yunke.material.MaterialFileBigEnum g;
    public static final enum com.yunke.material.MaterialFileBigEnum h;
    public static final enum com.yunke.material.MaterialFileBigEnum i;
    public static final enum com.yunke.material.MaterialFileBigEnum j;
    public static final enum com.yunke.material.MaterialFileBigEnum k;
    public static final enum com.yunke.material.MaterialFileBigEnum l;
    public static final enum com.yunke.material.MaterialFileBigEnum m;
    private static final synthetic com.yunke.material.MaterialFileBigEnum[] n;
    private final String a;
    private final int b;

    static MaterialFileBigEnum()
    {
        int v1_0 = com.yunke.material.R$drawable.icon_doc_s;
        int v3 = 0;
        com.yunke.material.MaterialFileBigEnum.e = new com.yunke.material.MaterialFileBigEnum("DOC", 0, "doc", v1_0);
        com.yunke.material.MaterialFileBigEnum.f = new com.yunke.material.MaterialFileBigEnum("DOCX", 1, "docx", v1_0);
        com.yunke.material.MaterialFileBigEnum.g = new com.yunke.material.MaterialFileBigEnum("PDF", 2, "pdf", com.yunke.material.R$drawable.icon_pdf_s);
        int v1_2 = com.yunke.material.R$drawable.icon_ppt_s;
        com.yunke.material.MaterialFileBigEnum.h = new com.yunke.material.MaterialFileBigEnum("PPT", 3, "ppt", v1_2);
        com.yunke.material.MaterialFileBigEnum.i = new com.yunke.material.MaterialFileBigEnum("PPTX", 4, "pptx", v1_2);
        com.yunke.material.MaterialFileBigEnum.j = new com.yunke.material.MaterialFileBigEnum("ZIP", 5, "zip", com.yunke.material.R$drawable.icon_zip_s);
        com.yunke.material.MaterialFileBigEnum.k = new com.yunke.material.MaterialFileBigEnum("TXT", 6, "txt", com.yunke.material.R$drawable.icon_txt_s);
        int v1_5 = com.yunke.material.R$drawable.icon_xls;
        com.yunke.material.MaterialFileBigEnum.l = new com.yunke.material.MaterialFileBigEnum("XLS", 7, "xls", v1_5);
        com.yunke.material.MaterialFileBigEnum.m = new com.yunke.material.MaterialFileBigEnum("XLSX", 8, "xlsx", v1_5);
        com.yunke.material.MaterialFileBigEnum.n = com.yunke.material.MaterialFileBigEnum.a();
        com.yunke.material.MaterialFileBigEnum.c = new com.yunke.material.MaterialFileBigEnum$Companion(0);
        com.yunke.material.MaterialFileBigEnum[] v0_20 = com.yunke.material.MaterialFileBigEnum.values();
        java.util.LinkedHashMap v2_10 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(v0_20.length), 16));
        int v1_10 = v0_20.length;
        while (v3 < v1_10) {
            com.yunke.material.MaterialFileBigEnum v4_8 = v0_20[v3];
            v2_10.put(v4_8.a, v4_8);
            v3++;
        }
        com.yunke.material.MaterialFileBigEnum.d = v2_10;
        return;
    }

    private MaterialFileBigEnum(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.material.MaterialFileBigEnum[] a()
    {
        com.yunke.material.MaterialFileBigEnum v2 = com.yunke.material.MaterialFileBigEnum.g;
        com.yunke.material.MaterialFileBigEnum v4 = com.yunke.material.MaterialFileBigEnum.i;
        com.yunke.material.MaterialFileBigEnum v6 = com.yunke.material.MaterialFileBigEnum.k;
        return new com.yunke.material.MaterialFileBigEnum[] {com.yunke.material.MaterialFileBigEnum.e, com.yunke.material.MaterialFileBigEnum.m});
    }

    public static final synthetic java.util.Map b()
    {
        return com.yunke.material.MaterialFileBigEnum.d;
    }

    public static com.yunke.material.MaterialFileBigEnum valueOf(String p1)
    {
        return ((com.yunke.material.MaterialFileBigEnum) Enum.valueOf(com.yunke.material.MaterialFileBigEnum, p1));
    }

    public static com.yunke.material.MaterialFileBigEnum[] values()
    {
        return ((com.yunke.material.MaterialFileBigEnum[]) com.yunke.material.MaterialFileBigEnum.n.clone());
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
