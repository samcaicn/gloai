package com.yunke.shenlanvoice.recorderlib.recorder;
 class RecordHelper$AudioRecordThread extends java.lang.Thread {
    private android.media.AudioRecord audioRecord;
    private int bufferSize;
    final synthetic com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper this$0;

    RecordHelper$AudioRecordThread(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper p11)
    {
        this.this$0 = p11;
        jni.WebRtcUtils.webRtcAgcInit(0, 255, ((long) com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getSampleRate()));
        jni.WebRtcUtils.webRtcNsInit(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getSampleRate());
        this.bufferSize = (android.media.AudioRecord.getMinBufferSize(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getSampleRate(), com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getChannelConfig(), com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getEncodingConfig()) * 1);
        Object[] v0_7 = com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100();
        String v1_3 = new Object[1];
        v1_3[0] = Integer.valueOf(this.bufferSize);
        com.zlw.main.recorderlib.utils.Logger.d(v0_7, "record buffer size = %s", v1_3);
        Object[] v0_8 = new android.media.AudioRecord;
        v0_8(1, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getSampleRate(), com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getChannelConfig(), com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getEncodingConfig(), this.bufferSize);
        this.audioRecord = v0_8;
        if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(p11).getFormat() == com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3) {
            if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$200(p11) != null) {
                Object[] v0_13 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), "mp3EncodeThread != null, 请检查代码", v0_13);
            } else {
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$300(p11, this.bufferSize);
            }
        }
        return;
    }

    private void startMp3Recorder()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$402(this.this$0, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$500(this.this$0);
        try {
            this.audioRecord.startRecording();
            String v1_9 = this.bufferSize;
            String v2_4 = new short[v1_9];
        } catch (String v1_2) {
            byte[] v4_10 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(v1_2, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), v1_2.getMessage(), v4_10);
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$1000(this.this$0, "录音失败");
            jni.WebRtcUtils.webRtcNsFree();
            jni.WebRtcUtils.webRtcAgcFree();
            if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$400(this.this$0) == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE) {
                Object[] v0_3 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.d(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), "暂停", v0_3);
            } else {
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$402(this.this$0, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE);
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$500(this.this$0);
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$1100(this.this$0);
            }
            return;
        }
        while (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$400(this.this$0) == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING) {
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper v3_3 = this.audioRecord.read(v2_4, 0, v1_9);
            byte[] v4_4 = jni.WebRtcUtils.webRtcNsProcess(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(this.this$0).getSampleRate(), v1_9, v2_4);
            jni.WebRtcUtils.webRtcAgcProcess(v4_4, v2_4, v4_4.length);
            if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$200(this.this$0) != null) {
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$200(this.this$0).addChangeBuffer(new com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer(v2_4, v3_3));
            }
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$700(this.this$0, com.zlw.main.recorderlib.utils.ByteUtils.toBytes(v2_4));
        }
        this.audioRecord.stop();
    }

    private void startPcmRecorder()
    {
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$402(this.this$0, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING);
        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$500(this.this$0);
        String v2_3 = new Object[0];
        com.zlw.main.recorderlib.utils.Logger.d(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), "开始录制 Pcm", v2_3);
        try {
            String v2_1 = new java.io.FileOutputStream(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$600(this.this$0));
            try {
                this.audioRecord.startRecording();
                String v0_5 = this.bufferSize;
                String v3_2 = new byte[v0_5];
            } catch (String v0_3) {
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper v5_2 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.e(v0_3, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), v0_3.getMessage(), v5_2);
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$1000(this.this$0, "录音失败");
                if (v2_1 == null) {
                    if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$400(this.this$0) != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.PAUSE) {
                        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$402(this.this$0, com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.IDLE);
                        com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$500(this.this$0);
                        java.io.IOException v1_4 = new Object[0];
                        com.zlw.main.recorderlib.utils.Logger.d(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), "录音结束", v1_4);
                    }
                    return;
                } else {
                    v2_1.close();
                }
            }
            while (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$400(this.this$0) == com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.RECORDING) {
                Object[] v4_4 = this.audioRecord.read(v3_2, 0, v0_5);
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$700(this.this$0, v3_2);
                v2_1.write(v3_2, 0, v4_4);
                v2_1.flush();
            }
            this.audioRecord.stop();
            com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$800(this.this$0).add(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$600(this.this$0));
            if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$400(this.this$0) != com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper$RecordState.STOP) {
                Object[] v4_2 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.i(com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$100(), "暂停！", v4_2);
            } else {
                com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$900(this.this$0);
            }
            v2_1.close();
        } catch (String v2_2) {
            v2_1 = 0;
            v0_3 = v2_2;
        } catch (java.io.IOException v1_1) {
            v2_1 = 0;
            String v0_2 = v1_1;
            if (v2_1 != null) {
                try {
                    v2_1.close();
                } catch (java.io.IOException v1_3) {
                    v1_3.printStackTrace();
                }
            }
            throw v0_2;
        } catch (String v0_2) {
        } catch (String v0_16) {
            v0_16.printStackTrace();
        }
    }

    public void run()
    {
        super.run();
        if (com.yunke.shenlanvoice.recorderlib.recorder.RecordHelper.access$000(this.this$0).getFormat() != com.yunke.shenlanvoice.recorderlib.recorder.RecordConfig$RecordFormat.MP3) {
            this.startPcmRecorder();
        } else {
            this.startMp3Recorder();
        }
        return;
    }
}
