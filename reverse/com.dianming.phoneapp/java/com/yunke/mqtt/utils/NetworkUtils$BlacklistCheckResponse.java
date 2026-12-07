package com.yunke.mqtt.utils;
public final class NetworkUtils$BlacklistCheckResponse {
    private final boolean a;
    private final String b;
    private final boolean c;

    public NetworkUtils$BlacklistCheckResponse(boolean p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clientId");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public static synthetic com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse e(com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse p0, boolean p1, String p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.a;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.b;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.c;
        }
        return p0.d(p1, p2, p3);
    }

    public final boolean a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public final boolean c()
    {
        return this.c;
    }

    public final com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse d(boolean p2, String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "clientId");
        return new com.yunke.mqtt.utils.NetworkUtils$BlacklistCheckResponse(p2, p3, p4);
    }

    public boolean equals(Object p5)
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

    public final String f()
    {
        return this.b;
    }

    public final boolean g()
    {
        return this.c;
    }

    public final boolean h()
    {
        return this.a;
    }

    public int hashCode()
    {
        int v0_0 = this.a;
        boolean v1 = 1;
        if (v0_0 != 0) {
            v0_0 = 1;
        }
        int v0_3 = ((v0_0 * 31) + this.b.hashCode());
        boolean v2_0 = this.c;
        if (!v2_0) {
            v1 = v2_0;
        }
        return ((v0_3 * 31) + v1);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v1 = this.b;
        boolean v2 = this.c;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("BlacklistCheckResponse(isBlacklisted=");
        v3_1.append(v0_0);
        v3_1.append(", clientId=");
        v3_1.append(v1);
        v3_1.append(", success=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
