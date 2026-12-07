package com.yunke.lib_common.util;
public final class NetworkQualityInfo {
    private final String ip;
    private final long latency;
    private final String networkType;
    private final com.yunke.lib_common.util.NetworkQuality qualityLevel;
    private final int rssi;

    public NetworkQualityInfo()
    {
        this(0, 0, 0, 0, 0, 31, 0);
        return;
    }

    public NetworkQualityInfo(String p1, com.yunke.lib_common.util.NetworkQuality p2, int p3, long p4, String p6)
    {
        p1.getClass();
        p2.getClass();
        p6.getClass();
        this.networkType = p1;
        this.qualityLevel = p2;
        this.rssi = p3;
        this.latency = p4;
        this.ip = p6;
        return;
    }

    public synthetic NetworkQualityInfo(String p2, com.yunke.lib_common.util.NetworkQuality p3, int p4, long p5, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = "";
        }
        if ((p8 & 2) != 0) {
            p3 = com.yunke.lib_common.util.NetworkQuality.NO_NETWORK;
        }
        if ((p8 & 4) != 0) {
            p4 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = -1;
        }
        if ((p8 & 16) != 0) {
            p7 = "";
        }
        this(p2, p3, p4, p5, p7);
        return;
    }

    public static synthetic com.yunke.lib_common.util.NetworkQualityInfo copy$default(com.yunke.lib_common.util.NetworkQualityInfo p0, String p1, com.yunke.lib_common.util.NetworkQuality p2, int p3, long p4, String p6, int p7, Object p8)
    {
        if ((p7 & 1) != 0) {
            p1 = p0.networkType;
        }
        if ((p7 & 2) != 0) {
            p2 = p0.qualityLevel;
        }
        if ((p7 & 4) != 0) {
            p3 = p0.rssi;
        }
        if ((p7 & 8) != 0) {
            p4 = p0.latency;
        }
        if ((p7 & 16) != 0) {
            p6 = p0.ip;
        }
        return p0.copy(p1, p2, p3, p4, p6);
    }

    public final String component1()
    {
        return this.networkType;
    }

    public final com.yunke.lib_common.util.NetworkQuality component2()
    {
        return this.qualityLevel;
    }

    public final int component3()
    {
        return this.rssi;
    }

    public final long component4()
    {
        return this.latency;
    }

    public final String component5()
    {
        return this.ip;
    }

    public final com.yunke.lib_common.util.NetworkQualityInfo copy(String p1, com.yunke.lib_common.util.NetworkQuality p2, int p3, long p4, String p6)
    {
        p1.getClass();
        p2.getClass();
        p6.getClass();
        return new com.yunke.lib_common.util.NetworkQualityInfo(p1, p2, p3, p4, p6);
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.lib_common.util.NetworkQualityInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.networkType, ((com.yunke.lib_common.util.NetworkQualityInfo) p8).networkType)) {
                    if (this.qualityLevel == ((com.yunke.lib_common.util.NetworkQualityInfo) p8).qualityLevel) {
                        if (this.rssi == ((com.yunke.lib_common.util.NetworkQualityInfo) p8).rssi) {
                            if (this.latency == ((com.yunke.lib_common.util.NetworkQualityInfo) p8).latency) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.ip, ((com.yunke.lib_common.util.NetworkQualityInfo) p8).ip)) {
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

    public final String getIp()
    {
        return this.ip;
    }

    public final long getLatency()
    {
        return this.latency;
    }

    public final String getNetworkType()
    {
        return this.networkType;
    }

    public final com.yunke.lib_common.util.NetworkQuality getQualityLevel()
    {
        return this.qualityLevel;
    }

    public final int getRssi()
    {
        return this.rssi;
    }

    public int hashCode()
    {
        return (this.ip.hashCode() + ee.b(s12.c(this.rssi, ((this.qualityLevel.hashCode() + (this.networkType.hashCode() * 31)) * int v1), 31), 31, this.latency));
    }

    public String toString()
    {
        String v0_0 = this.networkType;
        String v1_0 = this.qualityLevel;
        int v2 = this.rssi;
        long v3 = this.latency;
        String v7_2 = this.ip;
        StringBuilder v5_1 = new StringBuilder("NetworkQualityInfo(networkType=");
        v5_1.append(v0_0);
        v5_1.append(", qualityLevel=");
        v5_1.append(v1_0);
        v5_1.append(", rssi=");
        v5_1.append(v2);
        v5_1.append(", latency=");
        v5_1.append(v3);
        return ee.l(v5_1, ", ip=", v7_2, ")");
    }
}
