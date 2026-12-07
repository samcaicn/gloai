package com.yunke.repository.model;
public final class FunctionItem {
    private final String funcId;
    private final int funcSource;
    private final String groupCode;
    private final String icon;
    private final int id;
    private final String name;
    private final int status;

    public FunctionItem()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public FunctionItem(int p2, String p3, String p4, String p5, String p6, int p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "funcId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "groupCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "icon");
        this.id = p2;
        this.funcId = p3;
        this.groupCode = p4;
        this.name = p5;
        this.icon = p6;
        this.status = p7;
        this.funcSource = p8;
        return;
    }

    public synthetic FunctionItem(int p3, String p4, String p5, String p6, String p7, int p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = 0;
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = "";
        }
        if ((p10 & 8) != 0) {
            p6 = "";
        }
        if ((p10 & 16) != 0) {
            p7 = "";
        }
        if ((p10 & 32) != 0) {
            p8 = 0;
        }
        int v10_2;
        if ((p10 & 64) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.repository.model.FunctionItem copy$default(com.yunke.repository.model.FunctionItem p0, int p1, String p2, String p3, String p4, String p5, int p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.funcId;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.groupCode;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.name;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.icon;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.status;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.funcSource;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.funcId;
    }

    public final String component3()
    {
        return this.groupCode;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.icon;
    }

    public final int component6()
    {
        return this.status;
    }

    public final int component7()
    {
        return this.funcSource;
    }

    public final com.yunke.repository.model.FunctionItem copy(int p10, String p11, String p12, String p13, String p14, int p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "funcId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "groupCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "icon");
        return new com.yunke.repository.model.FunctionItem(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.FunctionItem)) {
                if (this.id == ((com.yunke.repository.model.FunctionItem) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.funcId, ((com.yunke.repository.model.FunctionItem) p5).funcId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupCode, ((com.yunke.repository.model.FunctionItem) p5).groupCode)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.FunctionItem) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.icon, ((com.yunke.repository.model.FunctionItem) p5).icon)) {
                                    if (this.status == ((com.yunke.repository.model.FunctionItem) p5).status) {
                                        if (this.funcSource == ((com.yunke.repository.model.FunctionItem) p5).funcSource) {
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

    public final String getFuncId()
    {
        return this.funcId;
    }

    public final int getFuncSource()
    {
        return this.funcSource;
    }

    public final String getGroupCode()
    {
        return this.groupCode;
    }

    public final String getIcon()
    {
        return this.icon;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getStatus()
    {
        return this.status;
    }

    public int hashCode()
    {
        return ((((((((((((Integer.hashCode(this.id) * 31) + this.funcId.hashCode()) * 31) + this.groupCode.hashCode()) * 31) + this.name.hashCode()) * 31) + this.icon.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + Integer.hashCode(this.funcSource));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.funcId;
        String v2 = this.groupCode;
        String v3 = this.name;
        String v4 = this.icon;
        int v5 = this.status;
        int v6 = this.funcSource;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("FunctionItem(id=");
        v7_1.append(v0_0);
        v7_1.append(", funcId=");
        v7_1.append(v1);
        v7_1.append(", groupCode=");
        v7_1.append(v2);
        v7_1.append(", name=");
        v7_1.append(v3);
        v7_1.append(", icon=");
        v7_1.append(v4);
        v7_1.append(", status=");
        v7_1.append(v5);
        v7_1.append(", funcSource=");
        v7_1.append(v6);
        v7_1.append(")");
        return v7_1.toString();
    }
}
