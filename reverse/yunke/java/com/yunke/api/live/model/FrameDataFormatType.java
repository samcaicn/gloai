package com.yunke.api.live.model;
public final enum class FrameDataFormatType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.FrameDataFormatType[] $VALUES;
    public static final enum com.yunke.api.live.model.FrameDataFormatType NV12;
    public static final enum com.yunke.api.live.model.FrameDataFormatType NV21;
    public static final enum com.yunke.api.live.model.FrameDataFormatType RGBA;
    public static final enum com.yunke.api.live.model.FrameDataFormatType YUV420P;
    private final int value;

    private static final synthetic com.yunke.api.live.model.FrameDataFormatType[] $values()
    {
        return new com.yunke.api.live.model.FrameDataFormatType[] {com.yunke.api.live.model.FrameDataFormatType.RGBA, com.yunke.api.live.model.FrameDataFormatType.NV21, com.yunke.api.live.model.FrameDataFormatType.NV12, com.yunke.api.live.model.FrameDataFormatType.YUV420P});
    }

    static FrameDataFormatType()
    {
        com.yunke.api.live.model.FrameDataFormatType.RGBA = new com.yunke.api.live.model.FrameDataFormatType("RGBA", 0, 0);
        com.yunke.api.live.model.FrameDataFormatType.NV21 = new com.yunke.api.live.model.FrameDataFormatType("NV21", 1, 1);
        com.yunke.api.live.model.FrameDataFormatType.NV12 = new com.yunke.api.live.model.FrameDataFormatType("NV12", 2, 2);
        com.yunke.api.live.model.FrameDataFormatType.YUV420P = new com.yunke.api.live.model.FrameDataFormatType("YUV420P", 3, 3);
        kotlin.enums.a v0_5 = com.yunke.api.live.model.FrameDataFormatType.$values();
        com.yunke.api.live.model.FrameDataFormatType.$VALUES = v0_5;
        com.yunke.api.live.model.FrameDataFormatType.$ENTRIES = kotlin.enums.b.a(v0_5);
        return;
    }

    private FrameDataFormatType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.FrameDataFormatType.$ENTRIES;
    }

    public static com.yunke.api.live.model.FrameDataFormatType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.FrameDataFormatType) Enum.valueOf(com.yunke.api.live.model.FrameDataFormatType, p1));
    }

    public static com.yunke.api.live.model.FrameDataFormatType[] values()
    {
        return ((com.yunke.api.live.model.FrameDataFormatType[]) com.yunke.api.live.model.FrameDataFormatType.$VALUES.clone());
    }

    public final int getValue()
    {
        return this.value;
    }
}
