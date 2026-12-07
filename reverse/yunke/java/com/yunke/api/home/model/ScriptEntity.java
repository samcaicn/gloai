package com.yunke.api.home.model;
public final class ScriptEntity {
    private final String content;
    private final long createTime;
    private final long goodsId;
    private final long id;
    private final long roomScriptId;

    public ScriptEntity(long p2, long p4, long p6, String p8, long p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "content");
        this.id = p2;
        this.goodsId = p4;
        this.roomScriptId = p6;
        this.content = p8;
        this.createTime = p9;
        return;
    }

    public synthetic ScriptEntity(long p3, long p5, long p7, String p9, long p10, int p12, kotlin.jvm.internal.DefaultConstructorMarker p13)
    {
        if ((p12 & 1) != 0) {
            p3 = 0;
        }
        if ((p12 & 2) != 0) {
            p5 = 0;
        }
        if ((p12 & 4) != 0) {
            p7 = 0;
        }
        if ((p12 & 16) != 0) {
            p10 = System.currentTimeMillis();
        }
        this(p3, p5, p7, p9, p10);
        return;
    }

    public static synthetic com.yunke.api.home.model.ScriptEntity copy$default(com.yunke.api.home.model.ScriptEntity p10, long p11, long p13, long p15, String p17, long p18, int p20, Object p21)
    {
        if ((p20 & 1) != 0) {
            p11 = p10.id;
        }
        if ((p20 & 2) != 0) {
            p13 = p10.goodsId;
        }
        long v5;
        if ((p20 & 4) == 0) {
            v5 = p15;
        } else {
            v5 = p10.roomScriptId;
        }
        String v7;
        if ((p20 & 8) == 0) {
            v7 = p17;
        } else {
            v7 = p10.content;
        }
        long v8;
        if ((p20 & 16) == 0) {
            v8 = p18;
        } else {
            v8 = p10.createTime;
        }
        return p10.copy(p11, p13, v5, v7, v8);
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

    public final long component5()
    {
        return this.createTime;
    }

    public final com.yunke.api.home.model.ScriptEntity copy(long p11, long p13, long p15, String p17, long p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "content");
        return new com.yunke.api.home.model.ScriptEntity(p11, p13, p15, p17, p18);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.home.model.ScriptEntity)) {
                if (this.id == ((com.yunke.api.home.model.ScriptEntity) p8).id) {
                    if (this.goodsId == ((com.yunke.api.home.model.ScriptEntity) p8).goodsId) {
                        if (this.roomScriptId == ((com.yunke.api.home.model.ScriptEntity) p8).roomScriptId) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.content, ((com.yunke.api.home.model.ScriptEntity) p8).content)) {
                                if (this.createTime == ((com.yunke.api.home.model.ScriptEntity) p8).createTime) {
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
            return 1;
        }
    }

    public final String getContent()
    {
        return this.content;
    }

    public final long getCreateTime()
    {
        return this.createTime;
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

    public int hashCode()
    {
        return ((((((((Long.hashCode(this.id) * 31) + Long.hashCode(this.goodsId)) * 31) + Long.hashCode(this.roomScriptId)) * 31) + this.content.hashCode()) * 31) + Long.hashCode(this.createTime));
    }

    public String toString()
    {
        String v0_0 = this.id;
        long v2 = this.goodsId;
        long v4 = this.roomScriptId;
        String v6 = this.content;
        long v7 = this.createTime;
        String v10_2 = new StringBuilder;
        v10_2();
        v10_2.append("ScriptEntity(id=");
        v10_2.append(v0_0);
        v10_2.append(", goodsId=");
        v10_2.append(v2);
        v10_2.append(", roomScriptId=");
        v10_2.append(v4);
        v10_2.append(", content=");
        v10_2.append(v6);
        v10_2.append(", createTime=");
        v10_2.append(v7);
        v10_2.append(")");
        return v10_2.toString();
    }
}
