package com.yunke.oppo.voip;
public class VoipService extends android.app.Service {
    String TAG;
    public com.yunke.oppo.voip.AudioRecorder mAudioReorder;
    private android.media.projection.MediaProjection mMediaProjection;
    public com.yunke.oppo.voip.Recorder mMicRecorder;

    public VoipService()
    {
        this.TAG = "VoipService";
        return;
    }

    private android.media.AudioPlaybackCaptureConfiguration getAudioPlaybackCaptureConfiguration()
    {
        return new android.media.AudioPlaybackCaptureConfiguration$Builder(this.mMediaProjection).addMatchingUsage(1).addMatchingUsage(0).addMatchingUsage(2).addMatchingUsage(3).addMatchingUsage(4).addMatchingUsage(5).addMatchingUsage(6).addMatchingUsage(7).addMatchingUsage(8).addMatchingUsage(9).addMatchingUsage(10).addMatchingUsage(11).addMatchingUsage(12).addMatchingUsage(13).addMatchingUsage(14).addMatchingUsage(16).build();
    }

    private android.media.projection.MediaProjection getMediaProjection(int p3, android.content.Intent p4)
    {
        String v0_3 = ((android.media.projection.MediaProjectionManager) this.getSystemService("media_projection"));
        if (v0_3 != null) {
            String v3_2 = v0_3.getMediaProjection(p3, p4);
            if (v3_2 == null) {
                com.elvishew.xlog.XLog$Log.d(this.TAG, "VivoVoipService getMediaProjection mMediaProjection==null");
                return 0;
            } else {
                com.elvishew.xlog.XLog$Log.d(this.TAG, "VivoVoipService getMediaProjection mMediaProjection!=null");
                return v3_2;
            }
        } else {
            com.elvishew.xlog.XLog$Log.d(this.TAG, "VivoVoipService getMediaProjection mediaProjectionManager=null");
            return 0;
        }
    }

    private void initRecord()
    {
        this.mMicRecorder = new com.yunke.oppo.voip.Recorder();
        this.mAudioReorder = new com.yunke.oppo.voip.AudioRecorder();
        this.mMicRecorder.initRecord();
        this.mAudioReorder.initRecord(this.getAudioPlaybackCaptureConfiguration());
        return;
    }

    private void startRecord()
    {
        try {
            com.elvishew.xlog.XLog$Log.v(this.TAG, "startRecord");
            com.yunke.oppo.voip.MiMp3Recorder v0_2 = this.mMicRecorder;
        } catch (com.yunke.oppo.voip.MiMp3Recorder v0_4) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VivoVoipService startRecord=").append(v0_4.toString()).toString(), v0_4);
            return;
        }
        if (v0_2 != null) {
            v0_2.startRecord();
        }
        com.yunke.oppo.voip.MiMp3Recorder v0_3 = this.mAudioReorder;
        if (v0_3 != null) {
            v0_3.startRecord();
        }
        com.yunke.oppo.voip.MiMp3Recorder.getInstance().start();
        return;
    }

    private void stopRecord()
    {
        try {
            com.elvishew.xlog.XLog$Log.v(this.TAG, "stopRecord");
            com.yunke.oppo.voip.MiMp3Recorder v0_4 = this.mMicRecorder;
        } catch (com.yunke.oppo.voip.MiMp3Recorder v0_2) {
            com.elvishew.xlog.XLog$Log.e(this.TAG, new StringBuilder("VivoVoipService stopRecord=").append(v0_2).toString(), v0_2);
            return;
        }
        if (v0_4 != null) {
            v0_4.stopRecord();
            this.mMicRecorder = 0;
        }
        com.yunke.oppo.voip.MiMp3Recorder v0_5 = this.mAudioReorder;
        if (v0_5 != null) {
            v0_5.stopRecord();
            this.mAudioReorder = 0;
        }
        com.yunke.oppo.voip.MiMp3Recorder v0_1 = this.mMediaProjection;
        if (v0_1 != null) {
            v0_1.stop();
            this.mMediaProjection = 0;
        }
        com.yunke.oppo.voip.MiMp3Recorder.getInstance().stop();
        return;
    }

    public android.os.IBinder onBind(android.content.Intent p1)
    {
        return 0;
    }

    public void onCreate()
    {
        super.onCreate();
        com.elvishew.xlog.XLog$Log.d(this.TAG, "VoipService onCreate ");
        com.yunke.oppo.voip.NotificationUtils.startForeground(this);
        return;
    }

    public int onStartCommand(android.content.Intent p8, int p9, int p10)
    {
        if (p8 != 0) {
            int v6;
            android.content.Context v1_0 = 0;
            android.content.Intent v0_4 = p8.getIntExtra("code", 0);
            Class v2_6 = ((android.content.Intent) p8.getParcelableExtra("data"));
            android.media.projection.MediaProjection v3_7 = this.TAG;
            StringBuilder vtmp4 = new StringBuilder("VivoVoipService onStartCommand resultCode=").append(v0_4).append(" resultData!=null ");
            if (v2_6 == null) {
                v6 = 0;
            } else {
                v6 = 1;
            }
            com.elvishew.xlog.XLog$Log.d(v3_7, vtmp4.append(v6).toString());
            if ((v0_4 != -1) || (v2_6 == null)) {
                p8.getStringExtra("packageName");
                android.content.Intent v0_3 = p8.getBooleanExtra("voipState", 0);
                Class v2_0 = this.TAG;
                StringBuilder vtmp11 = new StringBuilder("VivoVoipService onStartCommand voipState=").append(v0_3).append(",mMediaProjection is null ");
                if (this.mMediaProjection == null) {
                    v1_0 = 1;
                }
                com.elvishew.xlog.XLog$Log.d(v2_0, vtmp11.append(v1_0).toString());
                if ((this.mMediaProjection != null) || (v0_3 == null)) {
                    if (v0_3 == null) {
                        this.stopRecord();
                    } else {
                        this.initRecord();
                        this.startRecord();
                    }
                } else {
                    android.content.Intent v0_6 = new android.content.Intent(this.getApplicationContext(), com.yunke.oppo.voip.VoipAuthorizeActivity);
                    v0_6.setFlags(268435456);
                    v0_6.putExtra("needStartVoip", 1);
                    this.getApplicationContext().startActivity(v0_6);
                }
            } else {
                this.mMediaProjection = this.getMediaProjection(v0_4, v2_6);
                android.content.Intent v0_8 = this.TAG;
                Class v2_5 = new StringBuilder("VivoVoipService onStartCommand mMediaProjection!=null ");
                if (this.mMediaProjection != null) {
                    v1_0 = 1;
                }
                com.elvishew.xlog.XLog$Log.d(v0_8, v2_5.append(v1_0).toString());
            }
        }
        return super.onStartCommand(p8, p9, p10);
    }
}
