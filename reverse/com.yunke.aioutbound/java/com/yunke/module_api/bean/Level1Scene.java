package com.yunke.module_api.bean;
public final class Level1Scene implements java.io.Serializable {
    private final String level1ScenesId;
    private final String level1ScenesName;
    private final java.util.List level2Scenes;

    public Level1Scene(String p1, String p2, java.util.List p3)
    {
        this.level1ScenesId = p1;
        this.level1ScenesName = p2;
        this.level2Scenes = p3;
        return;
    }

    public static synthetic com.yunke.module_api.bean.Level1Scene copy$default(com.yunke.module_api.bean.Level1Scene p0, String p1, String p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.level1ScenesId;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.level1ScenesName;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.level2Scenes;
        }
        return p0.copy(p1, p2, p3);
    }

    public final String component1()
    {
        return this.level1ScenesId;
    }

    public final String component2()
    {
        return this.level1ScenesName;
    }

    public final java.util.List component3()
    {
        return this.level2Scenes;
    }

    public final com.yunke.module_api.bean.Level1Scene copy(String p1, String p2, java.util.List p3)
    {
        this = new com.yunke.module_api.bean.Level1Scene;
        this(p1, p2, p3);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.Level1Scene)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.level1ScenesId, ((com.yunke.module_api.bean.Level1Scene) p5).level1ScenesId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.level1ScenesName, ((com.yunke.module_api.bean.Level1Scene) p5).level1ScenesName)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.level2Scenes, ((com.yunke.module_api.bean.Level1Scene) p5).level2Scenes)) {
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

    public final String getLevel1ScenesId()
    {
        return this.level1ScenesId;
    }

    public final String getLevel1ScenesName()
    {
        return this.level1ScenesName;
    }

    public final java.util.List getLevel2Scenes()
    {
        return this.level2Scenes;
    }

    public int hashCode()
    {
        int v0_4;
        int v0_0 = this.level1ScenesId;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_4 = v0_0.hashCode();
        } else {
            v0_4 = 0;
        }
        int v2_0;
        int v0_5 = (v0_4 * 31);
        int v2_1 = this.level1ScenesName;
        if (v2_1 != 0) {
            v2_0 = v2_1.hashCode();
        } else {
            v2_0 = 0;
        }
        int v0_2 = ((v0_5 + v2_0) * 31);
        java.util.List v3_1 = this.level2Scenes;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_2 + v1);
    }

    public String toString()
    {
        return ax3.r(qq0.m("Level1Scene(level1ScenesId=", this.level1ScenesId, ", level1ScenesName=", this.level1ScenesName, ", level2Scenes="), this.level2Scenes, ")");
    }
}
