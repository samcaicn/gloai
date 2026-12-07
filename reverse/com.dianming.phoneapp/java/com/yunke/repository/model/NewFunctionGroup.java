package com.yunke.repository.model;
public final class NewFunctionGroup {
    private final String code;
    private final java.util.List funcs;
    private final int id;
    private final String name;

    public NewFunctionGroup()
    {
        this(0, 0, 0, 0, 15, 0);
        return;
    }

    public NewFunctionGroup(int p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "funcs");
        this.id = p2;
        this.code = p3;
        this.name = p4;
        this.funcs = p5;
        return;
    }

    public synthetic NewFunctionGroup(int p2, String p3, String p4, java.util.List p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 1) != 0) {
            p2 = -1;
        }
        if ((p6 & 2) != 0) {
            p3 = "";
        }
        if ((p6 & 4) != 0) {
            p4 = "";
        }
        if ((p6 & 8) != 0) {
            p5 = new java.util.ArrayList();
        }
        this(p2, p3, p4, p5);
        return;
    }

    public static synthetic com.yunke.repository.model.NewFunctionGroup copy$default(com.yunke.repository.model.NewFunctionGroup p0, int p1, String p2, String p3, java.util.List p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.code;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.funcs;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.code;
    }

    public final String component3()
    {
        return this.name;
    }

    public final java.util.List component4()
    {
        return this.funcs;
    }

    public final com.yunke.repository.model.NewFunctionGroup copy(int p2, String p3, String p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "funcs");
        return new com.yunke.repository.model.NewFunctionGroup(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.NewFunctionGroup)) {
                if (this.id == ((com.yunke.repository.model.NewFunctionGroup) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.code, ((com.yunke.repository.model.NewFunctionGroup) p5).code)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.repository.model.NewFunctionGroup) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.funcs, ((com.yunke.repository.model.NewFunctionGroup) p5).funcs)) {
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

    public final String getCode()
    {
        return this.code;
    }

    public final java.util.List getFuncs()
    {
        return this.funcs;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public int hashCode()
    {
        return ((((((Integer.hashCode(this.id) * 31) + this.code.hashCode()) * 31) + this.name.hashCode()) * 31) + this.funcs.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.code;
        String v2 = this.name;
        java.util.List v3 = this.funcs;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("NewFunctionGroup(id=");
        v4_1.append(v0_0);
        v4_1.append(", code=");
        v4_1.append(v1);
        v4_1.append(", name=");
        v4_1.append(v2);
        v4_1.append(", funcs=");
        v4_1.append(v3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
