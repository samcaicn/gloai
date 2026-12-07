package com.yunke.rpa.business.newinteraction.model;
public final enum class RPAInteractionSubType extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType[] $VALUES;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType COMMENT_MATCH;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType COMMENT_NOT_MATCH;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType NONE;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType TIMED_INTERACT_BY_AI_WARM_UP;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType TIMED_INTERACT_BY_BEFORE_CLOSE;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType TIMED_INTERACT_BY_USER_SET;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType USER_ACTION_ENTER;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType USER_ACTION_FOLLOW;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType USER_ACTION_GIFT;
    public static final enum com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType USER_ACTION_LIKE;
    private final int priority;

    private static final synthetic com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType[] $values()
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v2 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v4 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v6 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_ENTER;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType v8 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE;
        return new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType[] {com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE, com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP});
    }

    static RPAInteractionSubType()
    {
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.NONE = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("NONE", 0, 0);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_MATCH = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("COMMENT_MATCH", 1, 1);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.COMMENT_NOT_MATCH = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("COMMENT_NOT_MATCH", 2, 2);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_GIFT = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("USER_ACTION_GIFT", 3, 3);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_FOLLOW = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("USER_ACTION_FOLLOW", 4, 4);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_LIKE = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("USER_ACTION_LIKE", 5, 5);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.USER_ACTION_ENTER = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("USER_ACTION_ENTER", 6, 6);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_USER_SET = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("TIMED_INTERACT_BY_USER_SET", 7, 7);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_BEFORE_CLOSE = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("TIMED_INTERACT_BY_BEFORE_CLOSE", 8, 8);
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.TIMED_INTERACT_BY_AI_WARM_UP = new com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType("TIMED_INTERACT_BY_AI_WARM_UP", 9, 9);
        kotlin.enums.a v0_19 = com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.$values();
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.$VALUES = v0_19;
        com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.$ENTRIES = kotlin.enums.b.a(v0_19);
        return;
    }

    private RPAInteractionSubType(String p1, int p2, int p3)
    {
        super(p1, p2);
        super.priority = p3;
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.$ENTRIES;
    }

    public static com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType valueOf(String p1)
    {
        return ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType) Enum.valueOf(com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType, p1));
    }

    public static com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType[] values()
    {
        return ((com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType[]) com.yunke.rpa.business.newinteraction.model.RPAInteractionSubType.$VALUES.clone());
    }

    public final int getPriority()
    {
        return this.priority;
    }
}
