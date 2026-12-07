package com.yunke.oppo.voip;
public class MiDataEncodeThread extends android.os.HandlerThread {
    private static final int PROCESS_STOP = 1;
    private com.yunke.oppo.voip.MiDataEncodeThread$StopHandler mHandler;
    private byte[] mMp3Buffer;
    private java.io.RandomAccessFile mRandomAccessFile;
    private java.util.List mTasks;

    public MiDataEncodeThread(java.io.File p3, int p4)
    {
        super("DataEncodeThread");
        super.mTasks = java.util.Collections.synchronizedList(new java.util.ArrayList());
        super.mRandomAccessFile = new java.io.RandomAccessFile(p3, "rws");
        byte[] v3_5 = new byte[((int) ((((double) (p4 * 2)) * 4608308318706860032) + 4664638498421080064))];
        super.mMp3Buffer = v3_5;
        return;
    }

    static synthetic void access$000(com.yunke.oppo.voip.MiDataEncodeThread p0)
    {
        p0.flushAndRelease();
        return;
    }

    private void check()
    {
        if (this.mHandler == null) {
            throw new IllegalStateException();
        } else {
            return;
        }
    }

    private void flushAndRelease()
    {
        String v1_5 = com.record.lamelib.mp3.Mp3Encoder.flush(this.mMp3Buffer);
        if (v1_5 > null) {
            try {
                this.mRandomAccessFile.write(this.mMp3Buffer, 0, v1_5);
                String v1_3 = this.mRandomAccessFile;
            } catch (String v1_1) {
                v1_1.printStackTrace();
                com.elvishew.xlog.XLog$Log.e("catach", v1_1.getMessage());
                v1_3 = this.mRandomAccessFile;
                if (v1_3 == null) {
                    com.record.lamelib.mp3.Mp3Encoder.close();
                } else {
                    try {
                        v1_3.close();
                    } catch (String v1_6) {
                        v1_6.printStackTrace();
                        com.elvishew.xlog.XLog$Log.e("catach", v1_6.getMessage());
                    }
                }
            } catch (String v1_4) {
                String v2_0 = this.mRandomAccessFile;
                if (v2_0 != null) {
                    try {
                        v2_0.close();
                    } catch (String v2_1) {
                        v2_1.printStackTrace();
                        com.elvishew.xlog.XLog$Log.e("catach", v2_1.getMessage());
                    }
                }
                com.record.lamelib.mp3.Mp3Encoder.close();
                throw v1_4;
            }
            if (v1_3 == null) {
            }
        }
        return;
    }

    public void addTask(short[] p3, short[] p4, int p5)
    {
        this.mTasks.add(new com.yunke.oppo.voip.MiDataEncodeThread$Task(this, p3, p4, p5));
        return;
    }

    public android.os.Handler getHandler()
    {
        this.check();
        return this.mHandler;
    }

    public int processData()
    {
        if (this.mTasks.size() <= 0) {
            return 0;
        } else {
            int v0_5 = ((com.yunke.oppo.voip.MiDataEncodeThread$Task) this.mTasks.remove(0));
            String v2_0 = v0_5.getlRawData();
            java.io.RandomAccessFile v3_0 = v0_5.getrRawData();
            int v0_1 = v0_5.getReadSize();
            String v2_1 = com.record.lamelib.mp3.Mp3Encoder.encode(v2_0, v3_0, v0_1, this.mMp3Buffer);
            if (v2_1 > null) {
                try {
                    this.mRandomAccessFile.write(this.mMp3Buffer, 0, v2_1);
                    return v0_1;
                } catch (String v1_0) {
                    v1_0.printStackTrace();
                    com.elvishew.xlog.XLog$Log.e("catach", v1_0.getMessage());
                }
            }
            return v0_1;
        }
    }

    public void sendStopMessage()
    {
        this.check();
        this.mHandler.sendEmptyMessage(1);
        return;
    }

    public declared_synchronized void start()
    {
        super.start();
        this.mHandler = new com.yunke.oppo.voip.MiDataEncodeThread$StopHandler(this.getLooper(), this);
        return;
    }
}
