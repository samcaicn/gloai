package com.yunke.home.model.response;
public final class VersionInfo {
    private final String description;
    private final int forceUpgrade;
    private String packageName;
    private final String url;
    private final String version;
    private final int versionCode;

    public VersionInfo(String p2, String p3, int p4, String p5, int p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        this.version = p2;
        this.url = p3;
        this.versionCode = p4;
        this.description = p5;
        this.forceUpgrade = p6;
        this.packageName = p7;
        return;
    }

    public static synthetic com.yunke.home.model.response.VersionInfo copy$default(com.yunke.home.model.response.VersionInfo p0, String p1, String p2, int p3, String p4, int p5, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.version;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.url;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.versionCode;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.description;
        }
        if ((p7 & 16) != 0) {
            p5 = p0.forceUpgrade;
        }
        if ((p7 & 32) != 0) {
            p6 = p0.packageName;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6);
    }

    public final String component1()
    {
        return this.version;
    }

    public final String component2()
    {
        return this.url;
    }

    public final int component3()
    {
        return this.versionCode;
    }

    public final String component4()
    {
        return this.description;
    }

    public final int component5()
    {
        return this.forceUpgrade;
    }

    public final String component6()
    {
        return this.packageName;
    }

    public final com.yunke.home.model.response.VersionInfo copy(String p8, String p9, int p10, String p11, int p12, String p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "url");
        return new com.yunke.home.model.response.VersionInfo(p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.VersionInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.home.model.response.VersionInfo) p5).version)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.home.model.response.VersionInfo) p5).url)) {
                        if (this.versionCode == ((com.yunke.home.model.response.VersionInfo) p5).versionCode) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.home.model.response.VersionInfo) p5).description)) {
                                if (this.forceUpgrade == ((com.yunke.home.model.response.VersionInfo) p5).forceUpgrade) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageName, ((com.yunke.home.model.response.VersionInfo) p5).packageName)) {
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
            return 1;
        }
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final int getForceUpgrade()
    {
        return this.forceUpgrade;
    }

    public final String getPackageName()
    {
        return this.packageName;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public final int getVersionCode()
    {
        return this.versionCode;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((this.version.hashCode() * 31) + this.url.hashCode()) * 31) + Integer.hashCode(this.versionCode)) * 31);
        int v1_1 = this.description;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v0_7 = ((((v0_2 + v1_2) * 31) + Integer.hashCode(this.forceUpgrade)) * 31);
        String v3_1 = this.packageName;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_7 + v2);
    }

    public final void setPackageName(String p1)
    {
        this.packageName = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.version;
        String v1 = this.url;
        int v2 = this.versionCode;
        String v3 = this.description;
        int v4 = this.forceUpgrade;
        String v7_3 = this.packageName;
        StringBuilder v5_1 = new StringBuilder();
        v5_1.append("VersionInfo(version=");
        v5_1.append(v0_0);
        v5_1.append(", url=");
        v5_1.append(v1);
        v5_1.append(", versionCode=");
        v5_1.append(v2);
        v5_1.append(", description=");
        v5_1.append(v3);
        v5_1.append(", forceUpgrade=");
        v5_1.append(v4);
        v5_1.append(", packageName=");
        v5_1.append(v7_3);
        v5_1.append(")");
        return v5_1.toString();
    }
}
