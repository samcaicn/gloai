package com.yunke.repository.model;
public final class FunctionGroup {
    private final java.util.List functions;
    private final String moduleId;
    private final String moduleName;

    public FunctionGroup()
    {
        this(0, 0, 0, 7, 0);
        return;
    }

    public FunctionGroup(String p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "moduleName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "moduleId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "functions");
        this.moduleName = p2;
        this.moduleId = p3;
        this.functions = p4;
        return;
    }

    public synthetic FunctionGroup(String p2, String p3, java.util.List p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p2 = "";
        }
        if ((p5 & 2) != 0) {
            p3 = "";
        }
        if ((p5 & 4) != 0) {
            p4 = new java.util.ArrayList();
        }
        this(p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.repository.model.FunctionGroup copy$default(com.yunke.repository.model.FunctionGroup p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.moduleName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.moduleId;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.functions;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.moduleName;
    }

    public final String component2()
    {
        return this.moduleId;
    }

    public final java.util.List component3()
    {
        return this.functions;
    }

    public final com.yunke.repository.model.FunctionGroup copy(String p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "moduleName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "moduleId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "functions");
        return new com.yunke.repository.model.FunctionGroup(p2, p3, p4);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.repository.model.FunctionGroup)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.moduleName, ((com.yunke.repository.model.FunctionGroup) p5).moduleName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.moduleId, ((com.yunke.repository.model.FunctionGroup) p5).moduleId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.functions, ((com.yunke.repository.model.FunctionGroup) p5).functions)) {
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

    public final java.util.List getFunctions()
    {
        return this.functions;
    }

    public final String getModuleId()
    {
        return this.moduleId;
    }

    public final String getModuleName()
    {
        return this.moduleName;
    }

    public int hashCode()
    {
        return ((((this.moduleName.hashCode() * 31) + this.moduleId.hashCode()) * 31) + this.functions.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.moduleName;
        String v1 = this.moduleId;
        java.util.List v2 = this.functions;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("FunctionGroup(moduleName=");
        v3_1.append(v0_0);
        v3_1.append(", moduleId=");
        v3_1.append(v1);
        v3_1.append(", functions=");
        v3_1.append(v2);
        v3_1.append(")");
        return v3_1.toString();
    }
}
