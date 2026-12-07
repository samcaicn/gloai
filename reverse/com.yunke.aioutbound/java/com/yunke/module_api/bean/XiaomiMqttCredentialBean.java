package com.yunke.module_api.bean;
public final class XiaomiMqttCredentialBean implements java.io.Serializable {
    private final String clientId;
    private final String endpoint;
    private final String expirationTime;
    private final String password;
    private final String topic;
    private final String userName;

    public XiaomiMqttCredentialBean()
    {
        this(0, 0, 0, 0, 0, 0, 63, 0);
        return;
    }

    public XiaomiMqttCredentialBean(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        this.endpoint = p1;
        this.clientId = p2;
        this.userName = p3;
        this.password = p4;
        this.topic = p5;
        this.expirationTime = p6;
        return;
    }

    public synthetic XiaomiMqttCredentialBean(String p2, String p3, String p4, String p5, String p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 2) != 0) {
            p3 = 0;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public static synthetic com.yunke.module_api.bean.XiaomiMqttCredentialBean copy$default(com.yunke.module_api.bean.XiaomiMqttCredentialBean p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.endpoint;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.clientId;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.userName;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.password;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.topic;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.expirationTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.endpoint;
    }

    public final String component2()
    {
        return this.clientId;
    }

    public final String component3()
    {
        return this.userName;
    }

    public final String component4()
    {
        return this.password;
    }

    public final String component5()
    {
        return this.topic;
    }

    public final String component6()
    {
        return this.expirationTime;
    }

    public final com.yunke.module_api.bean.XiaomiMqttCredentialBean copy(String p1, String p2, String p3, String p4, String p5, String p6)
    {
        return new com.yunke.module_api.bean.XiaomiMqttCredentialBean(p1, p2, p3, p4, p5, p6);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.XiaomiMqttCredentialBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.endpoint, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).endpoint)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.clientId, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).clientId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.userName, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).userName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.password, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).password)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.topic, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).topic)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expirationTime, ((com.yunke.module_api.bean.XiaomiMqttCredentialBean) p5).expirationTime)) {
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
            return 1;
        }
    }

    public final String getClientId()
    {
        return this.clientId;
    }

    public final String getEndpoint()
    {
        return this.endpoint;
    }

    public final String getExpirationTime()
    {
        return this.expirationTime;
    }

    public final String getPassword()
    {
        return this.password;
    }

    public final String getTopic()
    {
        return this.topic;
    }

    public final String getUserName()
    {
        return this.userName;
    }

    public int hashCode()
    {
        int v0_10;
        int v0_0 = this.endpoint;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_10 = v0_0.hashCode();
        } else {
            v0_10 = 0;
        }
        int v2_0;
        int v0_11 = (v0_10 * 31);
        int v2_7 = this.clientId;
        if (v2_7 != 0) {
            v2_0 = v2_7.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_11 + v2_0) * 31);
        int v2_1 = this.userName;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.password;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.topic;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v0_8 = ((v0_6 + v2_6) * 31);
        String v3_1 = this.expirationTime;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_8 + v1);
    }

    public String toString()
    {
        String v2_1 = this.userName;
        String v3 = this.password;
        String v4 = this.topic;
        String v8_2 = this.expirationTime;
        StringBuilder v0_1 = qq0.m("XiaomiMqttCredentialBean(endpoint=", this.endpoint, ", clientId=", this.clientId, ", userName=");
        qq0.x(v0_1, v2_1, ", password=", v3, ", topic=");
        return s12.l(v0_1, v4, ", expirationTime=", v8_2, ")");
    }
}
