package com.yunke;
public class ThirdPartyRecordingReceiver extends android.content.BroadcastReceiver {
    public static final String ACTION_INIT_RECORDING = "com.immotors.assistancesales.action.ACTION_INIT_RECORDING";
    public static final String ACTION_RECORDING_INIT_RESULT = "com.immotors.assistancesales.action.RECORDING_INIT_RESULT";
    public static final String ACTION_START_RECORDING = "com.immotors.assistancesales.action.ACTION_START_RECORDING";
    public static final String ACTION_STOP_RECORDING = "com.immotors.assistancesales.action.ACTION_STOP_RECORDING";
    public static final String ACTION_TRIGGER_RECOVERY = "com.immotors.assistancesales.action.TRIGGER_RECOVERY";
    private static final String TAG = "ThirdPartyRecordingReceiver";

    public ThirdPartyRecordingReceiver()
    {
        return;
    }

    public static synthetic void a(com.yunke.ThirdPartyRecordingReceiver p0, android.content.Intent p1, android.content.Context p2)
    {
        p0.lambda$onReceive$0(p1, p2);
        return;
    }

    private void handleInit(android.content.Context p6)
    {
        StringBuilder v0_1;
        StringBuilder v0_0 = com.yunke.ThirdPartyRecordingProvider.getInstance();
        String v1_1 = 1;
        if (v0_0 == null) {
            v0_1 = "Provider未就绪，使用默认";
        } else {
            String v1_0;
            StringBuilder v0_5 = v0_0.performInit();
            if (v0_5 != 1) {
                v1_0 = g.g("初始化失败: code=", v0_5);
            } else {
                v1_0 = "成功";
            }
            v1_1 = v0_5;
            v0_1 = v1_0;
        }
        android.content.Intent v2_1 = new android.content.Intent("com.immotors.assistancesales.action.RECORDING_INIT_RESULT");
        v2_1.putExtra("code", v1_1);
        v2_1.putExtra("message", v0_1);
        v2_1.setPackage("com.immotors.assistancesales");
        try {
            p6.sendBroadcast(v2_1);
        } catch (Exception v6_1) {
            com.google.android.datatransport.runtime.a.r(v6_1, new StringBuilder("发送init结果广播失败: "), "ThirdPartyRecordingReceiver");
        }
        return;
    }

