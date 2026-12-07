package com.yunke.whats4b;
 class NetRequest$4 extends java.lang.Thread {
    final synthetic com.yunke.whats4b.NetRequest this$0;
    final synthetic com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB val$cb;
    final synthetic android.content.Context val$context;
    final synthetic long val$id;

    NetRequest$4(com.yunke.whats4b.NetRequest p1, android.content.Context p2, com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB p3, long p4)
    {
        this.this$0 = p1;
        this.val$context = p2;
        this.val$cb = p3;
        this.val$id = p4;
        return;
    }

    public void run()
    {
        com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB v0_3 = com.yunke.whats4b.NetRequest.access$100(this.this$0, this.val$context);
        if (v0_3 != null) {
            long v2_2 = this.val$cb;
            if (v2_2 != 0) {
                v2_2.onSuccess(this.val$id, v0_3, 0);
            }
            return;
        } else {
            com.yunke.util.YunkeLog.e("NetRequest", "weixin upload: NetRequest.requestOSSAccessKey.thread: failed to request OSS access key info.");
            com.yunke.whats4b.net.OSSInfoCenter$OSSInfoCenterCB v0_2 = this.val$cb;
            if (v0_2 != null) {
                v0_2.onFailed(this.val$id, 0);
            }
            return;
        }
    }
}
