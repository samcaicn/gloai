package com.yunke.recording.sdk;
public class RecordingClient {
    private com.yunke.recording.sdk.OnAudioDataListener audioListener;
    private com.yunke.recording.sdk.RecordingCallback callback;
    private android.content.Context context;
    private boolean isLocalMode;
    private com.yunke.recording.sdk.internal.LocalRecorder localRecorder;
    private com.yunke.recording.sdk.internal.RemoteRecorder remoteRecorder;

    public RecordingClient(android.content.Context p1)
    {
        android.content.Context v1_1 = p1.getApplicationContext();
        this.context = v1_1;
        com.yunke.recording.sdk.internal.RecordingFileLogger.init(v1_1);
        return;
    }

    private String getImeiFromDialerProvider()
    {
        String v0_0 = 0;
        try {
            int v1_1 = this.context.getContentResolver().query(android.net.Uri.parse("content://com.android.dialer.deviceInfo/deviceInfo"), 0, 0, 0, 0);
            try {
                if ((v1_1 != 0) && (v1_1.moveToFirst())) {
                    Throwable v2_2 = v1_1.getColumnIndex("imei1");
                    int v3_1 = v1_1.getColumnIndex("imei2");
                    if ((v2_2 >= null) || (v3_1 >= 0)) {
                        Throwable v2_4;
                        if (v2_2 < null) {
                            v2_4 = 0;
                        } else {
                            v2_4 = v1_1.getString(v2_2);
                        }
                        if (v3_1 >= 0) {
                            v0_0 = v1_1.getString(v3_1);
                        }
                        String v0_2 = this.selectImei(v2_4, v0_0);
                        try {
                            v1_1.close();
                        } catch (Exception) {
                        }
                        return v0_2;
                    }
                }
            } catch (Exception) {
                v0_0 = v1_1;
                if (v0_0 == null) {
                    return "";
                } else {
                    v0_0.close();
                    return "";
                }
            } catch (String v0_1) {
                try {
                    if (v1_1 != 0) {
                        v1_1.close();
                    }
                } catch (Exception) {
                }
                throw v0_1;
            }
            if (v1_1 == 0) {
                return "";
            } else {
                v1_1.close();
                return "";
            }
        } catch (Exception) {
        } catch (int v1_2) {
            v1_1 = 0;
            v0_1 = v1_2;
        } catch (Exception) {
            return "";
        }
    }

    private String getImeiFromEnterpriseProvider()
    {
        android.net.Uri v4_1 = android.net.Uri.parse("content://com.yunke.enterprisep.service.provider.EnterpriseProvider/");
        String v6_1 = this.context.getContentResolver().call(v4_1, "getIMEI", 0, 0);
    }

    private String selectImei(String p3, String p4)
    {
        int v0_0 = android.os.Build.MANUFACTURER;
        if ((!"HUAWEI".equalsIgnoreCase(v0_0)) && (!"HONOR".equalsIgnoreCase(v0_0))) {
            if ((android.text.TextUtils.isEmpty(p3)) || (android.text.TextUtils.isEmpty(p4))) {
                if (android.text.TextUtils.isEmpty(p3)) {
                    return p4;
                } else {
                    return p3;
                }
            } else {
                if (p3.compareTo(p4) >= 0) {
                    p3 = p4;
                }
                return p3;
            }
        } else {
            return p3;
        }
    }

    public void destroy()
    {
        this.stopRecording();
        com.yunke.recording.sdk.internal.RemoteRecorder v0_0 = this.localRecorder;
        if (v0_0 != null) {
            v0_0.release();
            this.localRecorder = 0;
        }
        com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = this.remoteRecorder;
        if (v0_1 != null) {
            v0_1.release();
            this.remoteRecorder = 0;
        }
        this.callback = 0;
        this.audioListener = 0;
        return;
    }

    public String getDeviceId()
    {
        if (this.context != null) {
            try {
                String v4_2 = new Class[0];
                String v4_0 = new Object[0];
                Class[] v5_1 = new Class[0];
                Object[] v3_0 = new Object[0];
                String v0_3 = ((String) com.yunkelib.common.utils.PhoneUtil.getMethod("getIMEI", v5_1).invoke(com.yunkelib.common.utils.PhoneUtil.getMethod("getInstance", v4_2).invoke(0, v4_0), v3_0));
            } catch (Exception) {
                String v0_4 = this.getImeiFromEnterpriseProvider();
                if (android.text.TextUtils.isEmpty(v0_4)) {
                    String v0_6 = this.getImeiFromDialerProvider();
                    if (android.text.TextUtils.isEmpty(v0_6)) {
                        return "";
                    } else {
                        return v0_6;
                    }
                } else {
                    return v0_4;
                }
            }
            if (android.text.TextUtils.isEmpty(v0_3)) {
            } else {
                return v0_3;
            }
        } else {
            return "";
        }
    }