    private void handleStartRecording(android.content.Context p32, android.content.Intent p33)
    {
        String v5_0 = p33.getLongExtra("record_duration", 0);
        String v3_9 = p33.getLongExtra("stop_record_time", 0);
        String v9 = p33.getStringExtra("file_save_path");
        int v10_1 = p33.getIntExtra("sample_rate", 16000);
        int v12_1 = p33.getIntExtra("bit_rate", 64000);
        int v13_1 = p33.getIntExtra("channels", 1);
        int v15_1 = p33.getIntExtra("audio_source", 1);
        boolean v14_3 = p33.getBooleanExtra("enable_message_audio_stream", 0);
        String v8_0 = p33.getStringExtra("notification_title");
        String v7_0 = p33.getStringExtra("notification_text");
        Exception v2_2 = p33.getStringExtra("caller_package");
        String v33_1 = p33.getStringExtra("extra_data");
        String v11_7 = new StringBuilder("handleStartRecording(广播): 收到录音请求 -> file_save_path=");
        v11_7.append(v9);
        v11_7.append(", record_duration=");
        v11_7.append(v5_0);
        String v28 = v2_2;
        androidx.constraintlayout.core.motion.utils.a.y(v11_7, ", stop_record_time=", v3_9, ", sample_rate=");
        androidx.constraintlayout.core.motion.utils.a.x(v11_7, v10_1, ", bit_rate=", v12_1, ", channels=");
        androidx.constraintlayout.core.motion.utils.a.x(v11_7, v13_1, ", audio_source=", v15_1, ", enable_message_audio_stream=");
        v11_7.append(v14_3);
        v11_7.append(", notification_title=");
        v11_7.append(v8_0);
        v11_7.append(", notification_text=");
        com.google.android.datatransport.runtime.a.w(v11_7, v7_0, "ThirdPartyRecordingReceiver");
        if (v5_0 < 0) {
            v5_0 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v9)) {
            Exception v2_9 = new android.content.Intent(p32, com.yunke.ThirdPartyRecordingService);
            v2_9.putExtra("record_duration", v5_0);
            v2_9.putExtra("stop_record_time", v3_9);
            v2_9.putExtra("file_save_path", v9);
            v2_9.putExtra("sample_rate", v10_1);
            v2_9.putExtra("bit_rate", v12_1);
            v2_9.putExtra("channels", v13_1);
            v2_9.putExtra("audio_source", v15_1);
            v2_9.putExtra("enable_message_audio_stream", v14_3);
            if (v8_0 != null) {
                v2_9.putExtra("notification_title", v8_0);
            }
            if (v7_0 != null) {
                v2_9.putExtra("notification_text", v7_0);
            }
            if (v28 != null) {
                v2_9.putExtra("caller_package", v28);
            }
            if (v33_1 != null) {
                v2_9.putExtra("extra_data", v33_1);
            }
            try {
                p32.startForegroundService(v2_9);
            } catch (StringBuilder v0_1) {
                com.google.android.datatransport.runtime.a.r(v0_1, new StringBuilder("启动Service失败: "), "ThirdPartyRecordingReceiver");
            }
            return;
        } else {
            com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingReceiver", "handleStartRecording(广播): file_save_path为空，忽略请求");
            return;
        }
    }

    private void handleStopRecording(android.content.Context p3)
    {
        p3.stopService(new android.content.Intent(p3, com.yunke.ThirdPartyRecordingService));
        return;
    }

    private void handleTriggerRecovery(android.content.Context p3)
    {
        com.yunkelib.common.utils.YunKeLog.e("ThirdPartyRecordingReceiver", "收到恢复触发广播，开始执行录音文件恢复");
        com.yunke.HeartBeatReceiver.recoverRecordingFiles(p3);
        return;
    }

    private synthetic void lambda$onReceive$0(android.content.Intent p4, android.content.Context p5)
    {
        boolean v0_0 = p4.getAction();
        v0_0.getClass();
        int v2 = -1;
        switch (v0_0.hashCode()) {
            case -1591107574:
                if (v0_0.equals("com.immotors.assistancesales.action.ACTION_START_RECORDING")) {
                    v2 = 0;
                } else {
                }
                break;
            case -625146708:
                if (v0_0.equals("com.immotors.assistancesales.action.ACTION_INIT_RECORDING")) {
                    v2 = 1;
                } else {
                }
                break;
            case 521150750:
                if (v0_0.equals("com.immotors.assistancesales.action.ACTION_STOP_RECORDING")) {
                    v2 = 2;
                } else {
                }
                break;
            case 2142621595:
                if (v0_0.equals("com.immotors.assistancesales.action.TRIGGER_RECOVERY")) {
                    v2 = 3;
                } else {
                }
                break;
            default:
        }
        switch (v2) {
            case 0:
                this.handleStartRecording(p5, p4);
                break;
            case 1:
                this.handleInit(p5);
                break;
            case 2:
                this.handleStopRecording(p5);
                break;
            case 3:
                this.handleTriggerRecovery(p5);
                break;
            default:
        }
        return;
    }

    public void onReceive(android.content.Context p3, android.content.Intent p4)
    {
        if ((p4 != null) && (p4.getAction() != null)) {
            com.yunkelib.service.VoiceRecordActivity.tryStartHelperActivity(p3);
            com.yunkelib.common.utils.ObservableUtils.observableTimer(800, new androidx.camera.core.processing.a(this, 12, p4, p3));
        }
        return;
    }
}
