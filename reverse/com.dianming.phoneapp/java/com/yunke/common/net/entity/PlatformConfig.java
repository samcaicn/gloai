package com.yunke.common.net.entity;
public final class PlatformConfig {
    private String platformCode;
    private String platformName;
    private int quickMsgDisplay;
    private int quickReceive;
    private int quickSend;
    private String receiveMsgTypes;
    private int sendInterval;

    public PlatformConfig()
    {
        this(0, 0, 0, 0, 0, 0, 0, 127, 0);
        return;
    }

    public PlatformConfig(String p2, String p3, int p4, int p5, int p6, String p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "platformCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "platformName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "receiveMsgTypes");
        this.platformCode = p2;
        this.platformName = p3;
        this.quickMsgDisplay = p4;
        this.quickReceive = p5;
        this.quickSend = p6;
        this.receiveMsgTypes = p7;
        this.sendInterval = p8;
        return;
    }

    public synthetic PlatformConfig(String p3, String p4, int p5, int p6, int p7, String p8, int p9, int p10, kotlin.jvm.internal.DefaultConstructorMarker p11)
    {
        if ((p10 & 1) != 0) {
            p3 = "";
        }
        if ((p10 & 2) != 0) {
            p4 = "";
        }
        if ((p10 & 4) != 0) {
            p5 = 0;
        }
        if ((p10 & 8) != 0) {
            p6 = 0;
        }
        if ((p10 & 16) != 0) {
            p7 = 0;
        }
        if ((p10 & 32) != 0) {
            p8 = "";
        }
        int v10_2;
        if ((p10 & 64) == 0) {
            v10_2 = p9;
        } else {
            v10_2 = 0;
        }
        this(p3, p4, p5, p6, p7, p8, v10_2);
        return;
    }

    public static synthetic com.yunke.common.net.entity.PlatformConfig copy$default(com.yunke.common.net.entity.PlatformConfig p0, String p1, String p2, int p3, int p4, int p5, String p6, int p7, int p8, Object p9)
    {
        if ((p8 & 1) != 0) {
            p1 = p0.platformCode;
        }
        if ((p8 & 2) != 0) {
            p2 = p0.platformName;
        }
        if ((p8 & 4) != 0) {
            p3 = p0.quickMsgDisplay;
        }
        if ((p8 & 8) != 0) {
            p4 = p0.quickReceive;
        }
        if ((p8 & 16) != 0) {
            p5 = p0.quickSend;
        }
        if ((p8 & 32) != 0) {
            p6 = p0.receiveMsgTypes;
        }
        if ((p8 & 64) != 0) {
            p7 = p0.sendInterval;
        }
        return p0.copy(p1, p2, p3, p4, p5, p6, p7);
    }

    public final String component1()
    {
        return this.platformCode;
    }

    public final String component2()
    {
        return this.platformName;
    }

    public final int component3()
    {
        return this.quickMsgDisplay;
    }

    public final int component4()
    {
        return this.quickReceive;
    }

    public final int component5()
    {
        return this.quickSend;
    }

    public final String component6()
    {
        return this.receiveMsgTypes;
    }

    public final int component7()
    {
        return this.sendInterval;
    }

    public final com.yunke.common.net.entity.PlatformConfig copy(String p10, String p11, int p12, int p13, int p14, String p15, int p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "platformCode");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "platformName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "receiveMsgTypes");
        return new com.yunke.common.net.entity.PlatformConfig(p10, p11, p12, p13, p14, p15, p16);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.common.net.entity.PlatformConfig)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.platformCode, ((com.yunke.common.net.entity.PlatformConfig) p5).platformCode)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.platformName, ((com.yunke.common.net.entity.PlatformConfig) p5).platformName)) {
                        if (this.quickMsgDisplay == ((com.yunke.common.net.entity.PlatformConfig) p5).quickMsgDisplay) {
                            if (this.quickReceive == ((com.yunke.common.net.entity.PlatformConfig) p5).quickReceive) {
                                if (this.quickSend == ((com.yunke.common.net.entity.PlatformConfig) p5).quickSend) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.receiveMsgTypes, ((com.yunke.common.net.entity.PlatformConfig) p5).receiveMsgTypes)) {
                                        if (this.sendInterval == ((com.yunke.common.net.entity.PlatformConfig) p5).sendInterval) {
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

    public final String getPlatformCode()
    {
        return this.platformCode;
    }

    public final String getPlatformName()
    {
        return this.platformName;
    }

    public final int getQuickMsgDisplay()
    {
        return this.quickMsgDisplay;
    }

    public final int getQuickReceive()
    {
        return this.quickReceive;
    }

    public final int getQuickSend()
    {
        return this.quickSend;
    }

    public final String getReceiveMsgTypes()
    {
        return this.receiveMsgTypes;
    }

    public final int getSendInterval()
    {
        return this.sendInterval;
    }

    public int hashCode()
    {
        return ((((((((((((this.platformCode.hashCode() * 31) + this.platformName.hashCode()) * 31) + Integer.hashCode(this.quickMsgDisplay)) * 31) + Integer.hashCode(this.quickReceive)) * 31) + Integer.hashCode(this.quickSend)) * 31) + this.receiveMsgTypes.hashCode()) * 31) + Integer.hashCode(this.sendInterval));
    }

    public final void setPlatformCode(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platformCode = p2;
        return;
    }

    public final void setPlatformName(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.platformName = p2;
        return;
    }

    public final void setQuickMsgDisplay(int p1)
    {
        this.quickMsgDisplay = p1;
        return;
    }

    public final void setQuickReceive(int p1)
    {
        this.quickReceive = p1;
        return;
    }

    public final void setQuickSend(int p1)
    {
        this.quickSend = p1;
        return;
    }

    public final void setReceiveMsgTypes(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.receiveMsgTypes = p2;
        return;
    }

    public final void setSendInterval(int p1)
    {
        this.sendInterval = p1;
        return;
    }

    public String toString()
    {
        String v0_1 = new StringBuilder();
        v0_1.append("PlatformConfig(platformCode=");
        v0_1.append(this.platformCode);
        v0_1.append(", platformName=");
        v0_1.append(this.platformName);
        v0_1.append(", quickMsgDisplay=");
        v0_1.append(this.quickMsgDisplay);
        v0_1.append(", quickReceive=");
        v0_1.append(this.quickReceive);
        v0_1.append(", quickSend=");
        v0_1.append(this.quickSend);
        v0_1.append(", receiveMsgTypes=");
        v0_1.append(this.receiveMsgTypes);
        v0_1.append(", sendInterval=");
        v0_1.append(this.sendInterval);
        v0_1.append(41);
        return v0_1.toString();
    }
}
