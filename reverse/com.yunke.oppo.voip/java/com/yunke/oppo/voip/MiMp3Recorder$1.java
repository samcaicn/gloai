package com.yunke.oppo.voip;
 class MiMp3Recorder$1 implements java.lang.Runnable {
    final synthetic com.yunke.oppo.voip.MiMp3Recorder this$0;

    MiMp3Recorder$1(com.yunke.oppo.voip.MiMp3Recorder p1)
    {
        this.this$0 = p1;
        return;
    }

    public declared_synchronized void run()
    {
        android.os.Process.setThreadPriority(-19);
        while(true) {
            com.yunke.oppo.voip.MiDataEncodeThread v1_3 = 0;
            short[] v2_3 = 0;
            if (!com.yunke.oppo.voip.MiMp3Recorder.access$000(this.this$0)) {
                break;
            }
            if (v1_3 == null) {
                v1_3 = ((com.yunke.oppo.voip.DataBean) com.yunke.oppo.voip.MiMp3Recorder.access$100(this.this$0).poll());
            }
            if (v2_3 == null) {
                v2_3 = ((com.yunke.oppo.voip.DataBean) com.yunke.oppo.voip.MiMp3Recorder.access$200(this.this$0).poll());
            }
            if ((v1_3 != null) && (v2_3 != null)) {
                com.yunke.oppo.voip.MiDataEncodeThread v1_5 = com.yunke.oppo.voip.MiMp3Recorder.access$300(this.this$0, v1_3.getBytes(), v1_3.getReadSize());
                short[] v2_5 = com.yunke.oppo.voip.MiMp3Recorder.access$300(this.this$0, v2_3.getBytes(), v2_3.getReadSize());
                com.yunke.oppo.voip.MiMp3Recorder.access$400(this.this$0).addTask(v1_5, v2_5, v2_5.length);
                com.yunke.oppo.voip.MiMp3Recorder.access$400(this.this$0).processData();
            } else {
                while (com.yunke.oppo.voip.MiMp3Recorder.access$000(this.this$0)) {
                }
            }
        }
        com.yunke.oppo.voip.MiMp3Recorder.access$400(this.this$0).sendStopMessage();
        return;
    }
}
