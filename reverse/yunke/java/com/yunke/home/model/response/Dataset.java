package com.yunke.home.model.response;
public final class Dataset implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String created_at;
    private final String description;
    private final String id;
    private final String name;
    private final String source;
    private final String updated_at;

    static Dataset()
    {
        com.yunke.home.model.response.Dataset.CREATOR = new com.yunke.home.model.response.Dataset$Creator();
        return;
    }

    public Dataset(String p2, String p3, String p4, String p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "created_at");
        this.id = p2;
        this.name = p3;
        this.description = p4;
        this.source = p5;
        this.updated_at = p6;
        this.created_at = p7;
        return;
    }

    public static synthetic com.yunke.home.model.response.Dataset copy$default(com.yunke.home.model.response.Dataset p0, String p1, String p2, String p3, String p4, String p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.description;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.source;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.updated_at;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.created_at;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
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
        return this.description;
    }

    public final String component4()
    {
        return this.source;
    }

    public final String component5()
    {
        return this.updated_at;
    }

    public final String component6()
    {
        return this.created_at;
    }

    public final com.yunke.home.model.response.Dataset copy(String p8, String p9, String p10, String p11, String p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "source");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "updated_at");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "created_at");
        return new com.yunke.home.model.response.Dataset(p8, p9, p10, p11, p12, p13);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.Dataset)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.Dataset) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.Dataset) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.response.Dataset) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.home.model.response.Dataset) p5).source)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.updated_at, ((com.yunke.home.model.response.Dataset) p5).updated_at)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.created_at, ((com.yunke.home.model.response.Dataset) p5).created_at)) {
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

    public final String getCreated_at()
    {
        return this.created_at;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final String getUpdated_at()
    {
        return this.updated_at;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_11 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        int v1_7 = this.description;
        if (v1_7 != 0) {
            v1_0 = v1_7.hashCode();
        } else {
            v1_0 = 0;
        }
        return (((((((v0_11 + v1_0) * 31) + this.source.hashCode()) * 31) + this.updated_at.hashCode()) * 31) + this.created_at.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v2 = this.description;
        String v3 = this.source;
        String v4 = this.updated_at;
        String v7_3 = this.created_at;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("Dataset(id=");
        v5_1.append(v0_0);
        v5_1.append(", name=");
        v5_1.append(v1);
        v5_1.append(", description=");
        v5_1.append(v2);
        v5_1.append(", source=");
        v5_1.append(v3);
        v5_1.append(", updated_at=");
        v5_1.append(v4);
        v5_1.append(", created_at=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.id);
        p1.writeString(this.name);
        p1.writeString(this.description);
        p1.writeString(this.source);
        p1.writeString(this.updated_at);
        p1.writeString(this.created_at);
        return;
    }
}
