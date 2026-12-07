package com.yunke.whats4b;
 class MyDBCallManager {
    private static final String TAG = "MyDBCallManager";
    private com.yunke.whats4b.AudioRecordListener mAudioRecordListener;
    private com.yunke.whats4b.AudioTrackListener mAudioTrackListener;
    private android.content.Context mContext;

    MyDBCallManager(android.content.Context p2)
    {
        this.mContext = 0;
        this.mAudioTrackListener = new com.yunke.whats4b.AudioTrackListener();
        this.mAudioRecordListener = new com.yunke.whats4b.AudioRecordListener();
        this.mContext = p2;
        return;
    }

    private void createMyDBCallPath()
    {
        String v0_0 = android.os.Environment.getExternalStorageDirectory();
        if (v0_0 != null) {
            String v0_27 = v0_0.getAbsolutePath();
            if ((v0_27 != null) && (v0_27.length() != 0)) {
                if (!v0_27.endsWith("/")) {
                    v0_27 = new StringBuilder().append(v0_27).append("/").toString();
                }
                StringBuilder v2_17 = new StringBuilder().append(v0_27).append("mydbcall/").toString();
                boolean v3_6 = new java.io.File(v2_17);
                if ((v3_6.exists()) || (v3_6.mkdirs())) {
                    boolean v3_12 = new StringBuilder().append(v0_27).append("mydbcallbackupres/").toString();
                    boolean v4_3 = new java.io.File(v3_12);
                    if ((v4_3.exists()) || (v4_3.mkdirs())) {
                        String v0_30 = new StringBuilder().append(v0_27).append("mydbcallres/").toString();
                        boolean v3_17 = new java.io.File(v0_30);
                        if ((v3_17.exists()) || (v3_17.mkdirs())) {
                            String v0_35 = new StringBuilder().append(v2_17).append("wxid/").toString();
                            boolean v3_21 = new java.io.File(v0_35);
                            if ((v3_21.exists()) || (v3_21.mkdirs())) {
                                String v0_1 = new StringBuilder().append(v2_17).append("wxid_duo/").toString();
                                StringBuilder v2_2 = new java.io.File(v0_1);
                                if ((!v2_2.exists()) && (!v2_2.mkdirs())) {
                                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.createMyDBCallPath: create ").append(v0_1).append(" failed.").toString());
                                }
                                return;
                            } else {
                                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.createMyDBCallPath: create ").append(v0_35).append(" failed.").toString());
                                return;
                            }
                        } else {
                            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.createMyDBCallPath: create ").append(v0_30).append(" failed.").toString());
                            return;
                        }
                    } else {
                        com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.createMyDBCallPath: create ").append(v3_12).append(" failed.").toString());
                        return;
                    }
                } else {
                    com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.createMyDBCallPath: create ").append(v2_17).append(" failed.").toString());
                    return;
                }
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.createMyDBCallPath: invalid sdcard path");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.createMyDBCallPath: invalid sdcard path file.");
            return;
        }
    }

    private void startCompressEngine()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallManager.startCompressEngine: ");
        com.yunke.whats4b.UploadService v1_6 = android.os.Environment.getExternalStorageDirectory();
        if (v1_6 != null) {
            com.yunke.whats4b.UploadService v1_2 = v1_6.getAbsolutePath();
            if ((v1_2 != null) && (v1_2.length() != 0)) {
                if (!v1_2.endsWith("/")) {
                    v1_2 = new StringBuilder().append(v1_2).append("/").toString();
                }
                android.content.Intent v0_7 = new StringBuilder().append(v1_2).append("mydbcall/").toString();
                com.yunke.whats4b.UploadService v1_5 = new android.os.Bundle();
                v1_5.putString("mydb.upload.para.workpath", v0_7);
                android.content.Intent v0_9 = new android.content.Intent();
                v0_9.setAction("mydb.compress.yunyin_record");
                v0_9.putExtra("mydb.upload.para", v1_5);
                com.yunke.whats4b.UploadService.getInstance().onStart(v0_9);
                return;
            } else {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.startCompressEngine: invalid sdcard path");
                return;
            }
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.startCompressEngine: invalid sdcard path file.");
            return;
        }
    }

    private void startUploadEngine()
    {
        com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept MyDBCallManager.startUploadEngine: ");
        com.yunke.whats4b.UploadService v1_3 = new android.os.Bundle();
        v1_3.putString("mydb.upload.para.workpath", com.yunke.whats4b.other.MyDBConsts.YUYIN_RECORD_PATH);
        android.content.Intent v0_3 = new android.content.Intent();
        v0_3.setAction("mydb.upload.yunyin_record");
        v0_3.putExtra("mydb.upload.para", v1_3);
        com.yunke.whats4b.UploadService.getInstance().onStart(v0_3);
        return;
    }

    void initMyDBCall()
    {
        com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept: MyDBCallManager.initMyDBCall:");
        this.mAudioRecordListener.setContext(this.mContext);
        this.mAudioTrackListener.setContext(this.mContext);
        this.mAudioRecordListener.setAudioTrackInterceptController(this.mAudioTrackListener);
        this.mAudioTrackListener.setAudioRecordInterceptController(this.mAudioRecordListener);
        try {
            com.miui.enterprise.sdk.PhoneManager.getInstance().setAudioTrackListener(this.mAudioTrackListener);
            try {
                com.miui.enterprise.sdk.PhoneManager.getInstance().setAudioRecordListener(this.mAudioRecordListener);
            } catch (int v1_14) {
                com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.initMyDBCall: set audio record listener caught exception -> ", v1_14);
            } catch (int v1_10) {
                com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.initMyDBCall: set audio record listener caught error ").append(v1_10.toString()).toString());
            }
            this.createMyDBCallPath();
            this.startCompressEngine();
            if (com.yunke.whats4b.util.YunkeUtil.getConfigStringValueInt("MYDB_CALL_UPLOAD_USE_OSS", this.mContext, 0) == 1) {
                this.startUploadEngine();
            }
            return;
        } catch (int v1_8) {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: MyDBCallManager.initMyDBCall: set audio track listener caught exception -> ", v1_8);
        } catch (int v1_3) {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: MyDBCallManager.initMyDBCall: set audio track listener caught error ").append(v1_3.toString()).toString());
        }
    }
}
