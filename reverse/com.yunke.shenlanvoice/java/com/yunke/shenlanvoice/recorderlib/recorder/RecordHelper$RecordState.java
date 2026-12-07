package com.yunke.shenlanvoice.recorderlib.recorder;
public final enum class RecordHelper$RecordState extends java.lang.Enum {
    private static final synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[] $VALUES;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState FINISH;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState IDLE;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState PAUSE;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState RECORDING;
    public static final enum com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState STOP;

    private static synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[] $values()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[] v0_1 = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[5];
        v0_1[0] = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE;
        v0_1[1] = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING;
        v0_1[2] = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE;
        v0_1[3] = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP;
        v0_1[4] = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.FINISH;
        return v0_1;
    }

    static RecordHelper$RecordState()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState("IDLE", 0);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState("RECORDING", 1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState("PAUSE", 2);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState("STOP", 3);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.FINISH = new com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState("FINISH", 4);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.$VALUES = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.$values();
        return;
    }

    private RecordHelper$RecordState(String p1, int p2)
    {
        super(p1, p2);
        return;
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState valueOf(String p1)
    {
        return ((com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState) Enum.valueOf(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState, p1));
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[] values()
    {
        return ((com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState[]) com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.$VALUES.clone());
    }
}
