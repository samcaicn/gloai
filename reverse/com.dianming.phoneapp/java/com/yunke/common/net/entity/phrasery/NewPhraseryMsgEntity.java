package com.yunke.common.net.entity.phrasery;
public final class NewPhraseryMsgEntity implements x2.b {
    private String content;
    private String cover;
    private String desc;
    private int id;
    private String phraseryId;
    private int sort;
    private String title;
    private int type;

    public NewPhraseryMsgEntity()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 255, 0);
        return;
    }

    public NewPhraseryMsgEntity(int p1, String p2, int p3, String p4, String p5, String p6, String p7, int p8)
    {
        this.id = p1;
        this.phraseryId = p2;
        this.type = p3;
        this.title = p4;
        this.cover = p5;
        this.content = p6;
        this.desc = p7;
        this.sort = p8;
        return;
    }

    public synthetic NewPhraseryMsgEntity(int p3, String p4, int p5, String p6, String p7, String p8, String p9, int p10, int p11, kotlin.jvm.internal.DefaultConstructorMarker p12)
    {
        if ((p11 & 1) != 0) {
            p3 = 0;
        }
        if ((p11 & 2) != 0) {
            p4 = 0;
        }
        if ((p11 & 4) != 0) {
            p5 = 1;
        }
        if ((p11 & 8) != 0) {
            p6 = 0;
        }
        if ((p11 & 16) != 0) {
            p7 = 0;
        }
        if ((p11 & 32) != 0) {
            p8 = 0;
        }
        if ((p11 & 64) != 0) {
            p9 = 0;
        }
        int v11_2;
        if ((p11 & 128) == 0) {
            v11_2 = p10;
        } else {
            v11_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, v11_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity copy$default(com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity p0, int p1, String p2, int p3, String p4, String p5, String p6, String p7, int p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.phraseryId;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.title;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.cover;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.content;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.desc;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.sort;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.phraseryId;
    }

    public final int component3()
    {
        return this.type;
    }

    public final String component4()
    {
        return this.title;
    }

    public final String component5()
    {
        return this.cover;
    }

    public final String component6()
    {
        return this.content;
    }

    public final String component7()
    {
        return this.desc;
    }

    public final int component8()
    {
        return this.sort;
    }

    public final com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity copy(int p10, String p11, int p12, String p13, String p14, String p15, String p16, int p17)
    {
        return new com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity)) {
                if (this.id == ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseryId, ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).phraseryId)) {
                        if (this.type == ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).type) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.title, ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).title)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.cover, ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).cover)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).content)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.desc, ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).desc)) {
                                            if (this.sort == ((com.yunke.common.net.entity.phrasery.NewPhraseryMsgEntity) p5).sort) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final String getCover()
    {
        return this.cover;
    }

    public final String getDesc()
    {
        return this.desc;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getPhraseryId()
    {
        return this.phraseryId;
    }

    public final int getSort()
    {
        return this.sort;
    }

    public final String getTitle()
    {
        return this.title;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v1_12;
        int v0_9 = (Integer.hashCode(this.id) * 31);
        int v1_9 = this.phraseryId;
        int v2 = 0;
        if (v1_9 != 0) {
            v1_12 = v1_9.hashCode();
        } else {
            v1_12 = 0;
        }
        int v1_3;
        int v0_4 = ((((v0_9 + v1_12) * 31) + Integer.hashCode(this.type)) * 31);
        int v1_2 = this.title;
        if (v1_2 != 0) {
            v1_3 = v1_2.hashCode();
        } else {
            v1_3 = 0;
        }
        int v1_5;
        int v0_7 = ((v0_4 + v1_3) * 31);
        int v1_4 = this.cover;
        if (v1_4 != 0) {
            v1_5 = v1_4.hashCode();
        } else {
            v1_5 = 0;
        }
        int v1_7;
        int v0_10 = ((v0_7 + v1_5) * 31);
        int v1_6 = this.content;
        if (v1_6 != 0) {
            v1_7 = v1_6.hashCode();
        } else {
            v1_7 = 0;
        }
        int v0_12 = ((v0_10 + v1_7) * 31);
        int v1_8 = this.desc;
        if (v1_8 != 0) {
            v2 = v1_8.hashCode();
        }
        return (((v0_12 + v2) * 31) + Integer.hashCode(this.sort));
    }

    public final void setContent(String p1)
    {
        this.content = p1;
        return;
    }

    public final void setCover(String p1)
    {
        this.cover = p1;
        return;
    }

    public final void setDesc(String p1)
    {
        this.desc = p1;
        return;
    }

    public final void setId(int p1)
    {
        this.id = p1;
        return;
    }

    public final void setPhraseryId(String p1)
    {
        this.phraseryId = p1;
        return;
    }

    public final void setSort(int p1)
    {
        this.sort = p1;
        return;
    }

    public final void setTitle(String p1)
    {
        this.title = p1;
        return;
    }

    public final void setType(int p1)
    {
        this.type = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("NewPhraseryMsgEntity(id=");
        v0_1.append(this.id);
        v0_1.append(", phraseryId=");
        v0_1.append(this.phraseryId);
        v0_1.append(", type=");
        v0_1.append(this.type);
        v0_1.append(", title=");
        v0_1.append(this.title);
        v0_1.append(", cover=");
        v0_1.append(this.cover);
        v0_1.append(", content=");
        v0_1.append(this.content);
        v0_1.append(", desc=");
        v0_1.append(this.desc);
        v0_1.append(", sort=");
        v0_1.append(this.sort);
        v0_1.append(41);
        return v0_1.toString();
    }
}
