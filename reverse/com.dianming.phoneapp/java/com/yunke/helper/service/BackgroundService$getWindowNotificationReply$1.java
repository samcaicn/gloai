package com.yunke.helper.service;
public final class BackgroundService$getWindowNotificationReply$1 extends com.yunke.net.a {
    final synthetic boolean a;
    final synthetic com.yunke.helper.service.BackgroundService b;

    BackgroundService$getWindowNotificationReply$1(boolean p1, com.yunke.helper.service.BackgroundService p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_3 = com.yunke.util.GsonUtils.a.d(p3);
        String v0_4 = new StringBuilder();
        v0_4.append("---getWindowNotificationReply--onError--");
        v0_4.append(v3_3);
        com.yunke.util.j.c("BackgroundService", v0_4.toString());
        com.yunke.common.utils.b0.s("key_window_notification_reply", "");
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p5)
    {
        com.yunke.helper.service.BackgroundService v0_0 = com.yunke.util.GsonUtils.a;
        String v1_1 = v0_0.d(p5);
        boolean v2_4 = new StringBuilder();
        v2_4.append("---getWindowNotificationReply--onSuccess--");
        v2_4.append(v1_1);
        com.yunke.util.j.c("BackgroundService", v2_4.toString());
        if ((p5 == null) || (p5.getData() == null)) {
            com.yunke.common.utils.b0.s("key_window_notification_reply", "");
            return;
        } else {
            if (this.a) {
                com.yunke.helper.service.BackgroundService v0_1 = this.b;
                com.yunke.common.net.entity.AutoReplyCountEntity v5_2 = p5.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "body.data");
                v0_1.a(((com.yunke.common.net.entity.AutoReplyCountEntity) v5_2));
                return;
            } else {
                com.yunke.common.utils.b0.s("key_window_notification_reply", v0_0.d(p5.getData()));
                return;
            }
        }
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
