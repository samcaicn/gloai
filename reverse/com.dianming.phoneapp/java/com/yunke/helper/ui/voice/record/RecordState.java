package com.yunke.helper.ui.voice.record;
public final enum class RecordState extends java.lang.Enum {
    public static final enum com.yunke.helper.ui.voice.record.RecordState a;
    public static final enum com.yunke.helper.ui.voice.record.RecordState b;
    public static final enum com.yunke.helper.ui.voice.record.RecordState c;
    public static final enum com.yunke.helper.ui.voice.record.RecordState d;
    private static final synthetic com.yunke.helper.ui.voice.record.RecordState[] e;

    static RecordState()
    {
        com.yunke.helper.ui.voice.record.RecordState.a = new com.yunke.helper.ui.voice.record.RecordState("IDLE", 0);
        com.yunke.helper.ui.voice.record.RecordState.b = new com.yunke.helper.ui.voice.record.RecordState("RECORDING", 1);
        com.yunke.helper.ui.voice.record.RecordState.c = new com.yunke.helper.ui.voice.record.RecordState("DONE", 2);
        com.yunke.helper.ui.voice.record.RecordState.d = new com.yunke.helper.ui.voice.record.RecordState("UPLOADING", 3);
        com.yunke.helper.ui.voice.record.RecordState.e = com.yunke.helper.ui.voice.record.RecordState.a();
        return;
    }

    private RecordState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    private static final synthetic com.yunke.helper.ui.voice.record.RecordState[] a()
    {
        return new com.yunke.helper.ui.voice.record.RecordState[] {com.yunke.helper.ui.voice.record.RecordState.a, com.yunke.helper.ui.voice.record.RecordState.b, com.yunke.helper.ui.voice.record.RecordState.c, com.yunke.helper.ui.voice.record.RecordState.d});
    }

    public static com.yunke.helper.ui.voice.record.RecordState valueOf(String p1)
    {
        return ((com.yunke.helper.ui.voice.record.RecordState) Enum.valueOf(com.yunke.helper.ui.voice.record.RecordState, p1));
    }

    public static com.yunke.helper.ui.voice.record.RecordState[] values()
    {
        return ((com.yunke.helper.ui.voice.record.RecordState[]) com.yunke.helper.ui.voice.record.RecordState.e.clone());
    }
}
