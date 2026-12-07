package com.yunke.earphonehub;
public final class HubAvailability implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.HubAvailability$Companion Companion = None;
    private static final int VERSION = 1;
    private final boolean aiTaskRunning;
    private final com.yunke.earphonehub.CapabilityStatus ambientAudio;
    private final com.yunke.earphonehub.CapabilityStatus ambientRecording;
    private final boolean businessOccupied;
    private final com.yunke.earphonehub.CapabilityStatus buttonFocus;
    private final com.yunke.earphonehub.CapabilityStatus callAudio;
    private final com.yunke.earphonehub.CapabilityStatus callRecording;

    static HubAvailability()
    {
        com.yunke.earphonehub.HubAvailability.Companion = new com.yunke.earphonehub.HubAvailability$Companion(0);
        com.yunke.earphonehub.HubAvailability.CREATOR = new com.yunke.earphonehub.HubAvailability$Companion$CREATOR$1();
        return;
    }

    public HubAvailability(com.yunke.earphonehub.CapabilityStatus p1, com.yunke.earphonehub.CapabilityStatus p2, com.yunke.earphonehub.CapabilityStatus p3, com.yunke.earphonehub.CapabilityStatus p4, com.yunke.earphonehub.CapabilityStatus p5, boolean p6, boolean p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        this.callRecording = p1;
        this.ambientRecording = p2;
        this.callAudio = p3;
        this.ambientAudio = p4;
        this.buttonFocus = p5;
        this.businessOccupied = p6;
        this.aiTaskRunning = p7;
        return;
    }

    public static synthetic com.yunke.earphonehub.HubAvailability copy$default(com.yunke.earphonehub.HubAvailability p0, com.yunke.earphonehub.CapabilityStatus p1, com.yunke.earphonehub.CapabilityStatus p2, com.yunke.earphonehub.CapabilityStatus p3, com.yunke.earphonehub.CapabilityStatus p4, com.yunke.earphonehub.CapabilityStatus p5, boolean p6, boolean p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.callRecording;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.ambientRecording;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.callAudio;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.ambientAudio;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.buttonFocus;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.businessOccupied;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.aiTaskRunning;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final com.yunke.earphonehub.CapabilityStatus audio(int p2)
    {
        if (p2 == 1) {
            return this.callAudio;
        } else {
            if (p2 == 2) {
                return this.ambientAudio;
            } else {
                return 0;
            }
        }
    }

    public final com.yunke.earphonehub.CapabilityStatus component1()
    {
        return this.callRecording;
    }

    public final com.yunke.earphonehub.CapabilityStatus component2()
    {
        return this.ambientRecording;
    }

    public final com.yunke.earphonehub.CapabilityStatus component3()
    {
        return this.callAudio;
    }

    public final com.yunke.earphonehub.CapabilityStatus component4()
    {
        return this.ambientAudio;
    }

    public final com.yunke.earphonehub.CapabilityStatus component5()
    {
        return this.buttonFocus;
    }

    public final boolean component6()
    {
        return this.businessOccupied;
    }

    public final boolean component7()
    {
        return this.aiTaskRunning;
    }

    public final com.yunke.earphonehub.HubAvailability copy(com.yunke.earphonehub.CapabilityStatus p1, com.yunke.earphonehub.CapabilityStatus p2, com.yunke.earphonehub.CapabilityStatus p3, com.yunke.earphonehub.CapabilityStatus p4, com.yunke.earphonehub.CapabilityStatus p5, boolean p6, boolean p7)
    {
        p1.getClass();
        p2.getClass();
        p3.getClass();
        p4.getClass();
        p5.getClass();
        return new com.yunke.earphonehub.HubAvailability(p1, p2, p3, p4, p5, p6, p7);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.earphonehub.HubAvailability)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.callRecording, ((com.yunke.earphonehub.HubAvailability) p5).callRecording)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.ambientRecording, ((com.yunke.earphonehub.HubAvailability) p5).ambientRecording)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.callAudio, ((com.yunke.earphonehub.HubAvailability) p5).callAudio)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.ambientAudio, ((com.yunke.earphonehub.HubAvailability) p5).ambientAudio)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.buttonFocus, ((com.yunke.earphonehub.HubAvailability) p5).buttonFocus)) {
                                    if (this.businessOccupied == ((com.yunke.earphonehub.HubAvailability) p5).businessOccupied) {
                                        if (this.aiTaskRunning == ((com.yunke.earphonehub.HubAvailability) p5).aiTaskRunning) {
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
            return 1;
        }
    }

    public final boolean getAiTaskRunning()
    {
        return this.aiTaskRunning;
    }

    public final com.yunke.earphonehub.CapabilityStatus getAmbientAudio()
    {
        return this.ambientAudio;
    }

    public final com.yunke.earphonehub.CapabilityStatus getAmbientRecording()
    {
        return this.ambientRecording;
    }

    public final boolean getBusinessOccupied()
    {
        return this.businessOccupied;
    }

    public final com.yunke.earphonehub.CapabilityStatus getButtonFocus()
    {
        return this.buttonFocus;
    }

    public final com.yunke.earphonehub.CapabilityStatus getCallAudio()
    {
        return this.callAudio;
    }

    public final com.yunke.earphonehub.CapabilityStatus getCallRecording()
    {
        return this.callRecording;
    }

    public int hashCode()
    {
        return (Boolean.hashCode(this.aiTaskRunning) + qq0.c(((this.buttonFocus.hashCode() + ((this.ambientAudio.hashCode() + ((this.callAudio.hashCode() + ((this.ambientRecording.hashCode() + (this.callRecording.hashCode() * 31)) * 31)) * 31)) * 31)) * int v1), 31, this.businessOccupied));
    }

    public final com.yunke.earphonehub.CapabilityStatus recording(int p2)
    {
        if (p2 == 1) {
            return this.callRecording;
        } else {
            if (p2 == 2) {
                return this.ambientRecording;
            } else {
                return 0;
            }
        }
    }

    public String toString()
    {
        String v0_0 = this.callRecording;
        com.yunke.earphonehub.CapabilityStatus v1 = this.ambientRecording;
        com.yunke.earphonehub.CapabilityStatus v2 = this.callAudio;
        com.yunke.earphonehub.CapabilityStatus v3 = this.ambientAudio;
        com.yunke.earphonehub.CapabilityStatus v4 = this.buttonFocus;
        boolean v5 = this.businessOccupied;
        String v8_2 = this.aiTaskRunning;
        StringBuilder v6_1 = new StringBuilder("HubAvailability(callRecording=");
        v6_1.append(v0_0);
        v6_1.append(", ambientRecording=");
        v6_1.append(v1);
        v6_1.append(", callAudio=");
        v6_1.append(v2);
        v6_1.append(", ambientAudio=");
        v6_1.append(v3);
        v6_1.append(", buttonFocus=");
        v6_1.append(v4);
        v6_1.append(", businessOccupied=");
        v6_1.append(v5);
        v6_1.append(", aiTaskRunning=");
        return ee.m(v6_1, v8_2, ")");
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(1);
        int v0_1 = p4.dataPosition();
        p4.writeInt(0);
        int v1_1 = p4.dataPosition();
        this.callRecording.writeToParcel(p4, p5);
        this.ambientRecording.writeToParcel(p4, p5);
        this.callAudio.writeToParcel(p4, p5);
        this.ambientAudio.writeToParcel(p4, p5);
        this.buttonFocus.writeToParcel(p4, p5);
        com.yunke.earphonehub.VersionedParcelKt.writeBool(p4, this.businessOccupied);
        com.yunke.earphonehub.VersionedParcelKt.writeBool(p4, this.aiTaskRunning);
        int v3_2 = p4.dataPosition();
        p4.setDataPosition(v0_1);
        p4.writeInt((v3_2 - v1_1));
        p4.setDataPosition(v3_2);
        return;
    }
}
