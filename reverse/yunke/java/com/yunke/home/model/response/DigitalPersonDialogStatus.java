package com.yunke.home.model.response;
public final enum class DigitalPersonDialogStatus extends java.lang.Enum {
    private static final synthetic kotlin.enums.a $ENTRIES;
    private static final synthetic com.yunke.home.model.response.DigitalPersonDialogStatus[] $VALUES;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus ABNORMAL;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus COMPOSING;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus NOT_STARTED;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus STARTING;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus STREAMING;
    public static final enum com.yunke.home.model.response.DigitalPersonDialogStatus WAITING;

    private static final synthetic com.yunke.home.model.response.DigitalPersonDialogStatus[] $values()
    {
        com.yunke.home.model.response.DigitalPersonDialogStatus v2 = com.yunke.home.model.response.DigitalPersonDialogStatus.WAITING;
        com.yunke.home.model.response.DigitalPersonDialogStatus v4 = com.yunke.home.model.response.DigitalPersonDialogStatus.STREAMING;
        return new com.yunke.home.model.response.DigitalPersonDialogStatus[] {com.yunke.home.model.response.DigitalPersonDialogStatus.NOT_STARTED, com.yunke.home.model.response.DigitalPersonDialogStatus.ABNORMAL});
    }

    static DigitalPersonDialogStatus()
    {
        com.yunke.home.model.response.DigitalPersonDialogStatus.NOT_STARTED = new com.yunke.home.model.response.DigitalPersonDialogStatus("NOT_STARTED", 0);
        com.yunke.home.model.response.DigitalPersonDialogStatus.COMPOSING = new com.yunke.home.model.response.DigitalPersonDialogStatus("COMPOSING", 1);
        com.yunke.home.model.response.DigitalPersonDialogStatus.WAITING = new com.yunke.home.model.response.DigitalPersonDialogStatus("WAITING", 2);
        com.yunke.home.model.response.DigitalPersonDialogStatus.STARTING = new com.yunke.home.model.response.DigitalPersonDialogStatus("STARTING", 3);
        com.yunke.home.model.response.DigitalPersonDialogStatus.STREAMING = new com.yunke.home.model.response.DigitalPersonDialogStatus("STREAMING", 4);
        com.yunke.home.model.response.DigitalPersonDialogStatus.ABNORMAL = new com.yunke.home.model.response.DigitalPersonDialogStatus("ABNORMAL", 5);
        kotlin.enums.a v0_10 = com.yunke.home.model.response.DigitalPersonDialogStatus.$values();
        com.yunke.home.model.response.DigitalPersonDialogStatus.$VALUES = v0_10;
        com.yunke.home.model.response.DigitalPersonDialogStatus.$ENTRIES = kotlin.enums.b.a(v0_10);
        return;
    }

    private DigitalPersonDialogStatus(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static kotlin.enums.a getEntries()
    {
        return com.yunke.home.model.response.DigitalPersonDialogStatus.$ENTRIES;
    }

    public static com.yunke.home.model.response.DigitalPersonDialogStatus valueOf(String p1)
    {
        return ((com.yunke.home.model.response.DigitalPersonDialogStatus) Enum.valueOf(com.yunke.home.model.response.DigitalPersonDialogStatus, p1));
    }

    public static com.yunke.home.model.response.DigitalPersonDialogStatus[] values()
    {
        return ((com.yunke.home.model.response.DigitalPersonDialogStatus[]) com.yunke.home.model.response.DigitalPersonDialogStatus.$VALUES.clone());
    }
}
