package com.yunke.whats4b.net;
 class OSSInfoCenter$1 implements com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB {
    final synthetic com.yunke.whats4b.net.OSSInfoCenter this$0;
    final synthetic String val$callerTag;

    OSSInfoCenter$1(com.yunke.whats4b.net.OSSInfoCenter p1, String p2)
    {
        this.this$0 = p1;
        this.val$callerTag = p2;
        return;
    }

    private void getOSSAccessKeyNotify()
    {
        com.yunke.whats4b.net.OSSInfoCenter.access$300(this.this$0);
        try {
            if (com.yunke.whats4b.net.OSSInfoCenter.access$400(this.this$0)) {
                com.yunke.whats4b.net.OSSInfoCenter.access$500(this.this$0);
                com.yunke.whats4b.net.OSSInfoCenter.access$300(this.this$0).notify();
            }
        } catch (Object v1_1) {
            throw v1_1;
        }
        return;
    }

    public void onFailed(long p3, Object p5)
    {
        com.yunke.util.YunkeLog.e(this.val$callerTag, new StringBuilder().append("OSSInfoCenter.requestOSSAccessKey,OSSInfoCenterCB.onFailed: id=").append(p3).toString());
        com.yunke.whats4b.net.OSSInfoCenter.access$200(this.this$0, "SP_OSS_ACCESS_INFO_STATUS_UNPREPARED", this.val$callerTag);
        this.getOSSAccessKeyNotify();
        return;
    }

    public void onSuccess(long p3, android.os.Bundle p5, Object p6)
    {
        com.yunke.util.YunkeLog.v(this.val$callerTag, new StringBuilder().append("OSSInfoCenter.requestOSSAccessKey,OSSInfoCenterCB.onSuccess: id=").append(p3).toString());
        com.yunke.whats4b.net.OSSInfoCenter.access$100(this.this$0, p5, this.val$callerTag);
        com.yunke.whats4b.net.OSSInfoCenter.access$200(this.this$0, "SP_OSS_ACCESS_INFO_STATUS_PREPARED", this.val$callerTag);
        this.getOSSAccessKeyNotify();
        return;
    }
}
