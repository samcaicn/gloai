package com.yunke.live.business;
public final class f extends android.content.BroadcastReceiver {

    public f()
    {
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        com.yunke.live.business.HeadsetDetectionManager v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        if (p2 == null) {
            v0_4 = 0;
        } else {
            v0_4 = p2.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v0_4, "android.intent.action.HEADSET_PLUG")) {
            int v1_2 = 1;
            if (p2.getIntExtra("state", -1) != 1) {
                v1_2 = 0;
            }
            com.yunke.live.business.HeadsetDetectionManager.a.f(v1_2);
        }
        return;
    }
}
