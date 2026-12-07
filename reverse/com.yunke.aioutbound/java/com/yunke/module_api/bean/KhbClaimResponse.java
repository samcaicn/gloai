package com.yunke.module_api.bean;
public final class KhbClaimResponse implements java.io.Serializable, com.yunke.module_api.bean.KhbEnvelope {
    private final String bindToken;
    private final com.yunke.module_api.bean.KhbDeviceBean device;
    private final String error;
    private final String message;
    private final boolean ok;
    private final com.yunke.module_api.bean.KhbSeatBean seat;
    private final int ver;

    public KhbClaimResponse()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public KhbClaimResponse(boolean p1, String p2, String p3, com.yunke.module_api.bean.KhbSeatBean p4, com.yunke.module_api.bean.KhbDeviceBean p5, String p6, int p7)
    {
        p6.getClass();
        this.ok = p1;
        this.error = p2;
        this.message = p3;
        this.seat = p4;
        this.device = p5;
        this.bindToken = p6;
        this.ver = p7;
        return;
    }

    public synthetic KhbClaimResponse(boolean p3, String p4, String p5, com.yunke.module_api.bean.KhbSeatBean p6, com.yunke.module_api.bean.KhbDeviceBean p7, String p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = 0;
        }
        if ((p10 & 2) != 0) {
            p4 = 0;
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = 0;
        }
        if ((p10 & 32) != 0) {
            p8 = "";
        }
        if ((p10 & 64) != 0) {
            p9 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.module_api.bean.KhbClaimResponse copy$default(com.yunke.module_api.bean.KhbClaimResponse p0, boolean p1, String p2, String p3, com.yunke.module_api.bean.KhbSeatBean p4, com.yunke.module_api.bean.KhbDeviceBean p5, String p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.ok;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.error;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.seat;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.device;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.bindToken;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.ver;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final boolean component1()
    {
        return this.ok;
    }

    public final String component2()
    {
        return this.error;
    }

    public final String component3()
    {
        return this.message;
    }

    public final com.yunke.module_api.bean.KhbSeatBean component4()
    {
        return this.seat;
    }

    public final com.yunke.module_api.bean.KhbDeviceBean component5()
    {
        return this.device;
    }

    public final String component6()
    {
        return this.bindToken;
    }

    public final int component7()
    {
        return this.ver;
    }

    public final com.yunke.module_api.bean.KhbClaimResponse copy(boolean p1, String p2, String p3, com.yunke.module_api.bean.KhbSeatBean p4, com.yunke.module_api.bean.KhbDeviceBean p5, String p6, int p7)
    {
        p6.getClass();
        return new com.yunke.module_api.bean.KhbClaimResponse(p1, p2, p3, p4, p5, p6, p7);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.KhbClaimResponse)) {
                if (this.ok == ((com.yunke.module_api.bean.KhbClaimResponse) p5).ok) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.error, ((com.yunke.module_api.bean.KhbClaimResponse) p5).error)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.module_api.bean.KhbClaimResponse) p5).message)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.seat, ((com.yunke.module_api.bean.KhbClaimResponse) p5).seat)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.yunke.module_api.bean.KhbClaimResponse) p5).device)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.bindToken, ((com.yunke.module_api.bean.KhbClaimResponse) p5).bindToken)) {
                                        if (this.ver == ((com.yunke.module_api.bean.KhbClaimResponse) p5).ver) {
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
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getBindToken()
    {
        return this.bindToken;
    }

    public final com.yunke.module_api.bean.KhbDeviceBean getDevice()
    {
        return this.device;
    }

    public String getError()
    {
        return this.error;
    }

    public String getMessage()
    {
        return this.message;
    }

    public boolean getOk()
    {
        return this.ok;
    }

    public final com.yunke.module_api.bean.KhbSeatBean getSeat()
    {
        return this.seat;
    }

    public final int getVer()
    {
        return this.ver;
    }

    public int hashCode()
    {
        String v2_0;
        int v0_11 = (Boolean.hashCode(this.ok) * 31);
        String v2_7 = this.error;
        int v3 = 0;
        if (v2_7 != null) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        String v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        String v2_1 = this.message;
        if (v2_1 != null) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        String v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        String v2_3 = this.seat;
        if (v2_3 != null) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v0_7 = ((v0_4 + v2_4) * 31);
        String v2_5 = this.device;
        if (v2_5 != null) {
            v3 = v2_5.hashCode();
        }
        return (Integer.hashCode(this.ver) + ax3.b(((v0_7 + v3) * 31), 31, this.bindToken));
    }

    public String toString()
    {
        String v2 = this.message;
        com.yunke.module_api.bean.KhbSeatBean v3 = this.seat;
        com.yunke.module_api.bean.KhbDeviceBean v4 = this.device;
        String v5 = this.bindToken;
        String v9_2 = this.ver;
        StringBuilder v0_1 = ax3.u("KhbClaimResponse(ok=", ", error=", this.error, ", message=", this.ok);
        v0_1.append(v2);
        v0_1.append(", seat=");
        v0_1.append(v3);
        v0_1.append(", device=");
        v0_1.append(v4);
        v0_1.append(", bindToken=");
        v0_1.append(v5);
        v0_1.append(", ver=");
        return ee.j(v0_1, v9_2, ")");
    }
}
