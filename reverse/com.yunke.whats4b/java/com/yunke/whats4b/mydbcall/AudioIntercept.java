package com.yunke.whats4b.mydbcall;
public abstract class AudioIntercept {
    private static final String AUDIO_INTERCEPT_DISABLED_FILE = "MyDBNotUpload";
    protected static final long AUDIO_NOTIFY_FILE_WAIT = 100;
    protected static final long AUDIO_NOTIFY_WAIT_MAX_TIMES = 36000;
    private static final String AUDIO_RECORD_COMPRESS_RES_FILE = "audio_record_compress_res_file";
    protected static final String AUDIO_RECORD_START_NOTIFY_FILE = "audio_record_start_notify";
    private static final long AUDIO_RECORD_TRACE_MAX_DIFF = 5000;
    private static final String AUDIO_TRACK_COMPRESS_RES_FILE = "audio_track_compress_res_file";
    protected static final String AUDIO_TRACK_START_NOTIFY_FILE = "audio_track_start_notify";
    protected static final String AUDIO_TRACK_STOP_NOTIFY_FILE = "audio_track_stop_notify";
    protected static final int CHECK_NOTI_RESP_FILE_EXIST_WAIT = 1000;
    protected static final int INTERCEPTION_AUDIO_RECORD = 0;
    protected static final int INTERCEPTION_AUDIO_TRACK = 1;
    protected static final String[] INTERCEPTION_TYPE_NAME = None;
    protected static final int INTERCEPT_FILE_NAME_INDEX_BASE = 2;
    protected static final int INTERCEPT_FILE_NAME_INDEX_GZ = 3;
    protected static final int INTERCEPT_FILE_NAME_INDEX_HEAD = 1;
    protected static final int INTERCEPT_FILE_NAME_INDEX_PCM = 0;
    private static final long MYDB_CALL_NOTIFIY_EFFECT_DIFF_TIME = 65000;
    private static final String MYDB_CALL_RECORD_END_FILE = "mydb_call_end_file";
    protected static final String MYDB_CALL_START_NOTIFY_FILE = "mydb_call_start_notify";
    protected static final int NOTIFY_RESP_TIME_THRESHOLD = 2000;
    protected static final String SIP_CALL_INTERCEPT_DUO_WXID_PATH = "wxid_duo/";
    private static final String SIP_CALL_INTERCEPT_END_NOTIFY_PATH = "mydbcallend/";
    protected static final int SIP_CALL_INTERCEPT_FILE_NAME_NUM = 4;
    protected static final String[] SIP_CALL_INTERCEPT_FILE_TMP_PATH = None;
    protected static final String SIP_CALL_INTERCEPT_NOTIFIY_FILE = "sip_call_intercept_notify";
    private static final String SIP_CALL_INTERCEPT_RECORD_BACKUP_RES_PATH = "mydbcallbackupres/";
    protected static final String SIP_CALL_INTERCEPT_RECORD_HEAD_FILE_EXT = ".head";
    protected static final String SIP_CALL_INTERCEPT_RECORD_PATH = "mydbcall/";
    private static final String SIP_CALL_INTERCEPT_RECORD_RES_PATH = "mydbcallres/";
    protected static final String SIP_CALL_INTERCEPT_RECORD_ZIP_FILE_EXT = ".zip";
    protected static final String SIP_CALL_INTERCEPT_RESONSE_FILE = "sip_call_intercept_response";
    protected static final String SIP_CALL_INTERCEPT_WXID_PATH = "wxid/";
    private static final String TAG = "AudioIntercept";
    private boolean ENABLE_PCM_SIZE_CHECK;
    protected String[] SIP_CALL_INTERCEPT_APP;
    protected String[] SIP_CALL_INTERCEPT_FILE_HEAD;
    private com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread mAudioRecordInterceptThread;
    protected android.content.Context mContext;
    private long mDebugReadSize;
    private long mDebugReadTimes;
    private long mDebugWriteFileSize;
    private long mDebugWriteFileTimes;
    private String mInterceptFileHead;
    protected int mInterceptType;
    private long mRecordStartTime;
    private long mRecordStopTime;

