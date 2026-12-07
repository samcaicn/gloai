package com.yunke.api.home.model;
public final class PublicVoiceItem {
    private final String age;
    private final String avatar;
    private final String categories;
    private final String createTime;
    private final String description;
    private final String doubaoSpeakerIntId;
    private final String gender;
    private final int id;
    private final String languages;
    private final String name;
    private final String resourceId;
    private final String speakerId;
    private final String status;
    private final String trialUrl;
    private final String updateTime;

    public PublicVoiceItem(int p2, String p3, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, String p12, String p13, String p14, String p15, String p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "name");
        this.id = p2;
        this.speakerId = p3;
        this.doubaoSpeakerIntId = p4;
        this.name = p5;
        this.avatar = p6;
        this.gender = p7;
        this.age = p8;
        this.categories = p9;
        this.languages = p10;
        this.description = p11;
        this.status = p12;
        this.trialUrl = p13;
        this.resourceId = p14;
        this.createTime = p15;
        this.updateTime = p16;
        return;
    }

    public synthetic PublicVoiceItem(int p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        String v6;
        if ((p35 & 4) == 0) {
            v6 = p22;
        } else {
            v6 = 0;
        }
        String v8;
        if ((p35 & 16) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        String v9;
        if ((p35 & 32) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        String v10;
        if ((p35 & 64) == 0) {
            v10 = p26;
        } else {
            v10 = 0;
        }
        String v11;
        if ((p35 & 128) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        String v12;
        if ((p35 & 256) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        String v13;
        if ((p35 & 512) == 0) {
            v13 = p29;
        } else {
            v13 = 0;
        }
        String v14;
        if ((p35 & 1024) == 0) {
            v14 = p30;
        } else {
            v14 = 0;
        }
        String v15;
        if ((p35 & 2048) == 0) {
            v15 = p31;
        } else {
            v15 = 0;
        }
        String v16;
        if ((p35 & 4096) == 0) {
            v16 = p32;
        } else {
            v16 = 0;
        }
        String v17;
        if ((p35 & 8192) == 0) {
            v17 = p33;
        } else {
            v17 = 0;
        }
        String v18;
        if ((p35 & 16384) == 0) {
            v18 = p34;
        } else {
            v18 = 0;
        }
        this(p20, p21, v6, p23, v8, v9, v10, v11, v12, v13, v14, v15, v16, v17, v18);
        return;
    }

    public static synthetic com.yunke.api.home.model.PublicVoiceItem copy$default(com.yunke.api.home.model.PublicVoiceItem p16, int p17, String p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, int p32, Object p33)
    {
        int v2_1;
        if ((p32 & 1) == 0) {
            v2_1 = p17;
        } else {
            v2_1 = p16.id;
        }
        String v3_1;
        if ((p32 & 2) == 0) {
            v3_1 = p18;
        } else {
            v3_1 = p16.speakerId;
        }
        String v4_1;
        if ((p32 & 4) == 0) {
            v4_1 = p19;
        } else {
            v4_1 = p16.doubaoSpeakerIntId;
        }
        String v5_1;
        if ((p32 & 8) == 0) {
            v5_1 = p20;
        } else {
            v5_1 = p16.name;
        }
        String v6_1;
        if ((p32 & 16) == 0) {
            v6_1 = p21;
        } else {
            v6_1 = p16.avatar;
        }
        String v7_1;
        if ((p32 & 32) == 0) {
            v7_1 = p22;
        } else {
            v7_1 = p16.gender;
        }
        String v8_1;
        if ((p32 & 64) == 0) {
            v8_1 = p23;
        } else {
            v8_1 = p16.age;
        }
        String v9_1;
        if ((p32 & 128) == 0) {
            v9_1 = p24;
        } else {
            v9_1 = p16.categories;
        }
        String v10_1;
        if ((p32 & 256) == 0) {
            v10_1 = p25;
        } else {
            v10_1 = p16.languages;
        }
        String v11_1;
        if ((p32 & 512) == 0) {
            v11_1 = p26;
        } else {
            v11_1 = p16.description;
        }
        String v12_1;
        if ((p32 & 1024) == 0) {
            v12_1 = p27;
        } else {
            v12_1 = p16.status;
        }
        String v13_1;
        if ((p32 & 2048) == 0) {
            v13_1 = p28;
        } else {
            v13_1 = p16.trialUrl;
        }
        String v14_1;
        if ((p32 & 4096) == 0) {
            v14_1 = p29;
        } else {
            v14_1 = p16.resourceId;
        }
        String v15_1;
        if ((p32 & 8192) == 0) {
            v15_1 = p30;
        } else {
            v15_1 = p16.createTime;
        }
        String v32_1;
        if ((p32 & 16384) == 0) {
            v32_1 = p31;
        } else {
            v32_1 = p16.updateTime;
        }
        return p16.copy(v2_1, v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v32_1);
    }

    public final int component1()
    {
        return this.id;
    }

    public final String component10()
    {
        return this.description;
    }

    public final String component11()
    {
        return this.status;
    }

    public final String component12()
    {
        return this.trialUrl;
    }

    public final String component13()
    {
        return this.resourceId;
    }

    public final String component14()
    {
        return this.createTime;
    }

    public final String component15()
    {
        return this.updateTime;
    }

    public final String component2()
    {
        return this.speakerId;
    }

    public final String component3()
    {
        return this.doubaoSpeakerIntId;
    }

    public final String component4()
    {
        return this.name;
    }

    public final String component5()
    {
        return this.avatar;
    }

    public final String component6()
    {
        return this.gender;
    }

    public final String component7()
    {
        return this.age;
    }

    public final String component8()
    {
        return this.categories;
    }

    public final String component9()
    {
        return this.languages;
    }

    public final com.yunke.api.home.model.PublicVoiceItem copy(int p18, String p19, String p20, String p21, String p22, String p23, String p24, String p25, String p26, String p27, String p28, String p29, String p30, String p31, String p32)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "name");
        return new com.yunke.api.home.model.PublicVoiceItem(p18, p19, p20, p21, p22, p23, p24, p25, p26, p27, p28, p29, p30, p31, p32);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.PublicVoiceItem)) {
                if (this.id == ((com.yunke.api.home.model.PublicVoiceItem) p5).id) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.speakerId, ((com.yunke.api.home.model.PublicVoiceItem) p5).speakerId)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.doubaoSpeakerIntId, ((com.yunke.api.home.model.PublicVoiceItem) p5).doubaoSpeakerIntId)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.home.model.PublicVoiceItem) p5).name)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.avatar, ((com.yunke.api.home.model.PublicVoiceItem) p5).avatar)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.gender, ((com.yunke.api.home.model.PublicVoiceItem) p5).gender)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.age, ((com.yunke.api.home.model.PublicVoiceItem) p5).age)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.categories, ((com.yunke.api.home.model.PublicVoiceItem) p5).categories)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.languages, ((com.yunke.api.home.model.PublicVoiceItem) p5).languages)) {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.api.home.model.PublicVoiceItem) p5).description)) {
                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.status, ((com.yunke.api.home.model.PublicVoiceItem) p5).status)) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.trialUrl, ((com.yunke.api.home.model.PublicVoiceItem) p5).trialUrl)) {
                                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.resourceId, ((com.yunke.api.home.model.PublicVoiceItem) p5).resourceId)) {
                                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.createTime, ((com.yunke.api.home.model.PublicVoiceItem) p5).createTime)) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.updateTime, ((com.yunke.api.home.model.PublicVoiceItem) p5).updateTime)) {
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
            return 1;
        }
    }

    public final String getAge()
    {
        return this.age;
    }

    public final String getAvatar()
    {
        return this.avatar;
    }

    public final String getCategories()
    {
        return this.categories;
    }

    public final String getCreateTime()
    {
        return this.createTime;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final String getDoubaoSpeakerIntId()
    {
        return this.doubaoSpeakerIntId;
    }

    public final String getGender()
    {
        return this.gender;
    }

    public final int getId()
    {
        return this.id;
    }

    public final String getLanguages()
    {
        return this.languages;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getResourceId()
    {
        return this.resourceId;
    }

    public final String getSpeakerId()
    {
        return this.speakerId;
    }

    public final String getStatus()
    {
        return this.status;
    }

    public final String getTrialUrl()
    {
        return this.trialUrl;
    }

    public final String getUpdateTime()
    {
        return this.updateTime;
    }

    public int hashCode()
    {
        int v1_0;
        int v0_24 = (((Integer.hashCode(this.id) * 31) + this.speakerId.hashCode()) * 31);
        int v1_25 = this.doubaoSpeakerIntId;
        int v2 = 0;
        if (v1_25 != 0) {
            v1_0 = v1_25.hashCode();
        } else {
            v1_0 = 0;
        }
        int v1_4;
        int v0_5 = ((((v0_24 + v1_0) * 31) + this.name.hashCode()) * 31);
        int v1_3 = this.avatar;
        if (v1_3 != 0) {
            v1_4 = v1_3.hashCode();
        } else {
            v1_4 = 0;
        }
        int v1_6;
        int v0_7 = ((v0_5 + v1_4) * 31);
        int v1_5 = this.gender;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v1_8;
        int v0_10 = ((v0_7 + v1_6) * 31);
        int v1_7 = this.age;
        if (v1_7 != 0) {
            v1_8 = v1_7.hashCode();
        } else {
            v1_8 = 0;
        }
        int v1_11;
        int v0_12 = ((v0_10 + v1_8) * 31);
        int v1_10 = this.categories;
        if (v1_10 != 0) {
            v1_11 = v1_10.hashCode();
        } else {
            v1_11 = 0;
        }
        int v1_13;
        int v0_14 = ((v0_12 + v1_11) * 31);
        int v1_12 = this.languages;
        if (v1_12 != 0) {
            v1_13 = v1_12.hashCode();
        } else {
            v1_13 = 0;
        }
        int v1_16;
        int v0_16 = ((v0_14 + v1_13) * 31);
        int v1_14 = this.description;
        if (v1_14 != 0) {
            v1_16 = v1_14.hashCode();
        } else {
            v1_16 = 0;
        }
        int v1_18;
        int v0_18 = ((v0_16 + v1_16) * 31);
        int v1_17 = this.status;
        if (v1_17 != 0) {
            v1_18 = v1_17.hashCode();
        } else {
            v1_18 = 0;
        }
        int v1_20;
        int v0_21 = ((v0_18 + v1_18) * 31);
        int v1_19 = this.trialUrl;
        if (v1_19 != 0) {
            v1_20 = v1_19.hashCode();
        } else {
            v1_20 = 0;
        }
        int v1_22;
        int v0_23 = ((v0_21 + v1_20) * 31);
        int v1_21 = this.resourceId;
        if (v1_21 != 0) {
            v1_22 = v1_21.hashCode();
        } else {
            v1_22 = 0;
        }
        int v1_24;
        int v0_26 = ((v0_23 + v1_22) * 31);
        int v1_23 = this.createTime;
        if (v1_23 != 0) {
            v1_24 = v1_23.hashCode();
        } else {
            v1_24 = 0;
        }
        int v0_28 = ((v0_26 + v1_24) * 31);
        String v3_1 = this.updateTime;
        if (v3_1 != null) {
            v2 = v3_1.hashCode();
        }
        return (v0_28 + v2);
    }

    public String toString()
    {
        int v1 = this.id;
        String v2 = this.speakerId;
        String v3 = this.doubaoSpeakerIntId;
        String v4 = this.name;
        String v5 = this.avatar;
        String v6 = this.gender;
        String v7 = this.age;
        String v8 = this.categories;
        String v9 = this.languages;
        String v10 = this.description;
        String v11 = this.status;
        String v12 = this.trialUrl;
        String v13 = this.resourceId;
        String v14 = this.createTime;
        String v0_1 = this.updateTime;
        StringBuilder v15_1 = new StringBuilder();
        String v16_1 = v0_1;
        v15_1.append("PublicVoiceItem(id=");
        v15_1.append(v1);
        v15_1.append(", speakerId=");
        v15_1.append(v2);
        v15_1.append(", doubaoSpeakerIntId=");
        v15_1.append(v3);
        v15_1.append(", name=");
        v15_1.append(v4);
        v15_1.append(", avatar=");
        v15_1.append(v5);
        v15_1.append(", gender=");
        v15_1.append(v6);
        v15_1.append(", age=");
        v15_1.append(v7);
        v15_1.append(", categories=");
        v15_1.append(v8);
        v15_1.append(", languages=");
        v15_1.append(v9);
        v15_1.append(", description=");
        v15_1.append(v10);
        v15_1.append(", status=");
        v15_1.append(v11);
        v15_1.append(", trialUrl=");
        v15_1.append(v12);
        v15_1.append(", resourceId=");
        v15_1.append(v13);
        v15_1.append(", createTime=");
        v15_1.append(v14);
        v15_1.append(", updateTime=");
        v15_1.append(v16_1);
        v15_1.append(")");
        return v15_1.toString();
    }
}
