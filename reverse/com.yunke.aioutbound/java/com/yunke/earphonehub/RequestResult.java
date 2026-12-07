package com.yunke.earphonehub;
public final class RequestResult implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.RequestResult$Companion Companion = None;
    private static final int VERSION = 1;
    private final com.yunke.earphonehub.HubAvailability availability;
    private final int code;
    private final String message;
    private final int reason;

    static RequestResult()
    {
        com.yunke.earphonehub.RequestResult.Companion = new com.yunke.earphonehub.RequestResult$Companion(0);
        com.yunke.earphonehub.RequestResult.CREATOR = new com.yunke.earphonehub.RequestResult$Companion$CREATOR$1();
        return;
    }

    public RequestResult(int p1, int p2, String p3, com.yunke.earphonehub.HubAvailability p4)
    {
        p3.getClass();
        p4.getClass();
        this.code = p1;
        this.reason = p2;
        this.message = p3;
        this.availability = p4;
        return;
    }

    public static synthetic com.yunke.earphonehub.RequestResult copy$default(com.yunke.earphonehub.RequestResult p0, int p1, int p2, String p3, com.yunke.earphonehub.HubAvailability p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.code;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.reason;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.message;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.availability;
        }
        return p0.copy(p1, p2, p3, p4);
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
        return this.message;
    }

    public final com.yunke.earphonehub.HubAvailability component4()
    {
        return this.availability;
    }

    public final com.yunke.earphonehub.RequestResult copy(int p1, int p2, String p3, com.yunke.earphonehub.HubAvailability p4)
    {
        p3.getClass();
        p4.getClass();
        this = new com.yunke.earphonehub.RequestResult;
        this(p1, p2, p3, p4);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.RequestResult)) {
                if (this.code == ((com.yunke.earphonehub.RequestResult) p5).code) {
                    if (this.reason == ((com.yunke.earphonehub.RequestResult) p5).reason) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.message, ((com.yunke.earphonehub.RequestResult) p5).message)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.availability, ((com.yunke.earphonehub.RequestResult) p5).availability)) {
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

    public final com.yunke.earphonehub.HubAvailability getAvailability()
    {
        return this.availability;
    }

    public final int getCode()
    {
        return this.code;
    }

    public final String getMessage()
    {
        return this.message;
    }

    public final int getReason()
    {
        return this.reason;
    }

    public int hashCode()
    {
        return (this.availability.hashCode() + ax3.b(s12.c(this.reason, (Integer.hashCode(this.code) * 31), 31), 31, this.message));
    }

    public final boolean isSuccess()
    {
        return com.yunke.earphonehub.ResultCode.INSTANCE.isSuccess(this.code);
    }

    public String toString()
    {
        String v2 = this.message;
        String v6_3 = this.availability;
        StringBuilder v0_1 = ee.o("RequestResult(code=", this.code, this.reason, ", reason=", ", message=");
        v0_1.append(v2);
        v0_1.append(", availability=");
        v0_1.append(v6_3);
        v0_1.append(")");
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(1);
        int v0_1 = p4.dataPosition();
        p4.writeInt(0);
        int v1_1 = p4.dataPosition();
        p4.writeInt(this.code);
        p4.writeInt(this.reason);
        p4.writeString(this.message);
        this.availability.writeToParcel(p4, p5);
        int v3_2 = p4.dataPosition();
        p4.setDataPosition(v0_1);
        p4.writeInt((v3_2 - v1_1));
        p4.setDataPosition(v3_2);
        return;
    }
}
