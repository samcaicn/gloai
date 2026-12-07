package com.yunke.earphonehub;
public final class SessionResult implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.SessionResult$Companion Companion = None;
    private static final int VERSION = 1;
    private final int code;
    private final java.util.List grantedScopes;
    private final int reason;
    private final int serverApiVersion;
    private final String token;

    static SessionResult()
    {
        com.yunke.earphonehub.SessionResult.Companion = new com.yunke.earphonehub.SessionResult$Companion(0);
        com.yunke.earphonehub.SessionResult.CREATOR = new com.yunke.earphonehub.SessionResult$Companion$CREATOR$1();
        return;
    }

    public SessionResult(int p1, int p2, String p3, java.util.List p4, int p5)
    {
        p4.getClass();
        this.code = p1;
        this.reason = p2;
        this.token = p3;
        this.grantedScopes = p4;
        this.serverApiVersion = p5;
        return;
    }

    public static synthetic com.yunke.earphonehub.SessionResult copy$default(com.yunke.earphonehub.SessionResult p0, int p1, int p2, String p3, java.util.List p4, int p5, int p6, Object p7)
    {
        if ((p6 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p6 & 2) != 0) {
            p2 = p0.reason;
        }
        if ((p6 & 4) != 0) {
            p3 = p0.token;
        }
        if ((p6 & 8) != 0) {
            p4 = p0.grantedScopes;
        }
        if ((p6 & 16) != 0) {
            p5 = p0.serverApiVersion;
        }
        return p0.copy(p1, p2, p3, p4, p5);
    }

    public final int component1()
    {
        return this.code;
    }

    public final int component2()
    {
        return this.reason;
    }

    public final String component3()
    {
        return this.token;
    }

    public final java.util.List component4()
    {
        return this.grantedScopes;
    }

    public final int component5()
    {
        return this.serverApiVersion;
    }

    public final com.yunke.earphonehub.SessionResult copy(int p1, int p2, String p3, java.util.List p4, int p5)
    {
        p4.getClass();
        return new com.yunke.earphonehub.SessionResult(p1, p2, p3, p4, p5);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.SessionResult)) {
                if (this.code == ((com.yunke.earphonehub.SessionResult) p5).code) {
                    if (this.reason == ((com.yunke.earphonehub.SessionResult) p5).reason) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.token, ((com.yunke.earphonehub.SessionResult) p5).token)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.grantedScopes, ((com.yunke.earphonehub.SessionResult) p5).grantedScopes)) {
                                if (this.serverApiVersion == ((com.yunke.earphonehub.SessionResult) p5).serverApiVersion) {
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

    public final int getCode()
    {
        return this.code;
    }

    public final java.util.List getGrantedScopes()
    {
        return this.grantedScopes;
    }

    public final int getReason()
    {
        return this.reason;
    }

    public final int getServerApiVersion()
    {
        return this.serverApiVersion;
    }

    public final String getToken()
    {
        return this.token;
    }

    public int hashCode()
    {
        java.util.List v2_0;
        int v0_6 = s12.c(this.reason, (Integer.hashCode(this.code) * 31), 31);
        java.util.List v2_3 = this.token;
        if (v2_3 != null) {
            v2_0 = v2_3.hashCode();
        } else {
            v2_0 = 0;
        }
        return (Integer.hashCode(this.serverApiVersion) + ax3.d(this.grantedScopes, ((v0_6 + v2_0) * 31), 31));
    }

    public final boolean isSuccess()
    {
        if ((this.code != 0) || (this.token == null)) {
            return 0;
        } else {
            return 1;
        }
    }

    public String toString()
    {
        String v2 = this.token;
        java.util.List v3 = this.grantedScopes;
        String v7_2 = this.serverApiVersion;
        StringBuilder v0_1 = ee.o("SessionResult(code=", this.code, this.reason, ", reason=", ", token=");
        v0_1.append(v2);
        v0_1.append(", grantedScopes=");
        v0_1.append(v3);
        v0_1.append(", serverApiVersion=");
        return ee.j(v0_1, v7_2, ")");
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        p3.getClass();
        p3.writeInt(1);
        int v4_2 = p3.dataPosition();
        p3.writeInt(0);
        int v0_1 = p3.dataPosition();
        p3.writeInt(this.code);
        p3.writeInt(this.reason);
        p3.writeString(this.token);
        p3.writeStringList(this.grantedScopes);
        p3.writeInt(this.serverApiVersion);
        int v2_2 = p3.dataPosition();
        p3.setDataPosition(v4_2);
        p3.writeInt((v2_2 - v0_1));
        p3.setDataPosition(v2_2);
        return;
    }
}
