package com.yunke.helper.assistreply.model;
public final enum class PanelForm extends java.lang.Enum {
    public static final enum com.yunke.helper.assistreply.model.PanelForm a;
    public static final enum com.yunke.helper.assistreply.model.PanelForm b;
    private static final synthetic com.yunke.helper.assistreply.model.PanelForm[] c;

    static PanelForm()
    {
        com.yunke.helper.assistreply.model.PanelForm.a = new com.yunke.helper.assistreply.model.PanelForm("EXPANDED", 0);
        com.yunke.helper.assistreply.model.PanelForm.b = new com.yunke.helper.assistreply.model.PanelForm("HEADER_ONLY", 1);
        com.yunke.helper.assistreply.model.PanelForm.c = com.yunke.helper.assistreply.model.PanelForm.a();
        return;
    }

    private PanelForm(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.assistreply.model.PanelForm[] a()
    {
        return new com.yunke.helper.assistreply.model.PanelForm[] {com.yunke.helper.assistreply.model.PanelForm.a, com.yunke.helper.assistreply.model.PanelForm.b});
    }

    public static com.yunke.helper.assistreply.model.PanelForm valueOf(String p1)
    {
        return ((com.yunke.helper.assistreply.model.PanelForm) Enum.valueOf(com.yunke.helper.assistreply.model.PanelForm, p1));
    }

    public static com.yunke.helper.assistreply.model.PanelForm[] values()
    {
        return ((com.yunke.helper.assistreply.model.PanelForm[]) com.yunke.helper.assistreply.model.PanelForm.c.clone());
    }
}
