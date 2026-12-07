package com.yunke.whats4b;
public class WhatsAppService {
    private static final String TAG = "WhatsAppBusinessService";
    private static com.yunke.whats4b.WhatsAppService instance;
    private com.yunke.whats4b.WhatsAppService$ChildCallback childCallback;
    private android.os.Handler childHandler;
    android.database.sqlite.SQLiteDatabase db1;
    private boolean hasMoreWhatsAppMessage;
    private boolean hasUploadLoginUserHead;
    private java.util.List listWhatsAppDir;
    private android.content.Intent mAwakeIntent;
    private com.yunke.whats4b.database.DBManager mDBManager;
    private final android.os.Handler mHandler;
    private android.content.BroadcastReceiver mReceiver;
    private int reUploadTroopCount;
    private int reUploadWhatsAppFileCount;
    private int reUploadWhatsAppHeadCount;
    private int reUploadWhatsAppMessageCount;
    private int reUploadWhatsAppPictureCount;
    private int reUploadWhatsAppVideoCount;
    private int reUploadWhatsAppVoiceCount;
    private long totalUploadSize;
    private com.yunke.whats4b.WhatsAppService$WhatsAppFileChildCallback whatsAppFileChildCallback;
    private android.os.Handler whatsAppFileChildHandler;
    private java.util.HashMap whatsAppFriendsTimeMap;
    private boolean whatsAppMessageUpload;
    private com.yunke.whats4b.WhatsAppService$WhatsAppPictureChildCallback whatsAppPictureChildCallback;
    private android.os.Handler whatsAppPictureChildHandler;
    private com.yunke.whats4b.WhatsAppService$WhatsAppVoiceChildCallback whatsAppVoiceChildCallback;
    private android.os.Handler whatsAppVoiceChildHandler;

    private WhatsAppService()
    {
        this.db1 = 0;
        this.mDBManager = 0;
        this.reUploadWhatsAppMessageCount = 0;
        this.reUploadWhatsAppHeadCount = 0;
        this.reUploadWhatsAppVoiceCount = 0;
        this.reUploadWhatsAppPictureCount = 0;
        this.reUploadWhatsAppVideoCount = 0;
        this.reUploadWhatsAppFileCount = 0;
        this.reUploadTroopCount = 0;
        this.whatsAppMessageUpload = 0;
        this.childHandler = 0;
        this.childCallback = 0;
        this.totalUploadSize = 0;
        this.listWhatsAppDir = 0;
        this.hasMoreWhatsAppMessage = 0;
        this.whatsAppVoiceChildCallback = 0;
        this.whatsAppVoiceChildHandler = 0;
        this.whatsAppPictureChildCallback = 0;
        this.whatsAppPictureChildHandler = 0;
        this.whatsAppFileChildCallback = 0;
        this.whatsAppFileChildHandler = 0;
        this.whatsAppFriendsTimeMap = new java.util.HashMap();
        this.hasUploadLoginUserHead = 0;
        this.mHandler = new com.yunke.whats4b.WhatsAppService$7(this);
        return;
    }

    static synthetic android.os.Handler access$000(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.mHandler;
    }

    static synthetic android.os.Handler access$100(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.whatsAppPictureChildHandler;
    }

    static synthetic int access$1000(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppMessageCount;
    }

    static synthetic int access$1002(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppMessageCount = p1;
        return p1;
    }

    static synthetic int access$1100(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppVoiceCount;
    }

    static synthetic int access$1102(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppVoiceCount = p1;
        return p1;
    }

    static synthetic android.os.Handler access$1200(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.whatsAppVoiceChildHandler;
    }

    static synthetic boolean access$1300(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.hasMoreWhatsAppMessage;
    }

    static synthetic void access$1400()
    {
        com.yunke.whats4b.WhatsAppService.removeWhatsAppMessageText();
        return;
    }

    static synthetic void access$1500(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleWhatsAppFriendsTime();
        return;
    }

    static synthetic boolean access$1602(com.yunke.whats4b.WhatsAppService p0, boolean p1)
    {
        p0.whatsAppMessageUpload = p1;
        return p1;
    }

    static synthetic void access$1700(com.yunke.whats4b.WhatsAppService p0, java.util.List p1)
    {
        p0.handleUploadWhatsAppVoice(p1);
        return;
    }

    static synthetic android.content.Intent access$1800(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.mAwakeIntent;
    }

    static synthetic int access$1900(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppVideoCount;
    }

    static synthetic int access$1902(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppVideoCount = p1;
        return p1;
    }

    static synthetic android.os.Handler access$200(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.whatsAppFileChildHandler;
    }

    static synthetic int access$2000(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppFileCount;
    }

    static synthetic int access$2002(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppFileCount = p1;
        return p1;
    }

    static synthetic int access$2100(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppHeadCount;
    }

    static synthetic int access$2102(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppHeadCount = p1;
        return p1;
    }

    static synthetic boolean access$2200(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.hasUploadLoginUserHead;
    }

    static synthetic boolean access$2202(com.yunke.whats4b.WhatsAppService p0, boolean p1)
    {
        p0.hasUploadLoginUserHead = p1;
        return p1;
    }

    static synthetic int access$2300(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.reUploadWhatsAppPictureCount;
    }

    static synthetic int access$2302(com.yunke.whats4b.WhatsAppService p0, int p1)
    {
        p0.reUploadWhatsAppPictureCount = p1;
        return p1;
    }

    static synthetic void access$2400(com.yunke.whats4b.WhatsAppService p0, boolean p1, String p2, int p3)
    {
        p0.backupWhatsAppPackage(p1, p2, p3);
        return;
    }

    static synthetic void access$2500(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleCopyTimeup();
        return;
    }

    static synthetic com.yunke.whats4b.database.DBManager access$2600(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.mDBManager;
    }

    static synthetic void access$300(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleWhatsAppMessage();
        return;
    }

    static synthetic void access$400(com.yunke.whats4b.WhatsAppService p0, boolean p1)
    {
        p0.requestWhatsAppDomainUrl(p1);
        return;
    }

    static synthetic void access$500(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleUploadWhatsAppMessage();
        return;
    }

    static synthetic void access$600(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleUploadWhatsAppHeadZip();
        return;
    }

    static synthetic void access$700(com.yunke.whats4b.WhatsAppService p0)
    {
        p0.handleUploadWhatsAppHead();
        return;
    }

    static synthetic android.os.Handler access$800(com.yunke.whats4b.WhatsAppService p0)
    {
        return p0.childHandler;
    }

    static synthetic long access$902(com.yunke.whats4b.WhatsAppService p0, long p1)
    {
        p0.totalUploadSize = p1;
        return p1;
    }

