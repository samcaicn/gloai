package com.yunke.oppo.voip;
 class MiDataEncodeThread$StopHandler extends android.os.Handler {
    private com.yunke.oppo.voip.MiDataEncodeThread encodeThread;

    public MiDataEncodeThread$StopHandler(android.os.Looper p1, com.yunke.oppo.voip.MiDataEncodeThread p2)
    {
        super(p1);
        super.encodeThread = p2;
        return;
    }

    public void handleMessage(android.os.Message p2)
    {
        if (p2.what == 1) {
            while (this.encodeThread.processData() > 0) {
            }
            this.removeCallbacksAndMessages(0);
            com.yunke.oppo.voip.MiDataEncodeThread.access$000(this.encodeThread);
            this.getLooper().quit();
            com.elvishew.xlog.XLog$Log.e("record", "finish recording");
        }
        return;
    }
}
