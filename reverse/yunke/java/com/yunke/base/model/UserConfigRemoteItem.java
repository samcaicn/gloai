package com.yunke.base.model;
public final class UserConfigRemoteItem {
    private final String defaultValue;
    private final String groupName;
    private final String key;
    private final String label;
    private final String source;
    private final String value;
    private final Integer valueType;

    public UserConfigRemoteItem(String p2, String p3, Integer p4, String p5, String p6, String p7, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "key");
        this.key = p2;
        this.value = p3;
        this.valueType = p4;
        this.source = p5;
        this.label = p6;
        this.groupName = p7;
        this.defaultValue = p8;
        return;
    }

    public synthetic UserConfigRemoteItem(String p2, String p3, Integer p4, String p5, String p6, String p7, String p8, int p9, kotlin.jvm.internal.DefaultConstructorMarker p10)
    {
        if ((p9 & 4) != 0) {
            p4 = 0;
        }
        if ((p9 & 8) != 0) {
            p5 = 0;
        }
        if ((p9 & 16) != 0) {
            p6 = 0;
        }
        if ((p9 & 32) != 0) {
            p7 = 0;
        }
        if ((p9 & 64) != 0) {
            p8 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8);
        return;
    }

    public static synthetic com.yunke.base.model.UserConfigRemoteItem copy$default(com.yunke.base.model.UserConfigRemoteItem p0, String p1, String p2, Integer p3, String p4, String p5, String p6, String p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.key;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.value;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.valueType;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.source;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.label;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.groupName;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.defaultValue;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.key;
    }

    public final String component2()
    {
        return this.value;
    }

    public final Integer component3()
    {
        return this.valueType;
    }

    public final String component4()
    {
        return this.source;
    }

    public final String component5()
    {
        return this.label;
    }

    public final String component6()
    {
        return this.groupName;
    }

    public final String component7()
    {
        return this.defaultValue;
    }

    public final com.yunke.base.model.UserConfigRemoteItem copy(String p9, String p10, Integer p11, String p12, String p13, String p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "key");
        return new com.yunke.base.model.UserConfigRemoteItem(p9, p10, p11, p12, p13, p14, p15);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.UserConfigRemoteItem)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.key, ((com.yunke.base.model.UserConfigRemoteItem) p5).key)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.base.model.UserConfigRemoteItem) p5).value)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.valueType, ((com.yunke.base.model.UserConfigRemoteItem) p5).valueType)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.base.model.UserConfigRemoteItem) p5).source)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.base.model.UserConfigRemoteItem) p5).label)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupName, ((com.yunke.base.model.UserConfigRemoteItem) p5).groupName)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.defaultValue, ((com.yunke.base.model.UserConfigRemoteItem) p5).defaultValue)) {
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
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final String getDefaultValue()
    {
        return this.defaultValue;
    }

    public final String getGroupName()
    {
        return this.groupName;
    }

    public final String getKey()
    {
        return this.key;
    }

    public final String getLabel()
    {
        return this.label;
    }

    public final String getSource()
    {
        return this.source;
    }

    public final String getValue()
    {
        return this.value;
    }

    public final Integer getValueType()
    {
        return this.valueType;
    }

    public int hashCode()
    {
        int v1_9;
        int v0_8 = (this.key.hashCode() * 31);
        int v1_8 = this.value;
        int v2 = 0;
        if (v1_8 != 0) {
            v1_9 = v1_8.hashCode();
        } else {
            v1_9 = 0;
        }
        int v1_1;
        int v0_2 = ((v0_8 + v1_9) * 31);
        int v1_0 = this.valueType;
        if (v1_0 != 0) {
            v1_1 = v1_0.hashCode();
        } else {
            v1_1 = 0;
        }
        int v1_3;
        int v0_4 = ((v0_2 + v1_1) * 31);
        int v1_2 = this.source;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.label;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.groupName;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v0_12 = ((v0_10 + v1_7) * 31);
        String v3_1 = this.defaultValue;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_12 + v2);
    }

    public String toString()
    {
        String v0_0 = this.key;
        String v1 = this.value;
        Integer v2 = this.valueType;
        String v3 = this.source;
        String v4 = this.label;
        String v5 = this.groupName;
        String v8_3 = this.defaultValue;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("UserConfigRemoteItem(key=");
        v6_1.append(v0_0);
        v6_1.append(", value=");
        v6_1.append(v1);
        v6_1.append(", valueType=");
        v6_1.append(v2);
        v6_1.append(", source=");
        v6_1.append(v3);
        v6_1.append(", label=");
        v6_1.append(v4);
        v6_1.append(", groupName=");
        v6_1.append(v5);
        v6_1.append(", defaultValue=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }
}
