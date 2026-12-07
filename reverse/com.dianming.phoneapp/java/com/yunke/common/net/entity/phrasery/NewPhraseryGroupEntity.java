package com.yunke.common.net.entity.phrasery;
public final class NewPhraseryGroupEntity implements x2.b {
    private String createTime;
    private int id;
    private boolean isAdd;
    private String name;
    private Integer phraserySource;
    private Integer phraseryType;
    private Integer pid;
    private int sort;
    private Integer source;
    private int total;
    private String updateTime;

    public NewPhraseryGroupEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
        return;
    }

    public NewPhraseryGroupEntity(int p2, String p3, int p4, Integer p5, Integer p6, Integer p7, Integer p8, int p9, boolean p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        this.id = p2;
        this.name = p3;
        this.sort = p4;
        this.phraserySource = p5;
        this.pid = p6;
        this.phraseryType = p7;
        this.source = p8;
        this.total = p9;
        this.isAdd = p10;
        this.createTime = p11;
        this.updateTime = p12;
        return;
    }

    public synthetic NewPhraseryGroupEntity(int p3, String p4, int p5, Integer p6, Integer p7, Integer p8, Integer p9, int p10, boolean p11, String p12, String p13, int p14, kotlin.jvm.internal.DefaultConstructorMarker p15)
    {
        if ((p14 & 1) != 0) {
            p3 = 0;
        }
        if ((p14 & 2) != 0) {
            p4 = "";
        }
        if ((p14 & 4) != 0) {
            p5 = 0;
        }
        if ((p14 & 8) != 0) {
            p6 = 0;
        }
        if ((p14 & 16) != 0) {
            p7 = 0;
        }
        if ((p14 & 32) != 0) {
            p8 = 0;
        }
        if ((p14 & 64) != 0) {
            p9 = 0;
        }
        if ((p14 & 128) != 0) {
            p10 = 0;
        }
        if ((p14 & 256) != 0) {
            p11 = 0;
        }
        if ((p14 & 512) != 0) {
            p12 = 0;
        }
        String v14_2;
        if ((p14 & 1024) == 0) {
            v14_2 = p13;
        } else {
            v14_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, v14_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity copy$default(com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity p0, int p1, String p2, int p3, Integer p4, Integer p5, Integer p6, Integer p7, int p8, boolean p9, String p10, String p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.sort;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.phraserySource;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.pid;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.phraseryType;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.source;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.total;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.isAdd;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.createTime;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.updateTime;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.createTime;
    }

    public final String component11()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.sort;
    }

    public final Integer component4()
    {
        return this.phraserySource;
    }

    public final Integer component5()
    {
        return this.pid;
    }

    public final Integer component6()
    {
        return this.phraseryType;
    }

    public final Integer component7()
    {
        return this.source;
    }

    public final int component8()
    {
        return this.total;
    }

    public final boolean component9()
    {
        return this.isAdd;
    }

    public final com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity copy(int p14, String p15, int p16, Integer p17, Integer p18, Integer p19, Integer p20, int p21, boolean p22, String p23, String p24)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        return new com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity(p14, p15, p16, p17, p18, p19, p20, p21, p22, p23, p24);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity)) {
                if (this.id == ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).name)) {
                        if (this.sort == ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).sort) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraserySource, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).phraserySource)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.pid, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).pid)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryType, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).phraseryType)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.source, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).source)) {
                                            if (this.total == ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).total) {
                                                if (this.isAdd == ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).isAdd) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).createTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.common.net.entity.phrasery.NewPhraseryGroupEntity) p5).updateTime)) {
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
            return 1;
        }
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final Integer getPhraserySource()
    {
        return this.phraserySource;
    }

    public final Integer getPhraseryType()
    {
        return this.phraseryType;
    }

    public final Integer getPid()
    {
        return this.pid;
    }

    public final int getSort()
    {
        return this.sort;
    }

    public final Integer getSource()
    {
        return this.source;
    }

    public final int getTotal()
    {
        return this.total;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        String v1_2;
        int v0_2 = (((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.sort)) * 31);
        String v1_1 = this.phraserySource;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        String v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        String v1_3 = this.pid;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        String v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        String v1_5 = this.phraseryType;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        String v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        String v1_7 = this.source;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_13 = (((v0_10 + v1_8) * 31) + Integer.hashCode(this.total));
        String v1_12 = this.isAdd;
        if (v1_12 != null) {
            v1_12 = 1;
        }
        String v1_14;
        int v0_16 = (((v0_13 * 31) + v1_12) * 31);
        String v1_13 = this.createTime;
        if (v1_13 != null) {
            v1_14 = v1_13.hashCode();
        } else {
            v1_14 = 0;
        }
        int v0_18 = ((v0_16 + v1_14) * 31);
        String v1_16 = this.updateTime;
        if (v1_16 != null) {
            v2 = v1_16.hashCode();
        }
        return (v0_18 + v2);
    }

    public final boolean isAdd()
    {
        return this.isAdd;
    }

    public final void setAdd(boolean p1)
    {
        this.isAdd = p1;
        return;
    }

    public final void setCreateTime(String p1)
    {
        this.createTime = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPhraserySource(Integer p1)
    {
        this.phraserySource = p1;
        return;
    }

    public final void setPhraseryType(Integer p1)
    {
        this.phraseryType = p1;
        return;
    }

    public final void setPid(Integer p1)
    {
        this.pid = p1;
        return;
    }

    public final void setSort(int p1)
    {
        this.sort = p1;
        return;
    }

    public final void setSource(Integer p1)
    {
        this.source = p1;
        return;
    }

    public final void setTotal(int p1)
    {
        this.total = p1;
        return;
    }

    public final void setUpdateTime(String p1)
    {
        this.updateTime = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NewPhraseryGroupEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", name=");
        v0_1.append(this.name);
        v0_1.append(", sort=");
        v0_1.append(this.sort);
        v0_1.append(", phraserySource=");
        v0_1.append(this.phraserySource);
        v0_1.append(", pid=");
        v0_1.append(this.pid);
        v0_1.append(", phraseryType=");
        v0_1.append(this.phraseryType);
        v0_1.append(", source=");
        v0_1.append(this.source);
        v0_1.append(", total=");
        v0_1.append(this.total);
        v0_1.append(", isAdd=");
        v0_1.append(this.isAdd);
        v0_1.append(", createTime=");
        v0_1.append(this.createTime);
        v0_1.append(", updateTime=");
        v0_1.append(this.updateTime);
        v0_1.append(41);
        return v0_1.toString();
    }
}
