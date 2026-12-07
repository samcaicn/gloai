package com.yunke.helper.ui.newMain.material.model;
public final enum class MaterialChgTag extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialChgTag a;
    public static final enum com.yunke.helper.ui.newMain.material.model.MaterialChgTag b;
    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialChgTag[] c;

    static MaterialChgTag()
    {
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a = new com.yunke.helper.ui.newMain.material.model.MaterialChgTag("NEW", 0);
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b = new com.yunke.helper.ui.newMain.material.model.MaterialChgTag("UPDATED", 1);
        com.yunke.helper.ui.newMain.material.model.MaterialChgTag.c = com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a();
        return;
    }

    private MaterialChgTag(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.newMain.material.model.MaterialChgTag[] a()
    {
        return new com.yunke.helper.ui.newMain.material.model.MaterialChgTag[] {com.yunke.helper.ui.newMain.material.model.MaterialChgTag.a, com.yunke.helper.ui.newMain.material.model.MaterialChgTag.b});
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialChgTag valueOf(String p1)
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialChgTag) Enum.valueOf(com.yunke.helper.ui.newMain.material.model.MaterialChgTag, p1));
    }

    public static com.yunke.helper.ui.newMain.material.model.MaterialChgTag[] values()
    {
        return ((com.yunke.helper.ui.newMain.material.model.MaterialChgTag[]) com.yunke.helper.ui.newMain.material.model.MaterialChgTag.c.clone());
    }
}
