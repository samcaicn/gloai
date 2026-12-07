package com.yunke.helper.ui.materialHome.windowReply;
final class WindowNotificationReplyActivity$initLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity a;

    WindowNotificationReplyActivity$initLiveData$4(com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.AutoReplyCountEntity p10)
    {
        if (p10 != null) {
            android.widget.TextView v1_4;
            com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity v0 = this.a;
            com.yunke.common.utils.b0.s("key_window_notification_reply", com.yunke.util.GsonUtils.a.d(p10));
            int v2_1 = 0;
            if (p10.getDefaultReply() == null) {
                v1_4 = 0;
            } else {
                android.widget.TextView v1_1 = p10.getDefaultReply().getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "it.defaultReply.id");
                if (v1_1.length() <= 0) {
                } else {
                    v1_4 = 1;
                }
            }
            String v4_1 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_1 = 0;
            }
            String v8;
            String v7 = "未开启";
            if (v1_4 == null) {
                v8 = "未开启";
            } else {
                v8 = "已开启";
            }
            v4_1.tvDefName.setText(v8);
            String v4_3 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v4_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_3 = 0;
            }
            v4_3.tvDefName.setSelected(v1_4);
            String v4_5 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v4_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_5 = 0;
            }
            v4_5.tvDefName.setTypeface(0, v1_4);
            if (p10.getCustomReply() != null) {
                android.widget.TextView v1_8 = p10.getCustomReply().getName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "it.customReply.name");
                if (v1_8.length() > 0) {
                    v2_1 = 1;
                }
            }
            android.widget.TextView v1_10 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            android.widget.TextView v1_11 = v1_10.tvCustomName;
            if (v2_1 != 0) {
                v7 = p10.getCustomReply().getName();
            }
            v1_11.setText(v7);
            android.widget.TextView v10_2 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v10_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_2 = 0;
            }
            v10_2.tvCustomName.setSelected(v2_1);
            android.widget.TextView v10_4 = com.yunke.helper.ui.materialHome.windowReply.WindowNotificationReplyActivity.L(v0);
            if (v10_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_4 = 0;
            }
            v10_4.tvCustomName.setTypeface(0, v2_1);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.AutoReplyCountEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
