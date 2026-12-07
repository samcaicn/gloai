package com.yunke.home.model;
public final class ScriptItem implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String content;
    private final long goodsId;
    private final long id;
    private final long roomScriptId;

    static ScriptItem()
    {
        com.yunke.home.model.ScriptItem.CREATOR = new com.yunke.home.model.ScriptItem$Creator();
        return;
    }

    public ScriptItem(long p2, long p4, long p6, String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        this.id = p2;
        this.goodsId = p4;
        this.roomScriptId = p6;
        this.content = p8;
        return;
    }

    public synthetic ScriptItem(long p3, long p5, long p7, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 2) != 0) {
            p5 = 0;
        }
        if ((p10 & 4) != 0) {
            p7 = 0;
        }
        this(p3, p5, p7, p9);
        return;
    }

    public static synthetic com.yunke.home.model.ScriptItem copy$default(com.yunke.home.model.ScriptItem p8, long p9, long p11, long p13, String p15, int p16, Object p17)
    {
        if ((p16 & 1) != 0) {
            p9 = p8.id;
        }
        if ((p16 & 2) != 0) {
            p11 = p8.goodsId;
        }
        if ((p16 & 4) != 0) {
            p13 = p8.roomScriptId;
        }
        if ((p16 & 8) != 0) {
            p15 = p8.content;
        }
        return p8.copy(p9, p11, p13, p15);
    }

    public final long component1()
    {
        return this.id;
    }

    public final long component2()
    {
        return this.goodsId;
    }

    public final long component3()
    {
        return this.roomScriptId;
    }

    public final String component4()
    {
        return this.content;
    }

    public final com.yunke.home.model.ScriptItem copy(long p9, long p11, long p13, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "content");
        return new com.yunke.home.model.ScriptItem(p9, p11, p13, p15);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.home.model.ScriptItem)) {
                if (this.id == ((com.yunke.home.model.ScriptItem) p8).id) {
                    if (this.goodsId == ((com.yunke.home.model.ScriptItem) p8).goodsId) {
                        if (this.roomScriptId == ((com.yunke.home.model.ScriptItem) p8).roomScriptId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.home.model.ScriptItem) p8).content)) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final long getGoodsId()
    {
        return this.goodsId;
    }

    public final long getId()
    {
        return this.id;
    }

    public final long getRoomScriptId()
    {
        return this.roomScriptId;
    }

    public final int getWordCount()
    {
        return this.content.length();
    }

    public int hashCode()
    {
        return ((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.goodsId)) * 31) + Long.hashCode(this.roomScriptId)) * 31) + this.content.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v2 = this.goodsId;
        long v4 = this.roomScriptId;
        String v8_3 = this.content;
        StringBuilder v6_1 = new StringBuilder();
        v6_1.append("ScriptItem(id=");
        v6_1.append(v0_0);
        v6_1.append(", goodsId=");
        v6_1.append(v2);
        v6_1.append(", roomScriptId=");
        v6_1.append(v4);
        v6_1.append(", content=");
        v6_1.append(v8_3);
        v6_1.append(")");
        return v6_1.toString();
    }

    public void writeToParcel(android.os.Parcel p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "out");
        p3.writeLong(this.id);
        p3.writeLong(this.goodsId);
        p3.writeLong(this.roomScriptId);
        p3.writeString(this.content);
        return;
    }
}
