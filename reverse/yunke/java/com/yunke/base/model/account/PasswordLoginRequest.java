package com.yunke.base.model.account;
public final class PasswordLoginRequest {
    private final String device;
    private final String password;
    private final String phone;
    private final String version;

    public PasswordLoginRequest(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "password");
        this.phone = p2;
        this.password = p3;
        this.device = p4;
        this.version = p5;
        return;
    }

    public synthetic PasswordLoginRequest(String p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.base.model.account.PasswordLoginRequest copy$default(com.yunke.base.model.account.PasswordLoginRequest p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.password;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.device;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.version;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final String component2()
    {
        return this.password;
    }

    public final String component3()
    {
        return this.device;
    }

    public final String component4()
    {
        return this.version;
    }

    public final com.yunke.base.model.account.PasswordLoginRequest copy(String p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "password");
        com.yunke.base.model.account.PasswordLoginRequest v0_2 = new com.yunke.base.model.account.PasswordLoginRequest;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.PasswordLoginRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.base.model.account.PasswordLoginRequest) p5).phone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.password, ((com.yunke.base.model.account.PasswordLoginRequest) p5).password)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.device, ((com.yunke.base.model.account.PasswordLoginRequest) p5).device)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.base.model.account.PasswordLoginRequest) p5).version)) {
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

    public final String getDevice()
    {
        return this.device;
    }

    public final String getPassword()
    {
        return this.password;
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((this.phone.hashCode() * 31) + this.password.hashCode()) * 31);
        int v1_3 = this.device;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_7 + v1_0) * 31);
        String v3_1 = this.version;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.phone;
        String v1 = this.password;
        String v2 = this.device;
        String v5_3 = this.version;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PasswordLoginRequest(phone=");
        v3_1.append(v0_0);
        v3_1.append(", password=");
        v3_1.append(v1);
        v3_1.append(", device=");
        v3_1.append(v2);
        v3_1.append(", version=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
