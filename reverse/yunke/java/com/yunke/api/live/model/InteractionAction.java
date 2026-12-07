package com.yunke.api.live.model;
public final class InteractionAction implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private String action;
    private String groupId;
    private final String id;
    private String name;
    private String platform;
    private java.util.List textDetails;
    private String value;
    private java.util.List voiceDetails;

    static InteractionAction()
    {
        com.yunke.api.live.model.InteractionAction.CREATOR = new com.yunke.api.live.model.InteractionAction$Creator();
        return;
    }

    public InteractionAction(String p2, String p3, String p4, String p5, String p6, java.util.List p7, java.util.List p8, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "platform");
        this.id = p2;
        this.name = p3;
        this.action = p4;
        this.value = p5;
        this.platform = p6;
        this.textDetails = p7;
        this.voiceDetails = p8;
        this.groupId = p9;
        return;
    }

    public synthetic InteractionAction(String p2, String p3, String p4, String p5, String p6, java.util.List p7, java.util.List p8, String p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p2 = 0;
        }
        if ((p10 & 128) != 0) {
            p9 = 0;
        }
        this(p2, p3, p4, p5, p6, p7, p8, p9);
        return;
    }

    public static synthetic com.yunke.api.live.model.InteractionAction copy$default(com.yunke.api.live.model.InteractionAction p0, String p1, String p2, String p3, String p4, String p5, java.util.List p6, java.util.List p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p9 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p9 & 4) != 0) {
            p3 = p0.action;
        }
        if ((p9 & 8) != 0) {
            p4 = p0.value;
        }
        if ((p9 & 16) != 0) {
            p5 = p0.platform;
        }
        if ((p9 & 32) != 0) {
            p6 = p0.textDetails;
        }
        if ((p9 & 64) != 0) {
            p7 = p0.voiceDetails;
        }
        if ((p9 & 128) != 0) {
            p8 = p0.groupId;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.id;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.action;
    }

    public final String component4()
    {
        return this.value;
    }

    public final String component5()
    {
        return this.platform;
    }

    public final java.util.List component6()
    {
        return this.textDetails;
    }

    public final java.util.List component7()
    {
        return this.voiceDetails;
    }

    public final String component8()
    {
        return this.groupId;
    }

    public final com.yunke.api.live.model.InteractionAction copy(String p10, String p11, String p12, String p13, String p14, java.util.List p15, java.util.List p16, String p17)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "action");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "platform");
        return new com.yunke.api.live.model.InteractionAction(p10, p11, p12, p13, p14, p15, p16, p17);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.InteractionAction)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.api.live.model.InteractionAction) p5).id)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.api.live.model.InteractionAction) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.action, ((com.yunke.api.live.model.InteractionAction) p5).action)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.api.live.model.InteractionAction) p5).value)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platform, ((com.yunke.api.live.model.InteractionAction) p5).platform)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.textDetails, ((com.yunke.api.live.model.InteractionAction) p5).textDetails)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceDetails, ((com.yunke.api.live.model.InteractionAction) p5).voiceDetails)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.groupId, ((com.yunke.api.live.model.InteractionAction) p5).groupId)) {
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

    public final String getAction()
    {
        return this.action;
    }

    public final String getGroupId()
    {
        return this.groupId;
    }

    public final String getId()
    {
        return this.id;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(this.platform);
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPlatform()
    {
        return this.platform;
    }

    public final java.util.List getTextDetails()
    {
        return this.textDetails;
    }

    public final String getValue()
    {
        return this.value;
    }

    public final java.util.List getVoiceDetails()
    {
        return this.voiceDetails;
    }

    public int hashCode()
    {
        int v0_11;
        int v0_0 = this.id;
        int v1 = 0;
        if (v0_0 != 0) {
            v0_11 = v0_0.hashCode();
        } else {
            v0_11 = 0;
        }
        int v2_3;
        int v0_4 = (((((v0_11 * 31) + this.name.hashCode()) * 31) + this.action.hashCode()) * 31);
        int v2_2 = this.value;
        if (v2_2 != 0) {
            v2_3 = v2_2.hashCode();
        } else {
            v2_3 = 0;
        }
        int v2_7;
        int v0_8 = ((((v0_4 + v2_3) * 31) + this.platform.hashCode()) * 31);
        int v2_6 = this.textDetails;
        if (v2_6 != 0) {
            v2_7 = v2_6.hashCode();
        } else {
            v2_7 = 0;
        }
        int v2_9;
        int v0_10 = ((v0_8 + v2_7) * 31);
        int v2_8 = this.voiceDetails;
        if (v2_8 != 0) {
            v2_9 = v2_8.hashCode();
        } else {
            v2_9 = 0;
        }
        int v0_13 = ((v0_10 + v2_9) * 31);
        String v3_1 = this.groupId;
        if (v3_1 != null) {
            v1 = v3_1.hashCode();
        }
        return (v0_13 + v1);
    }

    public final void setAction(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.action = p2;
        return;
    }

    public final void setGroupId(String p1)
    {
        this.groupId = p1;
        return;
    }

    public final void setName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.name = p2;
        return;
    }

    public final void setPlatform(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platform = p2;
        return;
    }

    public final void setTextDetails(java.util.List p1)
    {
        this.textDetails = p1;
        return;
    }

    public final void setValue(String p1)
    {
        this.value = p1;
        return;
    }

    public final void setVoiceDetails(java.util.List p1)
    {
        this.voiceDetails = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.name;
        String v1 = this.action;
        String v2 = this.value;
        java.util.List v3 = this.textDetails;
        String v6_3 = this.voiceDetails;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append("IA( name=\'");
        v4_1.append(v0_0);
        v4_1.append("\', action=\'");
        v4_1.append(v1);
        v4_1.append("\', value=");
        v4_1.append(v2);
        v4_1.append(", texts=");
        v4_1.append(v3);
        v4_1.append(", voices=");
        v4_1.append(v6_3);
        v4_1.append(")");
        return v4_1.toString();
    }

    public void writeToParcel(android.os.Parcel p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "out");
        p5.writeString(this.id);
        p5.writeString(this.name);
        p5.writeString(this.action);
        p5.writeString(this.value);
        p5.writeString(this.platform);
        java.util.Iterator v0_2 = this.textDetails;
        if (v0_2 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_2.size());
            java.util.Iterator v0_4 = v0_2.iterator();
            while (v0_4.hasNext()) {
                ((com.yunke.api.live.model.InteractionReplyDetail) v0_4.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        java.util.Iterator v0_5 = this.voiceDetails;
        if (v0_5 != null) {
            p5.writeInt(1);
            p5.writeInt(v0_5.size());
            java.util.Iterator v0_6 = v0_5.iterator();
            while (v0_6.hasNext()) {
                ((com.yunke.api.live.model.InteractionReplyDetail) v0_6.next()).writeToParcel(p5, p6);
            }
        } else {
            p5.writeInt(0);
        }
        p5.writeString(this.groupId);
        return;
    }
}
