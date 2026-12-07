package com.yunke.api.live.model;
public final enum class DurationUseType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.DurationUseType[] $VALUES;
    public static final enum com.yunke.api.live.model.DurationUseType CUSTOM;
    public static final enum com.yunke.api.live.model.DurationUseType USE_AUDIO_DURATION;
    public static final enum com.yunke.api.live.model.DurationUseType USE_BACK_VIDEO_DURATION;
    public static final enum com.yunke.api.live.model.DurationUseType USE_FRONT_VIDEO_DURATION;

    private static final synthetic com.yunke.api.live.model.DurationUseType[] $values()
    {
        return new com.yunke.api.live.model.DurationUseType[] {com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION, com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION, com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION, com.yunke.api.live.model.DurationUseType.CUSTOM});
    }

    static DurationUseType()
    {
        com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION = new com.yunke.api.live.model.DurationUseType("USE_FRONT_VIDEO_DURATION", 0);
        com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION = new com.yunke.api.live.model.DurationUseType("USE_BACK_VIDEO_DURATION", 1);
        com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION = new com.yunke.api.live.model.DurationUseType("USE_AUDIO_DURATION", 2);
        com.yunke.api.live.model.DurationUseType.CUSTOM = new com.yunke.api.live.model.DurationUseType("CUSTOM", 3);
        kotlin.enums.a v0_5 = com.yunke.api.live.model.DurationUseType.$values();
        com.yunke.api.live.model.DurationUseType.$VALUES = v0_5;
        com.yunke.api.live.model.DurationUseType.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private DurationUseType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.DurationUseType.$ENTRIES;
    }

    public static com.yunke.api.live.model.DurationUseType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.DurationUseType) Enum.valueOf(com.yunke.api.live.model.DurationUseType, p1));
    }

    public static com.yunke.api.live.model.DurationUseType[] values()
    {
        return ((com.yunke.api.live.model.DurationUseType[]) com.yunke.api.live.model.DurationUseType.$VALUES.clone());
    }
}
