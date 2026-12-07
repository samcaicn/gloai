package com.yunke.home.model.response;
public final class Chunk implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String content;
    private final String id;

    static Chunk()
    {
        com.yunke.home.model.response.Chunk.CREATOR = new com.yunke.home.model.response.Chunk$Creator();
        return;
    }

    public Chunk(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "content");
        this.id = p2;
        this.content = p3;
        return;
    }

    public static synthetic com.yunke.home.model.response.Chunk copy$default(com.yunke.home.model.response.Chunk p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.content;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.content;
    }

    public final com.yunke.home.model.response.Chunk copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "content");
        com.yunke.home.model.response.Chunk v0_2 = new com.yunke.home.model.response.Chunk;
        v0_2(p1, p2);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.Chunk)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.Chunk) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.response.Chunk) p5).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getId()
    {
        return this.id;
    }

    public int hashCode()
    {
        return ((this.id.hashCode() * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v3_1 = this.content;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("Chunk(id=");
        v1_1.append(v0_0);
        v1_1.append(", content=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.id);
        p1.writeString(this.content);
        return;
    }
}
