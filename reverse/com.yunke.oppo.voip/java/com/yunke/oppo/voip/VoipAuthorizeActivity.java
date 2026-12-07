package com.yunke.oppo.voip;
public class VoipAuthorizeActivity extends androidx.appcompat.app.AppCompatActivity {
    int REQUEST_MEDIA_PROJECTION;
    String TAG;
    boolean needStartVoip;
    int reqCount;

    public VoipAuthorizeActivity()
    {
        this.TAG = "VoipAuthorizeActivity";
        this.REQUEST_MEDIA_PROJECTION = 777;
        this.needStartVoip = 0;
        return;
    }

    private void requestMediaProjection()
    {
        this.reqCount = (this.reqCount + 1);
        this.startActivityForResult(((android.media.projection.MediaProjectionManager) this.getSystemService("media_projection")).createScreenCaptureIntent(), this.REQUEST_MEDIA_PROJECTION);
        com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VoipAuthorizeActivity requestMediaProjection: ").append(this.REQUEST_MEDIA_PROJECTION).toString());
        return;
    }

    protected void onActivityResult(int p9, int p10, android.content.Intent p11)
    {
        super.onActivityResult(p9, p10, p11);
        this.reqCount = (this.reqCount - 1);
        com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VoipAuthorizeActivity onActivityResult=").append(p9).append(", resultCode=").append(p10).append(", reqCount=").append(this.reqCount).toString());
        if ((p9 != this.REQUEST_MEDIA_PROJECTION) || (p10 != -1)) {
            this.finish();
            return;
        } else {
            android.content.Intent v9_3 = new android.content.Intent(this, com.yunke.oppo.voip.VoipService);
            v9_3.putExtra("code", p10);
            v9_3.putExtra("data", p11);
            this.startForegroundService(v9_3);
            this.finish();
            if (this.needStartVoip) {
                com.yunke.oppo.voip.SharedPreferenceUtil.getSharedPreferencesLong(this.getApplicationContext(), 0, "timeInfo", "startVoipTime", 0);
                android.content.Intent v9_6 = new android.content.Intent(this.getApplicationContext(), com.yunke.oppo.voip.VoipService);
                long v6_1 = System.currentTimeMillis();
                com.elvishew.xlog.XLog$Log.d(this.TAG, "start voip1");
                com.yunke.oppo.voip.SharedPreferenceUtil.saveSharedpreferenceLong(this.getApplicationContext(), 0, "timeInfo", "startVoipTime", v6_1);
                v9_6.putExtra("voipState", 1);
                this.getApplicationContext().startService(v9_6);
            }
            return;
        }
    }

    protected void onCreate(android.os.Bundle p3)
    {
        super.onCreate(p3);
        String v3_1 = this.getIntent();
        if (v3_1 != null) {
            this.needStartVoip = v3_1.getBooleanExtra("needStartVoip", 0);
        }
        com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VoipAuthorizeActivity onCreate needStartVoip:").append(this.needStartVoip).toString());
        this.requestMediaProjection();
        return;
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.elvishew.xlog.XLog$Log.d(this.TAG, "onDestroy");
        return;
    }

    protected void onNewIntent(android.content.Intent p3)
    {
        super.onNewIntent(p3);
        if (!this.needStartVoip) {
            this.setIntent(p3);
            this.needStartVoip = this.getIntent().getBooleanExtra("needStartVoip", 0);
        }
        com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VoipAuthorizeActivity onNewIntent needStartVoip:").append(this.needStartVoip).toString());
        this.requestMediaProjection();
        return;
    }
}
