package com.yunke.shenlanvoice.recorderlib;
public class RecordManager {
    private static final String TAG = "RecordManager";
    private static volatile com.yunke.shenlanvoice.recorderlib.RecordManager instance;
    private android.content.Context context;

    static RecordManager()
    {
        return;
    }

    private RecordManager()
    {
        return;
    }

    public static com.yunke.shenlanvoice.recorderlib.RecordManager getInstance()
    {
        if (com.yunke.shenlanvoice.recorderlib.RecordManager.instance == null) {
            try {
                if (com.yunke.shenlanvoice.recorderlib.RecordManager.instance == null) {
                    com.yunke.shenlanvoice.recorderlib.RecordManager.instance = new com.yunke.shenlanvoice.recorderlib.RecordManager();
                }
            } catch (com.yunke.shenlanvoice.recorderlib.RecordManager v1_3) {
                throw v1_3;
            }
        }
        return com.yunke.shenlanvoice.recorderlib.RecordManager.instance;
    }

    public boolean changeFormat(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat p1)
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.changeFormat(p1);
    }

    public boolean changeRecordConfig(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig p1)
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.changeRecordConfig(p1);
    }

    public void changeRecordDir(String p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.changeRecordDir(p1);
        return;
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig getRecordConfig()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getRecordConfig();
    }

    public com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState getState()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getState();
    }

    public void init(android.content.Context p1, boolean p2)
    {
        this.context = p1;
        com.zlw.main.recorderlib.utils.Logger.IsDebug = p2;
        return;
    }

    public void pause()
    {
        android.content.Context v0 = this.context;
        if (v0 != null) {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.pauseRecording(v0);
            return;
        } else {
            return;
        }
    }

    public void resume()
    {
        android.content.Context v0 = this.context;
        if (v0 != null) {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.resumeRecording(v0);
            return;
        } else {
            return;
        }
    }

    public void setRecordDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordDataListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.setRecordDataListener(p1);
        return;
    }

    public void setRecordFftDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.setRecordFftDataListener(p1);
        return;
    }

    public void setRecordSoundSizeListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.setRecordSoundSizeListener(p1);
        return;
    }

    public void setRecordStateListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.setRecordStateListener(p1);
        return;
    }

    public void start()
    {
        if (this.context != null) {
            Object[] v1_1 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.i(com.yunke.shenlanvoice.recorderlib.RecordManager.TAG, new StringBuilder().append("start...").append(this.context).toString(), v1_1);
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.startRecording(this.context);
            return;
        } else {
            Object[] v1_2 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.RecordManager.TAG, "未进行初始化", v1_2);
            return;
        }
    }

    public void stop()
    {
        android.content.Context v0 = this.context;
        if (v0 != null) {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.stopRecording(v0);
            return;
        } else {
            return;
        }
    }
}
