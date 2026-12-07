package com.yunke.mqtt.utils;
public final class NetworkUtils$BlacklistCheckResponse {
    public final boolean a;
    public final String b;
    public final boolean c;

    public NetworkUtils$BlacklistCheckResponse(String p1, boolean p2, boolean p3)
    {
        p1.getClass();
        this.a = p2;
        this.b = p1;
        this.c = p3;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse)) {
                if (this.a == ((com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse) p5).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse) p5).b)) {
                        if (this.c == ((com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse) p5).c) {
                            return 1;
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Boolean.hashCode(this.c) + ax3.b((Boolean.hashCode(this.a) * 31), 31, this.b));
    }

    public final String toString()
    {
        return ee.m(ax3.u("BlacklistCheckResponse(isBlacklisted=", ", clientId=", this.b, ", success=", this.a), this.c, ")");
    }
}
