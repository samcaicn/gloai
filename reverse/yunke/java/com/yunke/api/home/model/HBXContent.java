package com.yunke.api.home.model;
public final class HBXContent implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String kind;
    private final String room_id;
    private final Integer script_id;

    static HBXContent()
    {
        com.yunke.api.home.model.HBXContent.CREATOR = new com.yunke.api.home.model.HBXContent$Creator();
        return;
    }

    public HBXContent(String p1, Integer p2, String p3)
    {
        this.room_id = p1;
        this.script_id = p2;
        this.kind = p3;
        return;
    }

    public static synthetic com.yunke.api.home.model.HBXContent copy$default(com.yunke.api.home.model.HBXContent p0, String p1, Integer p2, String p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.room_id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.script_id;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.kind;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.room_id;
    }

    public final Integer component2()
    {
        return this.script_id;
    }

    public final String component3()
    {
        return this.kind;
    }

    public final com.yunke.api.home.model.HBXContent copy(String p1, Integer p2, String p3)
    {
        this = new com.yunke.api.home.model.HBXContent;
        this(p1, p2, p3);
        return this;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.HBXContent)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.room_id, ((com.yunke.api.home.model.HBXContent) p5).room_id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.script_id, ((com.yunke.api.home.model.HBXContent) p5).script_id)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.kind, ((com.yunke.api.home.model.HBXContent) p5).kind)) {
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
            return 1;
        }
    }

    public final String getKind()
    {
        return this.kind;
    }

    public final String getRoom_id()
    {
        return this.room_id;
    }

    public final Integer getScript_id()
    {
        return this.script_id;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.room_id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.script_id;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        String v3_1 = this.kind;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        String v0_0 = this.room_id;
        Integer v1 = this.script_id;
        String v4_3 = this.kind;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("HBXContent(room_id=");
        v2_1.append(v0_0);
        v2_1.append(", script_id=");
        v2_1.append(v1);
        v2_1.append(", kind=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        int v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeString(this.room_id);
        int v3_3 = this.script_id;
        if (v3_3 != 0) {
            p2.writeInt(1);
            v3_1 = v3_3.intValue();
        } else {
            v3_1 = 0;
        }
        p2.writeInt(v3_1);
        p2.writeString(this.kind);
        return;
    }
}
