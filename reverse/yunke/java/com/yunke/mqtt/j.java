package com.yunke.mqtt;
public final class j {
    public static final com.yunke.mqtt.j c;
    public final kotlinx.coroutines.flow.q a;
    public int b;

    static j()
    {
        com.yunke.mqtt.j.c = com.yunke.mqtt.i.a;
        return;
    }

    public j()
    {
        this.a = kotlinx.coroutines.flow.z.a(Boolean.FALSE);
        return;
    }

    public final void a(int p5)
    {
        if (this.b != p5) {
            Boolean v5_1;
            this.b = p5;
            if (p5 == null) {
                v5_1 = "STATE_CLOSED";
            } else {
                if (p5 == 1) {
                    v5_1 = "STATE_CONNECTING";
                } else {
                    if (p5 == 2) {
                        v5_1 = "STATE_CONNECTED";
                    } else {
                        if (p5 == 3) {
                            v5_1 = "STATE_CLOSING";
                        } else {
                            v5_1 = "error";
                        }
                    }
                }
            }
            int v2_2 = new StringBuilder();
            v2_2.append("state = ");
            v2_2.append(v5_1);
            v2_2.append(" ");
            int v2_4 = new Object[0];
            timber.log.Timber.a.k(v2_2.toString(), v2_4);
            Boolean v5_4 = this.b;
            if (v5_4 != 2) {
                if (v5_4 == null) {
                    this.a.setValue(Boolean.FALSE);
                }
            } else {
                this.a.setValue(Boolean.TRUE);
                return;
            }
        }
        return;
    }
}
