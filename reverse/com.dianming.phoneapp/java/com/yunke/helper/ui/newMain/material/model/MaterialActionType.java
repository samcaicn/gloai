package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialActionType extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType b;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType c;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType d;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType e;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType f;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialActionType g;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialActionType[] h;
    private final Integer a;

    static MaterialActionType()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.b = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("DOWNLOAD", 0, Integer.valueOf(3));
        int v1_3 = 1;
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.c = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("FORWARD", v1_3, Integer.valueOf(v1_3));
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.d = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("MOMENTS", 2, Integer.valueOf(2));
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.e = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("MORE", 3, 0, 1, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.f = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("EDIT", 4, 0, 1, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.g = new com.yunke.helper.ui.newMain.material.model.MaterialActionType("DELETE", 5, 0, 1, 0);
        com.yunke.helper.ui.newMain.material.model.MaterialActionType.h = com.yunke.helper.ui.newMain.material.model.MaterialActionType.a();
        return;
    }

    private MaterialActionType(String p1, int p2, Integer p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    synthetic MaterialActionType(String p1, int p2, Integer p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p3 = 0;
        }
        this(p1, p2, p3);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialActionType[] a()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialActionType v2 = com.yunke.helper.ui.newMain.material.model.MaterialActionType.d;
        com.yunke.helper.ui.newMain.material.model.MaterialActionType v4 = com.yunke.helper.ui.newMain.material.model.MaterialActionType.f;
        return new com.yunke.helper.ui.newMain.material.model.MaterialActionType[] {com.yunke.helper.ui.newMain.material.model.MaterialActionType.b, com.yunke.helper.ui.newMain.material.model.MaterialActionType.g});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialActionType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialActionType) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialActionType, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialActionType[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialActionType[]) com.yunke.helper.ui.newMain.material.model.MaterialActionType.h.clone());
    }

    public final Integer b()
    {
        return this.a;
    }
}
