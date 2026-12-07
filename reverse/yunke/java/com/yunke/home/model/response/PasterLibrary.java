package com.yunke.home.model.response;
public final class PasterLibrary implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String createTime;
    private final String id;
    private final String imageUrl;
    private String name;

    static PasterLibrary()
    {
        com.yunke.home.model.response.PasterLibrary.CREATOR = new com.yunke.home.model.response.PasterLibrary$Creator();
        return;
    }

    public PasterLibrary(String p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "imageUrl");
        this.id = p2;
        this.name = p3;
        this.imageUrl = p4;
        this.createTime = p5;
        return;
    }

    public static synthetic com.yunke.home.model.response.PasterLibrary copy$default(com.yunke.home.model.response.PasterLibrary p0, String p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.imageUrl;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.createTime;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.imageUrl;
    }

    public final String component4()
    {
        return this.createTime;
    }

    public final com.yunke.home.model.response.PasterLibrary copy(String p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "imageUrl");
        com.yunke.home.model.response.PasterLibrary v0_3 = new com.yunke.home.model.response.PasterLibrary;
        v0_3(p1, p2, p3, p4);
        return v0_3;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.PasterLibrary)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.PasterLibrary) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.PasterLibrary) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.imageUrl, ((com.yunke.home.model.response.PasterLibrary) p5).imageUrl)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.home.model.response.PasterLibrary) p5).createTime)) {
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

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getImageUrl()
    {
        return this.imageUrl;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        int v2_2;
        int v0_2 = (((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.imageUrl.hashCode()) * 31);
        int v2_1 = this.createTime;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        return (v0_2 + v2_2);
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.imageUrl;
        String v5_3 = this.createTime;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("PasterLibrary(id=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", imageUrl=");
        v3_1.append(v2);
        v3_1.append(", createTime=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.id);
        p1.writeString(this.name);
        p1.writeString(this.imageUrl);
        p1.writeString(this.createTime);
        return;
    }
}
