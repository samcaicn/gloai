package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialMatchFieldType extends java.lang.Enum {
    public static final com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType$Companion b;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType c;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType d;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType e;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[] f;
    private final int a;

    static MaterialMatchFieldType()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.c = new com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType("TITLE", 0, 1);
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.d = new com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType("KEYWORD", 1, 2);
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e = new com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType("CONTENT", 2, 3);
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.f = com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.a();
        com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.b = new com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType$Companion(0);
        return;
    }

    private MaterialMatchFieldType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.a = p3;
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[] a()
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[] {com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.c, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.d, com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.e});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType[]) com.yunke.helper.ui.newMain.material.model.MaterialMatchFieldType.f.clone());
    }

    public final int b()
    {
        return this.a;
    }
}
