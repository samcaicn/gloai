package com.yunke.home.model.response;
public final class PaterLibraries {
    private final String id;
    private final String name;
    private final java.util.List scene;

    public PaterLibraries(String p2, String p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.scene = p4;
        return;
    }

    public static synthetic com.yunke.home.model.response.PaterLibraries copy$default(com.yunke.home.model.response.PaterLibraries p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.scene;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final java.util.List component3()
    {
        return this.scene;
    }

    public final com.yunke.home.model.response.PaterLibraries copy(String p1, String p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        com.yunke.home.model.response.PaterLibraries v0_2 = new com.yunke.home.model.response.PaterLibraries;
        v0_2(p1, p2, p3);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.PaterLibraries)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.response.PaterLibraries) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.home.model.response.PaterLibraries) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.scene, ((com.yunke.home.model.response.PaterLibraries) p5).scene)) {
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

    public final String getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final java.util.List getScene()
    {
        return this.scene;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_5 = (((this.id.hashCode() * 31) + this.name.hashCode()) * 31);
        int v2_2 = this.scene;
        if (v2_2 != 0) {
            v2_1 = v2_2.hashCode();
        } else {
            v2_1 = 0;
        }
        return (v0_5 + v2_1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.name;
        String v4_3 = this.scene;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("PaterLibraries(id=");
        v2_1.append(v0_0);
        v2_1.append(", name=");
        v2_1.append(v1);
        v2_1.append(", scene=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }
}
