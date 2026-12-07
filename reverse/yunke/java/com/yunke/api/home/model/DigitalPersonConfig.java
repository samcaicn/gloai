package com.yunke.api.home.model;
public final class DigitalPersonConfig implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String uk;

    static DigitalPersonConfig()
    {
        com.yunke.api.home.model.DigitalPersonConfig.CREATOR = new com.yunke.api.home.model.DigitalPersonConfig$Creator();
        return;
    }

    public DigitalPersonConfig(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "uk");
        this.uk = p2;
        return;
    }

    public static synthetic com.yunke.api.home.model.DigitalPersonConfig copy$default(com.yunke.api.home.model.DigitalPersonConfig p0, String p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.uk;
        }
        return p0.copy(p1);
    }

    public final String component1()
    {
        return this.uk;
    }

    public final com.yunke.api.home.model.DigitalPersonConfig copy(String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "uk");
        com.yunke.api.home.model.DigitalPersonConfig v0_1 = new com.yunke.api.home.model.DigitalPersonConfig;
        v0_1(p1);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.api.home.model.DigitalPersonConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.uk, ((com.yunke.api.home.model.DigitalPersonConfig) p4).uk)) {
                    return 1;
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

    public final String getUk()
    {
        return this.uk;
    }

    public int hashCode()
    {
        return this.uk.hashCode();
    }

    public final boolean isValid()
    {
        return (kotlin.text.StringsKt__StringsKt.W(this.uk) ^ 1);
    }

    public String toString()
    {
        String v2_1 = this.uk;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("DigitalPersonConfig(uk=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.uk);
        return;
    }
}
