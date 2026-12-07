package com.yunke.repository.model;
public final class SZYGTWOKEYModel {
    private String expires_at;
    private String key;

    public SZYGTWOKEYModel()
    {
        this(0, 0, 3, 0);
        return;
    }

    public SZYGTWOKEYModel(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "expires_at");
        this.key = p2;
        this.expires_at = p3;
        return;
    }

    public synthetic SZYGTWOKEYModel(String p2, String p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = "";
        }
        if ((p4 & 2) != 0) {
            p3 = "";
        }
        this(p2, p3);
        return;
    }

    public static synthetic com.yunke.repository.model.SZYGTWOKEYModel copy$default(com.yunke.repository.model.SZYGTWOKEYModel p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.expires_at;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.expires_at;
    }

    public final com.yunke.repository.model.SZYGTWOKEYModel copy(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "expires_at");
        return new com.yunke.repository.model.SZYGTWOKEYModel(p2, p3);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.SZYGTWOKEYModel)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.repository.model.SZYGTWOKEYModel) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.expires_at, ((com.yunke.repository.model.SZYGTWOKEYModel) p5).expires_at)) {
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

    public final String getExpires_at()
    {
        return this.expires_at;
    }

    public final String getKey()
    {
        return this.key;
    }

    public int hashCode()
    {
        return ((this.key.hashCode() * 31) + this.expires_at.hashCode());
    }

    public final void setExpires_at(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.expires_at = p2;
        return;
    }

    public final void setKey(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.key = p2;
        return;
    }

    public String toString()
    {
        String v0_0 = this.key;
        String v1 = this.expires_at;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("SZYGTWOKEYModel(key=");
        v2_1.append(v0_0);
        v2_1.append(", expires_at=");
        v2_1.append(v1);
        v2_1.append(")");
        return v2_1.toString();
    }
}
