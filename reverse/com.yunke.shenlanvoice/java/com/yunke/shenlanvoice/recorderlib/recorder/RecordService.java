package com.yunke.shenlanvoice.recorderlib.recorder;
public class RecordService extends android.app.Service {
    private static final int ACTION_INVALID = 0;
    private static final String ACTION_NAME = "action_type";
    private static final int ACTION_PAUSE_RECORD = 4;
    private static final int ACTION_RESUME_RECORD = 3;
    private static final int ACTION_START_RECORD = 1;
    private static final int ACTION_STOP_RECORD = 2;
    private static final String PARAM_PATH = "path";
    private static final String TAG = "RecordService";
    private static com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig currentConfig;
    private static android.content.Context mContext;

    static RecordService()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig = new com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig();
        return;
    }

    public RecordService()
    {
        return;
    }

    public static boolean changeFormat(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat p2)
    {
        if (com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE) {
            return 0;
        } else {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig.setFormat(p2);
            return 1;
        }
    }

    public static boolean changeRecordConfig(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig p2)
    {
        if (com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE) {
            return 0;
        } else {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig = p2;
            return 1;
        }
    }

    public static void changeRecordDir(String p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig.setRecordDir(p1);
        return;
    }

    private void doPauseRecording()
    {
        Object[] v1_1 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doPauseRecording", v1_1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().pause();
        return;
    }

    private void doResumeRecording()
    {
        Object[] v1_1 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doResumeRecording", v1_1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().resume();
        return;
    }

    public static void doResumeRecordingBack()
    {
        Object[] v1_1 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doResumeRecording", v1_1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().resume();
        return;
    }

    private void doStartRecording(String p4)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig v1_1 = new Object[1];
        v1_1[0] = p4;
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doStartRecording path: %s", v1_1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().start(p4, com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig);
        return;
    }

    public static void doStartRecordingBack()
    {
        String v1_2 = new Object[1];
        v1_2[0] = com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getFilePath();
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doStartRecording path: %s", v1_2);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().start(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getFilePath(), com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig);
        return;
    }

    private void doStopRecording()
    {
        int v0_0 = com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG;
        String[] v2_2 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.v(v0_0, "doStopRecording", v2_2);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().stop();
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.setRecordFftDataListener(0);
        String[] v2_1 = new String[2];
        v2_1[0] = v0_0;
        v2_1[1] = "录音已停止，状态已清除";
        com.yunke.shenlanvoice.http.YunKeLog.e(v2_1);
        this.stopSelf();
        return;
    }

    public static void doStopRecordingBack()
    {
        Object[] v1_1 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "doStopRecording", v1_1);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().stop();
        return;
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig getCurrentConfig()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig;
    }

    private static String getFilePath()
    {
        String v0_1 = com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig.getRecordDir();
        if (com.zlw.main.recorderlib.utils.FileUtils.createOrExistsDir(v0_1)) {
            String v1_6 = java.util.Locale.getDefault();
            java.util.Locale v4_0 = new Object[1];
            v4_0[0] = com.zlw.main.recorderlib.utils.FileUtils.getNowString(new java.text.SimpleDateFormat("yyyyMMdd_HH_mm_ss", java.util.Locale.SIMPLIFIED_CHINESE));
            String v1_0 = String.format(v1_6, "record_%s", v4_0);
            java.util.Locale v4_1 = java.util.Locale.getDefault();
            Object[] v5_5 = new Object[3];
            v5_5[0] = v0_1;
            v5_5[1] = v1_0;
            v5_5[2] = com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig.getFormat().getExtension();
            return String.format(v4_1, "%s%s%s", v5_5);
        } else {
            Object[] v3_0 = new Object[1];
            v3_0[0] = v0_1;
            com.zlw.main.recorderlib.utils.Logger.w(com.yunke.shenlanvoice.recorderlib.recorder.RecordService.TAG, "文件夹创建失败：%s", v3_0);
            return 0;
        }
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig getRecordConfig()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig;
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState getState()
    {
        return com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().getState();
    }

    public static void pauseRecording(android.content.Context p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.mContext = p3;
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.shenlanvoice.recorderlib.recorder.RecordService);
        v0_1.putExtra("action_type", 4);
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public static void resumeRecording(android.content.Context p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.mContext = p3;
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.shenlanvoice.recorderlib.recorder.RecordService);
        v0_1.putExtra("action_type", 3);
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public static void setCurrentConfig(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig p0)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.currentConfig = p0;
        return;
    }

    public static void setRecordDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordDataListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().setRecordDataListener(p1);
        return;
    }

    public static void setRecordFftDataListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordFftDataListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().setRecordFftDataListener(p1);
        return;
    }

    public static void setRecordSoundSizeListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordSoundSizeListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().setRecordSoundSizeListener(p1);
        return;
    }

    public static void setRecordStateListener(com.yunke.shenlanvoice.recorderlib.recorder.listener.RecordStateListener p1)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.getInstance().setRecordStateListener(p1);
        return;
    }

    public static void startBackRecord(android.content.Context p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.mContext = p3;
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.shenlanvoice.recorderlib.recorder.RecordService);
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public static void startRecording(android.content.Context p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.mContext = p3;
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.shenlanvoice.recorderlib.recorder.RecordService);
        v0_1.putExtra("action_type", 1);
        v0_1.putExtra("path", com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getFilePath());
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public static void stopRecording(android.content.Context p3)
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.mContext = p3;
        android.content.Intent v0_1 = new android.content.Intent(p3, com.yunke.shenlanvoice.recorderlib.recorder.RecordService);
        v0_1.putExtra("action_type", 2);
        if (android.os.Build$VERSION.SDK_INT < 26) {
            p3.startService(v0_1);
        } else {
            p3.startForegroundService(v0_1);
        }
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public int onStartCommand(android.content.Intent p6, int p7, int p8)
    {
        if (p6 != null) {
            int v1_2 = new String[1];
            v1_2[0] = new StringBuilder().append("打印服务是否启动成功").append(p8).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v1_2);
            com.yunke.shenlanvoice.Utils.NoficationUtil.startNotifation(this, "后台录音");
            int v1_1 = p6.getExtras();
            if ((v1_1 == 0) || (!v1_1.containsKey("action_type"))) {
                return super.onStartCommand(p6, p7, p8);
            } else {
                String v6_2 = v1_1.getInt("action_type", 0);
                if (v6_2 != 1) {
                    if (v6_2 != 2) {
                        if (v6_2 != 3) {
                            if (v6_2 == 4) {
                                com.yunke.shenlanvoice.Utils.NoficationUtil.startNotifation(this, "录音暂停");
                                this.doPauseRecording();
                            }
                        } else {
                            com.yunke.shenlanvoice.Utils.NoficationUtil.startNotifation(this, "正在录音");
                            this.doResumeRecording();
                        }
                    } else {
                        this.doStopRecording();
                        com.yunke.shenlanvoice.Utils.NoficationUtil.stopNotioncation(this, p8);
                    }
                } else {
                    com.yunke.shenlanvoice.Utils.NoficationUtil.startNotifation(this, "正在录音");
                    this.doStartRecording(v1_1.getString("path"));
                }
                return 1;
            }
        } else {
            return super.onStartCommand(p6, p7, p8);
        }
    }
}
