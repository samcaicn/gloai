package com.yunke.recording.sdk.internal;
 class RemoteRecorder$1 extends android.os.Handler {
    final synthetic com.yunke.recording.sdk.internal.RemoteRecorder this$0;

    public RemoteRecorder$1(com.yunke.recording.sdk.internal.RemoteRecorder p1, android.os.Looper p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public static synthetic void a(com.yunke.recording.sdk.internal.RemoteRecorder$1 p0, String p1)
    {
        p0.lambda$handleMessage$0(p1);
        return;
    }

    private synthetic void lambda$handleMessage$0(String p2)
    {
        com.yunke.recording.sdk.internal.RemoteRecorder.u(this.this$0);
        com.yunke.recording.sdk.internal.RemoteRecorder.s(this.this$0, p2);
        return;
    }

    public void handleMessage(android.os.Message p11)
    {
        if ((p11.what != 1) || (com.yunke.recording.sdk.internal.RemoteRecorder.o(this.this$0) == null)) {
            if ((p11.what != 2) || ((com.yunke.recording.sdk.internal.RemoteRecorder.p(this.this$0) == null) || (!com.yunke.recording.sdk.internal.RemoteRecorder.n(this.this$0)))) {
                if ((p11.what != 3) || ((com.yunke.recording.sdk.internal.RemoteRecorder.p(this.this$0) == null) || (!com.yunke.recording.sdk.internal.RemoteRecorder.n(this.this$0)))) {
                    com.yunke.recording.sdk.internal.RemoteRecorder v0_13 = p11.what;
                    String v4_3 = 0;
                    if (v0_13 != 5) {
                        if (v0_13 == 4) {
                            com.yunke.recording.sdk.internal.RemoteRecorder v0_14 = p11.getData();
                            if (v0_14 != null) {
                                v4_3 = v0_14.getString("asr_last_task_id");
                            }
                            com.yunke.recording.sdk.internal.RemoteRecorder v0_16 = new StringBuilder("channel=messenger, lastStreamTaskId=");
                            v0_16.append(v4_3);
                            com.yunke.recording.sdk.internal.RecordingFileLogger.info("handleMessage", "ASR完成信号触发", v0_16.toString());
                            com.yunke.recording.sdk.internal.RemoteRecorder.r(this.this$0, v4_3);
                        }
                    } else {
                        com.yunke.recording.sdk.internal.RemoteRecorder v0_20 = p11.getData();
                        if (v0_20 != null) {
                            v4_3 = v0_20.getString("stopped_extra_data");
                        }
                        com.yunke.recording.sdk.internal.RecordingFileLogger.info("handleMessage", "停止信号触发", "channel=messenger");
                        com.yunke.recording.sdk.internal.RemoteRecorder.q(this.this$0).post(new com.yunke.recording.sdk.internal.e(2, v4_3, this));
                    }
                } else {
                    com.yunke.recording.sdk.internal.RemoteRecorder v0_24 = p11.getData();
                    if (v0_24 != null) {
                        com.yunke.recording.sdk.RecordingCallback v1_11 = v0_24.getString("asr_error_code");
                        com.yunke.recording.sdk.internal.RemoteRecorder v0_26 = v0_24.getString("asr_error_msg");
                        if (v1_11 != null) {
                            com.yunke.recording.sdk.internal.RemoteRecorder.p(this.this$0).onAsrError(v1_11, v0_26);
                        }
                    }
                }
            } else {
                com.yunke.recording.sdk.internal.RemoteRecorder v0_27 = p11.getData();
                if (v0_27 != null) {
                    String v3_6;
                    com.yunke.recording.sdk.internal.RemoteRecorder v0_28 = v0_27.getString("asr_json");
                    com.yunke.recording.sdk.RecordingCallback v1_15 = new StringBuilder("channel=messenger, length=");
                    if (v0_28 == null) {
                        v3_6 = 0;
                    } else {
                        v3_6 = v0_28.length();
                    }
                    v1_15.append(v3_6);
                    com.yunke.recording.sdk.internal.RecordingFileLogger.info("handleMessage", "ASR文字消息触发", v1_15.toString());
                    if (v0_28 != null) {
                        com.yunke.recording.sdk.internal.RemoteRecorder.p(this.this$0).onTextReceived(v0_28);
                    }
                }
            }
        } else {
            com.yunke.recording.sdk.internal.RemoteRecorder v0_1 = p11.getData();
            if (v0_1 != null) {
                String v3_0 = v0_1.getByteArray("pcm_data");
                long v6 = v0_1.getLong("timestamp", 0);
                com.yunke.recording.sdk.internal.RemoteRecorder v0_3 = v0_1.getLong("frame_seq", 0);
                if ((v3_0 != null) && ((v3_0.length > 0) || (v0_3 == 9223372036854775807))) {
                    com.yunke.recording.sdk.internal.RemoteRecorder.o(this.this$0).onAudioData(v3_0, v3_0.length, v6, v0_3, 0);
                }
            }
        }
        super.handleMessage(p11);
        return;
    }
}
