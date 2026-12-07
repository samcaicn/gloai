package com.yunke.home.model.response;
public final class ScriptCategory implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int id;
    private final String name;
    private final int sort;

    static ScriptCategory()
    {
        com.yunke.home.model.response.ScriptCategory.CREATOR = new com.yunke.home.model.response.ScriptCategory$Creator();
        return;
    }

    public ScriptCategory()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public ScriptCategory(int p2, String p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.sort = p4;
        return;
    }

    public synthetic ScriptCategory(int p2, String p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = 0;
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = 0;
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.response.ScriptCategory copy$default(com.yunke.home.model.response.ScriptCategory p0, int p1, String p2, int p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.sort;
        }
        return p0.copy(p1, p2, p3);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.sort;
    }

    public final com.yunke.home.model.response.ScriptCategory copy(int p1, String p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.model.response.ScriptCategory v0_1 = new com.yunke.home.model.response.ScriptCategory;
        v0_1(p1, p2, p3);
        return v0_1;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.ScriptCategory)) {
                if (this.id == ((com.yunke.home.model.response.ScriptCategory) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.ScriptCategory) p5).name)) {
                        if (this.sort == ((com.yunke.home.model.response.ScriptCategory) p5).sort) {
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

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getSort()
    {
        return this.sort;
    }

    public int hashCode()
    {
        return ((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.sort));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v4_3 = this.sort;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("ScriptCategory(id=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(", sort=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.id);
        p1.writeString(this.name);
        p1.writeInt(this.sort);
        return;
    }
}
