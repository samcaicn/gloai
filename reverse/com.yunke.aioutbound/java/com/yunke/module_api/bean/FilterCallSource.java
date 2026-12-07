package com.yunke.module_api.bean;
public final class FilterCallSource {
    public static final int INBOUND = 3;
    public static final com.yunke.module_api.bean.FilterCallSource INSTANCE = None;
    public static final int ONE_CLICK_OUTBOUND = 2;
    public static final int TASK = 1;

    static FilterCallSource()
    {
        com.yunke.module_api.bean.FilterCallSource.INSTANCE = new com.yunke.module_api.bean.FilterCallSource();
        return;
    }

    private FilterCallSource()
    {
        return;
    }

    public final boolean isNonTask(Integer p2)
    {
        if (((p2 == 0) || (p2.intValue() != 2)) && ((p2 == 0) || (p2.intValue() != 3))) {
            return 0;
        } else {
            return 1;
        }
    }
}
