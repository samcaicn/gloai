package com.yunke.api.home.model;
public final class LiveScriptEntity {
    private final long createTime;
    private final long id;
    private final String name;
    private final String speakerId;
    private final String speakerName;
    private final String speakerResourceId;
    private final String speakerVersion;
    private final long updateTime;

    public LiveScriptEntity(long p2, String p4, String p5, String p6, String p7, String p8, long p9, long p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "speakerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "speakerVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "speakerResourceId");
        this.id = p2;
        this.name = p4;
        this.speakerId = p5;
        this.speakerName = p6;
        this.speakerVersion = p7;
        this.speakerResourceId = p8;
        this.createTime = p9;
        this.updateTime = p11;
        return;
    }

    public synthetic LiveScriptEntity(long p16, String p18, String p19, String p20, String p21, String p22, long p23, long p25, int p27, kotlin.jvm.internal.DefaultConstructorMarker p28)
    {
        long v4;
        if ((p27 & 1) == 0) {
            v4 = p16;
        } else {
            v4 = 0;
        }
        String v8;
        if ((p27 & 8) == 0) {
            v8 = p20;
        } else {
            v8 = "";
        }
        long v11;
        if ((p27 & 64) == 0) {
            v11 = p23;
        } else {
            v11 = System.currentTimeMillis();
        }
        long v13;
        if ((p27 & 128) == 0) {
            v13 = p25;
        } else {
            v13 = System.currentTimeMillis();
        }
        this(v4, p18, p19, v8, p21, p22, v11, v13);
        return;
    }

    public static synthetic com.yunke.api.home.model.LiveScriptEntity copy$default(com.yunke.api.home.model.LiveScriptEntity p12, long p13, String p15, String p16, String p17, String p18, String p19, long p20, long p22, int p24, Object p25)
    {
        if ((p24 & 1) != 0) {
            p13 = p12.id;
        }
        String v3;
        if ((p24 & 2) == 0) {
            v3 = p15;
        } else {
            v3 = p12.name;
        }
        String v4;
        if ((p24 & 4) == 0) {
            v4 = p16;
        } else {
            v4 = p12.speakerId;
        }
        String v5;
        if ((p24 & 8) == 0) {
            v5 = p17;
        } else {
            v5 = p12.speakerName;
        }
        String v6;
        if ((p24 & 16) == 0) {
            v6 = p18;
        } else {
            v6 = p12.speakerVersion;
        }
        String v7;
        if ((p24 & 32) == 0) {
            v7 = p19;
        } else {
            v7 = p12.speakerResourceId;
        }
        long v8;
        if ((p24 & 64) == 0) {
            v8 = p20;
        } else {
            v8 = p12.createTime;
        }
        long v10;
        if ((p24 & 128) == 0) {
            v10 = p22;
        } else {
            v10 = p12.updateTime;
        }
        return p12.copy(p13, v3, v4, v5, v6, v7, v8, v10);
    }

    public final long component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.speakerId;
    }

    public final String component4()
    {
        return this.speakerName;
    }

    public final String component5()
    {
        return this.speakerVersion;
    }

    public final String component6()
    {
        return this.speakerResourceId;
    }

    public final long component7()
    {
        return this.createTime;
    }

    public final long component8()
    {
        return this.updateTime;
    }

    public final com.yunke.api.home.model.LiveScriptEntity copy(long p13, String p15, String p16, String p17, String p18, String p19, long p20, long p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p17, "speakerName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "speakerVersion");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "speakerResourceId");
        return new com.yunke.api.home.model.LiveScriptEntity(p13, p15, p16, p17, p18, p19, p20, p22);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.api.home.model.LiveScriptEntity)) {
                if (this.id == ((com.yunke.api.home.model.LiveScriptEntity) p8).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.LiveScriptEntity) p8).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.api.home.model.LiveScriptEntity) p8).speakerId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerName, ((com.yunke.api.home.model.LiveScriptEntity) p8).speakerName)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerVersion, ((com.yunke.api.home.model.LiveScriptEntity) p8).speakerVersion)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerResourceId, ((com.yunke.api.home.model.LiveScriptEntity) p8).speakerResourceId)) {
                                        if (this.createTime == ((com.yunke.api.home.model.LiveScriptEntity) p8).createTime) {
                                            if (this.updateTime == ((com.yunke.api.home.model.LiveScriptEntity) p8).updateTime) {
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

    public final long getCreateTime()
    {
        return this.createTime;
    }

    public final long getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public final String getSpeakerName()
    {
        return this.speakerName;
    }

    public final String getSpeakerResourceId()
    {
        return this.speakerResourceId;
    }

    public final String getSpeakerVersion()
    {
        return this.speakerVersion;
    }

    public final long getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        return ((((((((((((((Long.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.speakerId.hashCode()) * 31) + this.speakerName.hashCode()) * 31) + this.speakerVersion.hashCode()) * 31) + this.speakerResourceId.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.updateTime));
    }

    public String toString()
    {
        String v0_0 = this.id;
        String v2 = this.name;
        String v3 = this.speakerId;
        String v4 = this.speakerName;
        String v5 = this.speakerVersion;
        String v6 = this.speakerResourceId;
        long v7 = this.createTime;
        long v9 = this.updateTime;
        String v12_2 = new StringBuilder;
        v12_2();
        v12_2.append("LiveScriptEntity(id=");
        v12_2.append(v0_0);
        v12_2.append(", name=");
        v12_2.append(v2);
        v12_2.append(", speakerId=");
        v12_2.append(v3);
        v12_2.append(", speakerName=");
        v12_2.append(v4);
        v12_2.append(", speakerVersion=");
        v12_2.append(v5);
        v12_2.append(", speakerResourceId=");
        v12_2.append(v6);
        v12_2.append(", createTime=");
        v12_2.append(v7);
        v12_2.append(", updateTime=");
        v12_2.append(v9);
        v12_2.append(")");
        return v12_2.toString();
    }
}
