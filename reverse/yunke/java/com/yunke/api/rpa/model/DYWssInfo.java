package com.yunke.api.rpa.model;
public final class DYWssInfo {
    private final String cookie;
    private final String room_id;
    private final String user_agent;
    private final String wss_url;

    public DYWssInfo(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "cookie");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wss_url");
        this.room_id = p2;
        this.cookie = p3;
        this.user_agent = p4;
        this.wss_url = p5;
        return;
    }

    public static synthetic com.yunke.api.rpa.model.DYWssInfo copy$default(com.yunke.api.rpa.model.DYWssInfo p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.room_id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.cookie;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.user_agent;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.wss_url;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.room_id;
    }

    public final String component2()
    {
        return this.cookie;
    }

    public final String component3()
    {
        return this.user_agent;
    }

    public final String component4()
    {
        return this.wss_url;
    }

    public final com.yunke.api.rpa.model.DYWssInfo copy(String p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cookie");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "wss_url");
        com.yunke.api.rpa.model.DYWssInfo v0_2 = new com.yunke.api.rpa.model.DYWssInfo;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.rpa.model.DYWssInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_id, ((com.yunke.api.rpa.model.DYWssInfo) p5).room_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.cookie, ((com.yunke.api.rpa.model.DYWssInfo) p5).cookie)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.user_agent, ((com.yunke.api.rpa.model.DYWssInfo) p5).user_agent)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wss_url, ((com.yunke.api.rpa.model.DYWssInfo) p5).wss_url)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getCookie()
    {
        return this.cookie;
    }

    public final String getRoom_id()
    {
        return this.room_id;
    }

    public final String getUser_agent()
    {
        return this.user_agent;
    }

    public final String getWss_url()
    {
        return this.wss_url;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.room_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v0_2 = (((v0_6 * 31) + this.cookie.hashCode()) * 31);
        String v2_0 = this.user_agent;
        if (v2_0 != null) {
            v1 = v2_0.hashCode();
        }
        return (((v0_2 + v1) * 31) + this.wss_url.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.room_id;
        String v1 = this.cookie;
        String v2 = this.user_agent;
        String v5_3 = this.wss_url;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("DYWssInfo(room_id=");
        v3_1.append(v0_0);
        v3_1.append(", cookie=");
        v3_1.append(v1);
        v3_1.append(", user_agent=");
        v3_1.append(v2);
        v3_1.append(", wss_url=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
