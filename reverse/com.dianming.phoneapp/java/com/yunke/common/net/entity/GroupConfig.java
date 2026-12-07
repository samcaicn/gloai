package com.yunke.common.net.entity;
public final class GroupConfig {
    private String announcement;
    private Integer createCount;
    private String createMode;
    private Integer forbidAddContact;
    private Integer forbidRename;
    private String joinNotice;
    private java.util.List members;
    private String nickname;
    private int type;

    public GroupConfig()
    {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 511, 0);
        return;
    }

    public GroupConfig(int p2, String p3, String p4, String p5, Integer p6, Integer p7, Integer p8, String p9, java.util.List p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "createMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "nickname");
        this.type = p2;
        this.createMode = p3;
        this.nickname = p4;
        this.announcement = p5;
        this.createCount = p6;
        this.forbidRename = p7;
        this.forbidAddContact = p8;
        this.joinNotice = p9;
        this.members = p10;
        return;
    }

    public synthetic GroupConfig(int p3, String p4, String p5, String p6, Integer p7, Integer p8, Integer p9, String p10, java.util.List p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p3 = 1;
        }
        if ((p12 & 2) != 0) {
            p4 = "";
        }
        if ((p12 & 4) != 0) {
            p5 = "";
        }
        if ((p12 & 8) != 0) {
            p6 = 0;
        }
        if ((p12 & 16) != 0) {
            p7 = Integer.valueOf(1);
        }
        if ((p12 & 32) != 0) {
            p8 = 0;
        }
        if ((p12 & 64) != 0) {
            p9 = 0;
        }
        if ((p12 & 128) != 0) {
            p10 = 0;
        }
        java.util.List v12_2;
        if ((p12 & 256) == 0) {
            v12_2 = p11;
        } else {
            v12_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, p9, p10, v12_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.GroupConfig copy$default(com.yunke.common.net.entity.GroupConfig p0, int p1, String p2, String p3, String p4, Integer p5, Integer p6, Integer p7, String p8, java.util.List p9, int p10, Object p11)
    {
        if ((p10 & 1) != 0) {
            p1 = p0.type;
        }
        if ((p10 & 2) != 0) {
            p2 = p0.createMode;
        }
        if ((p10 & 4) != 0) {
            p3 = p0.nickname;
        }
        if ((p10 & 8) != 0) {
            p4 = p0.announcement;
        }
        if ((p10 & 16) != 0) {
            p5 = p0.createCount;
        }
        if ((p10 & 32) != 0) {
            p6 = p0.forbidRename;
        }
        if ((p10 & 64) != 0) {
            p7 = p0.forbidAddContact;
        }
        if ((p10 & 128) != 0) {
            p8 = p0.joinNotice;
        }
        if ((p10 & 256) != 0) {
            p9 = p0.members;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9);
    }

    public final int component1()
    {
        return this.type;
    }

    public final String component2()
    {
        return this.createMode;
    }

    public final String component3()
    {
        return this.nickname;
    }

    public final String component4()
    {
        return this.announcement;
    }

    public final Integer component5()
    {
        return this.createCount;
    }

    public final Integer component6()
    {
        return this.forbidRename;
    }

    public final Integer component7()
    {
        return this.forbidAddContact;
    }

    public final String component8()
    {
        return this.joinNotice;
    }

    public final java.util.List component9()
    {
        return this.members;
    }

    public final com.yunke.common.net.entity.GroupConfig copy(int p12, String p13, String p14, String p15, Integer p16, Integer p17, Integer p18, String p19, java.util.List p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "createMode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "nickname");
        return new com.yunke.common.net.entity.GroupConfig(p12, p13, p14, p15, p16, p17, p18, p19, p20);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.GroupConfig)) {
                if (this.type == ((com.yunke.common.net.entity.GroupConfig) p5).type) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createMode, ((com.yunke.common.net.entity.GroupConfig) p5).createMode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.nickname, ((com.yunke.common.net.entity.GroupConfig) p5).nickname)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.announcement, ((com.yunke.common.net.entity.GroupConfig) p5).announcement)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createCount, ((com.yunke.common.net.entity.GroupConfig) p5).createCount)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.forbidRename, ((com.yunke.common.net.entity.GroupConfig) p5).forbidRename)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.forbidAddContact, ((com.yunke.common.net.entity.GroupConfig) p5).forbidAddContact)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.joinNotice, ((com.yunke.common.net.entity.GroupConfig) p5).joinNotice)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.members, ((com.yunke.common.net.entity.GroupConfig) p5).members)) {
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
            return 1;
        }
    }

    public final String getAnnouncement()
    {
        return this.announcement;
    }

    public final Integer getCreateCount()
    {
        return this.createCount;
    }

    public final String getCreateMode()
    {
        return this.createMode;
    }

    public final Integer getForbidAddContact()
    {
        return this.forbidAddContact;
    }

    public final Integer getForbidRename()
    {
        return this.forbidRename;
    }

    public final String getJoinNotice()
    {
        return this.joinNotice;
    }

    public final java.util.List getMembers()
    {
        return this.members;
    }

    public final String getNickname()
    {
        return this.nickname;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        java.util.List v1_2;
        int v0_2 = (((((Integer.hashCode(this.type) * 31) + this.createMode.hashCode()) * 31) + this.nickname.hashCode()) * 31);
        java.util.List v1_1 = this.announcement;
        int v2 = 0;
        if (v1_1 != null) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        java.util.List v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        java.util.List v1_3 = this.createCount;
        if (v1_3 != null) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        java.util.List v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        java.util.List v1_5 = this.forbidRename;
        if (v1_5 != null) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        java.util.List v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        java.util.List v1_7 = this.forbidAddContact;
        if (v1_7 != null) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        java.util.List v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        java.util.List v1_10 = this.joinNotice;
        if (v1_10 != null) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v0_14 = ((v0_12 + v1_11) * 31);
        java.util.List v1_12 = this.members;
        if (v1_12 != null) {
            v2 = v1_12.hashCode();
        }
        return (v0_14 + v2);
    }

    public final void setAnnouncement(String p1)
    {
        this.announcement = p1;
        return;
    }

    public final void setCreateCount(Integer p1)
    {
        this.createCount = p1;
        return;
    }

    public final void setCreateMode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.createMode = p2;
        return;
    }

    public final void setForbidAddContact(Integer p1)
    {
        this.forbidAddContact = p1;
        return;
    }

    public final void setForbidRename(Integer p1)
    {
        this.forbidRename = p1;
        return;
    }

    public final void setJoinNotice(String p1)
    {
        this.joinNotice = p1;
        return;
    }

    public final void setMembers(java.util.List p1)
    {
        this.members = p1;
        return;
    }

    public final void setNickname(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.nickname = p2;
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
        v0_1.append("GroupConfig(type=");
        v0_1.append(this.type);
        v0_1.append(", createMode=");
        v0_1.append(this.createMode);
        v0_1.append(", nickname=");
        v0_1.append(this.nickname);
        v0_1.append(", announcement=");
        v0_1.append(this.announcement);
        v0_1.append(", createCount=");
        v0_1.append(this.createCount);
        v0_1.append(", forbidRename=");
        v0_1.append(this.forbidRename);
        v0_1.append(", forbidAddContact=");
        v0_1.append(this.forbidAddContact);
        v0_1.append(", joinNotice=");
        v0_1.append(this.joinNotice);
        v0_1.append(", members=");
        v0_1.append(this.members);
        v0_1.append(41);
        return v0_1.toString();
    }
}
