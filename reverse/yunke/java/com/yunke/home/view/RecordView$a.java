package com.yunke.home.view;
public abstract synthetic class RecordView$a {
    public static final synthetic int[] a;

    static RecordView$a()
    {
        int[] v0_2 = new int[com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.values().length];
        com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.IDLE.ordinal()[int v1_4] = 1;
        com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.RECORDING.ordinal()[int v1_0] = 2;
        try {
            com.zlw.main.recorderlib.recorder.RecordHelper$RecordState.PAUSE.ordinal()[int v1_2] = 3;
        } catch (NoSuchFieldError) {
        }
        com.yunke.home.view.RecordView$a.a = v0_2;
        return;
    }
}
