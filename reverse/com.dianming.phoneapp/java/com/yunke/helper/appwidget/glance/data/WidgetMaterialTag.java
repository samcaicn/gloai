package com.yunke.helper.appwidget.glance.data;
public final enum class WidgetMaterialTag extends java.lang.Enum {
    private static final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialTag[] $VALUES;
    public static final enum com.yunke.helper.appwidget.glance.data.WidgetMaterialTag NEW;
    public static final enum com.yunke.helper.appwidget.glance.data.WidgetMaterialTag NONE;
    public static final enum com.yunke.helper.appwidget.glance.data.WidgetMaterialTag UPDATED;

    private static final synthetic com.yunke.helper.appwidget.glance.data.WidgetMaterialTag[] $values()
    {
        return new com.yunke.helper.appwidget.glance.data.WidgetMaterialTag[] {com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NEW, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.UPDATED, com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NONE});
    }

    static WidgetMaterialTag()
    {
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NEW = new com.yunke.helper.appwidget.glance.data.WidgetMaterialTag("NEW", 0);
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.UPDATED = new com.yunke.helper.appwidget.glance.data.WidgetMaterialTag("UPDATED", 1);
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.NONE = new com.yunke.helper.appwidget.glance.data.WidgetMaterialTag("NONE", 2);
        com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.$VALUES = com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.$values();
        return;
    }

    private WidgetMaterialTag(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.helper.appwidget.glance.data.WidgetMaterialTag valueOf(String p1)
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetMaterialTag) Enum.valueOf(com.yunke.helper.appwidget.glance.data.WidgetMaterialTag, p1));
    }

    public static com.yunke.helper.appwidget.glance.data.WidgetMaterialTag[] values()
    {
        return ((com.yunke.helper.appwidget.glance.data.WidgetMaterialTag[]) com.yunke.helper.appwidget.glance.data.WidgetMaterialTag.$VALUES.clone());
    }
}
