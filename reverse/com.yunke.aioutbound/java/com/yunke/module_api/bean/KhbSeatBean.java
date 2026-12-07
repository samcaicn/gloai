package com.yunke.module_api.bean;
public final class KhbSeatBean implements java.io.Serializable {
    private final String extension;
    private final String host;
    private final String password;
    private final int port;
    private final String transport;

    public KhbSeatBean()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public KhbSeatBean(String p1, String p2, String p3, int p4, String p5)
    {
        ax3.A(p1, p2, p3, p5);
        this.extension = p1;
        this.password = p2;
        this.host = p3;
        this.port = p4;
        this.transport = p5;
        return;
    }

    public synthetic KhbSeatBean(String p2, String p3, String p4, int p5, String p6, int p7, kotlin.jvm.internal.DefaultConstructorMarker p8)
    {
        if ((p7 & 1) != 0) {
            p2 = "";
        }
        if ((p7 & 2) != 0) {
            p3 = "";
        }
        if ((p7 & 4) != 0) {
            p4 = "";
        }
        if ((p7 & 8) != 0) {
            p5 = 0;
        }
        if ((p7 & 16) != 0) {
            p6 = "";
        }
        this(p2, p3, p4, p5, p6);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbSeatBean copy$default(com.yunke.module_api.bean.KhbSeatBean p0, String p1, String p2, String p3, int p4, String p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.extension;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.password;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.host;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.port;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.transport;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final String component1()
    {
        return this.extension;
    }

    public final String component2()
    {
        return this.password;
    }

    public final String component3()
    {
        return this.host;
    }

    public final int component4()
    {
        return this.port;
    }

    public final String component5()
    {
        return this.transport;
    }

    public final com.yunke.module_api.bean.KhbSeatBean copy(String p1, String p2, String p3, int p4, String p5)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p5.getClass();
        return new com.yunke.module_api.bean.KhbSeatBean(p1, p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbSeatBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.extension, ((com.yunke.module_api.bean.KhbSeatBean) p5).extension)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.password, ((com.yunke.module_api.bean.KhbSeatBean) p5).password)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.host, ((com.yunke.module_api.bean.KhbSeatBean) p5).host)) {
                            if (this.port == ((com.yunke.module_api.bean.KhbSeatBean) p5).port) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.transport, ((com.yunke.module_api.bean.KhbSeatBean) p5).transport)) {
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

    public final String getExtension()
    {
        return this.extension;
    }

    public final String getHost()
    {
        return this.host;
    }

    public final String getPassword()
    {
        return this.password;
    }

    public final int getPort()
    {
        return this.port;
    }

    public final String getTransport()
    {
        return this.transport;
    }

    public int hashCode()
    {
        return (this.transport.hashCode() + s12.c(this.port, ax3.b(ax3.b((this.extension.hashCode() * 31), 31, this.password), 31, this.host), 31));
    }

    public final String hostWithPort()
    {
        int v0 = this.port;
        String v2_1 = this.host;
        if (v0 > 0) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append(v2_1);
            v1_1.append(":");
            v1_1.append(v0);
            v2_1 = v1_1.toString();
        }
        return v2_1;
    }

    public final boolean isUsable()
    {
        if ((kotlin.text.StringsKt.isBlank(this.extension)) || ((kotlin.text.StringsKt.isBlank(this.password)) || (kotlin.text.StringsKt.isBlank(this.host)))) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v2 = this.host;
        int v3 = this.port;
        String v7_2 = this.transport;
        StringBuilder v0_1 = qq0.m("KhbSeatBean(extension=", this.extension, ", password=", this.password, ", host=");
        qq0.v(v0_1, v2, ", port=", v3, ", transport=");
        return ee.k(v0_1, v7_2, ")");
    }
}
