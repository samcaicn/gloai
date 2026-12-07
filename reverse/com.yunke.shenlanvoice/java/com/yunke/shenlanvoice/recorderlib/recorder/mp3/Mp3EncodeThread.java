package com.yunke.shenlanvoice.recorderlib.recorder.mp3;
public class Mp3EncodeThread extends java.lang.Thread {
    private static final String TAG = "Mp3EncodeThread";
    private java.util.List cacheBufferList;
    private com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$EncordFinishListener encordFinishListener;
    private java.io.File file;
    private volatile boolean isOver;
    private byte[] mp3Buffer;
    private java.io.FileOutputStream os;
    private volatile boolean start;

    static Mp3EncodeThread()
    {
        return;
    }

    public Mp3EncodeThread(java.io.File p7, int p8)
    {
        this.cacheBufferList = java.util.Collections.synchronizedList(new java.util.LinkedList());
        this.isOver = 0;
        this.start = 1;
        this.file = p7;
        int v8_3 = new byte[((int) ((((double) (p8 * 2)) * 4608308318706860032) + 4664638498421080064))];
        this.mp3Buffer = v8_3;
        int v8_4 = com.yunke.shenlanvoice.recorderlib.recorder.RecordService.getCurrentConfig();
        int v2_3 = v8_4.getSampleRate();
        Object[] v4_3 = new Object[4];
        v4_3[0] = Integer.valueOf(v2_3);
        v4_3[1] = Integer.valueOf(v8_4.getChannelCount());
        v4_3[2] = Integer.valueOf(v2_3);
        v4_3[3] = Integer.valueOf(v8_4.getRealEncoding());
        com.zlw.main.recorderlib.utils.Logger.w(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, "in_sampleRate:%s，getChannelCount:%s ，out_sampleRate：%s 位宽： %s,", v4_3);
        com.zlw.main.recorderlib.recorder.mp3.Mp3Encoder.init(v2_3, v8_4.getChannelCount(), v2_3, v8_4.getRealEncoding());
        return;
    }

    private void finish()
    {
        this.start = 0;
        String v1_4 = com.zlw.main.recorderlib.recorder.mp3.Mp3Encoder.flush(this.mp3Buffer);
        if (v1_4 > null) {
            try {
                this.os.write(this.mp3Buffer, 0, v1_4);
                this.os.close();
            } catch (String v1_0) {
                Object[] v3_0 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, v1_0.getMessage(), v3_0);
            }
        }
        String v2_2 = new Object[1];
        v2_2[0] = Long.valueOf(this.file.length());
        com.zlw.main.recorderlib.utils.Logger.d(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, "转换结束 :%s", v2_2);
        com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$EncordFinishListener v0_2 = this.encordFinishListener;
        if (v0_2 != null) {
            v0_2.onFinish();
        }
        return;
    }

    private void lameData(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer p5)
    {
        if (p5 != null) {
            Object[] v0_0 = p5.getData();
            java.io.IOException v5_2 = p5.getReadSize();
            if (v5_2 > null) {
                java.io.IOException v5_3 = com.zlw.main.recorderlib.recorder.mp3.Mp3Encoder.encode(v0_0, v0_0, v5_2, this.mp3Buffer);
                if (v5_3 < null) {
                    Object[] v3_1 = new Object[0];
                    com.zlw.main.recorderlib.utils.Logger.e(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, new StringBuilder().append("Lame encoded size: ").append(v5_3).toString(), v3_1);
                }
                try {
                    this.os.write(this.mp3Buffer, 0, v5_3);
                } catch (java.io.IOException v5_1) {
                    Object[] v0_1 = new Object[0];
                    com.zlw.main.recorderlib.utils.Logger.e(v5_1, com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, "Unable to write to file", v0_1);
                }
            }
            return;
        } else {
            return;
        }
    }

    private com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer next()
    {
        while(true) {
            Throwable v0_0 = this.cacheBufferList;
            if ((v0_0 != null) && (v0_0.size() != 0)) {
                break;
            }
            try {
                if (this.isOver) {
                    this.finish();
                }
                this.wait();
            } catch (Throwable v0_3) {
                Object[] v1_1 = new Object[0];
                com.zlw.main.recorderlib.utils.Logger.e(v0_3, com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, v0_3.getMessage(), v1_1);
            }
        }
        return ((com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer) this.cacheBufferList.remove(0));
    }

    public void addChangeBuffer(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer p2)
    {
        if (p2 != null) {
            this.cacheBufferList.add(p2);
            try {
                this.notify();
            } catch (Throwable v2_1) {
                throw v2_1;
            }
        }
        return;
    }

    public void run()
    {
        try {
            this.os = new java.io.FileOutputStream(this.file);
        } catch (com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer v1_4) {
            Object[] v0_1 = new Object[0];
            com.zlw.main.recorderlib.utils.Logger.e(v1_4, com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, v1_4.getMessage(), v0_1);
            return;
        }
        while (this.start) {
            String v4_1;
            com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$ChangeBuffer v1_2 = this.next();
            Object[] v3_1 = new Object[1];
            if (v1_2 != null) {
                v4_1 = Integer.valueOf(v1_2.getReadSize());
            } else {
                v4_1 = "null";
            }
            v3_1[0] = v4_1;
            com.zlw.main.recorderlib.utils.Logger.v(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread.TAG, "处理数据：%s", v3_1);
            this.lameData(v1_2);
        }
        return;
    }

    public void stopSafe(com.yunke.shenlanvoice.recorderlib.recorder.mp3.Mp3EncodeThread$EncordFinishListener p1)
    {
        this.encordFinishListener = p1;
        this.isOver = 1;
        try {
            this.notify();
            return;
        } catch (Throwable v1_2) {
            throw v1_2;
        }
    }
}
