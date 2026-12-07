package com.yunke.helper.rpa;
public final class PeerRpaReceiver extends android.content.BroadcastReceiver {
    public static final int a;

    static PeerRpaReceiver()
    {
        return;
    }

    public PeerRpaReceiver()
    {
        return;
    }

    public void onReceive(android.content.Context p4, android.content.Intent p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "intent");
        com.yunke.helper.rpa.PeerRpaMutex v0_5 = p5.getAction();
        if (v0_5 == null) {
            return;
        } else {
            String v1_1 = v0_5.hashCode();
            if (v1_1 == -1530155782) {
                if (v0_5.equals("com.yunke.peer.rpa.PING")) {
                    android.content.Intent v5_1 = com.yunke.helper.rpa.PeerRpaMutex.a.a(p4, p5);
                    if (v5_1 == null) {
                        return;
                    } else {
                        p4.sendBroadcast(v5_1);
                        return;
                    }
                } else {
                    return;
                }
            } else {
                if (v1_1 == -1530150016) {
                    if (v0_5.equals("com.yunke.peer.rpa.PONG")) {
                        com.yunke.helper.rpa.PeerRpaMutex.a.b(p5);
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
        }
    }
}
