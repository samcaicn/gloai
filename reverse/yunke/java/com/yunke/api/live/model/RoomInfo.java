package com.yunke.api.live.model;
public final class RoomInfo {
    private final String companyCode;
    private final String createTime;
    private final String createUserId;
    private final Integer id;
    private final String name;
    private final String platform;
    private final com.yunke.api.live.model.RoomConfigMap roomConfigMap;
    private final String roomId;
    private final Integer status;
    private final String thumbnail;
    private final String updateTime;

    public RoomInfo(Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7, String p8, String p9, String p10, com.yunke.api.live.model.RoomConfigMap p11)
    {
        this.id = p1;
        this.companyCode = p2;
        this.name = p3;
        this.platform = p4;
        this.roomId = p5;
        this.createUserId = p6;
        this.status = p7;
        this.thumbnail = p8;
        this.createTime = p9;
        this.updateTime = p10;
        this.roomConfigMap = p11;
        return;
    }

    public static synthetic com.yunke.api.live.model.RoomInfo copy$default(com.yunke.api.live.model.RoomInfo p0, Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7, String p8, String p9, String p10, com.yunke.api.live.model.RoomConfigMap p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p12 & 2) != 0) {
            p2 = p0.companyCode;
        }
        if ((p12 & 4) != 0) {
            p3 = p0.name;
        }
        if ((p12 & 8) != 0) {
            p4 = p0.platform;
        }
        if ((p12 & 16) != 0) {
            p5 = p0.roomId;
        }
        if ((p12 & 32) != 0) {
            p6 = p0.createUserId;
        }
        if ((p12 & 64) != 0) {
            p7 = p0.status;
        }
        if ((p12 & 128) != 0) {
            p8 = p0.thumbnail;
        }
        if ((p12 & 256) != 0) {
            p9 = p0.createTime;
        }
        if ((p12 & 512) != 0) {
            p10 = p0.updateTime;
        }
        if ((p12 & 1024) != 0) {
            p11 = p0.roomConfigMap;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public final Integer component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.updateTime;
    }

    public final com.yunke.api.live.model.RoomConfigMap component11()
    {
        return this.roomConfigMap;
    }

    public final String component2()
    {
        return this.companyCode;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.platform;
    }

    public final String component5()
    {
        return this.roomId;
    }

    public final String component6()
    {
        return this.createUserId;
    }

    public final Integer component7()
    {
        return this.status;
    }

    public final String component8()
    {
        return this.thumbnail;
    }

    public final String component9()
    {
        return this.createTime;
    }

    public final com.yunke.api.live.model.RoomInfo copy(Integer p1, String p2, String p3, String p4, String p5, String p6, Integer p7, String p8, String p9, String p10, com.yunke.api.live.model.RoomConfigMap p11)
    {
        return new com.yunke.api.live.model.RoomInfo(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.RoomInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.RoomInfo) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.companyCode, ((com.yunke.api.live.model.RoomInfo) p5).companyCode)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.RoomInfo) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.api.live.model.RoomInfo) p5).platform)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.api.live.model.RoomInfo) p5).roomId)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createUserId, ((com.yunke.api.live.model.RoomInfo) p5).createUserId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.api.live.model.RoomInfo) p5).status)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.thumbnail, ((com.yunke.api.live.model.RoomInfo) p5).thumbnail)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.api.live.model.RoomInfo) p5).createTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.api.live.model.RoomInfo) p5).updateTime)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomConfigMap, ((com.yunke.api.live.model.RoomInfo) p5).roomConfigMap)) {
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

    public final String getCompanyCode()
    {
        return this.companyCode;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getCreateUserId()
    {
        return this.createUserId;
    }

    public final Integer getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final com.yunke.api.live.model.RoomConfigMap getRoomConfigMap()
    {
        return this.roomConfigMap;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final Integer getStatus()
    {
        return this.status;
    }

    public final String getThumbnail()
    {
        return this.thumbnail;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v0_9;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_9 = v0_0.hashCode();
        } else {
            v0_9 = 0;
        }
        int v2_0;
        int v0_16 = (v0_9 * 31);
        int v2_17 = this.companyCode;
        if (v2_17 != 0) {
            v2_0 = v2_17.hashCode();
        } else {
            v2_0 = 0;
        }
        int v2_2;
        int v0_2 = ((v0_16 + v2_0) * 31);
        int v2_1 = this.name;
        if (v2_1 != 0) {
            v2_2 = v2_1.hashCode();
        } else {
            v2_2 = 0;
        }
        int v2_4;
        int v0_4 = ((v0_2 + v2_2) * 31);
        int v2_3 = this.platform;
        if (v2_3 != 0) {
            v2_4 = v2_3.hashCode();
        } else {
            v2_4 = 0;
        }
        int v2_6;
        int v0_6 = ((v0_4 + v2_4) * 31);
        int v2_5 = this.roomId;
        if (v2_5 != 0) {
            v2_6 = v2_5.hashCode();
        } else {
            v2_6 = 0;
        }
        int v2_8;
        int v0_8 = ((v0_6 + v2_6) * 31);
        int v2_7 = this.createUserId;
        if (v2_7 != 0) {
            v2_8 = v2_7.hashCode();
        } else {
            v2_8 = 0;
        }
        int v2_10;
        int v0_11 = ((v0_8 + v2_8) * 31);
        int v2_9 = this.status;
        if (v2_9 != 0) {
            v2_10 = v2_9.hashCode();
        } else {
            v2_10 = 0;
        }
        int v2_12;
        int v0_13 = ((v0_11 + v2_10) * 31);
        int v2_11 = this.thumbnail;
        if (v2_11 != 0) {
            v2_12 = v2_11.hashCode();
        } else {
            v2_12 = 0;
        }
        int v2_14;
        int v0_15 = ((v0_13 + v2_12) * 31);
        int v2_13 = this.createTime;
        if (v2_13 != 0) {
            v2_14 = v2_13.hashCode();
        } else {
            v2_14 = 0;
        }
        int v2_16;
        int v0_18 = ((v0_15 + v2_14) * 31);
        int v2_15 = this.updateTime;
        if (v2_15 != 0) {
            v2_16 = v2_15.hashCode();
        } else {
            v2_16 = 0;
        }
        int v0_20 = ((v0_18 + v2_16) * 31);
        com.yunke.api.live.model.RoomConfigMap v3_1 = this.roomConfigMap;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_20 + v1);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.companyCode;
        String v2 = this.name;
        String v3 = this.platform;
        String v4 = this.roomId;
        String v5 = this.createUserId;
        Integer v6 = this.status;
        String v7 = this.thumbnail;
        String v8 = this.createTime;
        String v9 = this.updateTime;
        String v12_1 = this.roomConfigMap;
        StringBuilder v10_1 = new StringBuilder();
        v10_1.append("RoomInfo(id=");
        v10_1.append(v0_0);
        v10_1.append(", companyCode=");
        v10_1.append(v1);
        v10_1.append(", name=");
        v10_1.append(v2);
        v10_1.append(", platform=");
        v10_1.append(v3);
        v10_1.append(", roomId=");
        v10_1.append(v4);
        v10_1.append(", createUserId=");
        v10_1.append(v5);
        v10_1.append(", status=");
        v10_1.append(v6);
        v10_1.append(", thumbnail=");
        v10_1.append(v7);
        v10_1.append(", createTime=");
        v10_1.append(v8);
        v10_1.append(", updateTime=");
        v10_1.append(v9);
        v10_1.append(", roomConfigMap=");
        v10_1.append(v12_1);
        v10_1.append(")");
        return v10_1.toString();
    }
}
