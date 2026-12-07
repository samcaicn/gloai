package com.yunke.api.live.model;
public final enum class AudioSourceType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.AudioSourceType[] $VALUES;
    public static final enum com.yunke.api.live.model.AudioSourceType BACK;
    public static final enum com.yunke.api.live.model.AudioSourceType CUSTOM;
    public static final enum com.yunke.api.live.model.AudioSourceType FRONT;

    private static final synthetic com.yunke.api.live.model.AudioSourceType[] $values()
    {
        return new com.yunke.api.live.model.AudioSourceType[] {com.yunke.api.live.model.AudioSourceType.BACK, com.yunke.api.live.model.AudioSourceType.FRONT, com.yunke.api.live.model.AudioSourceType.CUSTOM});
    }

    static AudioSourceType()
    {
        com.yunke.api.live.model.AudioSourceType.BACK = new com.yunke.api.live.model.AudioSourceType("BACK", 0);
        com.yunke.api.live.model.AudioSourceType.FRONT = new com.yunke.api.live.model.AudioSourceType("FRONT", 1);
        com.yunke.api.live.model.AudioSourceType.CUSTOM = new com.yunke.api.live.model.AudioSourceType("CUSTOM", 2);
        kotlin.enums.a v0_3 = com.yunke.api.live.model.AudioSourceType.$values();
        com.yunke.api.live.model.AudioSourceType.$VALUES = v0_3;
        com.yunke.api.live.model.AudioSourceType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private AudioSourceType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.AudioSourceType.$ENTRIES;
    }

    public static com.yunke.api.live.model.AudioSourceType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.AudioSourceType) Enum.valueOf(com.yunke.api.live.model.AudioSourceType, p1));
    }

    public static com.yunke.api.live.model.AudioSourceType[] values()
    {
        return ((com.yunke.api.live.model.AudioSourceType[]) com.yunke.api.live.model.AudioSourceType.$VALUES.clone());
    }
}
