package com.yunke.api.home.model;
public final class RoomScriptGoodsEntity {
    private final long goodsId;
    private final long roomScriptId;
    private final int sortOrder;

    public RoomScriptGoodsEntity(long p1, long p3, int p5)
    {
        this.roomScriptId = p1;
        this.goodsId = p3;
        this.sortOrder = p5;
        return;
    }

    public synthetic RoomScriptGoodsEntity(long p7, long p9, int p11, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 4) != 0) {
            p11 = 0;
        }
        this(p7, p9, p11);
        return;
    }

    public static synthetic com.yunke.api.home.model.RoomScriptGoodsEntity copy$default(com.yunke.api.home.model.RoomScriptGoodsEntity p6, long p7, long p9, int p11, int p12, Object p13)
    {
        if ((p12 & 1) != 0) {
            p7 = p6.roomScriptId;
        }
        if ((p12 & 2) != 0) {
            p9 = p6.goodsId;
        }
        if ((p12 & 4) != 0) {
            p11 = p6.sortOrder;
        }
        return p6.copy(p7, p9, p11);
    }

    public final long component1()
    {
        return this.roomScriptId;
    }

    public final long component2()
    {
        return this.goodsId;
    }

    public final int component3()
    {
        return this.sortOrder;
    }

    public final com.yunke.api.home.model.RoomScriptGoodsEntity copy(long p1, long p3, int p5)
    {
        return new com.yunke.api.home.model.RoomScriptGoodsEntity(p1, p3, p5);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.home.model.RoomScriptGoodsEntity)) {
                if (this.roomScriptId == ((com.yunke.api.home.model.RoomScriptGoodsEntity) p8).roomScriptId) {
                    if (this.goodsId == ((com.yunke.api.home.model.RoomScriptGoodsEntity) p8).goodsId) {
                        if (this.sortOrder == ((com.yunke.api.home.model.RoomScriptGoodsEntity) p8).sortOrder) {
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

    public final long getGoodsId()
    {
        return this.goodsId;
    }

    public final long getRoomScriptId()
    {
        return this.roomScriptId;
    }

    public final int getSortOrder()
    {
        return this.sortOrder;
    }

    public int hashCode()
    {
        return ((((Long.hashCode(this.roomScriptId) * 31) + Long.hashCode(this.goodsId)) * 31) + Integer.hashCode(this.sortOrder));
    }

    public String toString()
    {
        String v0_0 = this.roomScriptId;
        long v2 = this.goodsId;
        String v6_3 = this.sortOrder;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("RoomScriptGoodsEntity(roomScriptId=");
        v4_1.append(v0_0);
        v4_1.append(", goodsId=");
        v4_1.append(v2);
        v4_1.append(", sortOrder=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }
}
