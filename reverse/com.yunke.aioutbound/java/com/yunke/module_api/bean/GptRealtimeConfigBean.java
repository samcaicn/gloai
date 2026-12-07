package com.yunke.module_api.bean;
public final class GptRealtimeConfigBean implements java.io.Serializable {
    private final String asrLanguage;
    private final String key;
    private final String point;

    public GptRealtimeConfigBean()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public GptRealtimeConfigBean(String p1, String p2, String p3)
    {
        this.point = p1;
        this.key = p2;
        this.asrLanguage = p3;
        return;
    }

    public synthetic GptRealtimeConfigBean(String p2, String p3, String p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = 0;
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.module_api.bean.GptRealtimeConfigBean copy$default(com.yunke.module_api.bean.GptRealtimeConfigBean p0, String p1, String p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.point;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.key;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.asrLanguage;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.point;
    }

    public final String component2()
    {
        return this.key;
    }

    public final String component3()
    {
        return this.asrLanguage;
    }

    public final com.yunke.module_api.bean.GptRealtimeConfigBean copy(String p1, String p2, String p3)
    {
        this = new com.yunke.module_api.bean.GptRealtimeConfigBean;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.GptRealtimeConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.point, ((com.yunke.module_api.bean.GptRealtimeConfigBean) p5).point)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.module_api.bean.GptRealtimeConfigBean) p5).key)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.asrLanguage, ((com.yunke.module_api.bean.GptRealtimeConfigBean) p5).asrLanguage)) {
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

    public final String getAsrLanguage()
    {
        return this.asrLanguage;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getPoint()
    {
        return this.point;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.point;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.key;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.asrLanguage;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ee.k(qq0.m("GptRealtimeConfigBean(point=", this.point, ", key=", this.key, ", asrLanguage="), this.asrLanguage, ")");
    }
}
