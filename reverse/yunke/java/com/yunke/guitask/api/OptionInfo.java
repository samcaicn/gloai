package com.yunke.guitask.api;
public final class OptionInfo {
    private final String comment;
    private final int id;
    private final String optionKey;
    private final String optionValue;

    public OptionInfo()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public OptionInfo(int p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "optionKey");
        this.id = p2;
        this.optionKey = p3;
        this.optionValue = p4;
        this.comment = p5;
        return;
    }

    public synthetic OptionInfo(int p2, String p3, String p4, String p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = 0;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.guitask.api.OptionInfo copy$default(com.yunke.guitask.api.OptionInfo p0, int p1, String p2, String p3, String p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.optionKey;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.optionValue;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.comment;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.optionKey;
    }

    public final String component3()
    {
        return this.optionValue;
    }

    public final String component4()
    {
        return this.comment;
    }

    public final com.yunke.guitask.api.OptionInfo copy(int p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "optionKey");
        com.yunke.guitask.api.OptionInfo v0_1 = new com.yunke.guitask.api.OptionInfo;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.guitask.api.OptionInfo)) {
                if (this.id == ((com.yunke.guitask.api.OptionInfo) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.optionKey, ((com.yunke.guitask.api.OptionInfo) p5).optionKey)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.optionValue, ((com.yunke.guitask.api.OptionInfo) p5).optionValue)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.guitask.api.OptionInfo) p5).comment)) {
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

    public final String getComment()
    {
        return this.comment;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getOptionKey()
    {
        return this.optionKey;
    }

    public final String getOptionValue()
    {
        return this.optionValue;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_7 = (((Integer.hashCode(this.id) * 31) + this.optionKey.hashCode()) * 31);
        int v1_3 = this.optionValue;
        int v2 = 0;
        if (v1_3 != 0) {
            v1_0 = v1_3.hashCode();
        } else {
            v1_0 = 0;
        }
        int v0_2 = ((v0_7 + v1_0) * 31);
        String v3_1 = this.comment;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_2 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.optionKey;
        String v2 = this.optionValue;
        String v5_3 = this.comment;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("OptionInfo(id=");
        v3_1.append(v0_0);
        v3_1.append(", optionKey=");
        v3_1.append(v1);
        v3_1.append(", optionValue=");
        v3_1.append(v2);
        v3_1.append(", comment=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
