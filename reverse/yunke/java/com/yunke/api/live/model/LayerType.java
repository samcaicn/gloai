package com.yunke.api.live.model;
public final enum class LayerType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.LayerType[] $VALUES;
    public static final enum com.yunke.api.live.model.LayerType BITMAP;
    public static final enum com.yunke.api.live.model.LayerType GIF;
    public static final enum com.yunke.api.live.model.LayerType NV12;
    public static final enum com.yunke.api.live.model.LayerType NV21;
    public static final enum com.yunke.api.live.model.LayerType RGBA;
    public static final enum com.yunke.api.live.model.LayerType VIDEO;
    public static final enum com.yunke.api.live.model.LayerType YUV420P;

    private static final synthetic com.yunke.api.live.model.LayerType[] $values()
    {
        com.yunke.api.live.model.LayerType v2 = com.yunke.api.live.model.LayerType.NV12;
        com.yunke.api.live.model.LayerType v4 = com.yunke.api.live.model.LayerType.VIDEO;
        return new com.yunke.api.live.model.LayerType[] {com.yunke.api.live.model.LayerType.RGBA, com.yunke.api.live.model.LayerType.BITMAP});
    }

    static LayerType()
    {
        com.yunke.api.live.model.LayerType.RGBA = new com.yunke.api.live.model.LayerType("RGBA", 0);
        com.yunke.api.live.model.LayerType.NV21 = new com.yunke.api.live.model.LayerType("NV21", 1);
        com.yunke.api.live.model.LayerType.NV12 = new com.yunke.api.live.model.LayerType("NV12", 2);
        com.yunke.api.live.model.LayerType.YUV420P = new com.yunke.api.live.model.LayerType("YUV420P", 3);
        com.yunke.api.live.model.LayerType.VIDEO = new com.yunke.api.live.model.LayerType("VIDEO", 4);
        com.yunke.api.live.model.LayerType.GIF = new com.yunke.api.live.model.LayerType("GIF", 5);
        com.yunke.api.live.model.LayerType.BITMAP = new com.yunke.api.live.model.LayerType("BITMAP", 6);
        kotlin.enums.a v0_12 = com.yunke.api.live.model.LayerType.$values();
        com.yunke.api.live.model.LayerType.$VALUES = v0_12;
        com.yunke.api.live.model.LayerType.$ENTRIES = kotlin.enums.b.a(v0_12);
        return;
    }

    private LayerType(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.LayerType.$ENTRIES;
    }

    public static com.yunke.api.live.model.LayerType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.LayerType) Enum.valueOf(com.yunke.api.live.model.LayerType, p1));
    }

    public static com.yunke.api.live.model.LayerType[] values()
    {
        return ((com.yunke.api.live.model.LayerType[]) com.yunke.api.live.model.LayerType.$VALUES.clone());
    }
}
