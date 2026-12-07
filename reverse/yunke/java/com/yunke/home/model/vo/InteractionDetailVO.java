package com.yunke.home.model.vo;
public final class InteractionDetailVO implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private Long duration;
    private final com.yunke.home.model.db.table.InteractionMaterialEntity interactionMaterialEntity;
    private final String typeName;
    private final java.util.List voiceEntities;

    static InteractionDetailVO()
    {
        com.yunke.home.model.vo.InteractionDetailVO.CREATOR = new com.yunke.home.model.vo.InteractionDetailVO$Creator();
        return;
    }

    public InteractionDetailVO(String p2, com.yunke.home.model.db.table.InteractionMaterialEntity p3, java.util.List p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "interactionMaterialEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "voiceEntities");
        this.typeName = p2;
        this.interactionMaterialEntity = p3;
        this.voiceEntities = p4;
        this.duration = Long.valueOf(0);
        return;
    }

    public synthetic InteractionDetailVO(String p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, java.util.List p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 4) != 0) {
            p3 = kotlin.collections.o.j();
        }
        this(p1, p2, p3);
        return;
    }

    public static synthetic com.yunke.home.model.vo.InteractionDetailVO copy$default(com.yunke.home.model.vo.InteractionDetailVO p0, String p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, java.util.List p3, int p4, Object p5)
    {
        if ((p4 & 1) != 0) {
            p1 = p0.typeName;
        }
        if ((p4 & 2) != 0) {
            p2 = p0.interactionMaterialEntity;
        }
        if ((p4 & 4) != 0) {
            p3 = p0.voiceEntities;
        }
        return p0.copy(p1, p2, p3);
    }

    private static synthetic void getDuration$annotations()
    {
        return;
    }

    public final String component1()
    {
        return this.typeName;
    }

    public final com.yunke.home.model.db.table.InteractionMaterialEntity component2()
    {
        return this.interactionMaterialEntity;
    }

    public final java.util.List component3()
    {
        return this.voiceEntities;
    }

    public final com.yunke.home.model.vo.InteractionDetailVO copy(String p1, com.yunke.home.model.db.table.InteractionMaterialEntity p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "typeName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "interactionMaterialEntity");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "voiceEntities");
        com.yunke.home.model.vo.InteractionDetailVO v0_3 = new com.yunke.home.model.vo.InteractionDetailVO;
        v0_3(p1, p2, p3);
        return v0_3;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.InteractionDetailVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.typeName, ((com.yunke.home.model.vo.InteractionDetailVO) p5).typeName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.interactionMaterialEntity, ((com.yunke.home.model.vo.InteractionDetailVO) p5).interactionMaterialEntity)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.voiceEntities, ((com.yunke.home.model.vo.InteractionDetailVO) p5).voiceEntities)) {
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

    public final long getDuration()
    {
        Long v0_0 = this.duration;
        if (v0_0 != null) {
            long v2 = 0;
            if (v0_0.longValue() == 0) {
                Long v0_6 = this.voiceEntities.iterator();
                while (v0_6.hasNext()) {
                    v2 += ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v0_6.next()).getDuration();
                }
                this.duration = Long.valueOf(v2);
            }
        }
        Long v6_1 = this.duration;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v6_1);
        return v6_1.longValue();
    }

    public final com.yunke.home.model.db.table.InteractionMaterialEntity getInteractionMaterialEntity()
    {
        return this.interactionMaterialEntity;
    }

    public final String getTypeName()
    {
        return this.typeName;
    }

    public final java.util.List getVoiceEntities()
    {
        return this.voiceEntities;
    }

    public int hashCode()
    {
        return ((((this.typeName.hashCode() * 31) + this.interactionMaterialEntity.hashCode()) * 31) + this.voiceEntities.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.typeName;
        com.yunke.home.model.db.table.InteractionMaterialEntity v1 = this.interactionMaterialEntity;
        String v4_3 = this.voiceEntities;
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("InteractionDetailVO(typeName=");
        v2_1.append(v0_0);
        v2_1.append(", interactionMaterialEntity=");
        v2_1.append(v1);
        v2_1.append(", voiceEntities=");
        v2_1.append(v4_3);
        v2_1.append(")");
        return v2_1.toString();
    }

    public void writeToParcel(android.os.Parcel p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "out");
        p2.writeString(this.typeName);
        this.interactionMaterialEntity.writeToParcel(p2, p3);
        java.util.Iterator v1_2 = this.voiceEntities;
        p2.writeInt(v1_2.size());
        java.util.Iterator v1_1 = v1_2.iterator();
        while (v1_1.hasNext()) {
            ((com.yunke.home.model.db.table.InteractionMaterialVoiceEntity) v1_1.next()).writeToParcel(p2, p3);
        }
        return;
    }
}
