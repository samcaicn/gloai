package com.yunke.live.model.info;
public final class OptionInfo {
    private final String comment;
    private final int id;
    private final String optionKey;
    private final String optionValue;

    public OptionInfo(int p2, String p3, String p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "optionKey");
        this.id = p2;
        this.optionKey = p3;
        this.optionValue = p4;
        this.comment = p5;
        return;
    }

    public static synthetic com.yunke.live.model.info.OptionInfo copy$default(com.yunke.live.model.info.OptionInfo p0, int p1, String p2, String p3, String p4, int p5, Object p6)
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

    public final com.yunke.live.model.info.OptionInfo copy(int p1, String p2, String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "optionKey");
        com.yunke.live.model.info.OptionInfo v0_1 = new com.yunke.live.model.info.OptionInfo;
        v0_1(p1, p2, p3, p4);
        return v0_1;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.live.model.info.OptionInfo)) {
                if (this.id == ((com.yunke.live.model.info.OptionInfo) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.optionKey, ((com.yunke.live.model.info.OptionInfo) p5).optionKey)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.optionValue, ((com.yunke.live.model.info.OptionInfo) p5).optionValue)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.comment, ((com.yunke.live.model.info.OptionInfo) p5).comment)) {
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
        int v2_0;
        int v0_6 = b.a.a((Integer.hashCode(this.id) * 31), this.optionKey, 31);
        int v2_2 = this.optionValue;
        int v3 = 0;
        if (v2_2 != 0) {
            v2_0 = v2_2.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_6 + v2_0) * 31);
        String v4_1 = this.comment;
        if (v4_1 != null) {
            v3 = v4_1.hashCode();
        }
        return (v0_2 + v3);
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