    private void backupWhatsAppPackage(boolean p18, String p19, int p20)
    {
        String v3_1;
        String v0_0 = p19;
        this.detectLogDir();
        String v2_2 = com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH;
        if (!p18) {
            v3_1 = "/data/data/com.whatsapp.w4b";
        } else {
            if ((!com.yunke.whats4b.util.SdkUtil.isHONOR()) && (!com.yunke.whats4b.util.SdkUtil.isHUAWEI())) {
                String v2_1 = "/data/user/999/com.whatsapp.w4b";
            } else {
                v2_1 = "/data/user/128/com.whatsapp.w4b";
            }
            v3_1 = v2_1;
            v2_2 = com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH;
        }
        if ((8881126 != p20) && (8881127 != p20)) {
            if ((8881128 != p20) && (8881129 != p20)) {
                if ((8881142 != p20) && (8881143 != p20)) {
                    if ((8881130 != p20) && (8881131 != p20)) {
                        if ((8881132 == p20) || (8881133 == p20)) {
                            v2_2 = new StringBuilder().append(v2_2).append("Avatars").toString();
                        }
                    } else {
                        v0_0 = new StringBuilder().append(p19).append("wa.db").toString();
                        v2_2 = new StringBuilder().append(v2_2).append("wa.db").toString();
                    }
                } else {
                    v0_0 = new StringBuilder().append(p19).append("startup_prefs.xml").toString();
                    v2_2 = new StringBuilder().append(v2_2).append("startup_prefs.xml").toString();
                }
            } else {
                v0_0 = new StringBuilder().append(p19).append("com.whatsapp.w4b_preferences_light.xml").toString();
                v2_2 = new StringBuilder().append(v2_2).append("com.whatsapp.w4b_preferences_light.xml").toString();
            }
        }
        if (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(com.yunke.whats4b.App.c, "com.whatsapp.w4b") != null) {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("开始备份WhatsApp数据").append(v3_1).append(v0_0).append(", requestId ").append(p20).append(",outPath ").append(v2_2).toString());
            try {
                if (!com.yunke.whats4b.util.YunkeUtil.isXiaomi()) {
                    if ((!com.yunke.whats4b.util.YunkeUtil.isOppo()) && ((!com.yunke.whats4b.util.YunkeUtil.isRealme()) && (!com.yunke.whats4b.util.YunkeUtil.isMoto()))) {
                        if (!com.yunke.whats4b.util.SdkUtil.isHONOR()) {
                            if (!com.yunke.whats4b.util.YunkeUtil.isVivo()) {
                            } else {
                                android.os.Bundle v4_18 = new android.os.Bundle();
                                v4_18.putString("extra_src", new StringBuilder().append(v3_1).append(v0_0).toString());
                                if ((!new StringBuilder().append(v3_1).append(v0_0).toString().contains("/999/")) || (!com.yunke.whats4b.util.YunkeUtil.vivoOldModel())) {
                                    if (!com.yunke.whats4b.util.YunkeUtil.vivoOldModel()) {
                                        String v0_6 = "";
                                        if (v2_2.contains("/")) {
                                            v0_6 = v2_2.substring(0, (v2_2.lastIndexOf("/") + 1));
                                        }
                                        com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("backupAppData newOutPath > ").append(v0_6).toString());
                                        v4_18.putString("extra_out", v0_6);
                                    } else {
                                        v4_18.putString("extra_out", v2_2);
                                    }
                                    v4_18.putString("package", "com.whatsapp.w4b");
                                    v4_18.putInt("extra_request_id", p20);
                                    com.yunke.whats4b.App.c.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v4_18);
                                } else {
                                    return;
                                }
                            }
                        } else {
                        }
                    }
                    try {
                        if ((!android.text.TextUtils.isEmpty(v2_2)) && (v2_2.contains("/"))) {
                            android.os.Bundle v4_23 = v2_2.lastIndexOf("/");
                            if (v4_23 > null) {
                                v2_2 = v2_2.substring(0, (v4_23 + 1));
                            }
                        }
                    } catch (String v0_11) {
                        com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("backupAppData caught > ").append(v0_11.toString()).toString(), v0_11);
                    }
                    android.os.Bundle v4_27 = new java.io.File(v2_2);
                    if (!v4_27.exists()) {
                        v4_27.mkdirs();
                    }
                    android.os.Bundle v4_30 = new android.os.Bundle();
                    v4_30.putString("extra_src", new StringBuilder().append(v3_1).append(v0_0).toString());
                    v4_30.putString("extra_out", v2_2);
                    v4_30.putString("package", "com.whatsapp.w4b");
                    v4_30.putInt("extra_request_id", p20);
                    com.yunke.whats4b.App.c.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v4_30);
                } else {
                    android.os.Bundle v4_33 = new android.os.Bundle();
                    v4_33.putString("extra_src", new StringBuilder().append(v3_1).append(v0_0).toString());
                    v4_33.putString("extra_out", v2_2);
                    v4_33.putString("package", "com.whatsapp.w4b");
                    v4_33.putInt("extra_request_id", p20);
                    com.yunke.whats4b.App.c.getContentResolver().call(com.yunke.whats4b.other.MyDBConsts.PROVIDER_URI, "backupData", 0, v4_33);
                }
            } catch (String v0_20) {
                com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("backupData caught > ").append(v0_20.toString()).toString(), v0_20);
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", "backupWhatsAppPackage whats app null");
            return;
        }
    }

    public static declared_synchronized com.yunke.whats4b.WhatsAppService getInstance()
    {
        try {
            if (com.yunke.whats4b.WhatsAppService.instance == null) {
                com.yunke.whats4b.WhatsAppService.instance = new com.yunke.whats4b.WhatsAppService();
            }
        } catch (com.yunke.whats4b.WhatsAppService v1_3) {
            throw v1_3;
        }
        return com.yunke.whats4b.WhatsAppService.instance;
    }

    private void handleCopyTimeup()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleCopyTimeup:");
        if (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(com.yunke.whats4b.App.c, "com.whatsapp.w4b") != null) {
            this.mHandler.sendEmptyMessage(320);
            com.geek.thread.GeekThreadManager.getInstance().execute(new com.yunke.whats4b.WhatsAppService$3(this, com.geek.thread.ThreadPriority.NORMAL), com.geek.thread.ThreadType.NORMAL_THREAD);
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", "handleCopyTimeup: package whats app not installed");
        }
        this.startCopyAlarm(0);
        return;
    }

    private void handleUploadWhatsAppHead()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "handleUploadWhatsAppHead");
        java.io.File v4_1 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_ZIP_PATH);
        if ((v4_1.exists()) && (v4_1.length() > 0)) {
            com.yunke.whats4b.NetRequest.getNetRequest().uploadWhatsAppHead(com.yunke.whats4b.App.c, v4_1, this.reUploadWhatsAppHeadCount, this.mHandler, this.hasUploadLoginUserHead);
        }
        return;
    }

    private void handleUploadWhatsAppHeadZip()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleUploadWhatsAppHeadZip hasUploadLoginUserHead is ").append(this.hasUploadLoginUserHead).toString());
        String v0_3 = this.mDBManager.getWhatsAppHeadList();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        if (!this.hasUploadLoginUserHead) {
            boolean v3_12 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH, com.yunke.whats4b.App.c);
            java.io.File v4_16 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH, com.yunke.whats4b.App.c);
            if ((v3_12) && (!android.text.TextUtils.isEmpty(v3_12.getUid()))) {
                String v6_14 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append("me.j").toString());
                if (!v6_14.exists()) {
                    String v6_16 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v3_12.getUid()).toString());
                    if (v6_16.exists()) {
                        v2_1.add(v6_16);
                    }
                } else {
                    int v7_15 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v3_12.getUid()).toString());
                    if (v7_15.exists()) {
                        v7_15.delete();
                    }
                    v6_14.renameTo(v7_15);
                    if (v7_15.exists()) {
                        v2_1.add(v7_15);
                    }
                }
            }
            if ((v4_16 != null) && (!android.text.TextUtils.isEmpty(v4_16.getUid()))) {
                boolean v3_0 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append("me.j").toString());
                if (!v3_0.exists()) {
                    boolean v3_2 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v4_16.getUid()).toString());
                    if (v3_2.exists()) {
                        v2_1.add(v3_2);
                    }
                } else {
                    StringBuilder v5_7 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v4_16.getUid()).toString());
                    if (v5_7.exists()) {
                        v5_7.delete();
                    }
                    v3_0.renameTo(v5_7);
                    if (v5_7.exists()) {
                        v2_1.add(v5_7);
                    }
                }
            }
        }
        if ((v0_3 != null) && (v0_3.size() > 0)) {
            String v0_4 = v0_3.iterator();
            while (v0_4.hasNext()) {
                boolean v3_10 = ((com.yunke.whats4b.bean.WhatsAppHead) v0_4.next());
                java.io.File v4_10 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v3_10.getUid()).append(".j").toString());
                if (!v4_10.exists()) {
                    v4_10 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v3_10.getUid()).append(".j").toString());
                }
                if (v4_10.exists()) {
                    boolean v3_13 = v4_10.getAbsolutePath();
                    StringBuilder v5_23 = new java.io.File(v3_13.substring(0, (v3_13.length() - 2)));
                    if (v5_23.exists()) {
                        v5_23.delete();
                    }
                    v4_10.renameTo(v5_23);
                    if (v5_23.exists()) {
                        v2_1.add(v5_23);
                    }
                } else {
                    java.io.File v4_14 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_DIR_PATH).append(v3_10.getUid()).toString());
                    if (!v4_14.exists()) {
                        v4_14 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_HEAD_DIR_PATH).append(v3_10.getUid()).toString());
                    }
                    if (v4_14.exists()) {
                        v2_1.add(v4_14);
                    }
                }
            }
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("handleUploadWhatsAppHeadZip listFile size is ").append(v2_1.size()).toString());
        if (v2_1.size() > 0) {
            String v0_12 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_ZIP_PATH);
            if (v0_12.exists()) {
                v0_12.delete();
            }
            com.leo618.zip.ZipManager.zip(v2_1, com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_HEAD_ZIP_PATH, new com.yunke.whats4b.WhatsAppService$8(this));
        }
        return;
    }

    private void handleUploadWhatsAppMessage()
    {
        java.io.File v0_1 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("WhatsAppMessage.txt.zip").toString());
        if (v0_1.exists()) {
            com.yunke.whats4b.NetRequest.getNetRequest().uploadWhatsAppMessage(com.yunke.whats4b.App.c, v0_1, this.reUploadWhatsAppMessageCount, this.mHandler);
        }
        return;
    }

    private void handleUploadWhatsAppVoice(java.util.List p4)
    {
        com.yunke.whats4b.WhatsAppService$9 v1_0;
        com.geek.thread.GeekThreadManager v0_9 = new StringBuilder().append("处理上传，语音列表是否为空:");
        if ((p4 != null) && (p4.size() != 0)) {
            v1_0 = 0;
        } else {
            v1_0 = 1;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", v0_9.append(v1_0).append(":").append(this.reUploadWhatsAppVoiceCount).toString());
        if ((p4 != null) && ((p4.size() > 0) && (this.reUploadWhatsAppVoiceCount <= 4))) {
            com.geek.thread.GeekThreadManager.getInstance().execute(new com.yunke.whats4b.WhatsAppService$9(this, com.geek.thread.ThreadPriority.NORMAL, p4), com.geek.thread.ThreadType.NORMAL_THREAD);
        }
        return;
    }

    private void handleWhatsAppFriendsTime()
    {
        java.util.HashMap v0_0 = this.whatsAppFriendsTimeMap;
        if ((v0_0 != null) && (v0_0.size() > 0)) {
            java.util.HashMap v0_5 = this.whatsAppFriendsTimeMap.entrySet().iterator();
            while (v0_5.hasNext()) {
                Long v1_2 = ((java.util.Map$Entry) v0_5.next());
                com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(com.yunke.whats4b.App.c, 0, "whatsAppTimeInfo", ((String) v1_2.getKey()), ((Long) v1_2.getValue()).longValue());
            }
            this.whatsAppFriendsTimeMap.clear();
        }
        return;
    }

    private void handleWhatsAppMessage()
    {
        if ((System.currentTimeMillis() - com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesLong(com.yunke.whats4b.App.c, 0, "whatsAppInfo", "uploadTime", 0)) > 600000) {
            com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(com.yunke.whats4b.App.c, 0, "whatsAppInfo", "uploadTime", System.currentTimeMillis());
            if (!com.yunke.whats4b.util.YunkeUtil.isUploadWhatsAppDB(com.yunke.whats4b.App.c)) {
                this.writeWhatsAppMessageToFile();
                this.zipAndUploadWhatsAppMessage();
            } else {
                this.handleWhatsAppDB();
            }
            return;
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "writeWhatsAppMessageToFile intercept");
            return;
        }
    }

    private static void removeWhatsAppMessageText()
    {
        java.io.File v1_1 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("WhatsAppMessage.txt.zip").toString());
        if (v1_1.exists()) {
            v1_1.delete();
        }
        return;
    }

    private void requestWhatsAppDomainUrl(boolean p5)
    {
        String v0_1 = com.yunke.whats4b.util.YunkeUtil.getIMEI(com.yunke.whats4b.App.c);
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.whats4b.NetRequest.getNetRequest().requestDomainUrl(com.yunke.whats4b.App.c, v0_1, this.mHandler, p5);
        }
        return;
    }

    private void startCopyAlarm(boolean p17)
    {
        long v6;
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("WexinService.startCopyAlarm: isFirstStart=").append(p17).toString());
        android.app.PendingIntent v1_3 = android.app.PendingIntent.getBroadcast(com.yunke.whats4b.App.c, 2, new android.content.Intent("whatsapp4b.copy.alarm.time_up"), 0);
        android.app.AlarmManager v3_4 = ((android.app.AlarmManager) com.yunke.whats4b.App.c.getSystemService("alarm"));
        if (!p17) {
            v6 = com.yunke.whats4b.util.YunkeUtil.getUploadFrequence(com.yunke.whats4b.App.c);
        } else {
            v6 = 300000;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("WexinService.startCopyAlarm: interval=").append(v6).toString());
        long v8_1 = (System.currentTimeMillis() + v6);
        if (android.os.Build$VERSION.SDK_INT >= 19) {
            v3_4.setExact(0, v8_1, v1_3);
        } else {
            v3_4.set(0, v8_1, v1_3);
        }
        com.yunke.whats4b.util.SharedPreferenceUtil.saveSharedpreferenceLong(com.yunke.whats4b.App.c, 0, "ALARM_TIME_INFO", "ALARM_TIME_START", System.currentTimeMillis());
        return;
    }

    public void deleteAllBackupFile()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "deleteAllBackupFile start");
        String v1_5 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH);
        if (v1_5.exists()) {
            com.yunke.whats4b.util.FileUtil.deleteFile(v1_5, "WhatsAppBusinessService");
        }
        String v1_2 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH);
        if (v1_2.exists()) {
            com.yunke.whats4b.util.FileUtil.deleteFile(v1_2, "WhatsAppBusinessService");
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "deleteAllBackupFile end");
        return;
    }

    public void detectLogDir()
    {
        java.io.File v0_3 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH);
        if (!v0_3.exists()) {
            v0_3.mkdirs();
        }
        java.io.File v0_5 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH);
        if (!v0_5.exists()) {
            v0_5.mkdirs();
        }
        java.io.File v0_2 = new java.io.File(com.yunke.whats4b.other.MyDBConsts.WHATS_APP_FILE_PATH);
        if (!v0_2.exists()) {
            v0_2.mkdirs();
        }
        return;
    }

    public java.util.List getWhatsAppDirList()
    {
        if (this.listWhatsAppDir == null) {
            this.listWhatsAppDir = new java.util.ArrayList();
        }
        if (!this.listWhatsAppDir.contains(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH)) {
            this.listWhatsAppDir.add(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH);
        }
        if (!this.listWhatsAppDir.contains(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH)) {
            this.listWhatsAppDir.add(com.yunke.whats4b.other.MyDBConsts.DUO_WHATS_APP_DIR_PATH);
        }
        return this.listWhatsAppDir;
    }

    public void handleAnalyzeWhatsAppMessage()
    {
        if (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(com.yunke.whats4b.App.c, "com.whatsapp.w4b") != null) {
            this.reUploadWhatsAppMessageCount = 0;
            this.reUploadWhatsAppVoiceCount = 0;
            this.reUploadTroopCount = 0;
            this.reUploadWhatsAppPictureCount = 0;
            this.reUploadWhatsAppVideoCount = 0;
            this.reUploadWhatsAppFileCount = 0;
            this.reUploadWhatsAppHeadCount = 0;
            this.childHandler.sendEmptyMessage(4);
            return;
        } else {
            return;
        }
    }

    public void handleBackupFailed(int p11)
    {
        if (8881126 != p11) {
            if (8881127 != p11) {
                if (8881128 != p11) {
                    if (8881142 != p11) {
                        if (8881129 != p11) {
                            if (8881143 != p11) {
                                if (8881130 != p11) {
                                    if (8881132 != p11) {
                                        if (8881133 == p11) {
                                            this.mHandler.sendEmptyMessageDelayed(213, 30000);
                                        }
                                    } else {
                                        this.mHandler.sendEmptyMessageDelayed(8881129, 500);
                                    }
                                } else {
                                    this.mHandler.sendEmptyMessageDelayed(8881132, 500);
                                }
                            } else {
                                this.mHandler.sendEmptyMessageDelayed(8881127, 500);
                            }
                        } else {
                            if (!com.yunke.whats4b.util.YunkeUtil.isMoto()) {
                                this.mHandler.sendEmptyMessageDelayed(8881143, 500);
                            } else {
                                this.mHandler.sendEmptyMessage(213);
                            }
                        }
                    } else {
                        this.mHandler.sendEmptyMessageDelayed(8881126, 500);
                    }
                } else {
                    this.mHandler.sendEmptyMessageDelayed(8881142, 500);
                }
            } else {
                this.mHandler.sendEmptyMessageDelayed(213, 30000);
            }
        } else {
            this.mHandler.sendEmptyMessageDelayed(8881129, 500);
        }
        return;
    }

    public void handleBackupSuccess(int p8)
    {
        if (8881126 != p8) {
            if (8881127 != p8) {
                if (8881128 != p8) {
                    if (8881142 != p8) {
                        if (8881129 != p8) {
                            if (8881143 != p8) {
                                if (8881130 != p8) {
                                    if ((8881132 == p8) && (!com.yunke.whats4b.util.YunkeUtil.isMoto())) {
                                        this.mHandler.sendEmptyMessageDelayed(8881129, 500);
                                    }
                                } else {
                                    this.mHandler.sendEmptyMessageDelayed(8881132, 500);
                                }
                            } else {
                                this.mHandler.sendEmptyMessageDelayed(8881127, 500);
                            }
                        } else {
                            this.mHandler.sendEmptyMessageDelayed(8881143, 500);
                        }
                    } else {
                        this.mHandler.sendEmptyMessageDelayed(8881126, 500);
                    }
                } else {
                    this.mHandler.sendEmptyMessageDelayed(8881142, 500);
                }
            } else {
                this.mHandler.sendEmptyMessage(8881133);
            }
        } else {
            this.mHandler.sendEmptyMessage(8881132);
            this.mHandler.sendEmptyMessageDelayed(213, 90000);
            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", "主消息库备份成功");
        }
        return;
    }

    public void handleNormalType()
    {
        this.hasUploadLoginUserHead = 0;
        if (com.yunke.whats4b.util.YunkeUtil.getPackageInfo(com.yunke.whats4b.App.c, "com.whatsapp.w4b") != null) {
            this.totalUploadSize = 0;
            this.whatsAppMessageUpload = 0;
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "WhatsApp upload handleNormalType");
            if (!android.text.TextUtils.isEmpty(com.yunke.whats4b.util.SharedPreferenceUtil.getSharedPreferencesString(com.yunke.whats4b.App.c, 0, "whatsAppInfo", "whatsAppDomainUrl", ""))) {
                com.yunke.whats4b.util.WhatsAppUtil.getWhatsAppUtil().checkRequestDomain();
                this.mHandler.sendEmptyMessage(1);
            } else {
                android.os.Handler v0_6 = this.mHandler.obtainMessage();
                v0_6.what = 2;
                v0_6.obj = Boolean.valueOf(1);
                this.childHandler.sendMessage(v0_6);
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", "handleCopyTimeup: package WhatsApp not installed");
            return;
        }
    }

    public void handleWhatsAppDB()
    {
        java.util.Iterator v0_3 = com.yunke.whats4b.util.YunkeUtil.shouldUpload(com.yunke.whats4b.App.c);
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile shouldUpload:").append(v0_3).toString());
        if (v0_3 != null) {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "开始写WhatsApp聊天消息信息");
            java.util.Iterator v0_2 = this.whatsAppFriendsTimeMap;
            if (v0_2 != null) {
                v0_2.clear();
            }
            try {
                java.util.Iterator v0_4 = this.getWhatsAppDirList();
            } catch (java.util.Iterator v0_5) {
                com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("调用过程：写文件遇到错误了:").append(v0_5.toString()).toString(), v0_5);
                return;
            }
            if (v0_4 != null) {
                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile dir length is ").append(v0_4.size()).toString());
            }
            java.util.Iterator v0_6 = v0_4.iterator();
            while (v0_6.hasNext()) {
                java.util.Iterator v1_29 = ((String) v0_6.next());
                android.content.ContentValues[] v3_17 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(v1_29, com.yunke.whats4b.App.c);
                if (v3_17 != null) {
                    String v7 = v3_17.getUid();
                    if (!android.text.TextUtils.isEmpty(v7)) {
                        if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                            String v4_13 = new StringBuilder().append(v1_29).append("databases/msgstore.db").toString();
                        } else {
                            if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                                v4_13 = new StringBuilder().append(v1_29).append("msgstore.db").toString();
                            } else {
                            }
                        }
                        java.util.Iterator v1_3;
                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile packageVersion is ").append(com.yunke.whats4b.util.YunkeUtil.getPackageVersionCode(com.yunke.whats4b.App.c, "com.whatsapp.w4b")).toString());
                        if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                            v1_3 = new StringBuilder().append(v1_29).append("databases/wa.db").toString();
                        } else {
                            if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                                v1_3 = new StringBuilder().append(v1_29).append("wa.db").toString();
                            } else {
                            }
                        }
                        String v4_0 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppMessageList1(v7, com.yunke.whats4b.App.c, v4_13, this.db1, 0);
                        if (v4_0 != null) {
                            if (v4_0.size() > 0) {
                                try {
                                    long v8_1 = Long.parseLong(((com.yunke.whats4b.bean.WhatsAppMessage) v4_0.get((v4_0.size() - 1))).getTimestamp());
                                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("get message lastChatTime:").append(v8_1).append(",name:").append(v3_17.getName()).append(",uid:").append(v3_17.getUid()).toString());
                                } catch (com.yunke.whats4b.database.DBManager v5_27) {
                                    com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("get message lastChatTime caught > ").append(v5_27.toString()).toString(), v5_27);
                                }
                                v3_17.setLastChatTime(v8_1);
                                android.content.ContentValues[] v3_0 = com.yunke.whats4b.util.WhatsAppUtil.getLoginUser(com.yunke.whats4b.App.c, v7, v3_17);
                                com.yunke.whats4b.database.DBManager v5_30 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppFriendList(v7, com.yunke.whats4b.App.c, v1_3, this.db1, this.whatsAppFriendsTimeMap);
                                if ((v5_30 != null) && (v5_30.size() > 0)) {
                                    new Thread(new com.yunke.whats4b.WhatsAppService$11(this, v5_30)).start();
                                }
                                com.yunke.whats4b.database.DBManager v5_32 = com.yunke.whats4b.util.WhatsAppUtil.getContacts(com.yunke.whats4b.App.c, v1_3, v7, this.mDBManager);
                                android.os.Handler v6_22 = new StringBuilder().append(com.yunke.whats4b.App.getContext().getDataDir()).append("/databases/").append(v7).append(".db").toString();
                                com.yunke.whats4b.WhatsAppService$11 v10_9 = com.yunke.whats4b.util.WhatsAppUtil.getTableCreationScripts(v6_22);
                                com.yunke.whats4b.util.WhatsAppUtil.insert(v10_9, "whats_app_users", v3_0);
                                if ((v5_32 != null) && (v5_32.length > 0)) {
                                    com.yunke.whats4b.database.DBManager v5_33 = com.yunke.whats4b.util.WhatsAppUtil.splitContentValuesArray(v5_32, 500);
                                    if ((v5_33 != null) && (v5_33.size() > 0)) {
                                        com.yunke.whats4b.database.DBManager v5_34 = v5_33.iterator();
                                        while (v5_34.hasNext()) {
                                            android.content.ContentValues[] v12_11 = ((android.content.ContentValues[]) v5_34.next());
                                            com.yunke.whats4b.util.WhatsAppUtil.batchInsert(v10_9, "whats_app_user_friends", v12_11);
                                            com.yunke.whats4b.util.WhatsAppUtil.batchInsertLocal(this.mDBManager.getWhatsAppDB(), "WhatsAppFriend", v12_11);
                                        }
                                    }
                                }
                                java.util.Iterator v1_8 = com.yunke.whats4b.util.WhatsAppUtil.diffDeletedContacts(com.yunke.whats4b.App.c, this.mDBManager, v1_3, v7);
                                com.yunke.whats4b.database.DBManager v5_37 = this.mDBManager.getDeletedContacts(com.yunke.whats4b.App.getContext(), v7, v1_8);
                                if ((v5_37 != null) && (v5_37.length > 0)) {
                                    com.yunke.whats4b.database.DBManager v5_38 = com.yunke.whats4b.util.WhatsAppUtil.splitContentValuesArray(v5_37, 500);
                                    if ((v5_38 != null) && (v5_38.size() > 0)) {
                                        com.yunke.whats4b.database.DBManager v5_39 = v5_38.iterator();
                                        while (v5_39.hasNext()) {
                                            com.yunke.whats4b.util.WhatsAppUtil.batchInsert(v10_9, "whats_app_user_friends", ((android.content.ContentValues[]) v5_39.next()));
                                        }
                                    }
                                }
                                java.util.Iterator v1_10 = com.yunke.whats4b.util.WhatsAppUtil.splitStringArray(v1_8, 100);
                                if ((v1_10 != null) && (v1_10.size() > 0)) {
                                    java.util.Iterator v1_11 = v1_10.iterator();
                                    while (v1_11.hasNext()) {
                                        this.mDBManager.deleteContacts(v7, ((java.util.List) v1_11.next()));
                                    }
                                }
                                java.util.Iterator v1_14 = com.yunke.whats4b.util.WhatsAppUtil.splitContentValuesArray(com.yunke.whats4b.util.WhatsAppUtil.getWhatsAppUtil().getWhatsAppMessageContentValues(v4_0, v7), 500);
                                if ((v1_14 != null) && (v1_14.size() > 0)) {
                                    java.util.Iterator v1_15 = v1_14.iterator();
                                    while (v1_15.hasNext()) {
                                        com.yunke.whats4b.util.WhatsAppUtil.batchInsert(v10_9, "whats_app_messages", ((android.content.ContentValues[]) v1_15.next()));
                                    }
                                }
                                com.yunke.whats4b.util.WhatsAppUtil.getWhatsAppUtil().uploadWhatsAppDB(com.yunke.whats4b.App.c, new java.io.File(v6_22), this.mHandler, v7, v8_1);
                            } else {
                            }
                        }
                    } else {
                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "writeWhatsAppMessageToFile uid is null");
                    }
                } else {
                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "writeWhatsAppMessageToFile user is null");
                }
            }
            return;
        } else {
            return;
        }
    }

    public void handleWhatsAppFileUpload(com.yunke.whats4b.bean.WhatsAppFile p5)
    {
        if ((p5 != null) && (this.reUploadWhatsAppFileCount <= 4)) {
            com.yunke.whats4b.NetRequest.getNetRequest().uploadWhatsAppFile(com.yunke.whats4b.App.c, p5, this.reUploadWhatsAppFileCount, this.mHandler);
        }
        return;
    }

    public void handleWhatsAppFileZip()
    {
        String v2_0;
        com.yunke.whats4b.bean.WhatsAppFile v0_1 = this.mDBManager.getWhatsAppFile();
        StringBuilder vtmp2 = new StringBuilder().append("处理上传，WhatsApp文件是否为空:");
        if (v0_1 != null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", vtmp2.append(v2_0).append(":").append(this.reUploadWhatsAppFileCount).toString());
        if ((v0_1 != null) && (this.reUploadWhatsAppFileCount <= 4)) {
            java.util.ArrayList v1_6 = new java.util.ArrayList();
            v1_6.add(new java.io.File(v0_1.getPath()));
            String v2_14 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("files_").append(v0_1.getKeyId()).append(".zip").toString();
            com.yunke.whats4b.WhatsAppService$6 v3_6 = new java.io.File(v2_14);
            if (v3_6.exists()) {
                v3_6.delete();
            }
            com.leo618.zip.ZipManager.zip(v1_6, v2_14, new com.yunke.whats4b.WhatsAppService$6(this, v0_1));
        }
        return;
    }

    public void handleWhatsAppPictureUpload(com.yunke.whats4b.bean.WhatsAppPicture p5)
    {
        if ((p5 != null) && (this.reUploadWhatsAppPictureCount <= 4)) {
            com.yunke.whats4b.NetRequest.getNetRequest().uploadWhatsAppPicture(com.yunke.whats4b.App.c, p5, this.reUploadWhatsAppPictureCount, this.mHandler);
        }
        return;
    }

    public void handleWhatsAppPictureZip()
    {
        String v2_0;
        com.yunke.whats4b.bean.WhatsAppPicture v0_1 = this.mDBManager.getWhatsAppPicture(com.yunke.whats4b.App.c, this.db1);
        StringBuilder vtmp2 = new StringBuilder().append("处理压缩，WhatsApp图片是否为空:");
        if (v0_1 != null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", vtmp2.append(v2_0).append(":").append(this.reUploadWhatsAppPictureCount).toString());
        if ((v0_1 != null) && (this.reUploadWhatsAppPictureCount <= 4)) {
            java.util.ArrayList v1_7 = new java.util.ArrayList();
            v1_7.add(new java.io.File(v0_1.getPicturePath()));
            String v2_14 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("pictures_").append(v0_1.getKeyId()).append(".zip").toString();
            com.yunke.whats4b.WhatsAppService$4 v3_6 = new java.io.File(v2_14);
            if (v3_6.exists()) {
                v3_6.delete();
            }
            com.leo618.zip.ZipManager.zip(v1_7, v2_14, new com.yunke.whats4b.WhatsAppService$4(this, v0_1));
        }
        return;
    }

    public void handleWhatsAppVideoUpload(com.yunke.whats4b.bean.WhatsAppVideo p5)
    {
        if ((p5 == null) || (this.reUploadWhatsAppVideoCount > 4)) {
            this.whatsAppFileChildHandler.sendEmptyMessage(14);
            return;
        } else {
            com.yunke.whats4b.NetRequest.getNetRequest().uploadWhatsAppVideo(com.yunke.whats4b.App.c, p5, this.reUploadWhatsAppVideoCount, this.mHandler);
            return;
        }
    }

    public void handleWhatsAppVideoZip()
    {
        String v2_0;
        android.os.Handler v0_2 = this.mDBManager.getWhatsAppVideo(com.yunke.whats4b.App.c);
        StringBuilder vtmp2 = new StringBuilder().append("处理上传，WhatsApp视频是否为空:");
        if (v0_2 != null) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", vtmp2.append(v2_0).append(":").append(this.reUploadWhatsAppVideoCount).toString());
        if ((v0_2 == null) || (this.reUploadWhatsAppVideoCount > 4)) {
            this.whatsAppFileChildHandler.sendEmptyMessage(14);
            return;
        } else {
            java.util.ArrayList v1_8 = new java.util.ArrayList();
            v1_8.add(new java.io.File(v0_2.getVideoPath()));
            String v2_13 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("videos_").append(v0_2.getKeyId()).append(".zip").toString();
            com.yunke.whats4b.WhatsAppService$5 v3_6 = new java.io.File(v2_13);
            if (v3_6.exists()) {
                v3_6.delete();
            }
            com.leo618.zip.ZipManager.zip(v1_8, v2_13, new com.yunke.whats4b.WhatsAppService$5(this, v0_2));
            return;
        }
    }

    public void handleWhatsAppVoiceUpload()
    {
        int v2_1;
        android.os.Handler v0_2 = this.mDBManager.getWhatsAppVoiceList(com.yunke.whats4b.App.c, this.db1);
        StringBuilder vtmp2 = new StringBuilder().append("处理上传，WhatsApp语音列表是否为空:");
        if ((v0_2 != null) && (v0_2.size() != 0)) {
            v2_1 = 0;
        } else {
            v2_1 = 1;
        }
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", vtmp2.append(v2_1).append(":").append(this.reUploadWhatsAppVoiceCount).toString());
        if ((v0_2 == null) || ((v0_2.size() <= 0) || (this.reUploadWhatsAppVoiceCount > 4))) {
            this.whatsAppPictureChildHandler.sendEmptyMessage(12);
            return;
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("处理上传，WhatsApp语音列表长度:").append(v0_2.size()).toString());
            android.os.Message v1_15 = new android.os.Message();
            v1_15.what = 1008;
            v1_15.obj = v0_2;
            this.mHandler.sendMessage(v1_15);
            return;
        }
    }

    public void init()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "init");
        return;
    }

    public void onCreate()
    {
        this.mDBManager = com.yunke.whats4b.database.DBManager.getInstance(com.yunke.whats4b.App.c);
        this.getWhatsAppDirList();
        this.mDBManager.checkWhatsAppFriendTable();
        this.mDBManager.checkErrorTime();
        com.geek.thread.GeekThreadManager v0_4 = new android.content.Intent("com.yunke.whats.app.awake");
        this.mAwakeIntent = v0_4;
        v0_4.setPackage("com.yunke.enterprisep.miui");
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "WhatsApp服务进展10");
        com.geek.thread.ThreadType v2_17 = com.yunke.whats4b.util.YunkeUtil.isUploadWhatsApp(com.yunke.whats4b.App.c);
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("WhatsApp Business服务创建，是否上传WhatsApp Business:").append(v2_17).toString());
        if (v2_17 != null) {
            if (this.mReceiver == null) {
                this.mReceiver = new com.yunke.whats4b.WhatsAppService$1(this);
                com.geek.thread.ThreadType v2_22 = new android.content.IntentFilter();
                v2_22.addAction("com.yunke.whats.app.awake");
                v2_22.addAction("com.yunke.enterprisep.unBind");
                v2_22.addAction("com.miui.enterprise.ACTION_BACKUP_FAILED");
                v2_22.addAction("com.miui.enterprise.ACTION_BACKUP_FINISH");
                v2_22.addAction("action.backup.app.data.success");
                v2_22.addAction("action.backup.app.data.failed");
                v2_22.addAction("com.yunke.vivo.action.BACKUP_FILE");
                v2_22.addAction("whatsapp4b.copy.alarm.time_up");
                v2_22.addAction("android.intent.action.backup.FINISHED");
                v2_22.addAction("action.backup.app.data.failed");
                try {
                    com.yunke.whats4b.App.c.registerReceiver(this.mReceiver, v2_22);
                } catch (com.yunke.whats4b.WhatsAppService$2 v1_18) {
                    com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("registerReceiver caught > ").append(v1_18.toString()).toString(), v1_18);
                }
            }
            this.detectLogDir();
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "新的WhatsApp服务启动了");
            com.geek.thread.GeekThreadManager v0_26 = new android.os.HandlerThread("whatsAppChatData");
            v0_26.start();
            com.yunke.whats4b.WhatsAppService$2 v1_22 = new android.os.HandlerThread("whatsAppVoiceData");
            v1_22.start();
            if (this.childCallback == null) {
                this.childCallback = new com.yunke.whats4b.WhatsAppService$ChildCallback(this);
            }
            if (this.whatsAppVoiceChildCallback == null) {
                this.whatsAppVoiceChildCallback = new com.yunke.whats4b.WhatsAppService$WhatsAppVoiceChildCallback(this);
            }
            if (this.childHandler == null) {
                this.childHandler = new android.os.Handler(v0_26.getLooper(), this.childCallback);
            }
            if (this.whatsAppVoiceChildHandler == null) {
                this.whatsAppVoiceChildHandler = new android.os.Handler(v1_22.getLooper(), this.whatsAppVoiceChildCallback);
            }
            com.geek.thread.GeekThreadManager v0_6 = new android.os.HandlerThread("whatsAppPictureData");
            v0_6.start();
            if (this.whatsAppPictureChildCallback == null) {
                this.whatsAppPictureChildCallback = new com.yunke.whats4b.WhatsAppService$WhatsAppPictureChildCallback(this);
            }
            if (this.whatsAppPictureChildHandler == null) {
                this.whatsAppPictureChildHandler = new android.os.Handler(v0_6.getLooper(), this.whatsAppPictureChildCallback);
            }
            new android.os.HandlerThread("whatsAppFileData").start();
            if (this.whatsAppFileChildCallback == null) {
                this.whatsAppFileChildCallback = new com.yunke.whats4b.WhatsAppService$WhatsAppFileChildCallback(this);
            }
            if (this.whatsAppFileChildHandler == null) {
                this.whatsAppFileChildHandler = new android.os.Handler(v1_22.getLooper(), this.whatsAppFileChildCallback);
            }
            com.geek.thread.GeekThreadManager v0_17 = this.mHandler.obtainMessage();
            v0_17.what = 2;
            v0_17.obj = Boolean.valueOf(0);
            this.childHandler.sendMessage(v0_17);
            this.startCopyAlarm(1);
            this.mHandler.sendEmptyMessage(320);
            this.whatsAppVoiceChildHandler.sendEmptyMessage(1);
            this.whatsAppFileChildHandler.sendEmptyMessage(13);
            com.geek.thread.GeekThreadManager.getInstance().execute(new com.yunke.whats4b.WhatsAppService$2(this, com.geek.thread.ThreadPriority.NORMAL), com.geek.thread.ThreadType.NORMAL_THREAD);
            return;
        } else {
            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", "WhatsApp Business switch off");
            return;
        }
    }

    public void onDestroy()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "WhatsApp服务销毁了");
        if (this.mReceiver != null) {
            try {
                com.yunke.whats4b.App.c.unregisterReceiver(this.mReceiver);
            } catch (Exception v1_3) {
                com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("onDestroy unregisterReceiver caught > ").append(v1_3.toString()).toString(), v1_3);
            }
        }
        return;
    }

    public void saveUin(String p3)
    {
        if ((!android.text.TextUtils.isEmpty(p3)) && (p3.length() > 2)) {
            com.yunke.whats4b.database.DBManager v0_2 = this.mDBManager;
            if (v0_2.getCursorCount(p3) == 0) {
                v0_2.add(p3);
            }
        }
        return;
    }

    public void setDb1(android.database.sqlite.SQLiteDatabase p1)
    {
        this.db1 = p1;
        return;
    }

    public void writeWhatsAppMessageToFile()
    {
        String v1_6 = com.yunke.whats4b.util.YunkeUtil.shouldUpload(com.yunke.whats4b.App.c);
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile shouldUpload:").append(v1_6).toString());
        if (v1_6 != null) {
            String v1_2 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("WhatsAppMessage.txt").toString());
            byte[] v2_21 = 0;
            if (v1_2.exists()) {
                v1_2.delete();
            }
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "开始写WhatsApp聊天消息信息");
            String v4_5 = this.whatsAppFriendsTimeMap;
            if (v4_5 != null) {
                v4_5.clear();
            }
            try {
                v1_2.createNewFile();
                String v4_7 = new java.io.FileOutputStream(v1_2, 1);
                try {
                    String v1_14 = this.getWhatsAppDirList();
                } catch (Exception v0_1) {
                    v2_21 = v4_7;
                    com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("调用过程：写文件遇到错误了:").append(v0_1.toString()).toString(), v0_1);
                    if (v2_21 == null) {
                        return;
                    } else {
                        try {
                            v2_21.close();
                        } catch (Exception v0_2) {
                            com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("调用过程：写文件遇到错误了:").append(v0_2.toString()).toString(), v0_2);
                        }
                        return;
                    }
                }
                if (v1_14 != null) {
                    com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile dir length is ").append(v1_14.size()).toString());
                }
                String v1_15 = v1_14.iterator();
                while (v1_15.hasNext()) {
                    byte[] v2_36 = ((String) v1_15.next());
                    Thread v6_21 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppLoginUserByPath(v2_36, com.yunke.whats4b.App.c);
                    if (v6_21 != null) {
                        com.yunke.whats4b.WhatsAppService$10 v7_2 = v6_21.getUid();
                        if (!android.text.TextUtils.isEmpty(v7_2)) {
                            if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                                String v8_4 = new StringBuilder().append(v2_36).append("databases/msgstore.db").toString();
                            } else {
                                if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                                    v8_4 = new StringBuilder().append(v2_36).append("msgstore.db").toString();
                                } else {
                                }
                            }
                            byte[] v2_4;
                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("writeWhatsAppMessageToFile packageVersion is ").append(com.yunke.whats4b.util.YunkeUtil.getPackageVersionCode(com.yunke.whats4b.App.c, "com.whatsapp.w4b")).toString());
                            if ((com.yunke.whats4b.util.SdkUtil.isOppo()) || ((com.yunke.whats4b.util.SdkUtil.isRealMe()) || ((com.yunke.whats4b.util.SdkUtil.isVivo()) || (com.yunke.whats4b.util.SdkUtil.isHUAWEI())))) {
                                v2_4 = new StringBuilder().append(v2_36).append("databases/wa.db").toString();
                            } else {
                                if (!com.yunke.whats4b.util.SdkUtil.isRoot()) {
                                    v2_4 = new StringBuilder().append(v2_36).append("wa.db").toString();
                                } else {
                                }
                            }
                            String v8_5 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppMessageList1(v7_2, com.yunke.whats4b.App.c, v8_4, this.db1, 0);
                            if (v8_5 != null) {
                                if (v8_5.size() > 0) {
                                    try {
                                        java.util.HashMap v10_2 = Long.parseLong(((com.yunke.whats4b.bean.WhatsAppMessage) v8_5.get((v8_5.size() - 1))).getTimestamp());
                                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", new StringBuilder().append("get message lastChatTime:").append(v10_2).append(",name:").append(v6_21.getName()).append(",uid:").append(v6_21.getUid()).toString());
                                    } catch (android.database.sqlite.SQLiteDatabase v9_32) {
                                        com.yunke.util.YunkeLog.e("WhatsAppBusinessService", new StringBuilder().append("get message lastChatTime caught > ").append(v9_32.toString()).toString(), v9_32);
                                    }
                                    v6_21.setLastChatTime(v10_2);
                                    v4_7.write("<YunKeWhatsAppLoginUser>".getBytes());
                                    v4_7.write(new com.google.gson.Gson().toJson(v6_21).getBytes());
                                    v4_7.write("</YunKeWhatsAppLoginUser>".getBytes());
                                    v4_7.write("\n".getBytes());
                                    byte[] v2_10 = com.yunke.whats4b.util.YunkeUtil.getWhatsAppFriendList(v7_2, com.yunke.whats4b.App.c, v2_4, this.db1, this.whatsAppFriendsTimeMap);
                                    if ((v2_10 != null) && (v2_10.size() > 0)) {
                                        v4_7.write("<YunKeWhatsAppFriends>".getBytes());
                                        v4_7.write(new com.google.gson.Gson().toJson(v2_10).getBytes());
                                        v4_7.write("</YunKeWhatsAppFriends>".getBytes());
                                        v4_7.write("\n".getBytes());
                                        new Thread(new com.yunke.whats4b.WhatsAppService$10(this, v2_10)).start();
                                    }
                                    if ((v8_5 != null) && (v8_5.size() > 0)) {
                                        v4_7.write("<YunKeWhatsAppMessage>".getBytes());
                                        v4_7.write(new com.google.gson.Gson().toJson(v8_5).getBytes());
                                        v4_7.write("</YunKeWhatsAppMessage>".getBytes());
                                        v4_7.write("\n".getBytes());
                                    }
                                } else {
                                }
                            }
                        } else {
                            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "writeWhatsAppMessageToFile uid is null");
                        }
                    } else {
                        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "writeWhatsAppMessageToFile user is null");
                    }
                }
                v4_7.close();
                return;
            } catch (Exception v0_1) {
            }
        } else {
            return;
        }
    }

    public void zipAndUploadWhatsAppMessage()
    {
        com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "调用过程十一：开始上传WhatsApp聊天记录");
        int v1_2 = new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("WhatsAppMessage.txt").toString();
        boolean v2_1 = new java.io.File(v1_2);
        if (v2_1.exists()) {
            if (0 < v2_1.length()) {
                java.io.File v3_4 = new java.io.File(new StringBuilder().append(com.yunke.whats4b.other.MyDBConsts.MAIN_WHATS_APP_DIR_PATH).append("WhatsAppMessage.txt.zip").toString());
                if (v3_4.exists()) {
                    v3_4.delete();
                }
                com.yunke.whats4b.util.ZipUtil.zip(v1_2);
                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "调用过程十一：真正开始上传WhatsApp聊天记录");
                this.childHandler.sendEmptyMessage(8);
                return;
            } else {
                com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "WhatsApp聊天记录文件长度小于0");
                this.whatsAppMessageUpload = 1;
                this.whatsAppVoiceChildHandler.sendEmptyMessage(1);
                this.whatsAppFileChildHandler.sendEmptyMessage(13);
                return;
            }
        } else {
            com.yunke.util.YunkeLog.v("WhatsAppBusinessService", "WhatsApp聊天记录文件不存在");
            this.whatsAppMessageUpload = 1;
            this.whatsAppVoiceChildHandler.sendEmptyMessage(1);
            this.whatsAppFileChildHandler.sendEmptyMessage(13);
            return;
        }
    }
}
