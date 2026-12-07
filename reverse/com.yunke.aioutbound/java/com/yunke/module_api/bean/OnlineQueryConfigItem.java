package com.yunke.module_api.bean;
public final class OnlineQueryConfigItem implements java.io.Serializable {
    private final String id;
    private final int openStatus;
    private final int openType;
    private final String textDefault;
    private final int type;

    public OnlineQueryConfigItem(String p1, int p2, int p3, int p4, String p5)
    {
        p5.getClass();
        this.id = p1;
        this.type = p2;
        this.openType = p3;
        this.openStatus = p4;
        this.textDefault = p5;
        return;
    }

    public synthetic OnlineQueryConfigItem(String p1, int p2, int p3, int p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p1 = 0;
        }
        if ((p6 & 2) != 0) {
            p2 = 0;
        }
        if ((p6 & 4) != 0) {
            p3 = 1;
        }
        if ((p6 & 8) != 0) {
            p4 = 2;
        }
        this(p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.module_api.bean.OnlineQueryConfigItem copy$default(com.yunke.module_api.bean.OnlineQueryConfigItem p0, String p1, int p2, int p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.type;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.openType;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.openStatus;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.textDefault;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.id;
    }

    public final int component2()
    {
        return this.type;
    }

    public final int component3()
    {
        return this.openType;
    }

    public final int component4()
    {
        return this.openStatus;
    }

    public final String component5()
    {
        return this.textDefault;
    }

    public final com.yunke.module_api.bean.OnlineQueryConfigItem copy(String p1, int p2, int p3, int p4, String p5)
    {
        p5.getClass();
        return new com.yunke.module_api.bean.OnlineQueryConfigItem(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.OnlineQueryConfigItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.OnlineQueryConfigItem) p5).id)) {
                    if (this.type == ((com.yunke.module_api.bean.OnlineQueryConfigItem) p5).type) {
                        if (this.openType == ((com.yunke.module_api.bean.OnlineQueryConfigItem) p5).openType) {
                            if (this.openStatus == ((com.yunke.module_api.bean.OnlineQueryConfigItem) p5).openStatus) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.textDefault, ((com.yunke.module_api.bean.OnlineQueryConfigItem) p5).textDefault)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getId()
    {
        return this.id;
    }

    public final int getOpenStatus()
    {
        return this.openStatus;
    }

    public final int getOpenType()
    {
        return this.openType;
    }

    public final String getTextDefault()
    {
        return this.textDefault;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_3;
        int v0_0 = this.id;
        if (v0_0 != 0) {
            v0_3 = v0_0.hashCode();
        } else {
            v0_3 = 0;
        }
        return (this.textDefault.hashCode() + s12.c(this.openStatus, s12.c(this.openType, s12.c(this.type, (v0_3 * 31), 31), 31), 31));
    }

    public String toString()
    {
        int v2 = this.openType;
        int v3 = this.openStatus;
        String v7_2 = this.textDefault;
        StringBuilder v0_1 = ec4.h("OnlineQueryConfigItem(id=", this.type, this.id, ", type=", ", openType=");
        ax3.B(v0_1, v2, ", openStatus=", v3, ", textDefault=");
        return ee.k(v0_1, v7_2, ")");
    }
}
