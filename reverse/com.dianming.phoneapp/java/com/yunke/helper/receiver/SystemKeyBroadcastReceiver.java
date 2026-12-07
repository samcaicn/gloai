package com.yunke.helper.receiver;
public final class SystemKeyBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static SystemKeyBroadcastReceiver()
    {
        return;
    }

    public SystemKeyBroadcastReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p2, android.content.Intent p3)
    {
        if (p3 != 0) {
            p3.getAction();
        }
        int v3_3;
        if (p3 == 0) {
            v3_3 = 0;
        } else {
            v3_3 = p3.getAction();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v3_3, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            com.yunke.helper.task.TaskId.get();
            if ((p2 != 0) && (com.yunke.helper.task.TaskId.get().mCurrentId == 91)) {
                com.yunke.common.utils.d0.b = 1;
            }
        }
        return;
    }
}
