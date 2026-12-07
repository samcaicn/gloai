package com.yunke.home.model.response;
public final enum class ExistingRoomDisposition extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.response.ExistingRoomDisposition[] $VALUES;
    public static final enum com.yunke.home.model.response.ExistingRoomDisposition ALREADY_PUSHING;
    public static final enum com.yunke.home.model.response.ExistingRoomDisposition COLD_START;
    public static final enum com.yunke.home.model.response.ExistingRoomDisposition PUSH_READY;

    private static final synthetic com.yunke.home.model.response.ExistingRoomDisposition[] $values()
    {
        return new com.yunke.home.model.response.ExistingRoomDisposition[] {com.yunke.home.model.response.ExistingRoomDisposition.COLD_START, com.yunke.home.model.response.ExistingRoomDisposition.PUSH_READY, com.yunke.home.model.response.ExistingRoomDisposition.ALREADY_PUSHING});
    }

    static ExistingRoomDisposition()
    {
        com.yunke.home.model.response.ExistingRoomDisposition.COLD_START = new com.yunke.home.model.response.ExistingRoomDisposition("COLD_START", 0);
        com.yunke.home.model.response.ExistingRoomDisposition.PUSH_READY = new com.yunke.home.model.response.ExistingRoomDisposition("PUSH_READY", 1);
        com.yunke.home.model.response.ExistingRoomDisposition.ALREADY_PUSHING = new com.yunke.home.model.response.ExistingRoomDisposition("ALREADY_PUSHING", 2);
        kotlin.enums.a v0_3 = com.yunke.home.model.response.ExistingRoomDisposition.$values();
        com.yunke.home.model.response.ExistingRoomDisposition.$VALUES = v0_3;
        com.yunke.home.model.response.ExistingRoomDisposition.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private ExistingRoomDisposition(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.response.ExistingRoomDisposition.$ENTRIES;
    }

    public static com.yunke.home.model.response.ExistingRoomDisposition valueOf(String p1)
    {
        return ((com.yunke.home.model.response.ExistingRoomDisposition) Enum.valueOf(com.yunke.home.model.response.ExistingRoomDisposition, p1));
    }

    public static com.yunke.home.model.response.ExistingRoomDisposition[] values()
    {
        return ((com.yunke.home.model.response.ExistingRoomDisposition[]) com.yunke.home.model.response.ExistingRoomDisposition.$VALUES.clone());
    }
}
