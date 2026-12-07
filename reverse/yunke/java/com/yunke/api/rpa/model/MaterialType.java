package com.yunke.api.rpa.model;
public final enum class MaterialType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.api.rpa.model.MaterialType[] $VALUES;
    public static final enum com.yunke.api.rpa.model.MaterialType AUDIO;
    public static final enum com.yunke.api.rpa.model.MaterialType BACK;
    public static final enum com.yunke.api.rpa.model.MaterialType FRONT;
    private final int type;

    private static final synthetic com.yunke.api.rpa.model.MaterialType[] $values()
    {
        return new com.yunke.api.rpa.model.MaterialType[] {com.yunke.api.rpa.model.MaterialType.AUDIO, com.yunke.api.rpa.model.MaterialType.FRONT, com.yunke.api.rpa.model.MaterialType.BACK});
    }

    static MaterialType()
    {
        com.yunke.api.rpa.model.MaterialType.AUDIO = new com.yunke.api.rpa.model.MaterialType("AUDIO", 0, 0);
        com.yunke.api.rpa.model.MaterialType.FRONT = new com.yunke.api.rpa.model.MaterialType("FRONT", 1, 1);
        com.yunke.api.rpa.model.MaterialType.BACK = new com.yunke.api.rpa.model.MaterialType("BACK", 2, 2);
        kotlin.enums.a v0_3 = com.yunke.api.rpa.model.MaterialType.$values();
        com.yunke.api.rpa.model.MaterialType.$VALUES = v0_3;
        com.yunke.api.rpa.model.MaterialType.$ENTRIES = kotlin.enums.b.a(v0_3);
        return;
    }

    private MaterialType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.type = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.api.rpa.model.MaterialType.$ENTRIES;
    }

    public static com.yunke.api.rpa.model.MaterialType valueOf(String p1)
    {
        return ((com.yunke.api.rpa.model.MaterialType) Enum.valueOf(com.yunke.api.rpa.model.MaterialType, p1));
    }

    public static com.yunke.api.rpa.model.MaterialType[] values()
    {
        return ((com.yunke.api.rpa.model.MaterialType[]) com.yunke.api.rpa.model.MaterialType.$VALUES.clone());
    }

    public final int getType()
    {
        return this.type;
    }
}
