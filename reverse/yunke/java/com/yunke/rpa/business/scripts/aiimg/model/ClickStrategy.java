package com.yunke.rpa.business.scripts.aiimg.model;
public final enum class ClickStrategy extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy[] $VALUES;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy BOTTOM_CENTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy BOTTOM_RIGHT;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy CENTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy TOP_CENTER;
    public static final enum com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy TOP_LEFT;
    private final String description;

    private static final synthetic com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy[] $values()
    {
        return new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy[] {com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.CENTER, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_LEFT, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_RIGHT, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_CENTER, com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_CENTER});
    }

    static ClickStrategy()
    {
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.CENTER = new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy("CENTER", 0, "中心点");
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_LEFT = new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy("TOP_LEFT", 1, "左上角");
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_RIGHT = new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy("BOTTOM_RIGHT", 2, "右下角");
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.TOP_CENTER = new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy("TOP_CENTER", 3, "上边中心");
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.BOTTOM_CENTER = new com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy("BOTTOM_CENTER", 4, "下边中心");
        kotlin.enums.a v0_8 = com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.$values();
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.$VALUES = v0_8;
        com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.$ENTRIES = kotlin.enums.b.a(v0_8);
        return;
    }

    private ClickStrategy(String p1, int p2, String p3)
    {
        super(p1, p2);
        super.description = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.$ENTRIES;
    }

    public static com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy valueOf(String p1)
    {
        return ((com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy) Enum.valueOf(com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy, p1));
    }

    public static com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy[] values()
    {
        return ((com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy[]) com.yunke.rpa.business.scripts.aiimg.model.ClickStrategy.$VALUES.clone());
    }

    public final String getDescription()
    {
        return this.description;
    }
}