    public int getState()
    {
        if (this.isLocalMode) {
            int v0_2 = this.localRecorder;
            if (v0_2 != 0) {
                return v0_2.getState();
            }
        }
        int v0_3 = this.remoteRecorder;
        if (v0_3 == 0) {
            return 0;
        } else {
            return v0_3.getState();
        }
    }

    public int init()
    {
        int v0_3 = new StringBuilder("localAvailable=");
        v0_3.append(com.yunke.recording.sdk.internal.LocalRecorder.isAvailable());
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("init", "初始化开始", v0_3.toString());
        if (com.yunke.recording.sdk.internal.LocalRecorder.isAvailable()) {
            this.isLocalMode = 1;
            String v3_1 = new com.yunke.recording.sdk.internal.LocalRecorder();
            this.localRecorder = v3_1;
            String v3_2 = v3_1.init();
            String v4_1 = new StringBuilder("code=");
            v4_1.append(v3_2);
            com.yunke.recording.sdk.internal.RecordingFileLogger.info("init", "本地模式初始化", v4_1.toString());
            if (v3_2 != 1) {
                this.localRecorder = 0;
            } else {
                return v3_2;
            }
        }
        this.isLocalMode = 0;
        int v0_7 = new com.yunke.recording.sdk.internal.RemoteRecorder(this.context);
        this.remoteRecorder = v0_7;
        int v0_8 = v0_7.init();
        String v3_5 = new StringBuilder("code=");
        v3_5.append(v0_8);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("init", "远端模式初始化", v3_5.toString());
        return v0_8;
    }

    public void pauseRecording()
    {
        if (!this.isLocalMode) {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_2 = this.remoteRecorder;
            if (v0_2 != null) {
                v0_2.pauseRecording();
            }
        } else {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = this.localRecorder;
            if (v0_1 == null) {
            } else {
                v0_1.pauseRecording();
            }
        }
        return;
    }

    public void resumeRecording()
    {
        if (!this.isLocalMode) {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_2 = this.remoteRecorder;
            if (v0_2 != null) {
                v0_2.resumeRecording();
            }
        } else {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = this.localRecorder;
            if (v0_1 == null) {
            } else {
                v0_1.resumeRecording();
            }
        }
        return;
    }

    public void setAudioStreamListener(com.yunke.recording.sdk.OnAudioDataListener p2)
    {
        this.audioListener = p2;
        if (!this.isLocalMode) {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_2 = this.remoteRecorder;
            if (v0_2 != null) {
                v0_2.setAudioStreamListener(p2);
            }
        } else {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = this.localRecorder;
            if (v0_1 == null) {
            } else {
                v0_1.setAudioStreamListener(p2);
            }
        }
        return;
    }

    public void startRecording(com.yunke.recording.sdk.RecordConfig p4, com.yunke.recording.sdk.RecordingCallback p5)
    {
        String v1_0;
        this.callback = p5;
        String v0_4 = new StringBuilder("localMode=");
        v0_4.append(this.isLocalMode);
        v0_4.append(", segmentDuration=");
        if (p4 == 0) {
            v1_0 = -1;
        } else {
            v1_0 = p4.getSegmentDuration();
        }
        String v1_2;
        v0_4.append(v1_0);
        v0_4.append(", callback=");
        if (p5 == null) {
            v1_2 = "null";
        } else {
            v1_2 = p5.getClass().getName();
        }
        v0_4.append(v1_2);
        com.yunke.recording.sdk.internal.RecordingFileLogger.info("startRecording", "开始录音入口", v0_4.toString());
        if (!this.isLocalMode) {
            String v0_5 = this.remoteRecorder;
            if (v0_5 == null) {
                if (p5 != null) {
                    p5.onError(-6, "SDK未初始化");
                }
            } else {
                v0_5.startRecording(p4, p5);
            }
        } else {
            String v0_3 = this.localRecorder;
            if (v0_3 == null) {
            } else {
                v0_3.startRecording(p4, p5);
            }
        }
        return;
    }

    public void stopRecording()
    {
        if (!this.isLocalMode) {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_2 = this.remoteRecorder;
            if (v0_2 != null) {
                v0_2.stopRecording();
            }
        } else {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = this.localRecorder;
            if (v0_1 == null) {
            } else {
                v0_1.stopRecording();
            }
        }
        return;
    }
}
