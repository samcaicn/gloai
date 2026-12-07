package com.yunke.home.model;
public final enum class LiveDataStatus extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.LiveDataStatus[] $VALUES;
    public static final enum com.yunke.home.model.LiveDataStatus COMPLETE;
    public static final enum com.yunke.home.model.LiveDataStatus ERROR;
    public static final enum com.yunke.home.model.LiveDataStatus RESET;
    public static final enum com.yunke.home.model.LiveDataStatus START;
    public static final enum com.yunke.home.model.LiveDataStatus SUCCESS;
    private String message;

    private static final synthetic com.yunke.home.model.LiveDataStatus[] $values()
    {
        return new com.yunke.home.model.LiveDataStatus[] {com.yunke.home.model.LiveDataStatus.START, com.yunke.home.model.LiveDataStatus.SUCCESS, com.yunke.home.model.LiveDataStatus.ERROR, com.yunke.home.model.LiveDataStatus.COMPLETE, com.yunke.home.model.LiveDataStatus.RESET});
    }

    static LiveDataStatus()
    {
        com.yunke.home.model.LiveDataStatus.START = new com.yunke.home.model.LiveDataStatus("START", 0);
        com.yunke.home.model.LiveDataStatus.SUCCESS = new com.yunke.home.model.LiveDataStatus("SUCCESS", 1);
        com.yunke.home.model.LiveDataStatus.ERROR = new com.yunke.home.model.LiveDataStatus("ERROR", 2);
        com.yunke.home.model.LiveDataStatus.COMPLETE = new com.yunke.home.model.LiveDataStatus("COMPLETE", 3);
        com.yunke.home.model.LiveDataStatus.RESET = new com.yunke.home.model.LiveDataStatus("RESET", 4);
        kotlin.enums.a v0_7 = com.yunke.home.model.LiveDataStatus.$values();
        com.yunke.home.model.LiveDataStatus.$VALUES = v0_7;
        com.yunke.home.model.LiveDataStatus.$ENTRIES = kotlin.enums.b.a(v0_7);
        return;
    }

    private LiveDataStatus(String p1, int p2)
    {
        super(p1, p2);
        super.message = super.toString();
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.LiveDataStatus.$ENTRIES;
    }

    public static synthetic com.yunke.home.model.LiveDataStatus setMessage$default(com.yunke.home.model.LiveDataStatus p0, String p1, int p2, Object p3)
    {
        if (p3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setMessage");
        } else {
            if ((p2 & 1) != 0) {
                p1 = "";
            }
            return p0.setMessage(p1);
        }
    }

    public static com.yunke.home.model.LiveDataStatus valueOf(String p1)
    {
        return ((com.yunke.home.model.LiveDataStatus) Enum.valueOf(com.yunke.home.model.LiveDataStatus, p1));
    }

    public static com.yunke.home.model.LiveDataStatus[] values()
    {
        return ((com.yunke.home.model.LiveDataStatus[]) com.yunke.home.model.LiveDataStatus.$VALUES.clone());
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final com.yunke.home.model.LiveDataStatus setMessage(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        this.message = p2;
        return this;
    }
}
