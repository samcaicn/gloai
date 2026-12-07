package com.yunke.auxiliary.livedata;
public final class EventConstant {
    public static final String EVENT_CHAT_DATA = "event_chat_data";
    public static final String EVENT_CUSTOMER_INFO = "event_customer_info";
    public static final com.yunke.auxiliary.livedata.EventConstant INSTANCE;

    static EventConstant()
    {
        com.yunke.auxiliary.livedata.EventConstant.INSTANCE = new com.yunke.auxiliary.livedata.EventConstant();
        return;
    }

    private EventConstant()
    {
        return;
    }
}
