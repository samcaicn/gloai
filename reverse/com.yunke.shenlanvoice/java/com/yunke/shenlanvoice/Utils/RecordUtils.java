package com.yunke.shenlanvoice.Utils;
public class RecordUtils {
    private static com.yunke.shenlanvoice.Utils.RecordUtils$RecordDataCallback dataCallback;
    private static String destDir;
    private static long elapsedTime;
    private static final String fileDir;
    private static android.os.Handler handler;
    private static Boolean isSave;
    private static boolean isShowActivity;
    private static String path;
    private static final com.yunke.shenlanvoice.recorderlib.RecordManager recordManager;
    private static long startTime;
    private static Runnable updateTimer;

    static RecordUtils()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.fileDir = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory()).append("/voicesales/").toString();
        com.yunke.shenlanvoice.Utils.RecordUtils.recordManager = com.yunke.shenlanvoice.recorderlib.RecordManager.getInstance();
        com.yunke.shenlanvoice.Utils.RecordUtils.isShowActivity = 0;
        com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime = 0;
        com.yunke.shenlanvoice.Utils.RecordUtils.startTime = 0;
        com.yunke.shenlanvoice.Utils.RecordUtils.handler = new android.os.Handler(android.os.Looper.getMainLooper());
        com.yunke.shenlanvoice.Utils.RecordUtils.path = 0;
        com.yunke.shenlanvoice.Utils.RecordUtils.isSave = Boolean.valueOf(0);
        com.yunke.shenlanvoice.Utils.RecordUtils.updateTimer = new com.yunke.shenlanvoice.Utils.RecordUtils$1();
        com.yunke.shenlanvoice.Utils.RecordUtils.destDir = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory()).append("/voicesalesbk/").toString();
        return;
    }

    public RecordUtils()
    {
        return;
    }

    static synthetic long access$000()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime;
    }

    static synthetic long access$002(long p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime = p0;
        return p0;
    }

    static synthetic long access$100()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.startTime;
    }

    static synthetic void access$200(long p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.updateTimerText(p0);
        return;
    }

    static synthetic android.os.Handler access$300()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.handler;
    }

    static synthetic void access$400(java.io.File p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.moveVoiceFile(p0);
        return;
    }

    static synthetic void access$500(java.io.File p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.saveToShenLanH5(p0);
        return;
    }

    static synthetic Boolean access$600()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.isSave;
    }

    static synthetic void access$700(com.yunke.shenlanvoice.model.U_VoiceSaveVM p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.startListActivtiy(p0);
        return;
    }

    public static void checkAndCopyLastRecording(String p11)
    {
        if (com.yunke.shenlanvoice.Utils.RecordUtils.isIdle()) {
            String v1_15 = new String[1];
            v1_15[0] = new StringBuilder().append("checkAndCopyLastRecording called with destPath: ").append(p11).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v1_15);
            if (!android.text.TextUtils.isEmpty(p11)) {
                String v2_6 = com.yunke.shenlanvoice.Utils.RecordUtils.fileDir;
                String v1_13 = new java.io.File(v2_6);
                if ((v1_13.exists()) && (v1_13.isDirectory())) {
                    String v1_14 = v1_13.listFiles();
                    if ((v1_14 != null) && (v1_14.length != 0)) {
                        String v2_5 = 0;
                        String v4_0 = -9223372036854775808;
                        String v6_0 = v1_14.length;
                        int v7 = 0;
                        while (v7 < v6_0) {
                            String v8 = v1_14[v7];
                            if ((v8.isFile()) && ((v8.getName().toLowerCase().endsWith(".mp3")) && (v8.lastModified() > v4_0))) {
                                v4_0 = v8.lastModified();
                                v2_5 = v8;
                            }
                            v7++;
                        }
                        if (v2_5 != null) {
                            String v1_16 = new String[1];
                            v1_16[0] = new StringBuilder().append("Latest file found: ").append(v2_5.getAbsolutePath()).toString();
                            com.yunke.shenlanvoice.http.YunKeLog.e(v1_16);
                            String v1_18 = new java.io.File(p11);
                            if (!v1_18.exists()) {
                                String v4_9 = new String[1];
                                v4_9[0] = new StringBuilder().append("Destination directory created: ").append(v1_18.mkdirs()).toString();
                                com.yunke.shenlanvoice.http.YunKeLog.e(v4_9);
                            }
                            Exception v11_16 = new java.io.File(v1_18, v2_5.getName());
                            if (!v11_16.exists()) {
                                try {
                                    cn.hutool.core.io.FileUtil.copy(v2_5, v11_16, 1);
                                    String v1_20 = new String[1];
                                    v1_20[0] = new StringBuilder().append("File copied successfully to: ").append(v11_16.getAbsolutePath()).toString();
                                    com.yunke.shenlanvoice.http.YunKeLog.e(v1_20);
                                    com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(4, v11_16.getAbsolutePath());
                                } catch (Exception v11_18) {
                                    String[] v0_1 = new String[1];
                                    v0_1[0] = new StringBuilder().append("Error copying file: ").append(v11_18.getMessage()).toString();
                                    com.yunke.shenlanvoice.http.YunKeLog.e(v0_1);
                                    v11_18.printStackTrace();
                                }
                            } else {
                                String[] v0_2 = new String[1];
                                v0_2[0] = new StringBuilder().append("File already exists in destination: ").append(v11_16.getAbsolutePath()).append(", skipping copy.").toString();
                                com.yunke.shenlanvoice.http.YunKeLog.e(v0_2);
                            }
                        } else {
                            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"No MP3 files found in source directory."}));
                            return;
                        }
                    } else {
                        Exception v11_7 = new String[1];
                        v11_7[0] = new StringBuilder().append("No files found in source directory: ").append(v2_6).toString();
                        com.yunke.shenlanvoice.http.YunKeLog.e(v11_7);
                        return;
                    }
                } else {
                    Exception v11_8 = new String[1];
                    v11_8[0] = new StringBuilder().append("Source directory does not exist or is not a directory: ").append(v2_6).toString();
                    com.yunke.shenlanvoice.http.YunKeLog.e(v11_8);
                }
            } else {
                com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"destPath is empty, returning."}));
                return;
            }
        }
        return;
    }

    public static boolean checkPermissions()
    {
        return com.hjq.permissions.XXPermissions.isGranted(com.yunke.shenlanvoice.VoiceApp.mContext, new String[] {"android.permission.RECORD_AUDIO", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE"}));
    }

    private static void copyVoiceFile(java.io.File p6)
    {
        if (android.text.TextUtils.isEmpty(com.yunke.shenlanvoice.Utils.RecordUtils.path)) {
            com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(4);
        } else {
            cn.hutool.core.io.FileUtil.mkdir(com.yunke.shenlanvoice.Utils.RecordUtils.path);
            String v0_2 = new java.io.File(p6.getAbsolutePath());
            java.io.File v4_2 = new java.io.File(com.yunke.shenlanvoice.Utils.RecordUtils.path, p6.getName());
            cn.hutool.core.io.FileUtil.copy(v0_2, v4_2, 1);
            com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(0);
            com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(4, v4_2.getAbsolutePath());
        }
        String[] v6_3 = new String[1];
        v6_3[0] = new StringBuilder().append("录音已经复制到").append(com.yunke.shenlanvoice.Utils.RecordUtils.path).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v6_3);
        return;
    }

    private static void createRecordDir()
    {
        String v1_0 = com.yunke.shenlanvoice.Utils.RecordUtils.fileDir;
        java.io.IOException v0_2 = new java.io.File(v1_0);
        if ((!v0_2.exists()) && (!v0_2.mkdirs())) {
            throw new java.io.IOException(new StringBuilder().append("无法创建录音目录: ").append(v1_0).toString());
        } else {
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"createRecordDir 录音目录和标记文件创建完成"}));
            return;
        }
    }

    public static com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState getRecordState()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.getState();
    }

    private static void initRecordConfig(com.yunke.shenlanvoice.recorderlib.RecordManager p2)
    {
        p2.init(com.yunke.shenlanvoice.VoiceApp.mContext, 0);
        p2.changeFormat(com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3);
        p2.changeRecordConfig(p2.getRecordConfig().setSampleRate(16000));
        p2.changeRecordConfig(p2.getRecordConfig().setEncodingConfig(2));
        p2.changeRecordDir(com.yunke.shenlanvoice.Utils.RecordUtils.fileDir);
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"initRecordConfig 录音配置初始化完成"}));
        com.yunke.shenlanvoice.Utils.RecordUtils.initRecordEvent();
        return;
    }

    public static void initRecordEvent()
    {
        com.yunke.shenlanvoice.recorderlib.RecordManager v0 = com.yunke.shenlanvoice.Utils.RecordUtils.recordManager;
        v0.setRecordStateListener(new com.yunke.shenlanvoice.Utils.RecordUtils$2());
        v0.setRecordFftDataListener(com.yunke.shenlanvoice.Utils.RecordUtils$$ExternalSyntheticLambda0.INSTANCE);
        return;
    }

    public static boolean isIdle()
    {
        int v0_1;
        int v0_0 = com.yunke.shenlanvoice.Utils.RecordUtils.recordManager;
        if ((v0_0.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE) && (v0_0.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP)) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        return v0_1;
    }

    public static boolean isIsShowActivity()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.isShowActivity;
    }

    public static boolean isPause()
    {
        int v0_2;
        if (com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    public static boolean isRecord()
    {
        int v0_2;
        if (com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.getState() != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    static synthetic void lambda$initRecordEvent$1(byte[] p1)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils$RecordDataCallback v0 = com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback;
        if (v0 != null) {
            v0.onWaveDataUpdate(p1);
        }
        return;
    }

    static synthetic void lambda$initRecordEvent$2(byte[] p2)
    {
        if ((p2 != null) && (com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback != null)) {
            com.yunke.shenlanvoice.Utils.RecordUtils.handler.post(new com.yunke.shenlanvoice.Utils.RecordUtils$$ExternalSyntheticLambda2(p2));
        }
        return;
    }

    static synthetic void lambda$updateTimerText$0(String p1)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils$RecordDataCallback v0 = com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback;
        if (v0 != null) {
            v0.onTimeUpdate(p1);
        }
        return;
    }

    private static void moveVoiceFile(java.io.File p4)
    {
        cn.hutool.core.io.FileUtil.mkdir(com.yunke.shenlanvoice.Utils.RecordUtils.destDir);
        cn.hutool.core.io.FileUtil.move(new java.io.File(p4.getAbsolutePath()), new java.io.File(com.yunke.shenlanvoice.Utils.RecordUtils.destDir, new StringBuilder().append(p4.getName()).append(".bk").toString()), 1);
        com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(0);
        String[] v4_6 = new String[1];
        v4_6[0] = new StringBuilder().append("录音已经复制到").append(com.yunke.shenlanvoice.Utils.RecordUtils.destDir).toString();
        com.yunke.shenlanvoice.http.YunKeLog.e(v4_6);
        return;
    }

    public static void pauseRecord()
    {
        if (com.yunke.shenlanvoice.Utils.RecordUtils.isRecord()) {
            com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.pause();
            com.yunke.shenlanvoice.Utils.RecordUtils.pauseTimer();
            com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(1);
            com.yunke.shenlanvoice.Utils.RecordUtils.updateTimerText(com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime);
            com.yunke.shenlanvoice.http.PhoneUtil.getInstance().vibrator(com.yunke.shenlanvoice.VoiceApp.mContext, 200, 10);
        }
        return;
    }

    private static void pauseTimer()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.handler.removeCallbacks(com.yunke.shenlanvoice.Utils.RecordUtils.updateTimer);
        return;
    }

    public static void registerDataCallback(com.yunke.shenlanvoice.Utils.RecordUtils$RecordDataCallback p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback = p0;
        return;
    }

    private static void resetTimer()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.handler.removeCallbacks(com.yunke.shenlanvoice.Utils.RecordUtils.updateTimer);
        com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime = 0;
        com.yunke.shenlanvoice.Utils.RecordUtils.updateTimerText(0);
        return;
    }

    public static void resumeRecord()
    {
        if (com.yunke.shenlanvoice.Utils.RecordUtils.isPause()) {
            com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.resume();
            com.yunke.shenlanvoice.Utils.RecordUtils.startTimer();
            com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(2);
            com.yunke.shenlanvoice.http.PhoneUtil.getInstance().vibrator(com.yunke.shenlanvoice.VoiceApp.mContext, 200, 10);
        }
        return;
    }

    private static void saveToShenLanH5(java.io.File p8)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.copyVoiceFile(p8);
        com.yunke.shenlanvoice.Utils.RecordUtils$3 v0_1 = new java.util.HashMap();
        java.util.HashMap v1_10 = com.yunke.shenlanvoice.Utils.DateUtils.getCurrentMMDDHH();
        v0_1.put("location", "");
        v0_1.put("theme", new StringBuilder().append(v1_10).append("的录音").toString());
        v0_1.put("end_Time", new StringBuilder().append(p8.lastModified()).append("").toString());
        if (p8 != null) {
            java.util.HashMap v1_9 = com.yunke.shenlanvoice.http.PhoneUtil.getDuration(p8.getAbsolutePath());
            v0_1.put("voicetime", new StringBuilder().append(v1_9).append("").toString());
            v0_1.put("start_Time", new StringBuilder().append((p8.lastModified() - ((long) (v1_9 * 1000)))).append("").toString());
        }
        v0_1.put("mark", new StringBuilder().append(java.util.UUID.randomUUID()).append("").toString());
        v0_1.put("stopaction", "stopaction");
        java.util.HashMap v1_22 = new java.util.HashMap();
        if (p8 != null) {
            v1_22.put("voiceFile", p8);
            v0_1.put("fileName", p8.getName());
            v0_1.put("filePath", p8.getAbsolutePath());
        }
        com.yunke.shenlanvoice.http.IRequest.post(com.yunke.shenlanvoice.VoiceApp.mContext, "/yunkeCellPhone/voice/v1/savevoice", v0_1, v1_22).execute2(new com.yunke.shenlanvoice.Utils.RecordUtils$3());
        return;
    }

    public static void sendRecordBtnToWidget(int p1)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(p1, 0);
        return;
    }

    public static void sendRecordBtnToWidget(int p5, String p6)
    {
        String[] v0_0 = com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger;
        if (v0_0 != null) {
            try {
                String v3_5 = new android.os.Bundle();
                v3_5.putInt("rec_state_sync", p5);
            } catch (String v5_1) {
                String[] v6_1 = new String[1];
                v6_1[0] = new StringBuilder().append("sendRecordBtnToWidget 发送录音按钮状态异常: ").append(v5_1.getMessage()).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v6_1);
                v5_1.printStackTrace();
                return;
            }
            if (!android.text.TextUtils.isEmpty(p6)) {
                v3_5.putString("rec_path_sync", p6);
            }
            String v4_1 = android.os.Message.obtain();
            v4_1.setData(v3_5);
            com.yunke.shenlanvoice.reciver.CommonMessenger.sendMessage(v0_0, v4_1);
            String[] v0_6 = new String[1];
            v0_6[0] = new StringBuilder().append("sendRecordBtnToWidget 成功发送录音按钮状态到小组件: ").append(p5).append(" (0:开始, 1:暂停, 2:继续, 3:删除, 4:停止)--path--").append(p6).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v0_6);
            return;
        } else {
            String[] v6_2 = new String[1];
            v6_2[0] = new StringBuilder().append("sendRecordBtnToWidget  messenger: ").append(v0_0).append(", recordStatus: ").append(p5).toString();
            com.yunke.shenlanvoice.http.YunKeLog.e(v6_2);
            return;
        }
    }

    private static void sendRecordTimeToWidget(int p4)
    {
        String[] v0_0 = com.yunke.shenlanvoice.reciver.WigetContentProvider.messenger;
        if (v0_0 != null) {
            try {
                int v1_6 = new android.os.Bundle();
                v1_6.putInt("rec_time_sync", p4);
                String v2_7 = android.os.Message.obtain();
                v2_7.setData(v1_6);
                com.yunke.shenlanvoice.reciver.CommonMessenger.sendMessage(v0_0, v2_7);
                android.util.Log.e("d", new StringBuilder().append("sendRecordTimeToWidget 成功发送录音时间到小组件: ").append(p4).append("秒").toString());
            } catch (Exception v4_4) {
                String[] v0_3 = new String[1];
                v0_3[0] = new StringBuilder().append("sendRecordTimeToWidget 发送录音时间到小组件异常: ").append(v4_4.getMessage()).toString();
                com.yunke.shenlanvoice.http.YunKeLog.e(v0_3);
                v4_4.printStackTrace();
            }
            return;
        } else {
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"sendRecordTimeToWidget messenger 为 null，无法发送录音时间到小组件"}));
            return;
        }
    }

    public static void setIsShowActivity(boolean p0)
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.isShowActivity = p0;
        return;
    }

    private static void startListActivtiy(com.yunke.shenlanvoice.model.U_VoiceSaveVM p4)
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.setComponent(new android.content.ComponentName("com.yunke.enterprisep", "com.yunkelib.newitem.yingyong.salesvoice.activity.U_VoiceSaveActivity"));
        v0_1.putExtra("dataBeanStr", com.yunke.shenlanvoice.http.GsonUtils.toJson(p4.getData()));
        v0_1.setFlags(335544320);
        com.yunke.shenlanvoice.VoiceApp.mContext.startActivity(v0_1);
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startListActivtiy   启动页面展示 "}));
        return;
    }

    public static boolean startRecord()
    {
        return com.yunke.shenlanvoice.Utils.RecordUtils.startRecord(0, com.yunke.shenlanvoice.Utils.RecordUtils.isSave);
    }

    public static boolean startRecord(String p9, Boolean p10)
    {
        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startRecordingInBackground 尝试在后台启动录音"}));
        if (com.yunke.shenlanvoice.Utils.RecordUtils.checkPermissions()) {
            if (!com.yunke.shenlanvoice.Utils.RecordUtils.isRecord()) {
                try {
                    com.yunke.shenlanvoice.Utils.RecordUtils.initRecordConfig(com.yunke.shenlanvoice.Utils.RecordUtils.recordManager);
                    try {
                        com.yunke.shenlanvoice.Utils.RecordUtils.createRecordDir();
                        try {
                            Boolean v0_25 = new String[1];
                            v0_25[0] = new StringBuilder().append("startRecord - 入参 copy_path: ").append(p9).append(", copy_isSave: ").append(p10).toString();
                            com.yunke.shenlanvoice.http.YunKeLog.e(v0_25);
                        } catch (String[] v9_1) {
                            String v10_1 = new String[1];
                            v10_1[0] = new StringBuilder().append("startRecordingInBackground 启动录音服务失败: ").append(v9_1.getMessage()).toString();
                            com.yunke.shenlanvoice.http.YunKeLog.e(v10_1);
                            v9_1.printStackTrace();
                            return 0;
                        }
                        if (android.text.TextUtils.isEmpty(p9)) {
                            p9 = com.yunke.shenlanvoice.http.SPUtils.getSharePreString(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_record_path", 0);
                            Boolean v0_29 = new String[1];
                            v0_29[0] = new StringBuilder().append("startRecord - 从SP读取 extra_key_record_path: ").append(p9).toString();
                            com.yunke.shenlanvoice.http.YunKeLog.e(v0_29);
                        }
                        if (!android.text.TextUtils.isEmpty(p9)) {
                            com.yunke.shenlanvoice.Utils.RecordUtils.path = p9;
                        }
                        if (p10 == null) {
                            p10 = Boolean.valueOf(com.yunke.shenlanvoice.http.SPUtils.getSharePreBool(com.yunke.shenlanvoice.VoiceApp.mContext, "extra_key_no_pop_save", 0));
                            String[] v9_15 = new String[1];
                            v9_15[0] = new StringBuilder().append("startRecord - 从SP读取 extra_key_no_pop_save: ").append(p10).toString();
                            com.yunke.shenlanvoice.http.YunKeLog.e(v9_15);
                        }
                        com.yunke.shenlanvoice.Utils.RecordUtils.isSave = p10;
                        String[] v9_2 = new String[1];
                        v9_2[0] = new StringBuilder().append("startRecord - 最终使用 path: ").append(com.yunke.shenlanvoice.Utils.RecordUtils.path).append(", isSave: ").append(com.yunke.shenlanvoice.Utils.RecordUtils.isSave).toString();
                        com.yunke.shenlanvoice.http.YunKeLog.e(v9_2);
                        com.yunke.shenlanvoice.recorderlib.recorder.RecordService.startRecording(com.yunke.shenlanvoice.VoiceApp.mContext);
                        com.yunke.shenlanvoice.Utils.RecordUtils.setIsShowActivity(0);
                        com.yunke.shenlanvoice.Utils.RecordUtils.startTimer();
                        com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(0);
                        com.yunke.shenlanvoice.http.PhoneUtil.getInstance().vibrator(com.yunke.shenlanvoice.VoiceApp.mContext, 200, 10);
                        com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startRecordingInBackground  录音服务启动成功"}));
                        return 1;
                    } catch (String[] v9_11) {
                        String v10_10 = new String[1];
                        v10_10[0] = new StringBuilder().append("startRecordingInBackground  创建录音目录失败: ").append(v9_11.getMessage()).toString();
                        com.yunke.shenlanvoice.http.YunKeLog.e(v10_10);
                        v9_11.printStackTrace();
                        return 0;
                    }
                } catch (String[] v9_3) {
                    String v10_9 = new String[1];
                    v10_9[0] = new StringBuilder().append("startRecordingInBackground 初始化录音配置失败: ").append(v9_3.getMessage()).toString();
                    com.yunke.shenlanvoice.http.YunKeLog.e(v10_9);
                    v9_3.printStackTrace();
                    return 0;
                }
            } else {
                com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startRecordingInBackground 正在录音中，无需重复启动"}));
                return 1;
            }
        } else {
            com.yunke.shenlanvoice.http.YunKeLog.e(new String[] {"startRecordingInBackground 权限未授予，无法在后台启动录音"}));
            return 0;
        }
    }

    private static void startTimer()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.startTime = (System.currentTimeMillis() - com.yunke.shenlanvoice.Utils.RecordUtils.elapsedTime);
        com.yunke.shenlanvoice.Utils.RecordUtils.handler.post(com.yunke.shenlanvoice.Utils.RecordUtils.updateTimer);
        return;
    }

    public static void stopRecord()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.recordManager.stop();
        com.yunke.shenlanvoice.Utils.RecordUtils.resetTimer();
        if (com.yunke.shenlanvoice.Utils.RecordUtils.isIdle()) {
            com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordBtnToWidget(4);
        }
        com.yunke.shenlanvoice.http.PhoneUtil.getInstance().vibrator(com.yunke.shenlanvoice.VoiceApp.mContext, 200, 10);
        return;
    }

    public static void unregisterDataCallback()
    {
        com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback = 0;
        return;
    }

    private static void updateTimerText(long p3)
    {
        android.os.Handler v3_2 = ((int) (p3 / 1000));
        String v4_3 = (v3_2 / 60);
        com.yunke.shenlanvoice.Utils.RecordUtils$$ExternalSyntheticLambda1 v0_9 = (v3_2 % 60);
        com.yunke.shenlanvoice.Utils.RecordUtils.sendRecordTimeToWidget(v3_2);
        String v1_2 = new Object[2];
        v1_2[0] = Integer.valueOf(v4_3);
        v1_2[1] = Integer.valueOf(v0_9);
        String v4_2 = String.format("%02d:%02d", v1_2);
        android.util.Log.e("ddd", new StringBuilder().append("打印下时间展示").append(v3_2).append("---").append(v4_2).toString());
        if (com.yunke.shenlanvoice.Utils.RecordUtils.dataCallback != null) {
            com.yunke.shenlanvoice.Utils.RecordUtils.handler.post(new com.yunke.shenlanvoice.Utils.RecordUtils$$ExternalSyntheticLambda1(v4_2));
        }
        return;
    }
}
