package com.yunke.module_api.bean;
public final class DoubaoRealtimeConfig implements java.io.Serializable {
    private final String ACCESS_TOKEN;
    private final String API_KEY;
    private final String APP_ID;
    private final String VOLC_WEBSEARCH_API_KEY;

    public DoubaoRealtimeConfig()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public DoubaoRealtimeConfig(String p1, String p2, String p3, String p4)
    {
        this.APP_ID = p1;
        this.VOLC_WEBSEARCH_API_KEY = p2;
        this.ACCESS_TOKEN = p3;
        this.API_KEY = p4;
        return;
    }

    public synthetic DoubaoRealtimeConfig(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = 0;
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.DoubaoRealtimeConfig copy$default(com.yunke.module_api.bean.DoubaoRealtimeConfig p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.APP_ID;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.VOLC_WEBSEARCH_API_KEY;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.ACCESS_TOKEN;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.API_KEY;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.APP_ID;
    }

    public final String component2()
    {
        return this.VOLC_WEBSEARCH_API_KEY;
    }

    public final String component3()
    {
        return this.ACCESS_TOKEN;
    }

    public final String component4()
    {
        return this.API_KEY;
    }

    public final com.yunke.module_api.bean.DoubaoRealtimeConfig copy(String p1, String p2, String p3, String p4)
    {
        this = new com.yunke.module_api.bean.DoubaoRealtimeConfig;
        this(p1, p2, p3, p4);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.DoubaoRealtimeConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.APP_ID, ((com.yunke.module_api.bean.DoubaoRealtimeConfig) p5).APP_ID)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.VOLC_WEBSEARCH_API_KEY, ((com.yunke.module_api.bean.DoubaoRealtimeConfig) p5).VOLC_WEBSEARCH_API_KEY)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.ACCESS_TOKEN, ((com.yunke.module_api.bean.DoubaoRealtimeConfig) p5).ACCESS_TOKEN)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.API_KEY, ((com.yunke.module_api.bean.DoubaoRealtimeConfig) p5).API_KEY)) {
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

    public final String getACCESS_TOKEN()
    {
        return this.ACCESS_TOKEN;
    }

    public final String getAPI_KEY()
    {
        return this.API_KEY;
    }

    public final String getAPP_ID()
    {
        return this.APP_ID;
    }

    public final String getVOLC_WEBSEARCH_API_KEY()
    {
        return this.VOLC_WEBSEARCH_API_KEY;
    }

    public int hashCode()
    {
        int v0_6;
        int v0_0 = this.APP_ID;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_6 = v0_0.hashCode();
        } else {
            v0_6 = 0;
        }
        int v2_0;
        int v0_7 = (v0_6 * 31);
        int v2_3 = this.VOLC_WEBSEARCH_API_KEY;
        if (v2_3 != 0) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_7 + v2_0) * 31);
        int v2_1 = this.ACCESS_TOKEN;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v3_1 = this.API_KEY;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_4 + v1);
    }

    public String toString()
    {
        return s12.l(qq0.m("DoubaoRealtimeConfig(APP_ID=", this.APP_ID, ", VOLC_WEBSEARCH_API_KEY=", this.VOLC_WEBSEARCH_API_KEY, ", ACCESS_TOKEN="), this.ACCESS_TOKEN, ", API_KEY=", this.API_KEY, ")");
    }
}
