package com.yunke.module_auxiliary.livedata;
public final class EventConstant {
    public static final String EVENT_CHAT_DATA = "event_chat_data";
    public static final String EVENT_CUSTOMER_INFO = "event_customer_info";
    public static final com.yunke.module_auxiliary.livedata.EventConstant INSTANCE;

    public static EventConstant()
    {
        com.yunke.module_auxiliary.livedata.EventConstant.INSTANCE = new com.yunke.module_auxiliary.livedata.EventConstant();
        return;
    }

    private EventConstant()
    {
        return;
    }
}
