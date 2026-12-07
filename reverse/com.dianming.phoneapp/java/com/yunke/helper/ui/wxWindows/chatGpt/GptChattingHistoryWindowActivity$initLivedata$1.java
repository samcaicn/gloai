package com.yunke.helper.ui.wxWindows.chatGpt;
final class GptChattingHistoryWindowActivity$initLivedata$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity a;

    GptChattingHistoryWindowActivity$initLivedata$1(com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(com.yunke.helper.utils.LiveDataStatus p2)
    {
        com.yunke.util.LogUtils v2_6;
        if (p2 != null) {
            v2_6 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity$initLivedata$1$WhenMappings.a[p2.ordinal()];
        } else {
            v2_6 = -1;
        }
        if (v2_6 == 1) {
            com.yunke.util.LogUtils v2_1 = com.yunke.helper.ui.wxWindows.chatGpt.GptChattingHistoryWindowActivity.N(this.a);
            if (v2_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_1 = 0;
            }
            v2_1.srl.setRefreshing(0);
            com.yunke.util.LogUtils.a.c("-----数据状态 task ERROR");
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((com.yunke.helper.utils.LiveDataStatus) p1));
        return;
    }
}
