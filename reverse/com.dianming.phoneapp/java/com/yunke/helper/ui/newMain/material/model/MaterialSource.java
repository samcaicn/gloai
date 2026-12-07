package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialSource extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialSource a;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialSource b;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialSource[] c;

    static MaterialSource()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialSource.a = new com.yunke.helper.ui.newMain.material.model.MaterialSource("ENTERPRISE", 0);
        com.yunke.helper.ui.newMain.material.model.MaterialSource.b = new com.yunke.helper.ui.newMain.material.model.MaterialSource("PERSONAL", 1);
        com.yunke.helper.ui.newMain.material.model.MaterialSource.c = com.yunke.helper.ui.newMain.material.model.MaterialSource.a();
        return;
    }

    private MaterialSource(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialSource[] a()
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialSource[] {com.yunke.helper.ui.newMain.material.model.MaterialSource.a, com.yunke.helper.ui.newMain.material.model.MaterialSource.b});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialSource valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialSource) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialSource, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialSource[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialSource[]) com.yunke.helper.ui.newMain.material.model.MaterialSource.c.clone());
    }
}
