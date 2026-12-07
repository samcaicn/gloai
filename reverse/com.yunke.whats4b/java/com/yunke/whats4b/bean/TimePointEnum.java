package com.yunke.whats4b.bean;
public final enum class TimePointEnum extends java.lang.Enum {
    private static final synthetic com.yunke.whats4b.bean.TimePointEnum[] $VALUES;
    public static final enum com.yunke.whats4b.bean.TimePointEnum START_WINXIN_SERVICE_INTERVAL;
    public static final enum com.yunke.whats4b.bean.TimePointEnum START_WINXIN_SERVICE_MIN_INTERVAL;
    public static final enum com.yunke.whats4b.bean.TimePointEnum UPDATE_APP_INTERVAL;
    private final long interval;

    static TimePointEnum()
    {
        com.yunke.whats4b.bean.TimePointEnum v0_1 = new com.yunke.whats4b.bean.TimePointEnum("START_WINXIN_SERVICE_INTERVAL", 0, 300000);
        com.yunke.whats4b.bean.TimePointEnum.START_WINXIN_SERVICE_INTERVAL = v0_1;
        com.yunke.whats4b.bean.TimePointEnum v1_1 = new com.yunke.whats4b.bean.TimePointEnum("START_WINXIN_SERVICE_MIN_INTERVAL", 1, 59000);
        com.yunke.whats4b.bean.TimePointEnum.START_WINXIN_SERVICE_MIN_INTERVAL = v1_1;
        com.yunke.whats4b.bean.TimePointEnum v3_1 = new com.yunke.whats4b.bean.TimePointEnum("UPDATE_APP_INTERVAL", 2, 7200000);
        com.yunke.whats4b.bean.TimePointEnum.UPDATE_APP_INTERVAL = v3_1;
        com.yunke.whats4b.bean.TimePointEnum[] v5_2 = new com.yunke.whats4b.bean.TimePointEnum[3];
        v5_2[0] = v0_1;
        v5_2[1] = v1_1;
        v5_2[2] = v3_1;
        com.yunke.whats4b.bean.TimePointEnum.$VALUES = v5_2;
        return;
    }

    private TimePointEnum(String p1, int p2, long p3)
    {
        super(p1, p2);
        super.interval = p3;
        return;
    }

    public static com.yunke.whats4b.bean.TimePointEnum valueOf(String p1)
    {
        return ((com.yunke.whats4b.bean.TimePointEnum) Enum.valueOf(com.yunke.whats4b.bean.TimePointEnum, p1));
    }

    public static com.yunke.whats4b.bean.TimePointEnum[] values()
    {
        return ((com.yunke.whats4b.bean.TimePointEnum[]) com.yunke.whats4b.bean.TimePointEnum.$VALUES.clone());
    }

    public long getInterval()
    {
        return this.interval;
    }
}