    static AudioIntercept()
    {
        com.yunke.whats4b.mydbcall.AudioIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH = new String[] {"owner", "opposite"});
        com.yunke.whats4b.mydbcall.AudioIntercept.INTERCEPTION_TYPE_NAME = new String[] {"AudioRecord", "AudioTrack"});
        return;
    }

    AudioIntercept(android.content.Context p4, int p5)
    {
        this.mAudioRecordInterceptThread = 0;
        this.mDebugReadTimes = 0;
        this.mDebugReadSize = 0;
        this.mDebugWriteFileTimes = 0;
        this.mDebugWriteFileSize = 0;
        this.mInterceptFileHead = "";
        this.mRecordStartTime = -1;
        this.mRecordStopTime = -1;
        int v2_0 = new String[0];
        this.SIP_CALL_INTERCEPT_APP = v2_0;
        int v2_1 = new String[0];
        this.SIP_CALL_INTERCEPT_FILE_HEAD = v2_1;
        this.mInterceptType = -1;
        this.ENABLE_PCM_SIZE_CHECK = 0;
        this.mContext = 0;
        this.mInterceptType = p5;
        this.mContext = p4;
        this.initSipCallInterceptApp();
        return;
    }

    static synthetic void access$000(com.yunke.whats4b.mydbcall.AudioIntercept p0)
    {
        p0.debugAddWriteFileTimes();
        return;
    }

    static synthetic void access$100(com.yunke.whats4b.mydbcall.AudioIntercept p0, int p1)
    {
        p0.debugAddWriteFileSize(p1);
        return;
    }

    static synthetic boolean access$200(com.yunke.whats4b.mydbcall.AudioIntercept p0)
    {
        return p0.ENABLE_PCM_SIZE_CHECK;
    }

    static synthetic boolean access$300(com.yunke.whats4b.mydbcall.AudioIntercept p0, java.io.File p1, long p2)
    {
        return p0.checkSecondNotifyTime(p1, p2);
    }

    static synthetic String access$400(com.yunke.whats4b.mydbcall.AudioIntercept p0, String[] p1)
    {
        return p0.parseMyDBID(p1);
    }

    private boolean checkSecondNotifyTime(java.io.File p18, long p19)
    {
        if (p18 != null) {
            long v11 = 0;
            try {
                if (p18.exists()) {
                    long v12_0 = 0;
                    while (!p18.canRead()) {
                        if (v12_0 < 36000) {
                            v12_0++;
                            com.yunke.util.CommonTools.threadSleep(100);
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" cannot read notify file ").append(p18.getAbsolutePath()).toString());
                            return 0;
                        }
                    }
                    long v12_2 = new java.io.RandomAccessFile(p18, "rw");
                    try {
                        String v15_0;
                        String v13_0 = v12_2.readLong();
                    } catch (String v0_8) {
                        v11 = v12_2;
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" check notify file ").append(p18.getAbsolutePath()).append(" caught exception -> ").append(v0_8.toString()).toString(), v0_8);
                        if (v11 != 0) {
                            try {
                                v11.close();
                            } catch (String v0_21) {
                                Exception v3_13 = v0_21;
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p18.getAbsolutePath()).append(" caught exception -> ").append(v3_13.toString()).toString(), v3_13);
                            }
                        }
                        return 0;
                    } catch (String v0_33) {
                        Exception v3_12 = v0_33;
                        v11 = v12_2;
                    }
                    if (v13_0 <= p19) {
                        v15_0 = (p19 - v13_0);
                    } else {
                        v15_0 = (v13_0 - p19);
                    }
                    int v10_1;
                    int v10_0 = v15_0;
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" check notify file ").append(p18.getAbsolutePath()).append(" create time=").append(v13_0).append(" startTime=").append(p19).append(" diff=").append(v10_0).toString());
                    if (v10_0 >= 5000) {
                        v10_1 = 0;
                    } else {
                        v10_1 = 1;
                    }
                    try {
                        v12_2.close();
                    } catch (String v0_48) {
                        Exception v3_17 = v0_48;
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p18.getAbsolutePath()).append(" caught exception -> ").append(v3_17.toString()).toString(), v3_17);
                    }
                    return v10_1;
                } else {
                    return 0;
                }
            } catch (String v0_8) {
            } catch (String v0_9) {
                v3_12 = v0_9;
            }
            if (v11 != 0) {
                try {
                    v11.close();
                } catch (String v0_10) {
                    int v4_3 = v0_10;
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime0: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p18.getAbsolutePath()).append(" caught exception -> ").append(v4_3.toString()).toString(), v4_3);
                }
            }
            throw v3_12;
        }
        return 0;
    }

    private boolean createNotifyFile(String p7)
    {
        Exception v2_6 = new java.io.File(p7);
        if (v2_6.exists()) {
            v2_6.delete();
        }
        try {
            v2_6.createNewFile();
            int v3_1 = new java.io.RandomAccessFile(v2_6, "rw");
            try {
                v3_1.writeLong(System.currentTimeMillis());
                try {
                    v3_1.close();
                } catch (Exception v2_11) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createNotifyFile: close caught exception ->  mInterceptType=").append(this.mInterceptType).toString(), v2_11);
                }
                return 1;
            } catch (Throwable v7_2) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createNotifyFile: caught exception ->  mInterceptType=").append(this.mInterceptType).toString(), v7_2);
                if (v3_1 != 0) {
                    try {
                        v3_1.close();
                    } catch (Exception v2_10) {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createNotifyFile: close caught exception ->  mInterceptType=").append(this.mInterceptType).toString(), v2_10);
                    }
                }
                return 0;
            }
        } catch (Exception v2_1) {
            v3_1 = 0;
            v7_2 = v2_1;
        } catch (Exception v2_0) {
            v3_1 = 0;
            Throwable v7_1 = v2_0;
            if (v3_1 != 0) {
                try {
                    v3_1.close();
                } catch (Exception v2_9) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createNotifyFile: close caught exception ->  mInterceptType=").append(this.mInterceptType).toString(), v2_9);
                }
            }
            throw v7_1;
        } catch (Throwable v7_1) {
        }
    }

    private void debugAddReadSize(int p5)
    {
        this.mDebugReadSize = (this.mDebugReadSize + ((long) p5));
        return;
    }

    private void debugAddReadTimes()
    {
        this.mDebugReadTimes = (this.mDebugReadTimes + 1);
        return;
    }

    private void debugAddWriteFileSize(int p5)
    {
        this.mDebugWriteFileSize = (this.mDebugWriteFileSize + ((long) p5));
        return;
    }

    private void debugAddWriteFileTimes()
    {
        this.mDebugWriteFileTimes = (this.mDebugWriteFileTimes + 1);
        return;
    }

    private void debugInitReadInfo()
    {
        this.mDebugReadTimes = 0;
        this.mDebugReadSize = 0;
        this.mDebugWriteFileTimes = 0;
        this.mDebugWriteFileSize = 0;
        return;
    }

    private void dumoDebugInfo()
    {
        String v0_1 = new StringBuffer();
        v0_1.append("sip call intercept: dumoDebugInfo:");
        v0_1.append(new StringBuilder().append(" listener add buffer times=").append(this.mDebugReadTimes).toString());
        v0_1.append(new StringBuilder().append(" listener add buffer size=").append(this.mDebugReadSize).toString());
        v0_1.append(new StringBuilder().append(" recording thread save file times=").append(this.mDebugWriteFileTimes).toString());
        v0_1.append(new StringBuilder().append(" recording thread save file size=").append(this.mDebugWriteFileSize).toString());
        v0_1.append(new StringBuilder().append(" recording type=").append(this.mInterceptType).toString());
        com.yunke.util.YunkeLog.v("MyDBCall", v0_1.toString());
        return;
    }

    private void dumpDebugReadInfo()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: dumpDebugReadInfo: mDebugReadTimes=").append(this.mDebugReadTimes).append(" mDebugReadSize=").append(this.mDebugReadSize).append(" mInterceptType=").append(this.mInterceptType).toString());
        return;
    }

    private void dumpDebugWriteInfo()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: dumpDebugWriteInfo: mDebugWriteFileTimes=").append(this.mDebugWriteFileTimes).append(" mDebugWriteFileSize=").append(this.mDebugWriteFileSize).append(" mInterceptType=").append(this.mInterceptType).toString());
        return;
    }

    private void dumpPkgList(String[] p7)
    {
        if (p7 != null) {
            int v1_4 = new StringBuffer();
            String v2_0 = p7.length;
            int v3 = 0;
            while (v3 < v2_0) {
                v1_4.append(new StringBuilder().append(p7[v3]).append(";").toString());
                v3++;
            }
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.dumpPkgList: ").append(v1_4.toString()).append(" mInterceptType=").append(this.mInterceptType).toString());
            return;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.dumpPkgList: invalid pkg list. mInterceptType=").append(this.mInterceptType).toString());
            return;
        }
    }

    private void dumpRunningAppProcessInfo(java.util.List p4)
    {
        String v0_1 = new StringBuffer();
        String v4_6 = p4.iterator();
        while (v4_6.hasNext()) {
            v0_1.append(new StringBuilder().append(((android.app.ActivityManager$RunningAppProcessInfo) v4_6.next()).processName).append(";").toString());
        }
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.dumpRunningAppProcessInfo: ").append(v0_1.toString()).append(" mInterceptType=").append(this.mInterceptType).toString());
        return;
    }

    public static boolean getIsAudioInterceptEnabled()
    {
        int v0_0 = android.os.Environment.getExternalStorageDirectory();
        if (v0_0 != 0) {
            int v0_3 = v0_0.getAbsolutePath();
            if ((v0_3 != 0) && (v0_3.length() != 0)) {
                if (!v0_3.endsWith("/")) {
                    v0_3 = new StringBuilder().append(v0_3).append("/").toString();
                }
                int v0_9 = new StringBuilder().append(new StringBuilder().append(v0_3).append("mydbcall/").toString()).append("MyDBNotUpload").toString();
                java.io.File v1_9 = new java.io.File(v0_9);
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.initIsAudioInterceptEnabled: enabled=").append((v1_9.exists() ^ 1)).append(" disableFileName=").append(v0_9).toString());
                return (v1_9.exists() ^ 1);
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.getIsAudioInterceptEnabled: invalid sdcard path");
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioIntercept.getIsAudioInterceptEnabled: invalid sdcard path file.");
            return 0;
        }
    }

    private String getMyDBID()
    {
        String v1_0 = this;
        try {
            String v22;
            String v23;
            String v12_1 = this.mContext.getSharedPreferences("audio_intercept", 0);
            int v13_1 = v12_1.getInt("req_id", 0);
            v12_1.edit().putInt("req_id", (v13_1 + 2));
            android.net.Uri v7_1 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid/").append(v13_1).append("_").append("com.tencent.mm_preferences.xml").toString();
            String v12_11 = (v13_1 + 1);
            String v17 = "";
            String v18 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid_duo/").append(v12_11).append("_").append("com.tencent.mm_preferences.xml").toString();
            String v19_1 = v12_11;
            try {
                if (!com.yunke.whats4b.util.YunkeUtil.isXiaomi()) {
                    try {
                        if (!com.yunke.whats4b.util.YunkeUtil.isOppo()) {
                            if (!com.yunke.whats4b.util.YunkeUtil.isVivo()) {
                                v1_0 = this;
                                v23 = "backupAppData newOutPath > ";
                                v22 = v7_1;
                                v7_1 = v22;
                            } else {
                                String v0_0 = new android.os.Bundle();
                                v0_0.putString("extra_src", "/data/data/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml");
                                if (!com.yunke.whats4b.util.YunkeUtil.vivoOldModel()) {
                                    String v1_3;
                                    if (!v7_1.contains("/")) {
                                        v1_3 = "";
                                    } else {
                                        v1_3 = v7_1.substring(0, (v7_1.lastIndexOf("/") + 1));
                                    }
                                    com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append("backupAppData newOutPath > ").append(v1_3).toString());
                                    v0_0.putString("extra_out", v1_3);
                                } else {
                                    v0_0.putString("extra_out", v7_1);
                                }
                                v0_0.putString("package", "com.tencent.mm");
                                v0_0.putInt("extra_request_id", v13_1);
                                v1_0 = this;
                                v22 = v7_1;
                                v23 = "backupAppData newOutPath > ";
                                this.mContext.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v0_0);
                            }
                        } else {
                            try {
                                if ((android.text.TextUtils.isEmpty(v7_1)) || (!v7_1.contains("/"))) {
                                    try {
                                        String v0_6 = new java.io.File(v7_1);
                                    } catch (String v0_7) {
                                    }
                                    if (!v0_6.exists()) {
                                        v0_6.mkdirs();
                                    }
                                    String v0_9 = new android.os.Bundle();
                                    v0_9.putString("extra_src", "/data/data/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml");
                                    v0_9.putString("extra_out", v7_1);
                                    v0_9.putString("package", "com.tencent.mm");
                                    v0_9.putInt("extra_request_id", v13_1);
                                    v22 = v7_1;
                                    try {
                                        this.mContext.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v0_9);
                                        v1_0 = this;
                                        v23 = "backupAppData newOutPath > ";
                                    } catch (String v0_7) {
                                        v7_1 = v22;
                                    }
                                } else {
                                    String v0_3 = v7_1.lastIndexOf("/");
                                    if (v0_3 <= null) {
                                    } else {
                                        v7_1 = v7_1.substring(0, (v0_3 + 1));
                                    }
                                }
                            } catch (String v0_7) {
                            }
                            com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append("backupAppData caught > ").append(v0_7.toString()).toString(), v0_7);
                            v1_0 = this;
                            v23 = "backupAppData newOutPath > ";
                        }
                    } catch (String v0_10) {
                        com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append("getMyDBID error caught > ").append(v0_10.toString()).toString());
                        return v17;
                    } catch (String v0_11) {
                        com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append("getMyDBID caught > ").append(v0_11.toString()).toString(), v0_11);
                        return v17;
                    }
                } else {
                    com.miui.enterprise.sdk.ApplicationManager.getInstance().backupData("/data/data/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml", v7_1, "com.tencent.mm", v13_1);
                }
            } catch (String v0_11) {
            } catch (String v0_10) {
            }
            String v19_0;
            String v11_2;
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.getMyDBID:  backup ").append("/data/data/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml").append(" outPath=").append(v7_1).append(" mInterceptType=").append(v1_0.mInterceptType).toString());
            if (!com.yunke.whats4b.util.YunkeUtil.isXiaomi()) {
                String v11_1 = v19_1;
                if (!com.yunke.whats4b.util.YunkeUtil.isOppo()) {
                    v19_0 = v11_1;
                    v11_2 = v18;
                    if (!com.yunke.whats4b.util.YunkeUtil.isVivo()) {
                        String v5_7 = v11_2;
                    } else {
                        String v0_26 = new android.os.Bundle();
                        v0_26.putString("extra_src", "/data/user/999/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml");
                        if (!com.yunke.whats4b.util.YunkeUtil.vivoOldModel()) {
                            if (!com.yunke.whats4b.util.YunkeUtil.vivoOldModel()) {
                                String v5_3;
                                if (!v11_2.contains("/")) {
                                    v5_3 = "";
                                } else {
                                    v5_3 = v11_2.substring(0, (v11_2.lastIndexOf("/") + 1));
                                }
                                com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append(v23).append(v5_3).toString());
                                v0_26.putString("extra_out", v5_3);
                            } else {
                                v0_26.putString("extra_out", v11_2);
                            }
                            v0_26.putString("package", "com.tencent.mm");
                            v0_26.putInt("extra_request_id", v13_1);
                            v1_0.mContext.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v0_26);
                        } else {
                            return "";
                        }
                    }
                } else {
                    try {
                        v19_0 = v11_1;
                        v11_2 = v18;
                        try {
                            if ((!android.text.TextUtils.isEmpty(v18)) && (v11_2.contains("/"))) {
                                String v0_30 = v11_2.lastIndexOf("/");
                                if (v0_30 > null) {
                                    v11_2 = v11_2.substring(0, (v0_30 + 1));
                                }
                            }
                        } catch (String v0_28) {
                            v5_7 = v11_2;
                            com.yunke.util.YunkeLog.e("AudioIntercept", new StringBuilder().append("backupAppData caught > ").append(v0_28.toString()).toString(), v0_28);
                        }
                        String v0_34 = new java.io.File(v11_2);
                        if (!v0_34.exists()) {
                            v0_34.mkdirs();
                        }
                        String v0_36 = new android.os.Bundle();
                        v0_36.putString("extra_src", "/data/user/999/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml");
                        v0_36.putString("extra_out", v11_2);
                        v0_36.putString("package", "com.tencent.mm");
                        v0_36.putInt("extra_request_id", v13_1);
                        v1_0.mContext.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v0_36);
                    } catch (String v0_28) {
                        v19_0 = v11_2;
                        v11_2 = v18;
                    }
                }
            } else {
                android.content.ContentResolver v2_10 = v18;
                String v11_3 = v19_1;
                com.miui.enterprise.sdk.ApplicationManager.getInstance().backupData("/data/user/999/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml", v2_10, "com.tencent.mm", v11_3);
                v19_0 = v11_3;
                v11_2 = v2_10;
            }
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.getMyDBID:  duo backup ").append("/data/user/999/com.tencent.mm/shared_prefs/com.tencent.mm_preferences.xml").append(" outPathDuo=").append(v5_7).append(" mInterceptType=").append(v1_0.mInterceptType).toString());
            String v0_52 = new StringBuilder().append("wxid_");
            Object[] v3_21 = new Object[1];
            v3_21[0] = Integer.valueOf(v13_1);
            String v0_55 = v0_52.append(String.format("%d", v3_21)).append("-");
            Object[] v3_25 = new Object[1];
            v3_25[0] = Integer.valueOf(v19_0);
            return v0_55.append(String.format("%d", v3_25)).toString();
        } catch (String v0_11) {
            v17 = "package";
        } catch (String v0_10) {
            v17 = "package";
        }
    }

    private int hasDstApp(String[] p10)
    {
        if (p10 != null) {
            int v2_3 = this.SIP_CALL_INTERCEPT_APP.length;
            if (v2_3 != 0) {
                int v5 = 0;
                while (v5 < p10.length) {
                    String v6 = p10[v5];
                    if ((v6 != null) && (v6.length() > 0)) {
                        int v7_1 = 0;
                        while (v7_1 < v2_3) {
                            if (!v6.startsWith(this.SIP_CALL_INTERCEPT_APP[v7_1])) {
                                v7_1++;
                            } else {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.hasDstApp: got dest app ").append(v6).append(" mInterceptType=").append(this.mInterceptType).toString());
                                return v7_1;
                            }
                        }
                    }
                    v5++;
                }
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.hasDstApp: not got dst app. mInterceptType=").append(this.mInterceptType).toString());
                return -1;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.hasDstApp: no app to intercept. mInterceptType=").append(this.mInterceptType).toString());
                return -1;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.hasDstApp: invalid pkg list. mInterceptType=").append(this.mInterceptType).toString());
            return -1;
        }
    }

    private void initSipCallInterceptApp()
    {
        String v1_0 = new String[1];
        this.SIP_CALL_INTERCEPT_APP = v1_0;
        v1_0[0] = "com.tencent.mm";
        String[] v0_1 = new String[1];
        this.SIP_CALL_INTERCEPT_FILE_HEAD = v0_1;
        v0_1[0] = "mydb_call_record";
        return;
    }

    private String parseMyDBID(String p10)
    {
        String v1 = "";
        try {
            String v3_4 = javax.xml.parsers.DocumentBuilderFactory.newInstance().newDocumentBuilder();
            int v4_10 = new java.io.File(p10);
        } catch (String v10_5) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID: caught exception  mInterceptType=").append(this.mInterceptType).toString(), v10_5);
            return v1;
        }
        if (!v4_10.exists()) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  out put path not exist ").append(p10).append(" mInterceptType=").append(this.mInterceptType).toString());
            String v10_16 = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("wxid/").append("com.tencent.mm_preferences.xml").toString();
            v4_10 = new java.io.File(v10_16);
            if (!v4_10.exists()) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  not exist ").append(v10_16).append(" mInterceptType=").append(this.mInterceptType).toString());
                return "";
            }
        }
        String v10_19 = v3_4.parse(v4_10).getDocumentElement().getChildNodes();
        String v3_3 = v10_19.getLength();
        int v4_11 = 0;
        while (v4_11 < v3_3) {
            org.w3c.dom.Element v5_3 = v10_19.item(v4_11);
            if ((v5_3 instanceof org.w3c.dom.Element)) {
                org.w3c.dom.Element v5_4 = ((org.w3c.dom.Element) v5_3);
                if ((v5_4.getAttribute("name") != null) && ("login_weixin_username".equals(v5_4.getAttribute("name")))) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  get wmydbid ").append("").append(" mInterceptType=").append(this.mInterceptType).toString());
                    v1 = v5_4.getTextContent();
                    break;
                }
            }
            v4_11++;
        }
        return v1;
    }

    private String parseMyDBID(String[] p11)
    {
        String v0_1 = new StringBuffer();
        String[] v2 = new String[2];
        int v6_1 = 0;
        v2[0] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid/").append(p11[0]).append("_").append("com.tencent.mm_preferences.xml").toString();
        v2[1] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/").append("mydbcall/").append("wxid_duo/").append(p11[1]).append("_").append("com.tencent.mm_preferences.xml").toString();
        String v11_6 = new String[2];
        v11_6[0] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/loginDB/").append("com.tencent.mm_preferences.xml").toString();
        v11_6[1] = new StringBuilder().append(android.os.Environment.getExternalStorageDirectory().getAbsolutePath()).append("/loginDB1/").append("com.tencent.mm_preferences.xml").toString();
        while (v6_1 < 2) {
            if (new java.io.File(v2[v6_1]).exists()) {
                int v5_15 = this.parseMyDBID(v2[v6_1]);
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  No.").append(v6_1).append(" is ").append(v5_15).append(" mInterceptType=").append(this.mInterceptType).toString());
                if (!android.text.TextUtils.isEmpty(v5_15)) {
                    com.yunke.whats4b.util.SharedPreferenceUtil.addWxidSP(this.mContext, v5_15);
                    if (v6_1 != 0) {
                        if (v0_1.length() > 0) {
                            v0_1.append("-");
                            v0_1.append("wxid");
                            v0_1.append("_");
                        }
                        v0_1.append(v5_15);
                    } else {
                        v0_1.append(v5_15);
                    }
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  out put path not exist ").append(v2[v6_1]).append(" mInterceptType=").append(this.mInterceptType).toString());
                v2[v6_1] = v11_6[v6_1];
                if (new java.io.File(v2[v6_1]).exists()) {
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  not exist ").append(v2[v6_1]).append(" mInterceptType=").append(this.mInterceptType).toString());
                }
            }
            v6_1++;
        }
        String v11_7 = v0_1.toString();
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.parseMyDBID:  res -> ").append(v11_7).append(" mInterceptType=").append(this.mInterceptType).toString());
        return v11_7;
    }

    protected boolean checkSecondNotifyTime(java.io.File p21, long p22, long p24, android.os.Bundle p26)
    {
        if (p21 != null) {
            java.io.RandomAccessFile v13 = 0;
            try {
                if (p21.exists()) {
                    java.io.RandomAccessFile v14_2 = new java.io.RandomAccessFile(p21, "rw");
                    try {
                        int v12_1 = v14_2.readLong();
                    } catch (String v0_11) {
                        String v3_4 = " close notify file ";
                        String v4_1 = " caught exception -> ";
                        v13 = v14_2;
                        try {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime: mInterceptType=").append(this.mInterceptType).append(" check notify file ").append(p21.getAbsolutePath()).append(v4_1).append(v0_11.toString()).toString(), v0_11);
                        } catch (String v0_10) {
                            Exception v2_11 = v0_10;
                        }
                        if (v13 != null) {
                            try {
                                v13.close();
                            } catch (String v0_22) {
                                Exception v2_12 = v0_22;
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime: mInterceptType=").append(this.mInterceptType).append(v3_4).append(p21.getAbsolutePath()).append(v4_1).append(v2_12.toString()).toString(), v2_12);
                            }
                        }
                        return 0;
                    } catch (String v0_32) {
                        v3_4 = " close notify file ";
                        v4_1 = " caught exception -> ";
                        v2_11 = v0_32;
                        v13 = v14_2;
                    }
                    if ((p24 < 0) && (p26 != null)) {
                        try {
                            p26.putLong("MATEKEY", v12_1);
                        } catch (String v0_33) {
                            v2_11 = v0_33;
                            v3_4 = " close notify file ";
                            v4_1 = " caught exception -> ";
                        }
                    }
                    String v17_0;
                    if (v12_1 <= p22) {
                        v17_0 = (p22 - v12_1);
                    } else {
                        v17_0 = (v12_1 - p22);
                    }
                    long v8_0 = v17_0;
                    try {
                        try {
                            int v12_0;
                            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime: mInterceptType=").append(this.mInterceptType).append(" check notify file ").append(p21.getAbsolutePath()).append(" create time=").append(v12_1).append(" startTime=").append(p22).append(" diff=").append(v8_0).append(" key=").append(p24).append(" mateKey=").append(p26).toString());
                        } catch (String v0_11) {
                            v3_4 = " close notify file ";
                            v4_1 = " caught exception -> ";
                        } catch (String v0_32) {
                            v3_4 = " close notify file ";
                            v4_1 = " caught exception -> ";
                        }
                        if (v8_0 >= 5000) {
                            v12_0 = 0;
                        } else {
                            v12_0 = 1;
                        }
                        try {
                            v14_2.close();
                        } catch (String v0_0) {
                            Exception v2_1 = v0_0;
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p21.getAbsolutePath()).append(" caught exception -> ").append(v2_1.toString()).toString(), v2_1);
                        }
                        return v12_0;
                    } catch (String v0_11) {
                        v3_4 = " close notify file ";
                    } catch (String v0_32) {
                        v3_4 = " close notify file ";
                    }
                } else {
                    return 0;
                }
            } catch (String v0_11) {
                v3_4 = " close notify file ";
                v4_1 = " caught exception -> ";
            } catch (String v0_10) {
                v3_4 = " close notify file ";
                v4_1 = " caught exception -> ";
            }
            if (v13 != null) {
                try {
                    v13.close();
                } catch (String v0_12) {
                    Exception v5_3 = v0_12;
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBInterceptionThread.checkSecondNotifyTime: mInterceptType=").append(this.mInterceptType).append(v3_4).append(p21.getAbsolutePath()).append(v4_1).append(v5_3.toString()).toString(), v5_3);
                }
            }
            throw v2_11;
        }
        return 0;
    }

    protected String[] createDstAppInterceptSavePath(int p4, String p5, long p6, long p8)
    {
        if (!p5.endsWith("/")) {
            p5 = new StringBuilder().append(p5).append("/").toString();
        }
        String[] v5_5 = new StringBuilder().append(p5).append(p6).append("/").toString();
        String v6_1 = this.getDateTimeString(p8);
        try {
            String v0_2 = new java.io.File(v5_5);
        } catch (String v0_4) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createDstAppInterceptSavePath: mInterceptType=").append(this.mInterceptType).append(" create save path caught exception -> ").toString(), v0_4);
            v5_5 = new String[2];
            v5_5[0] = 0;
            v5_5[1] = v6_1;
            return v5_5;
        } catch (Exception) {
            String[] v4_2 = new String[2];
            v4_2[0] = v5_5;
            v4_2[1] = v6_1;
            return v4_2;
        }
        if ((v0_2.exists()) || (v0_2.mkdirs())) {
            String[] v4_3 = new String[2];
            v4_3[0] = v5_5;
            v4_3[1] = v6_1;
            return v4_3;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createDstAppInterceptSavePath: create save path ").append(v5_5).append(" failed. mInterceptType=").append(this.mInterceptType).toString());
            String[] v4_4 = new String[2];
            v4_4[0] = v5_5;
            v4_4[1] = v6_1;
            return v4_4;
        }
    }

    protected String createNotify(String[] p4, int p5)
    {
        String v4_4 = new StringBuilder().append(p4[0]).append(p4[1]).append("_").append(this.getMyDBID()).toString();
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioRecordIntercept.createNotify: dstAppSavePathHead=").append(v4_4).append(" mInterceptType=").append(this.mInterceptType).toString());
        return v4_4;
    }

    protected long createSecondNotify(String p12, long p13)
    {
        java.io.RandomAccessFile v7_2 = 0;
        try {
            int v8_1 = new java.io.File(p12);
        } catch (Exception v13_3) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" create notify file ").append(p12).append(" caught exception -> ").append(v13_3.toString()).toString(), v13_3);
            if (v7_2 != null) {
                try {
                    v7_2.close();
                } catch (Exception v13_2) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p12).append(" caught exception -> ").append(v13_2.toString()).toString(), v13_2);
                }
            }
            return -1;
        } catch (Exception v13_1) {
            if (v7_2 != null) {
                try {
                    v7_2.close();
                } catch (Exception v14_2) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p12).append(" caught exception -> ").append(v14_2.toString()).toString(), v14_2);
                }
            }
            throw v13_1;
        }
        if (!v8_1.exists()) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" create notify file ").append(p12).toString());
            if (!v8_1.createNewFile()) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" create notify file ").append(p12).append(" failed.").toString());
                return -1;
            }
        }
        java.io.RandomAccessFile v9_10 = new java.io.RandomAccessFile(v8_1, "rw");
        try {
            if (p13 <= 0) {
                p13 = System.currentTimeMillis();
                v9_10.writeLong(p13);
            } else {
                v9_10.writeLong(p13);
            }
            try {
                v9_10.close();
            } catch (Exception v0_8) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.createSecondNotify: mInterceptType=").append(this.mInterceptType).append(" close notify file ").append(p12).append(" caught exception -> ").append(v0_8.toString()).toString(), v0_8);
            }
            return p13;
        } catch (Exception v13_3) {
            v7_2 = v9_10;
        } catch (Exception v13_1) {
            v7_2 = v9_10;
        }
    }

    protected void deleteFile(String p6, boolean p7)
    {
        try {
            String v0_1 = new java.io.File(p6);
        } catch (boolean v7_1) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.deleteFile: delete ").append(p6).append(" caught exception ->  mInterceptType=").append(this.mInterceptType).toString(), v7_1);
            return;
        }
        if (!v0_1.isDirectory()) {
            if (!v0_1.exists()) {
                return;
            } else {
                v0_1.delete();
                return;
            }
        } else {
            java.io.File[] v1_0 = v0_1.listFiles();
            if (v1_0 != null) {
                int v2 = v1_0.length;
                int v3 = 0;
                while (v3 < v2) {
                    this.deleteFile(v1_0[v3].getAbsolutePath(), p7);
                    v3++;
                }
            }
            if (!p7) {
                return;
            } else {
                v0_1.delete();
                return;
            }
        }
    }

    protected String getDateTimeString(long p2)
    {
        Object[] v0_1 = new Object[1];
        v0_1[0] = Long.valueOf(p2);
        return String.format("%d", v0_1);
    }

    protected String[] getInterceptRecordPathName(String p2)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.getInterceptRecordPathName: wrong here. mInterceptType=").append(this.mInterceptType).toString());
        return 0;
    }

    protected String getInterceptionPath(String p5)
    {
        StringBuilder v0_0 = android.os.Environment.getExternalStorageDirectory();
        if (v0_0 != null) {
            StringBuilder v0_3 = v0_0.getAbsolutePath();
            if ((v0_3 != null) && (v0_3.length() != 0)) {
                if (!v0_3.endsWith("/")) {
                    v0_3 = new StringBuilder().append(v0_3).append("/").toString();
                }
                return new StringBuilder().append(v0_3).append(p5).toString();
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.getInterceptionPath: invalid sdcard path mInterceptType=").append(this.mInterceptType).toString());
                return 0;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.getInterceptionPath: invalid sdcard path file. mInterceptType=").append(this.mInterceptType).toString());
            return 0;
        }
    }

    public void interceptRecordAudioData(int p2, int p3, int p4, Object p5)
    {
        com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread v0_0 = this.mAudioRecordInterceptThread;
        if ((v0_0 == null) || (v0_0.getIsRecordEnd())) {
            com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread v2_1 = this.mAudioRecordInterceptThread;
            if (v2_1 != null) {
                v2_1.getIsRecordEnd();
            }
        } else {
            this.debugAddReadTimes();
            this.debugAddReadSize(p4);
            this.mAudioRecordInterceptThread.addAudioDataBuffer(p2, p3, p4, p5);
        }
        return;
    }

    public boolean isAudioInterceptStopped()
    {
        return this.mAudioRecordInterceptThread.getIsRecordEnd();
    }

    public boolean isFinishedIntercept()
    {
        int v0_2;
        int v0_0 = this.mAudioRecordInterceptThread;
        if ((v0_0 == 0) || (v0_0.getRunStatus() != 2)) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        return v0_2;
    }

    protected void setAudioRecordInterceptKey(long p2)
    {
        com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread v0 = this.mAudioRecordInterceptThread;
        if (v0 == null) {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept: AudioIntercept.setAudioRecordInterceptKey: invalid thread.");
        } else {
            v0.setKey(p2);
        }
        return;
    }

    public void setOppositeSideEndTime(long p2)
    {
        this.mAudioRecordInterceptThread.setOppositeSideEndTime(p2);
        return;
    }

    protected String shouldStartIntercept(String p1, long p2)
    {
        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.shouldStartIntercept: wrong here! mInterceptType=").append(this.mInterceptType).toString());
        return 0;
    }

    protected String[] splitPathAndFileName(String p6)
    {
        String v0_2 = p6.split("/");
        if ((v0_2 != null) && (v0_2.length >= 2)) {
            String v0_1 = v0_2[(v0_2.length - 1)];
            String[] v1_0 = new String[2];
            v1_0[0] = p6.substring(0, (p6.length() - v0_1.length()));
            v1_0[1] = v0_1;
            return v1_0;
        } else {
            return 0;
        }
    }

    public void start(long p3)
    {
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.start: mInterceptType=").append(this.mInterceptType).toString());
        this.mRecordStartTime = System.currentTimeMillis();
        this.debugInitReadInfo();
        com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread v0_4 = new com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread(this, this.mInterceptType, p3);
        this.mAudioRecordInterceptThread = v0_4;
        v0_4.start();
        return;
    }

    public void stop(long p6)
    {
        this.mRecordStopTime = p6;
        com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioIntercept.stop: mInterceptType=").append(this.mInterceptType).append(" record cost ").append((this.mRecordStopTime - this.mRecordStartTime)).append("ms").toString());
        com.yunke.whats4b.mydbcall.AudioIntercept$AudioInterceptionThread v0_6 = this.mAudioRecordInterceptThread;
        if (v0_6 == null) {
            com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioIntercept.stop: invalid interceptio thread.");
        } else {
            v0_6.setEndTime(p6);
            if (!this.mAudioRecordInterceptThread.getIsRecordEnd()) {
                this.mAudioRecordInterceptThread.setIsRecordEnd(1);
            }
            this.mAudioRecordInterceptThread.releaseRecordBuffersLock();
            this.stopRecordPostprocess();
        }
        this.dumoDebugInfo();
        return;
    }

    protected void stopRecordPostprocess()
    {
        return;
    }

    protected boolean waitForSecondNotify(String p19, long p20, long p22, android.os.Bundle p24)
    {
        android.os.Bundle v15;
        java.io.File v11_1 = new java.io.File(p19);
        int v0_1 = v11_1.exists();
        if (v0_1 == 0) {
            v15 = "MyDBCall";
        } else {
            v15 = "MyDBCall";
            if (!this.checkSecondNotifyTime(v11_1, p20, p22, p24)) {
                try {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: mInterceptType=").append(this.mInterceptType).append(" first check ").append(p19).append(" is invalid").toString());
                    v11_1.delete();
                } catch (int v0_21) {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: mInterceptType=").append(this.mInterceptType).append(" delete ").append(p19).append(" caught exception -> ").toString(), v0_21);
                }
                v0_1 = 0;
            }
        }
        int v7_1 = 0;
        while (v0_1 == 0) {
            if (((long) v7_1) <= 36000) {
                com.yunke.util.CommonTools.threadSleep(100);
                if (!this.isAudioInterceptStopped()) {
                    android.os.Bundle v17;
                    v0_1 = v11_1.exists();
                    if (v0_1 == 0) {
                        v17 = v7_1;
                    } else {
                        v17 = v7_1;
                        if (!this.checkSecondNotifyTime(v11_1, p20, p22, p24)) {
                            try {
                                com.yunke.util.YunkeLog.e(v15, new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: mInterceptType=").append(this.mInterceptType).append(" notifyFile is invalid").toString());
                                v11_1.delete();
                            } catch (int v0_0) {
                                com.yunke.util.YunkeLog.e(v15, new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: mInterceptType=").append(this.mInterceptType).append(" delete ").append(p19).append(" caught exception -> ").toString(), v0_0);
                            }
                            v0_1 = 0;
                        }
                    }
                    v7_1 = (v17 + 1);
                } else {
                    com.yunke.util.YunkeLog.e(v15, new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: the record has been over. ").append(this.mInterceptType).toString());
                    return 0;
                }
            } else {
                com.yunke.util.YunkeLog.e(v15, new StringBuilder().append("sip call intercept: AudioIntercept.waitForSecondNotify: wait time too long. mInterceptType=").append(this.mInterceptType).toString());
                if (p24 != null) {
                    p24.putLong("MATEKEY", -1);
                }
                return 0;
            }
        }
        return 1;
    }
}
