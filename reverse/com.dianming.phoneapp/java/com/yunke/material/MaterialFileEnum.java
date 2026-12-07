package com.yunke.material;
public final enum class MaterialFileEnum extends java.lang.Enum {
    public static final com.yunke.material.MaterialFileEnum$Companion c;
    private static final java.util.Map d;
    public static final enum com.yunke.material.MaterialFileEnum e;
    public static final enum com.yunke.material.MaterialFileEnum f;
    public static final enum com.yunke.material.MaterialFileEnum g;
    public static final enum com.yunke.material.MaterialFileEnum h;
    public static final enum com.yunke.material.MaterialFileEnum i;
    public static final enum com.yunke.material.MaterialFileEnum j;
    public static final enum com.yunke.material.MaterialFileEnum k;
    public static final enum com.yunke.material.MaterialFileEnum l;
    public static final enum com.yunke.material.MaterialFileEnum m;
    public static final enum com.yunke.material.MaterialFileEnum n;
    public static final enum com.yunke.material.MaterialFileEnum o;
    public static final enum com.yunke.material.MaterialFileEnum p;
    public static final enum com.yunke.material.MaterialFileEnum q;
    public static final enum com.yunke.material.MaterialFileEnum r;
    private static final synthetic com.yunke.material.MaterialFileEnum[] s;
    private final String a;
    private final int b;

    static MaterialFileEnum()
    {
        int v1_0 = com.yunke.material.R$drawable.icon_doc;
        int v3 = 0;
        com.yunke.material.MaterialFileEnum.e = new com.yunke.material.MaterialFileEnum("DOC", 0, "doc", v1_0);
        com.yunke.material.MaterialFileEnum.f = new com.yunke.material.MaterialFileEnum("DOCX", 1, "docx", v1_0);
        com.yunke.material.MaterialFileEnum.g = new com.yunke.material.MaterialFileEnum("XML", 2, "xml", com.yunke.material.R$drawable.icon_xml);
        com.yunke.material.MaterialFileEnum.h = new com.yunke.material.MaterialFileEnum("PDF", 3, "pdf", com.yunke.material.R$drawable.icon_pdf);
        int v1_8 = com.yunke.material.R$drawable.icon_ppt;
        com.yunke.material.MaterialFileEnum.i = new com.yunke.material.MaterialFileEnum("PPT", 4, "ppt", v1_8);
        com.yunke.material.MaterialFileEnum.j = new com.yunke.material.MaterialFileEnum("PPTX", 5, "pptx", v1_8);
        com.yunke.material.MaterialFileEnum.k = new com.yunke.material.MaterialFileEnum("ZIP", 6, "zip", com.yunke.material.R$drawable.icon_zip);
        com.yunke.material.MaterialFileEnum.l = new com.yunke.material.MaterialFileEnum("RAR", 7, "rar", com.yunke.material.R$drawable.icon_rar);
        com.yunke.material.MaterialFileEnum.m = new com.yunke.material.MaterialFileEnum("MP3", 8, "mp3", com.yunke.material.R$drawable.icon_mp3);
        com.yunke.material.MaterialFileEnum.n = new com.yunke.material.MaterialFileEnum("MP4", 9, "mp4", com.yunke.material.R$drawable.icon_mp4);
        com.yunke.material.MaterialFileEnum.o = new com.yunke.material.MaterialFileEnum("AVI", 10, "avi", com.yunke.material.R$drawable.icon_avi);
        com.yunke.material.MaterialFileEnum.p = new com.yunke.material.MaterialFileEnum("TXT", 11, "txt", com.yunke.material.R$drawable.icon_txt);
        com.yunke.material.MaterialFileEnum.q = new com.yunke.material.MaterialFileEnum("HTML", 12, "html", com.yunke.material.R$drawable.icon_html);
        com.yunke.material.MaterialFileEnum.r = new com.yunke.material.MaterialFileEnum("JSON", 13, "json", com.yunke.material.R$drawable.icon_json);
        com.yunke.material.MaterialFileEnum.s = com.yunke.material.MaterialFileEnum.a();
        com.yunke.material.MaterialFileEnum.c = new com.yunke.material.MaterialFileEnum$Companion(0);
        com.yunke.material.MaterialFileEnum[] v0_2 = com.yunke.material.MaterialFileEnum.values();
        java.util.LinkedHashMap v2_2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(v0_2.length), 16));
        int v1_5 = v0_2.length;
        while (v3 < v1_5) {
            com.yunke.material.MaterialFileEnum v4_0 = v0_2[v3];
            v2_2.put(v4_0.a, v4_0);
            v3++;
        }
        com.yunke.material.MaterialFileEnum.d = v2_2;
        return;
    }

    private MaterialFileEnum(String p1, int p2, String p3, int p4)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        return;
    }

    private static final synthetic com.yunke.material.MaterialFileEnum[] a()
    {
        com.yunke.material.MaterialFileEnum v2 = com.yunke.material.MaterialFileEnum.g;
        com.yunke.material.MaterialFileEnum v4 = com.yunke.material.MaterialFileEnum.i;
        com.yunke.material.MaterialFileEnum v6 = com.yunke.material.MaterialFileEnum.k;
        com.yunke.material.MaterialFileEnum v8 = com.yunke.material.MaterialFileEnum.m;
        com.yunke.material.MaterialFileEnum v10 = com.yunke.material.MaterialFileEnum.o;
        com.yunke.material.MaterialFileEnum v12 = com.yunke.material.MaterialFileEnum.q;
        return new com.yunke.material.MaterialFileEnum[] {com.yunke.material.MaterialFileEnum.e, com.yunke.material.MaterialFileEnum.r});
    }

    public static final synthetic java.util.Map b()
    {
        return com.yunke.material.MaterialFileEnum.d;
    }

    public static com.yunke.material.MaterialFileEnum valueOf(String p1)
    {
        return ((com.yunke.material.MaterialFileEnum) Enum.valueOf(com.yunke.material.MaterialFileEnum, p1));
    }

    public static com.yunke.material.MaterialFileEnum[] values()
    {
        return ((com.yunke.material.MaterialFileEnum[]) com.yunke.material.MaterialFileEnum.s.clone());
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
