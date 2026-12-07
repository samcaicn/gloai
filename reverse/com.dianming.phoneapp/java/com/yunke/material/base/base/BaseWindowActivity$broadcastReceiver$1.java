package com.yunke.material.base.base;
public final class BaseWindowActivity$broadcastReceiver$1 extends android.content.BroadcastReceiver {
    final synthetic com.yunke.material.base.base.BaseWindowActivity a;

    BaseWindowActivity$broadcastReceiver$1(com.yunke.material.base.base.BaseWindowActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onReceive(android.content.Context p1, android.content.Intent p2)
    {
        if (p2 != null) {
            p2.getAction();
        }
        com.yunke.material.base.base.BaseWindowActivity v1_1;
        if (p2 == null) {
            v1_1 = 0;
        } else {
            v1_1 = p2.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v1_1, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            this.a.finish();
        }
        return;
    }
}
