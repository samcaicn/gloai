package com.yunke.module_api.bean;
public final class WHBAppVersionBean implements java.io.Serializable {
    private final String desc;
    private final Integer force;
    private final Boolean hasUpdate;
    private final String md5;
    private final Integer packageSize;
    private final String pkg;
    private final String requestId;
    private final String title;
    private final String upgradeType;
    private final String url;
    private final Integer versionCode;
    private final Integer versionId;
    private final String versionName;

    public WHBAppVersionBean(Boolean p1, String p2, Integer p3, String p4, Integer p5, String p6, String p7, String p8, Integer p9, Integer p10, String p11, String p12, String p13)
    {
        this.hasUpdate = p1;
        this.upgradeType = p2;
        this.versionId = p3;
        this.versionName = p4;
        this.versionCode = p5;
        this.pkg = p6;
        this.title = p7;
        this.desc = p8;
        this.force = p9;
        this.packageSize = p10;
        this.url = p11;
        this.md5 = p12;
        this.requestId = p13;
        return;
    }

    public static synthetic com.yunke.module_api.bean.WHBAppVersionBean copy$default(com.yunke.module_api.bean.WHBAppVersionBean p12, Boolean p13, String p14, Integer p15, String p16, Integer p17, String p18, String p19, String p20, Integer p21, Integer p22, String p23, String p24, String p25, int p26, Object p27)
    {
        if ((p26 & 1) != 0) {
            p13 = p12.hasUpdate;
        }
        String v1_2;
        if ((p26 & 2) == 0) {
            v1_2 = p14;
        } else {
            v1_2 = p12.upgradeType;
        }
        Integer v2_0;
        if ((p26 & 4) == 0) {
            v2_0 = p15;
        } else {
            v2_0 = p12.versionId;
        }
        String v3_1;
        if ((p26 & 8) == 0) {
            v3_1 = p16;
        } else {
            v3_1 = p12.versionName;
        }
        Integer v4_1;
        if ((p26 & 16) == 0) {
            v4_1 = p17;
        } else {
            v4_1 = p12.versionCode;
        }
        String v5_1;
        if ((p26 & 32) == 0) {
            v5_1 = p18;
        } else {
            v5_1 = p12.pkg;
        }
        String v6_1;
        if ((p26 & 64) == 0) {
            v6_1 = p19;
        } else {
            v6_1 = p12.title;
        }
        String v7_1;
        if ((p26 & 128) == 0) {
            v7_1 = p20;
        } else {
            v7_1 = p12.desc;
        }
        Integer v8_1;
        if ((p26 & 256) == 0) {
            v8_1 = p21;
        } else {
            v8_1 = p12.force;
        }
        Integer v9_1;
        if ((p26 & 512) == 0) {
            v9_1 = p22;
        } else {
            v9_1 = p12.packageSize;
        }
        String v10_1;
        if ((p26 & 1024) == 0) {
            v10_1 = p23;
        } else {
            v10_1 = p12.url;
        }
        String v11_1;
        if ((p26 & 2048) == 0) {
            v11_1 = p24;
        } else {
            v11_1 = p12.md5;
        }
        if ((p26 & 4096) == 0) {
            p27 = p25;
        } else {
            p27 = p12.requestId;
        }
        return p12.copy(p13, v1_2, v2_0, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, p27);
    }

    public final Boolean component1()
    {
        return this.hasUpdate;
    }

    public final Integer component10()
    {
        return this.packageSize;
    }

    public final String component11()
    {
        return this.url;
    }

    public final String component12()
    {
        return this.md5;
    }

    public final String component13()
    {
        return this.requestId;
    }

    public final String component2()
    {
        return this.upgradeType;
    }

    public final Integer component3()
    {
        return this.versionId;
    }

    public final String component4()
    {
        return this.versionName;
    }

    public final Integer component5()
    {
        return this.versionCode;
    }

    public final String component6()
    {
        return this.pkg;
    }

    public final String component7()
    {
        return this.title;
    }

    public final String component8()
    {
        return this.desc;
    }

    public final Integer component9()
    {
        return this.force;
    }

    public final com.yunke.module_api.bean.WHBAppVersionBean copy(Boolean p1, String p2, Integer p3, String p4, Integer p5, String p6, String p7, String p8, Integer p9, Integer p10, String p11, String p12, String p13)
    {
        return new com.yunke.module_api.bean.WHBAppVersionBean(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_api.bean.WHBAppVersionBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.hasUpdate, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).hasUpdate)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.upgradeType, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).upgradeType)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.versionId, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).versionId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.versionName, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).versionName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.versionCode, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).versionCode)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.pkg, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).pkg)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).title)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.desc, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).desc)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.force, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).force)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.packageSize, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).packageSize)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).url)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.md5, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).md5)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.module_api.bean.WHBAppVersionBean) p5).requestId)) {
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

    public final String getDesc()
    {
        return this.desc;
    }

    public final Integer getForce()
    {
        return this.force;
    }

    public final Boolean getHasUpdate()
    {
        return this.hasUpdate;
    }

    public final String getMd5()
    {
        return this.md5;
    }

    public final Integer getPackageSize()
    {
        return this.packageSize;
    }

    public final String getPkg()
    {
        return this.pkg;
    }

    public final String getRequestId()
    {
        return this.requestId;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final String getUpgradeType()
    {
        return this.upgradeType;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public final Integer getVersionCode()
    {
        return this.versionCode;
    }

    public final Integer getVersionId()
    {
        return this.versionId;
    }

    public final String getVersionName()
    {
        return this.versionName;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.hasUpdate;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.upgradeType;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.versionId;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.versionName;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.versionCode;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.pkg;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.title;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.desc;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.force;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.packageSize;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v2_19;
        int v0_20 = ((v0_18 + v2_16) * 31);
        int v2_18 = this.url;
        if (v2_18 != 0) {
            v2_19 = v2_18.hashCode();
        } else {
            v2_19 = 0;
        }
        int v2_21;
        int v0_22 = ((v0_20 + v2_19) * 31);
        int v2_20 = this.md5;
        if (v2_20 != 0) {
            v2_21 = v2_20.hashCode();
        } else {
            v2_21 = 0;
        }
        int v0_24 = ((v0_22 + v2_21) * 31);
        String v3_1 = this.requestId;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_24 + v1);
    }

    public String toString()
    {
        String v0_0 = this.hasUpdate;
        String v1_0 = this.upgradeType;
        Integer v2 = this.versionId;
        String v3 = this.versionName;
        Integer v4 = this.versionCode;
        String v5 = this.pkg;
        String v6 = this.title;
        String v7 = this.desc;
        Integer v8 = this.force;
        Integer v9 = this.packageSize;
        String v10 = this.url;
        String v11 = this.md5;
        String v14_1 = this.requestId;
        StringBuilder v12_1 = new StringBuilder("WHBAppVersionBean(hasUpdate=");
        v12_1.append(v0_0);
        v12_1.append(", upgradeType=");
        v12_1.append(v1_0);
        v12_1.append(", versionId=");
        qq0.u(v12_1, v2, ", versionName=", v3, ", versionCode=");
        qq0.u(v12_1, v4, ", pkg=", v5, ", title=");
        qq0.x(v12_1, v6, ", desc=", v7, ", force=");
        s12.x(v12_1, v8, ", packageSize=", v9, ", url=");
        qq0.x(v12_1, v10, ", md5=", v11, ", requestId=");
        return ee.k(v12_1, v14_1, ")");
    }
}
