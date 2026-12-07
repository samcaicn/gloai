package com.yunke.rpa.business.newinteraction.model;
public final enum class RPAInteractionType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.rpa.business.newinteraction.model.RPAInteractionType[] $VALUES;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionType COMMENT;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionType GOODS_CHANGE;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionType MANUAL_REPLY;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionType TIMED_INTERACT;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionType USER_ACTION;
    private final int priority;

    private static final synthetic com.yunke.rpa.business.newinteraction.model.RPAInteractionType[] $values()
    {
        return new com.yunke.rpa.business.newinteraction.model.RPAInteractionType[] {com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION, com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT});
    }

    static RPAInteractionType()
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.MANUAL_REPLY = new com.yunke.rpa.business.newinteraction.model.RPAInteractionType("MANUAL_REPLY", 0, 1);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.GOODS_CHANGE = new com.yunke.rpa.business.newinteraction.model.RPAInteractionType("GOODS_CHANGE", 1, 2);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.COMMENT = new com.yunke.rpa.business.newinteraction.model.RPAInteractionType("COMMENT", 2, 3);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.USER_ACTION = new com.yunke.rpa.business.newinteraction.model.RPAInteractionType("USER_ACTION", 3, 4);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.TIMED_INTERACT = new com.yunke.rpa.business.newinteraction.model.RPAInteractionType("TIMED_INTERACT", 4, 5);
        kotlin.enums.a v0_7 = com.yunke.rpa.business.newinteraction.model.RPAInteractionType.$values();
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.$VALUES = v0_7;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionType.$ENTRIES = kotlin.enums.b.a(v0_7);
        return;
    }

    private RPAInteractionType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.priority = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.rpa.business.newinteraction.model.RPAInteractionType.$ENTRIES;
    }

    public static com.yunke.rpa.business.newinteraction.model.RPAInteractionType valueOf(String p1)
    {
        return ((com.yunke.rpa.business.newinteraction.model.RPAInteractionType) Enum.valueOf(com.yunke.rpa.business.newinteraction.model.RPAInteractionType, p1));
    }

    public static com.yunke.rpa.business.newinteraction.model.RPAInteractionType[] values()
    {
        return ((com.yunke.rpa.business.newinteraction.model.RPAInteractionType[]) com.yunke.rpa.business.newinteraction.model.RPAInteractionType.$VALUES.clone());
    }

    public final int getPriority()
    {
        return this.priority;
    }
}
