package com.yunke.api.rpa.model;
public final class InteractionType {
    public static final String ACTION_ADD_DANMU = "danmu";
    public static final String ACTION_ADD_DURATION = "incre_duration";
    public static final String ACTION_ADD_FOLLOW = "incre_follow";
    public static final String ACTION_ADD_GIFT = "incre_gift";
    public static final String ACTION_ADD_LIKE = "incre_like";
    public static final String ACTION_ADD_USER = "incre_user";
    public static final String ACTION_AI_DANMU = "ai_danmu";
    public static final String ACTION_BEFORE_STOP = "incre_before_close";
    public static final String ACTION_TYPE_DATA = "data";
    public static final String ACTION_TYPE_KEYWORD = "keyword";
    public static final String ACTION_TYPE_SIZE = "size";
    public static final com.yunke.api.rpa.model.InteractionType INSTANCE;

    static InteractionType()
    {
        com.yunke.api.rpa.model.InteractionType.INSTANCE = new com.yunke.api.rpa.model.InteractionType();
        return;
    }

    private InteractionType()
    {
        return;
    }
}
