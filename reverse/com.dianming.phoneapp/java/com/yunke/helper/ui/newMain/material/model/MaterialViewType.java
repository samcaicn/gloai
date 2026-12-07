package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialViewType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType e;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType f;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType g;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType h;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType i;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialViewType j;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType[] k;
    private final String a;
    private final Integer b;
    private final Integer c;
    private final boolean d;

    static MaterialViewType()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.e = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("ALL", 0, "全部", 0, 0, 0, 8, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v5_0 = Integer.valueOf(-3);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.f = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("ENTERPRISE", 1, "企业", v5_0, v5_0, 0, 8, 0);
        String v6_1 = Integer.valueOf(-2);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.g = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("DEPARTMENT", 2, "部门", v6_1, v6_1, 0, 8, 0);
        int v7_3 = Integer.valueOf(-1);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.h = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("PERSONAL", 3, "个人", v7_3, v7_3, 0, 8, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.i = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("MOMENTS", 4, "朋友圈", Integer.valueOf(-6), 0, 1);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.j = new com.yunke.helper.ui.newMain.material.model.MaterialViewType("RECENT", 5, "最近使用", Integer.valueOf(-7), 0, 0, 8, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialViewType.k = com.yunke.helper.ui.newMain.material.model.MaterialViewType.a();
        return;
    }

    private MaterialViewType(String p1, int p2, String p3, Integer p4, Integer p5, boolean p6)
    {
        super(p1, p2);
        super.a = p3;
        super.b = p4;
        super.c = p5;
        super.d = p6;
        return;
    }

    synthetic MaterialViewType(String p8, int p9, String p10, Integer p11, Integer p12, boolean p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 8) != 0) {
            p13 = 0;
        }
        this(p8, p9, p10, p11, p12, p13);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType[] a()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v2 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.g;
        com.yunke.helper.ui.newMain.material.model.MaterialViewType v4 = com.yunke.helper.ui.newMain.material.model.MaterialViewType.i;
        return new com.yunke.helper.ui.newMain.material.model.MaterialViewType[] {com.yunke.helper.ui.newMain.material.model.MaterialViewType.e, com.yunke.helper.ui.newMain.material.model.MaterialViewType.j});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialViewType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialViewType) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialViewType, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialViewType[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialViewType[]) com.yunke.helper.ui.newMain.material.model.MaterialViewType.k.clone());
    }

    public final Integer b()
    {
        return this.c;
    }

    public final String c()
    {
        return this.a;
    }

    public final Integer d()
    {
        return this.b;
    }

    public final boolean e()
    {
        return this.d;
    }
}
