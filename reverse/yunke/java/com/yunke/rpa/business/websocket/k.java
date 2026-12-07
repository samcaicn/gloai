package com.yunke.rpa.business.websocket;
public final class k {
    public static final com.yunke.rpa.business.websocket.k d;
    public final kotlinx.coroutines.flow.q a;
    public final kotlinx.coroutines.flow.q b;
    public int c;

    static k()
    {
        com.yunke.rpa.business.websocket.k.d = com.yunke.rpa.business.websocket.j.a;
        return;
    }

    public k()
    {
        this.a = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        this.b = kotlinx.coroutines.flow.z.a(0);
        return;
    }

    public final void a(int p6)
    {
        if (this.c != p6) {
            kotlinx.coroutines.flow.q v6_1;
            this.c = p6;
            if (p6 == null) {
                v6_1 = "STATE_CLOSED";
            } else {
                if (p6 == 1) {
                    v6_1 = "STATE_CONNECTING";
                } else {
                    if (p6 == 2) {
                        v6_1 = "STATE_CONNECTED";
                    } else {
                        if (p6 == 3) {
                            v6_1 = "STATE_CLOSING";
                        } else {
                            v6_1 = "error";
                        }
                    }
                }
            }
            int v3_2 = new StringBuilder();
            v3_2.append("state = ");
            v3_2.append(v6_1);
            v3_2.append(" ");
            int v3_4 = new Object[0];
            timber.log.Timber.a.k(v3_2.toString(), v3_4);
            kotlinx.coroutines.flow.q v6_4 = this.c;
            if (v6_4 != 2) {
                if (v6_4 != null) {
                    if (v6_4 == 1) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("wss连接中", "message");
                        h.a.a.setValue("wss连接中");
                    }
                } else {
                    this.a.setValue(Boolean.FALSE);
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter("wss断开", "message");
                    h.a.a.setValue("wss断开");
                    return;
                }
            } else {
                this.a.setValue(Boolean.TRUE);
                this.b.setValue(0);
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter("wss已连接", "message");
                h.a.a.setValue("wss已连接");
                return;
            }
        }
        return;
    }
}
