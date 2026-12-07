package com.yunke.api.studio.model;
public final enum class ComponentType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.studio.model.ComponentType[] $VALUES;
    public static final enum com.yunke.api.studio.model.ComponentType AUDIO;
    public static final enum com.yunke.api.studio.model.ComponentType BG_MUSIC;
    public static final enum com.yunke.api.studio.model.ComponentType CAMERA;
    public static final com.yunke.api.studio.model.ComponentType$Companion Companion;
    public static final enum com.yunke.api.studio.model.ComponentType DIGITAL_PERSON;
    public static final enum com.yunke.api.studio.model.ComponentType IMAGE;
    public static final enum com.yunke.api.studio.model.ComponentType SCRIPT;
    public static final enum com.yunke.api.studio.model.ComponentType VIDEO;
    private final String displayName;
    private final int value;

    private static final synthetic com.yunke.api.studio.model.ComponentType[] $values()
    {
        com.yunke.api.studio.model.ComponentType v2 = com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON;
        com.yunke.api.studio.model.ComponentType v4 = com.yunke.api.studio.model.ComponentType.BG_MUSIC;
        return new com.yunke.api.studio.model.ComponentType[] {com.yunke.api.studio.model.ComponentType.VIDEO, com.yunke.api.studio.model.ComponentType.SCRIPT});
    }

    static ComponentType()
    {
        com.yunke.api.studio.model.ComponentType.VIDEO = new com.yunke.api.studio.model.ComponentType("VIDEO", 0, 1, "视频");
        com.yunke.api.studio.model.ComponentType.CAMERA = new com.yunke.api.studio.model.ComponentType("CAMERA", 1, 2, "相机");
        com.yunke.api.studio.model.ComponentType.DIGITAL_PERSON = new com.yunke.api.studio.model.ComponentType("DIGITAL_PERSON", 2, 3, "数字人");
        com.yunke.api.studio.model.ComponentType.IMAGE = new com.yunke.api.studio.model.ComponentType("IMAGE", 3, 4, "图片/GIF");
        com.yunke.api.studio.model.ComponentType.BG_MUSIC = new com.yunke.api.studio.model.ComponentType("BG_MUSIC", 4, 5, "背景音乐");
        com.yunke.api.studio.model.ComponentType.AUDIO = new com.yunke.api.studio.model.ComponentType("AUDIO", 5, 6, "语音");
        com.yunke.api.studio.model.ComponentType.SCRIPT = new com.yunke.api.studio.model.ComponentType("SCRIPT", 6, 7, "剧本");
        com.yunke.api.studio.model.ComponentType$Companion v0_12 = com.yunke.api.studio.model.ComponentType.$values();
        com.yunke.api.studio.model.ComponentType.$VALUES = v0_12;
        com.yunke.api.studio.model.ComponentType.$ENTRIES = kotlin.enums.b.a(v0_12);
        com.yunke.api.studio.model.ComponentType.Companion = new com.yunke.api.studio.model.ComponentType$Companion(0);
        return;
    }

    private ComponentType(String p1, int p2, int p3, String p4)
    {
        super(p1, p2);
        super.value = p3;
        super.displayName = p4;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.studio.model.ComponentType.$ENTRIES;
    }

    public static com.yunke.api.studio.model.ComponentType valueOf(String p1)
    {
        return ((com.yunke.api.studio.model.ComponentType) Enum.valueOf(com.yunke.api.studio.model.ComponentType, p1));
    }

    public static com.yunke.api.studio.model.ComponentType[] values()
    {
        return ((com.yunke.api.studio.model.ComponentType[]) com.yunke.api.studio.model.ComponentType.$VALUES.clone());
    }

    public final String getDisplayName()
    {
        return this.displayName;
    }

    public final int getValue()
    {
        return this.value;
    }
}
