package com.yunke.api.home.model;
public final class SpeakInfo implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final int availableTrainingTimes;
    private final String createTime;
    private final String demoUrl;
    private final String expireTime;
    private final String headUrl;
    private final int id;
    private final String name;
    private final String resourceId;
    private final String speakId;
    private final String state;
    private final String subtitle;
    private final String updateTime;
    private final String version;
    private final String voiceAge;
    private final String voiceCategory;
    private final String voiceGender;
    private final String voiceLanguages;

    static SpeakInfo()
    {
        com.yunke.api.home.model.SpeakInfo.CREATOR = new com.yunke.api.home.model.SpeakInfo$Creator();
        return;
    }

    public SpeakInfo(int p2, String p3, String p4, String p5, int p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16, String p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "resourceId");
        this.id = p2;
        this.speakId = p3;
        this.name = p4;
        this.state = p5;
        this.availableTrainingTimes = p6;
        this.demoUrl = p7;
        this.createTime = p8;
        this.updateTime = p9;
        this.expireTime = p10;
        this.version = p11;
        this.resourceId = p12;
        this.headUrl = p13;
        this.subtitle = p14;
        this.voiceGender = p15;
        this.voiceAge = p16;
        this.voiceCategory = p17;
        this.voiceLanguages = p18;
        return;
    }

    public synthetic SpeakInfo(int p22, String p23, String p24, String p25, int p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36, String p37, String p38, int p39, kotlin.jvm.internal.DefaultConstructorMarker p40)
    {
        String v15;
        if ((p39 & 2048) == 0) {
            v15 = p33;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p39 & 4096) == 0) {
            v16 = p34;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p39 & 8192) == 0) {
            v17 = p35;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p39 & 16384) == 0) {
            v18 = p36;
        } else {
            v18 = 0;
        }
        String v19;
        if ((32768 & p39) == 0) {
            v19 = p37;
        } else {
            v19 = 0;
        }
        String v20;
        if ((p39 & 65536) == 0) {
            v20 = p38;
        } else {
            v20 = 0;
        }
        this(p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, v15, v16, v17, v18, v19, v20);
        return;
    }

    public static synthetic com.yunke.api.home.model.SpeakInfo copy$default(com.yunke.api.home.model.SpeakInfo p17, int p18, String p19, String p20, String p21, int p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, int p35, Object p36)
    {
        String v2_1;
        if ((p35 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.id;
        }
        String v3_1;
        if ((p35 & 2) == 0) {
            v3_1 = p19;
        } else {
            v3_1 = p17.speakId;
        }
        String v4_1;
        if ((p35 & 4) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.name;
        }
        String v5_1;
        if ((p35 & 8) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.state;
        }
        int v6_1;
        if ((p35 & 16) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.availableTrainingTimes;
        }
        String v7_1;
        if ((p35 & 32) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.demoUrl;
        }
        String v8_1;
        if ((p35 & 64) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.createTime;
        }
        String v9_1;
        if ((p35 & 128) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.updateTime;
        }
        String v10_1;
        if ((p35 & 256) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.expireTime;
        }
        String v11_1;
        if ((p35 & 512) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.version;
        }
        String v12_1;
        if ((p35 & 1024) == 0) {
            v12_1 = p28;
        } else {
            v12_1 = p17.resourceId;
        }
        String v13_1;
        if ((p35 & 2048) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.headUrl;
        }
        String v14_1;
        if ((p35 & 4096) == 0) {
            v14_1 = p30;
        } else {
            v14_1 = p17.subtitle;
        }
        String v15_1;
        if ((p35 & 8192) == 0) {
            v15_1 = p31;
        } else {
            v15_1 = p17.voiceGender;
        }
        String v2_3;
        com.yunke.api.home.model.SpeakInfo v18_2 = v2_1;
        if ((p35 & 16384) == 0) {
            v2_3 = p32;
        } else {
            v2_3 = p17.voiceAge;
        }
        String v1_1;
        if ((p35 & 32768) == 0) {
            v1_1 = p33;
        } else {
            v1_1 = p17.voiceCategory;
        }
        String v20_1;
        String v26_1;
        int v23_1;
        String v32_1;
        com.yunke.api.home.model.SpeakInfo v18_1;
        String v22_1;
        String v28_1;
        com.yunke.api.home.model.SpeakInfo v19_1;
        String v34_1;
        String v24_1;
        String v31_1;
        String v35_1;
        String v33_1;
        String v21_1;
        String v29_1;
        String v27_1;
        String v25_1;
        String v30_1;
        if ((p35 & 65536) == 0) {
            v35_1 = p34;
            v34_1 = v1_1;
            v19_1 = v18_2;
            v18_1 = p17;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
        } else {
            v34_1 = v1_1;
            v35_1 = p17.voiceLanguages;
            v33_1 = v2_3;
            v20_1 = v3_1;
            v21_1 = v4_1;
            v22_1 = v5_1;
            v23_1 = v6_1;
            v24_1 = v7_1;
            v25_1 = v8_1;
            v26_1 = v9_1;
            v27_1 = v10_1;
            v28_1 = v11_1;
            v29_1 = v12_1;
            v30_1 = v13_1;
            v31_1 = v14_1;
            v32_1 = v15_1;
            v19_1 = v18_2;
            v18_1 = p17;
        }
        return v18_1.copy(v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1, v32_1, v33_1, v34_1, v35_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.version;
    }

    public final String component11()
    {
        return this.resourceId;
    }

    public final String component12()
    {
        return this.headUrl;
    }

    public final String component13()
    {
        return this.subtitle;
    }

    public final String component14()
    {
        return this.voiceGender;
    }

    public final String component15()
    {
        return this.voiceAge;
    }

    public final String component16()
    {
        return this.voiceCategory;
    }

    public final String component17()
    {
        return this.voiceLanguages;
    }

    public final String component2()
    {
        return this.speakId;
    }

    public final String component3()
    {
        return this.name;
    }

    public final String component4()
    {
        return this.state;
    }

    public final int component5()
    {
        return this.availableTrainingTimes;
    }

    public final String component6()
    {
        return this.demoUrl;
    }

    public final String component7()
    {
        return this.createTime;
    }

    public final String component8()
    {
        return this.updateTime;
    }

    public final String component9()
    {
        return this.expireTime;
    }

    public final com.yunke.api.home.model.SpeakInfo copy(int p20, String p21, String p22, String p23, int p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, String p35, String p36)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "speakId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p22, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "state");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p26, "createTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "updateTime");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "version");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p30, "resourceId");
        return new com.yunke.api.home.model.SpeakInfo(p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32, p33, p34, p35, p36);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.SpeakInfo)) {
                if (this.id == ((com.yunke.api.home.model.SpeakInfo) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakId, ((com.yunke.api.home.model.SpeakInfo) p5).speakId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.SpeakInfo) p5).name)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.state, ((com.yunke.api.home.model.SpeakInfo) p5).state)) {
                                if (this.availableTrainingTimes == ((com.yunke.api.home.model.SpeakInfo) p5).availableTrainingTimes) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.demoUrl, ((com.yunke.api.home.model.SpeakInfo) p5).demoUrl)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.api.home.model.SpeakInfo) p5).createTime)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.api.home.model.SpeakInfo) p5).updateTime)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.expireTime, ((com.yunke.api.home.model.SpeakInfo) p5).expireTime)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.version, ((com.yunke.api.home.model.SpeakInfo) p5).version)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.resourceId, ((com.yunke.api.home.model.SpeakInfo) p5).resourceId)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.headUrl, ((com.yunke.api.home.model.SpeakInfo) p5).headUrl)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.subtitle, ((com.yunke.api.home.model.SpeakInfo) p5).subtitle)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceGender, ((com.yunke.api.home.model.SpeakInfo) p5).voiceGender)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceAge, ((com.yunke.api.home.model.SpeakInfo) p5).voiceAge)) {
                                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceCategory, ((com.yunke.api.home.model.SpeakInfo) p5).voiceCategory)) {
                                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceLanguages, ((com.yunke.api.home.model.SpeakInfo) p5).voiceLanguages)) {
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

    public final int getAvailableTrainingTimes()
    {
        return this.availableTrainingTimes;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDemoUrl()
    {
        return this.demoUrl;
    }

    public final String getExpireTime()
    {
        return this.expireTime;
    }

    public final String getHeadUrl()
    {
        return this.headUrl;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getResourceId()
    {
        return this.resourceId;
    }

    public final String getSpeakId()
    {
        return this.speakId;
    }

    public final String getState()
    {
        return this.state;
    }

    public final String getSubtitle()
    {
        return this.subtitle;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public final String getVersion()
    {
        return this.version;
    }

    public final String getVoiceAge()
    {
        return this.voiceAge;
    }

    public final String getVoiceCategory()
    {
        return this.voiceCategory;
    }

    public final String getVoiceGender()
    {
        return this.voiceGender;
    }

    public final String getVoiceLanguages()
    {
        return this.voiceLanguages;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((Integer.hashCode(this.id) * 31) + this.speakId.hashCode()) * 31) + this.name.hashCode()) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.availableTrainingTimes)) * 31);
        int v1_5 = this.demoUrl;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_13;
        int v0_14 = ((((((v0_7 + v1_6) * 31) + this.createTime.hashCode()) * 31) + this.updateTime.hashCode()) * 31);
        int v1_12 = this.expireTime;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_20;
        int v0_20 = ((((((v0_14 + v1_13) * 31) + this.version.hashCode()) * 31) + this.resourceId.hashCode()) * 31);
        int v1_18 = this.headUrl;
        if (v1_18 != 0) {
            v1_20 = v1_18.hashCode();
        } else {
            v1_20 = 0;
        }
        int v1_22;
        int v0_22 = ((v0_20 + v1_20) * 31);
        int v1_21 = this.subtitle;
        if (v1_21 != 0) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        int v1_24;
        int v0_25 = ((v0_22 + v1_22) * 31);
        int v1_23 = this.voiceGender;
        if (v1_23 != 0) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v1_26;
        int v0_27 = ((v0_25 + v1_24) * 31);
        int v1_25 = this.voiceAge;
        if (v1_25 != 0) {
            v1_26 = v1_25.hashCode();
        } else {
            v1_26 = 0;
        }
        int v1_29;
        int v0_30 = ((v0_27 + v1_26) * 31);
        int v1_27 = this.voiceCategory;
        if (v1_27 != 0) {
            v1_29 = v1_27.hashCode();
        } else {
            v1_29 = 0;
        }
        int v0_32 = ((v0_30 + v1_29) * 31);
        String v3_1 = this.voiceLanguages;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_32 + v2);
    }

    public String toString()
    {
        String v1_0 = this.id;
        String v2 = this.speakId;
        String v3 = this.name;
        String v4 = this.state;
        int v5 = this.availableTrainingTimes;
        String v6 = this.demoUrl;
        String v7 = this.createTime;
        String v8 = this.updateTime;
        String v9 = this.expireTime;
        String v10 = this.version;
        String v11 = this.resourceId;
        String v12 = this.headUrl;
        String v13 = this.subtitle;
        String v14 = this.voiceGender;
        String v16 = this.voiceAge;
        String v15_1 = this.voiceCategory;
        String v18_1 = this.voiceLanguages;
        String v0_3 = new StringBuilder();
        String v17 = v15_1;
        v0_3.append("SpeakInfo(id=");
        v0_3.append(v1_0);
        v0_3.append(", speakId=");
        v0_3.append(v2);
        v0_3.append(", name=");
        v0_3.append(v3);
        v0_3.append(", state=");
        v0_3.append(v4);
        v0_3.append(", availableTrainingTimes=");
        v0_3.append(v5);
        v0_3.append(", demoUrl=");
        v0_3.append(v6);
        v0_3.append(", createTime=");
        v0_3.append(v7);
        v0_3.append(", updateTime=");
        v0_3.append(v8);
        v0_3.append(", expireTime=");
        v0_3.append(v9);
        v0_3.append(", version=");
        v0_3.append(v10);
        v0_3.append(", resourceId=");
        v0_3.append(v11);
        v0_3.append(", headUrl=");
        v0_3.append(v12);
        v0_3.append(", subtitle=");
        v0_3.append(v13);
        v0_3.append(", voiceGender=");
        v0_3.append(v14);
        v0_3.append(", voiceAge=");
        v0_3.append(v16);
        v0_3.append(", voiceCategory=");
        v0_3.append(v17);
        v0_3.append(", voiceLanguages=");
        v0_3.append(v18_1);
        v0_3.append(")");
        return v0_3.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeInt(this.id);
        p1.writeString(this.speakId);
        p1.writeString(this.name);
        p1.writeString(this.state);
        p1.writeInt(this.availableTrainingTimes);
        p1.writeString(this.demoUrl);
        p1.writeString(this.createTime);
        p1.writeString(this.updateTime);
        p1.writeString(this.expireTime);
        p1.writeString(this.version);
        p1.writeString(this.resourceId);
        p1.writeString(this.headUrl);
        p1.writeString(this.subtitle);
        p1.writeString(this.voiceGender);
        p1.writeString(this.voiceAge);
        p1.writeString(this.voiceCategory);
        p1.writeString(this.voiceLanguages);
        return;
    }
}
