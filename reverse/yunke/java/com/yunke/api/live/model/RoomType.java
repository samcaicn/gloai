package com.yunke.api.live.model;
public final enum class RoomType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.live.model.RoomType[] $VALUES;
    public static final enum com.yunke.api.live.model.RoomType CAMERA_SCENE;
    public static final enum com.yunke.api.live.model.RoomType NORMAL;
    public static final enum com.yunke.api.live.model.RoomType SPORT_GAME;
    private final int value;

    private static final synthetic com.yunke.api.live.model.RoomType[] $values()
    {
        return new com.yunke.api.live.model.RoomType[] {com.yunke.api.live.model.RoomType.NORMAL, com.yunke.api.live.model.RoomType.CAMERA_SCENE, com.yunke.api.live.model.RoomType.SPORT_GAME});
    }

    static RoomType()
    {
        com.yunke.api.live.model.RoomType.NORMAL = new com.yunke.api.live.model.RoomType("NORMAL", 0, 0);
        com.yunke.api.live.model.RoomType.CAMERA_SCENE = new com.yunke.api.live.model.RoomType("CAMERA_SCENE", 1, 1);
        com.yunke.api.live.model.RoomType.SPORT_GAME = new com.yunke.api.live.model.RoomType("SPORT_GAME", 2, 2);
        kotlin.enums.a v0_3 = com.yunke.api.live.model.RoomType.$values();
        com.yunke.api.live.model.RoomType.$VALUES = v0_3;
        com.yunke.api.live.model.RoomType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private RoomType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.value = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.live.model.RoomType.$ENTRIES;
    }

    public static com.yunke.api.live.model.RoomType valueOf(String p1)
    {
        return ((com.yunke.api.live.model.RoomType) Enum.valueOf(com.yunke.api.live.model.RoomType, p1));
    }

    public static com.yunke.api.live.model.RoomType[] values()
    {
        return ((com.yunke.api.live.model.RoomType[]) com.yunke.api.live.model.RoomType.$VALUES.clone());
    }

    public final int getValue()
    {
        return this.value;
    }
}
