package com.yunke.whats4b.mydbcall;
public class AudioRecordIntercept extends com.yunke.whats4b.mydbcall.AudioIntercept {
    private static final String MYDB_CALL_START_NOTIFY_FILE = "mydb_call_start_notify";
    private static final String MYDB_CALL_START_NOTIFY_FILE_PATH = "mydbcall/";
    private static final String SIP_CALL_INTERCEPT_SIDE = "OWNER";
    private static final String TAG = "AudioRecordIntercept";
    private String mNotifyFileName;

    public AudioRecordIntercept(android.content.Context p2)
    {
        super(p2, 0);
        super.mNotifyFileName = 0;
        com.yunke.util.YunkeLog.v("MyDBCall", "sip call intercept AudioRecordIntercept.AudioRecordIntercept:");
        return;
    }

    protected String[] getInterceptRecordPathName(String p14)
    {
        String v0_0 = this.splitPathAndFileName(p14);
        if ((v0_0 != null) && (v0_0.length == 2)) {
            String[] v2_5 = new String[4];
            String v4_5 = com.yunke.whats4b.util.YunkeUtil.getMyDBCallRecordFormatType(this.mContext);
            if (!v4_5.equals("myd_call_record_format_type_amr")) {
                if (!v4_5.equals("myd_call_record_format_type_mp3")) {
                    v2_5[0] = new StringBuilder().append(v0_0[0]).append(com.yunke.whats4b.mydbcall.AudioRecordIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH[this.mInterceptType]).append("/").append(v0_0[1]).append("_").append("OWNER").append(".pcm").append(".recording").toString();
                } else {
                    v2_5[0] = new StringBuilder().append(v0_0[0]).append(com.yunke.whats4b.mydbcall.AudioRecordIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH[this.mInterceptType]).append("/").append(v0_0[1]).append("_").append("OWNER").append(".mp3").append(".recording").toString();
                }
            } else {
                v2_5[0] = new StringBuilder().append(v0_0[0]).append(com.yunke.whats4b.mydbcall.AudioRecordIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH[this.mInterceptType]).append("/").append(v0_0[1]).append("_").append("OWNER").append(".amr").append(".recording").toString();
            }
            v2_5[1] = new StringBuilder().append(v0_0[0]).append(com.yunke.whats4b.mydbcall.AudioRecordIntercept.SIP_CALL_INTERCEPT_FILE_TMP_PATH[this.mInterceptType]).append("/").append(v0_0[1]).append("_").append("OWNER").append(".head").toString();
            v2_5[2] = v0_0[0];
            v2_5[3] = new StringBuilder().append(p14).append("_").append("OWNER").append(".zip").toString();
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept: AudioRecordIntercept.getInterceptRecordPathName: pcm path name -> ").append(v2_5[0]).append(" head -> ").append(v2_5[1]).append(" base path -> ").append(v2_5[2]).append(" gz file -> ").append(v2_5[3]).toString());
            return v2_5;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", new StringBuilder().append("sip call intercept: AudioRecordIntercept.getInterceptRecordPathName: fail split ").append(v0_0.length).append(p14).toString());
            return 0;
        }
    }

    protected String shouldStartIntercept(String p8, long p9)
    {
        if ((p8 == 0) || (p8.length() == 0)) {
            p8 = this.getInterceptionPath("mydbcall/");
        }
        if ((p8 != 0) && (p8.length() != 0)) {
            String v9_1 = this.createDstAppInterceptSavePath(0, p8, p9, (p9 + 1));
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordIntercept.shouldStartIntercept: dstAppSavePath=").append(v9_1[0]).append(",").append(v9_1[1]).toString());
            String v9_2 = this.createNotify(v9_1, 0);
            com.yunke.util.YunkeLog.v("MyDBCall", new StringBuilder().append("sip call intercept AudioRecordIntercept.shouldStartIntercept: dstAppSavePathHead=").append(v9_2).toString());
            return v9_2;
        } else {
            com.yunke.util.YunkeLog.e("MyDBCall", "sip call intercept: AudioRecordIntercept.shouldStartIntercept: cannot get root path.");
            return 0;
        }
    }

    protected void stopRecordPostprocess()
    {
        super.stopRecordPostprocess();
        return;
    }
}
