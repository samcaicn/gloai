package com.yunke.earphonehub;
public final class EarphoneState implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR = None;
    public static final com.yunke.earphonehub.EarphoneState$Companion Companion = None;
    private static final com.yunke.earphonehub.EarphoneState DISCONNECTED = None;
    private static final int VERSION = 2;
    private final boolean authed;
    private final int batteryCase;
    private final int batteryLeft;
    private final int batteryRight;
    private final int bothEarsWorn;
    private final int callBluetoothConnected;
    private final long callConnectedAtMs;
    private final int callState;
    private final String deviceName;
    private final String firmwareVersion;
    private final int link;
    private final boolean phoneInCall;

    static EarphoneState()
    {
        com.yunke.earphonehub.EarphoneState.Companion = new com.yunke.earphonehub.EarphoneState$Companion(0);
        com.yunke.earphonehub.EarphoneState.DISCONNECTED = new com.yunke.earphonehub.EarphoneState(0, 0, "", 0, -1, -1, -1, -1, -1, 0, 0, 0, 3072, 0);
        com.yunke.earphonehub.EarphoneState.CREATOR = new com.yunke.earphonehub.EarphoneState$Companion$CREATOR$1();
        return;
    }

    public EarphoneState(int p1, boolean p2, String p3, String p4, int p5, int p6, int p7, int p8, int p9, boolean p10, int p11, long p12)
    {
        p3.getClass();
        this.link = p1;
        this.authed = p2;
        this.deviceName = p3;
        this.firmwareVersion = p4;
        this.batteryLeft = p5;
        this.batteryRight = p6;
        this.batteryCase = p7;
        this.bothEarsWorn = p8;
        this.callBluetoothConnected = p9;
        this.phoneInCall = p10;
        this.callState = p11;
        this.callConnectedAtMs = p12;
        return;
    }

    public synthetic EarphoneState(int p17, boolean p18, String p19, String p20, int p21, int p22, int p23, int p24, int p25, boolean p26, int p27, long p28, int p30, kotlin.jvm.internal.DefaultConstructorMarker p31)
    {
        int v13;
        if ((p30 & 1024) == 0) {
            v13 = p27;
        } else {
            int v1_1;
            if (!p26) {
                v1_1 = 0;
            } else {
                v1_1 = -1;
            }
            v13 = v1_1;
        }
        long v14;
        if ((p30 & 2048) == 0) {
            v14 = p28;
        } else {
            v14 = 0;
        }
        this(p17, p18, p19, p20, p21, p22, p23, p24, p25, p26, v13, v14);
        return;
    }

    public static final synthetic com.yunke.earphonehub.EarphoneState access$getDISCONNECTED$cp()
    {
        return com.yunke.earphonehub.EarphoneState.DISCONNECTED;
    }

    public static synthetic com.yunke.earphonehub.EarphoneState copy$default(com.yunke.earphonehub.EarphoneState p14, int p15, boolean p16, String p17, String p18, int p19, int p20, int p21, int p22, int p23, boolean p24, int p25, long p26, int p28, Object p29)
    {
        int v1_1;
        if ((p28 & 1) == 0) {
            v1_1 = p15;
        } else {
            v1_1 = p14.link;
        }
        boolean v2_1;
        if ((p28 & 2) == 0) {
            v2_1 = p16;
        } else {
            v2_1 = p14.authed;
        }
        String v3_0;
        if ((p28 & 4) == 0) {
            v3_0 = p17;
        } else {
            v3_0 = p14.deviceName;
        }
        String v4_1;
        if ((p28 & 8) == 0) {
            v4_1 = p18;
        } else {
            v4_1 = p14.firmwareVersion;
        }
        int v5_1;
        if ((p28 & 16) == 0) {
            v5_1 = p19;
        } else {
            v5_1 = p14.batteryLeft;
        }
        int v6_1;
        if ((p28 & 32) == 0) {
            v6_1 = p20;
        } else {
            v6_1 = p14.batteryRight;
        }
        int v7_1;
        if ((p28 & 64) == 0) {
            v7_1 = p21;
        } else {
            v7_1 = p14.batteryCase;
        }
        int v8_1;
        if ((p28 & 128) == 0) {
            v8_1 = p22;
        } else {
            v8_1 = p14.bothEarsWorn;
        }
        int v9_1;
        if ((p28 & 256) == 0) {
            v9_1 = p23;
        } else {
            v9_1 = p14.callBluetoothConnected;
        }
        boolean v10_1;
        if ((p28 & 512) == 0) {
            v10_1 = p24;
        } else {
            v10_1 = p14.phoneInCall;
        }
        int v11_1;
        if ((p28 & 1024) == 0) {
            v11_1 = p25;
        } else {
            v11_1 = p14.callState;
        }
        long v27;
        if ((p28 & 2048) == 0) {
            v27 = p26;
        } else {
            v27 = p14.callConnectedAtMs;
        }
        return p14.copy(v1_1, v2_1, v3_0, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v27);
    }

    public final int component1()
    {
        return this.link;
    }

    public final boolean component10()
    {
        return this.phoneInCall;
    }

    public final int component11()
    {
        return this.callState;
    }

    public final long component12()
    {
        return this.callConnectedAtMs;
    }

    public final boolean component2()
    {
        return this.authed;
    }

    public final String component3()
    {
        return this.deviceName;
    }

    public final String component4()
    {
        return this.firmwareVersion;
    }

    public final int component5()
    {
        return this.batteryLeft;
    }

    public final int component6()
    {
        return this.batteryRight;
    }

    public final int component7()
    {
        return this.batteryCase;
    }

    public final int component8()
    {
        return this.bothEarsWorn;
    }

    public final int component9()
    {
        return this.callBluetoothConnected;
    }

    public final com.yunke.earphonehub.EarphoneState copy(int p1, boolean p2, String p3, String p4, int p5, int p6, int p7, int p8, int p9, boolean p10, int p11, long p12)
    {
        p3.getClass();
        return new com.yunke.earphonehub.EarphoneState(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12);
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p6)
    {
        if (this != p6) {
            if ((p6 instanceof com.yunke.earphonehub.EarphoneState)) {
                if (this.link == ((com.yunke.earphonehub.EarphoneState) p6).link) {
                    if (this.authed == ((com.yunke.earphonehub.EarphoneState) p6).authed) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.deviceName, ((com.yunke.earphonehub.EarphoneState) p6).deviceName)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.firmwareVersion, ((com.yunke.earphonehub.EarphoneState) p6).firmwareVersion)) {
                                if (this.batteryLeft == ((com.yunke.earphonehub.EarphoneState) p6).batteryLeft) {
                                    if (this.batteryRight == ((com.yunke.earphonehub.EarphoneState) p6).batteryRight) {
                                        if (this.batteryCase == ((com.yunke.earphonehub.EarphoneState) p6).batteryCase) {
                                            if (this.bothEarsWorn == ((com.yunke.earphonehub.EarphoneState) p6).bothEarsWorn) {
                                                if (this.callBluetoothConnected == ((com.yunke.earphonehub.EarphoneState) p6).callBluetoothConnected) {
                                                    if (this.phoneInCall == ((com.yunke.earphonehub.EarphoneState) p6).phoneInCall) {
                                                        if (this.callState == ((com.yunke.earphonehub.EarphoneState) p6).callState) {
                                                            if (this.callConnectedAtMs == ((com.yunke.earphonehub.EarphoneState) p6).callConnectedAtMs) {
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
            return 1;
        }
    }

    public final boolean getAuthed()
    {
        return this.authed;
    }

    public final int getBatteryCase()
    {
        return this.batteryCase;
    }

    public final int getBatteryLeft()
    {
        return this.batteryLeft;
    }

    public final int getBatteryRight()
    {
        return this.batteryRight;
    }

    public final int getBothEarsWorn()
    {
        return this.bothEarsWorn;
    }

    public final int getCallBluetoothConnected()
    {
        return this.callBluetoothConnected;
    }

    public final long getCallConnectedAtMs()
    {
        return this.callConnectedAtMs;
    }

    public final int getCallState()
    {
        return this.callState;
    }

    public final String getDeviceName()
    {
        return this.deviceName;
    }

    public final String getFirmwareVersion()
    {
        return this.firmwareVersion;
    }

    public final int getLink()
    {
        return this.link;
    }

    public final boolean getPhoneInCall()
    {
        return this.phoneInCall;
    }

    public int hashCode()
    {
        int v2_1;
        int v0_1 = ax3.b(qq0.c((Integer.hashCode(this.link) * 31), 31, this.authed), 31, this.deviceName);
        int v2_0 = this.firmwareVersion;
        if (v2_0 != 0) {
            v2_1 = v2_0.hashCode();
        } else {
            v2_1 = 0;
        }
        return (Long.hashCode(this.callConnectedAtMs) + s12.c(this.callState, qq0.c(s12.c(this.callBluetoothConnected, s12.c(this.bothEarsWorn, s12.c(this.batteryCase, s12.c(this.batteryRight, s12.c(this.batteryLeft, ((v0_1 + v2_1) * 31), 31), 31), 31), 31), 31), 31, this.phoneInCall), 31));
    }

    public String toString()
    {
        String v0_0 = this.link;
        String v1_0 = this.authed;
        String v2 = this.deviceName;
        String v3 = this.firmwareVersion;
        int v4 = this.batteryLeft;
        int v5 = this.batteryRight;
        int v6 = this.batteryCase;
        int v7 = this.bothEarsWorn;
        int v8 = this.callBluetoothConnected;
        boolean v9 = this.phoneInCall;
        int v10 = this.callState;
        long v11 = this.callConnectedAtMs;
        String v14_1 = new StringBuilder;
        v14_1("EarphoneState(link=");
        v14_1.append(v0_0);
        v14_1.append(", authed=");
        v14_1.append(v1_0);
        v14_1.append(", deviceName=");
        qq0.x(v14_1, v2, ", firmwareVersion=", v3, ", batteryLeft=");
        ax3.B(v14_1, v4, ", batteryRight=", v5, ", batteryCase=");
        ax3.B(v14_1, v6, ", bothEarsWorn=", v7, ", callBluetoothConnected=");
        v14_1.append(v8);
        v14_1.append(", phoneInCall=");
        v14_1.append(v9);
        v14_1.append(", callState=");
        v14_1.append(v10);
        v14_1.append(", callConnectedAtMs=");
        v14_1.append(v11);
        v14_1.append(")");
        return v14_1.toString();
    }

    public void writeToParcel(android.os.Parcel p4, int p5)
    {
        p4.getClass();
        p4.writeInt(2);
        int v5_2 = p4.dataPosition();
        p4.writeInt(0);
        int v0_1 = p4.dataPosition();
        p4.writeInt(this.link);
        com.yunke.earphonehub.VersionedParcelKt.writeBool(p4, this.authed);
        p4.writeString(this.deviceName);
        p4.writeString(this.firmwareVersion);
        p4.writeInt(this.batteryLeft);
        p4.writeInt(this.batteryRight);
        p4.writeInt(this.batteryCase);
        p4.writeInt(this.bothEarsWorn);
        p4.writeInt(this.callBluetoothConnected);
        com.yunke.earphonehub.VersionedParcelKt.writeBool(p4, this.phoneInCall);
        p4.writeInt(this.callState);
        p4.writeLong(this.callConnectedAtMs);
        int v3_1 = p4.dataPosition();
        p4.setDataPosition(v5_2);
        p4.writeInt((v3_1 - v0_1));
        p4.setDataPosition(v3_1);
        return;
    }
}
