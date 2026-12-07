package com.yunke.whats4b.util;
 class WhatsAppUtil$1 extends com.geek.thread.task.GeekRunnable {
    final synthetic com.yunke.whats4b.util.WhatsAppUtil this$0;

    WhatsAppUtil$1(com.yunke.whats4b.util.WhatsAppUtil p1, com.geek.thread.ThreadPriority p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public void run()
    {
        String v0_1 = com.yunke.whats4b.util.YunkeUtil.getIMEI(com.yunke.whats4b.App.getContext());
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            this.this$0.requestDomainUrl(com.yunke.whats4b.App.getContext(), v0_1);
        }
        return;
    }
}
