package com.yunke.home.model.response;
public final class LiveScriptResponse implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String content;
    private final String contentOmit;
    private final com.yunke.home.model.response.LiveScriptGoods goods;
    private final Long goodsId;
    private final int id;
    private final int page;
    private final String roomId;
    private final String speakerId;

    static LiveScriptResponse()
    {
        com.yunke.home.model.response.LiveScriptResponse.CREATOR = new com.yunke.home.model.response.LiveScriptResponse$Creator();
        return;
    }

    public LiveScriptResponse(int p2, String p3, int p4, String p5, String p6, Long p7, com.yunke.home.model.response.LiveScriptGoods p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "roomId");
        this.id = p2;
        this.roomId = p3;
        this.page = p4;
        this.contentOmit = p5;
        this.content = p6;
        this.goodsId = p7;
        this.goods = p8;
        this.speakerId = p9;
        return;
    }

    public synthetic LiveScriptResponse(int p10, String p11, int p12, String p13, String p14, Long p15, com.yunke.home.model.response.LiveScriptGoods p16, String p17, int p18, kotlin.jvm.internal.DefaultConstructorMarker p19)
    {
        if ((p18 & 4) != 0) {
            p12 = 1;
        }
        String v4;
        if ((p18 & 8) == 0) {
            v4 = p13;
        } else {
            v4 = 0;
        }
        String v5;
        if ((p18 & 16) == 0) {
            v5 = p14;
        } else {
            v5 = 0;
        }
        Long v6;
        if ((p18 & 32) == 0) {
            v6 = p15;
        } else {
            v6 = 0;
        }
        com.yunke.home.model.response.LiveScriptGoods v7;
        if ((p18 & 64) == 0) {
            v7 = p16;
        } else {
            v7 = 0;
        }
        int v1_1;
        String v2;
        com.yunke.home.model.response.LiveScriptResponse v0_1;
        String v8;
        if ((p18 & 128) == 0) {
            v8 = p17;
            v0_1 = this;
            v1_1 = p10;
            v2 = p11;
        } else {
            v8 = 0;
            v0_1 = this;
            v2 = p11;
            v1_1 = p10;
        }
        v0_1(v1_1, v2, p12, v4, v5, v6, v7, v8);
        return;
    }

    public static synthetic com.yunke.home.model.response.LiveScriptResponse copy$default(com.yunke.home.model.response.LiveScriptResponse p0, int p1, String p2, int p3, String p4, String p5, Long p6, com.yunke.home.model.response.LiveScriptGoods p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.roomId;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.page;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.contentOmit;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.content;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.goodsId;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.goods;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.speakerId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.roomId;
    }

    public final int component3()
    {
        return this.page;
    }

    public final String component4()
    {
        return this.contentOmit;
    }

    public final String component5()
    {
        return this.content;
    }

    public final Long component6()
    {
        return this.goodsId;
    }

    public final com.yunke.home.model.response.LiveScriptGoods component7()
    {
        return this.goods;
    }

    public final String component8()
    {
        return this.speakerId;
    }

    public final com.yunke.home.model.response.LiveScriptResponse copy(int p10, String p11, int p12, String p13, String p14, Long p15, com.yunke.home.model.response.LiveScriptGoods p16, String p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "roomId");
        return new com.yunke.home.model.response.LiveScriptResponse(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.response.LiveScriptResponse)) {
                if (this.id == ((com.yunke.home.model.response.LiveScriptResponse) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.roomId, ((com.yunke.home.model.response.LiveScriptResponse) p5).roomId)) {
                        if (this.page == ((com.yunke.home.model.response.LiveScriptResponse) p5).page) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.contentOmit, ((com.yunke.home.model.response.LiveScriptResponse) p5).contentOmit)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.response.LiveScriptResponse) p5).content)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.goodsId, ((com.yunke.home.model.response.LiveScriptResponse) p5).goodsId)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.goods, ((com.yunke.home.model.response.LiveScriptResponse) p5).goods)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.home.model.response.LiveScriptResponse) p5).speakerId)) {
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

    public final String getContentOmit()
    {
        return this.contentOmit;
    }

    public final com.yunke.home.model.response.LiveScriptGoods getGoods()
    {
        return this.goods;
    }

    public final Long getGoodsId()
    {
        return this.goodsId;
    }

    public final int getId()
    {
        return this.id;
    }

    public final int getPage()
    {
        return this.page;
    }

    public final String getRoomId()
    {
        return this.roomId;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public int hashCode()
    {
        int v1_2;
        int v0_2 = (((((Integer.hashCode(this.id) * 31) + this.roomId.hashCode()) * 31) + Integer.hashCode(this.page)) * 31);
        int v1_1 = this.contentOmit;
        int v2 = 0;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        int v1_4;
        int v0_5 = ((v0_2 + v1_2) * 31);
        int v1_3 = this.content;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.goodsId;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.goods;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v0_12 = ((v0_10 + v1_8) * 31);
        String v3_1 = this.speakerId;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_12 + v2);
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v1 = this.roomId;
        int v2 = this.page;
        String v3 = this.contentOmit;
        String v4 = this.content;
        Long v5 = this.goodsId;
        com.yunke.home.model.response.LiveScriptGoods v6 = this.goods;
        String v9_3 = this.speakerId;
        StringBuilder v7_1 = new StringBuilder();
        v7_1.append("LiveScriptResponse(id=");
        v7_1.append(v0_0);
        v7_1.append(", roomId=");
        v7_1.append(v1);
        v7_1.append(", page=");
        v7_1.append(v2);
        v7_1.append(", contentOmit=");
        v7_1.append(v3);
        v7_1.append(", content=");
        v7_1.append(v4);
        v7_1.append(", goodsId=");
        v7_1.append(v5);
        v7_1.append(", goods=");
        v7_1.append(v6);
        v7_1.append(", speakerId=");
        v7_1.append(v9_3);
        v7_1.append(")");
        return v7_1.toString();
    }

    public void writeToParcel(android.os.Parcel p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "out");
        p6.writeInt(this.id);
        p6.writeString(this.roomId);
        p6.writeInt(this.page);
        p6.writeString(this.contentOmit);
        p6.writeString(this.content);
        com.yunke.home.model.response.LiveScriptGoods v0_2 = this.goodsId;
        if (v0_2 != null) {
            p6.writeInt(1);
            p6.writeLong(v0_2.longValue());
        } else {
            p6.writeInt(0);
        }
        com.yunke.home.model.response.LiveScriptGoods v0_4 = this.goods;
        if (v0_4 != null) {
            p6.writeInt(1);
            v0_4.writeToParcel(p6, p7);
        } else {
            p6.writeInt(0);
        }
        p6.writeString(this.speakerId);
        return;
    }
}
