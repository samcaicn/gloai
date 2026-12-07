package com.yunke.module_api.bean;
public final class SipRegisterConfigBean implements java.io.Serializable {
    private final String callbackNumber;
    private final String companyCode;
    private final Long createTime;
    private final Long id;
    private final String proxy;
    private final Integer sipEnabled;
    private final String sipPassword;
    private final String sipServerHost;
    private final Integer sipServerPort;
    private final String sipUsername;
    private final String transportProtocol;
    private final Long updateTime;
    private final String userId;

    public SipRegisterConfigBean()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 8191, 0);
        return;
    }

    public SipRegisterConfigBean(Long p1, String p2, String p3, Integer p4, String p5, String p6, String p7, String p8, String p9, Integer p10, String p11, Long p12, Long p13)
    {
        this.id = p1;
        this.companyCode = p2;
        this.userId = p3;
        this.sipEnabled = p4;
        this.sipUsername = p5;
        this.sipPassword = p6;
        this.sipServerHost = p7;
        this.proxy = p8;
        this.callbackNumber = p9;
        this.sipServerPort = p10;
        this.transportProtocol = p11;
        this.createTime = p12;
        this.updateTime = p13;
        return;
    }

    public synthetic SipRegisterConfigBean(Long p14, String p15, String p16, Integer p17, String p18, String p19, String p20, String p21, String p22, Integer p23, String p24, Long p25, Long p26, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        if ((p27 & 1) != 0) {
            p14 = 0;
        }
        String v1_2;
        if ((p27 & 2) == 0) {
            v1_2 = p15;
        } else {
            v1_2 = 0;
        }
        String v3_0;
        if ((p27 & 4) == 0) {
            v3_0 = p16;
        } else {
            v3_0 = 0;
        }
        Integer v4_1;
        if ((p27 & 8) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = 0;
        }
        String v5_1;
        if ((p27 & 16) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = 0;
        }
        String v6_1;
        if ((p27 & 32) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = 0;
        }
        String v7_1;
        if ((p27 & 64) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = 0;
        }
        String v8_1;
        if ((p27 & 128) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = 0;
        }
        String v9_1;
        if ((p27 & 256) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = 0;
        }
        Integer v10_1;
        if ((p27 & 512) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = 0;
        }
        String v11_1;
        if ((p27 & 1024) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = 0;
        }
        Long v12_1;
        if ((p27 & 2048) == 0) {
            v12_1 = p25;
        } else {
            v12_1 = 0;
        }
        Long v27_1;
        if ((p27 & 4096) == 0) {
            v27_1 = p26;
        } else {
            v27_1 = 0;
        }
        this(p14, v1_2, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v27_1);
        return;
    }

    public static synthetic com.yunke.module_api.bean.SipRegisterConfigBean copy$default(com.yunke.module_api.bean.SipRegisterConfigBean p12, Long p13, String p14, String p15, Integer p16, String p17, String p18, String p19, String p20, String p21, Integer p22, String p23, Long p24, Long p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.id;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.companyCode;
        }
        String v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.userId;
        }
        Integer v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.sipEnabled;
        }
        String v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.sipUsername;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.sipPassword;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.sipServerHost;
        }
        String v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.proxy;
        }
        String v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.callbackNumber;
        }
        Integer v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.sipServerPort;
        }
        String v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.transportProtocol;
        }
        Long v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.createTime;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.updateTime;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final Long component1()
    {
        return this.id;
    }

    public final Integer component10()
    {
        return this.sipServerPort;
    }

    public final String component11()
    {
        return this.transportProtocol;
    }

    public final Long component12()
    {
        return this.createTime;
    }

    public final Long component13()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.userId;
    }

    public final Integer component4()
    {
        return this.sipEnabled;
    }

    public final String component5()
    {
        return this.sipUsername;
    }

    public final String component6()
    {
        return this.sipPassword;
    }

    public final String component7()
    {
        return this.sipServerHost;
    }

    public final String component8()
    {
        return this.proxy;
    }

    public final String component9()
    {
        return this.callbackNumber;
    }

    public final com.yunke.module_api.bean.SipRegisterConfigBean copy(Long p1, String p2, String p3, Integer p4, String p5, String p6, String p7, String p8, String p9, Integer p10, String p11, Long p12, Long p13)
    {
        return new com.yunke.module_api.bean.SipRegisterConfigBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.SipRegisterConfigBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userId, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).userId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipEnabled, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).sipEnabled)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipUsername, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).sipUsername)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipPassword, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).sipPassword)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipServerHost, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).sipServerHost)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.proxy, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).proxy)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callbackNumber, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).callbackNumber)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.sipServerPort, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).sipServerPort)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.transportProtocol, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).transportProtocol)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).createTime)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.module_api.bean.SipRegisterConfigBean) p5).updateTime)) {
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

    public final String getCallbackNumber()
    {
        return this.callbackNumber;
    }

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final Long getCreateTime()
    {
        return this.createTime;
    }

    public final Long getId()
    {
        return this.id;
    }

    public final String getProxy()
    {
        return this.proxy;
    }

    public final Integer getSipEnabled()
    {
        return this.sipEnabled;
    }

    public final String getSipPassword()
    {
        return this.sipPassword;
    }

    public final String getSipServerHost()
    {
        return this.sipServerHost;
    }

    public final Integer getSipServerPort()
    {
        return this.sipServerPort;
    }

    public final String getSipUsername()
    {
        return this.sipUsername;
    }

    public final String getTransportProtocol()
    {
        return this.transportProtocol;
    }

    public final Long getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getUserId()
    {
        return this.userId;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.companyCode;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.userId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.sipEnabled;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.sipUsername;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.sipPassword;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.sipServerHost;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.proxy;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.callbackNumber;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.sipServerPort;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_18 = this.transportProtocol;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_22 = ((v0_20 + v2_19) * 31);
        int v2_20 = this.createTime;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v0_24 = ((v0_22 + v2_21) * 31);
        Long v3_1 = this.updateTime;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_24 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1_0 = this.companyCode;
        String v2 = this.userId;
        Integer v3 = this.sipEnabled;
        String v4 = this.sipUsername;
        String v5 = this.sipPassword;
        String v6 = this.sipServerHost;
        String v7 = this.proxy;
        String v8 = this.callbackNumber;
        Integer v9 = this.sipServerPort;
        String v10 = this.transportProtocol;
        Long v11 = this.createTime;
        String v14_1 = this.updateTime;
        StringBuilder v12_1 = new StringBuilder("SipRegisterConfigBean(id=");
        v12_1.append(v0_0);
        v12_1.append(", companyCode=");
        v12_1.append(v1_0);
        v12_1.append(", userId=");
        qq0.w(v12_1, v2, ", sipEnabled=", v3, ", sipUsername=");
        qq0.x(v12_1, v4, ", sipPassword=", v5, ", sipServerHost=");
        qq0.x(v12_1, v6, ", proxy=", v7, ", callbackNumber=");
        qq0.w(v12_1, v8, ", sipServerPort=", v9, ", transportProtocol=");
        v12_1.append(v10);
        v12_1.append(", createTime=");
        v12_1.append(v11);
        v12_1.append(", updateTime=");
        v12_1.append(v14_1);
        v12_1.append(")");
        return v12_1.toString();
    }
}
