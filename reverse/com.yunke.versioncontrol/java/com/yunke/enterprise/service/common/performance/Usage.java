package com.yunke.enterprise.service.common.performance;
public class Usage {
    public final int battery;
    public final boolean charging;
    public final long cpu;
    public final long memory;
    public final String name;
    public final String network;
    public final String pkg;
    public final String screen;
    public final long storageAvail;
    public final String systemLoad;
    public final int threadCount;
    public final String time;
    public final long traffic;

    public Usage(String p1, String p2, String p3, long p4, long p6, long p8, String p10, int p11, boolean p12, String p13, long p14, int p16, String p17)
    {
        this.time = p1;
        this.name = p2;
        this.pkg = p3;
        this.cpu = p4;
        this.memory = p6;
        this.traffic = p8;
        this.network = p10;
        this.battery = p11;
        this.charging = p12;
        this.screen = p13;
        this.storageAvail = p14;
        this.threadCount = p16;
        this.systemLoad = p17;
        return;
    }

    public String byteToFormat(long p9)
    {
        try {
            if (p9 < 1073741824) {
                if (p9 < 1048576) {
                    if (p9 <= 1024) {
                        StringBuilder v0_3 = new StringBuilder();
                        String v1_1 = new StringBuilder();
                        v1_1.append(p9);
                        v1_1.append("");
                        v0_3.append(this.div(v1_1.toString(), "1", 2));
                        v0_3.append("B");
                        return v0_3.toString();
                    } else {
                        StringBuilder v0_5 = new StringBuilder();
                        String v1_6 = new StringBuilder();
                        v1_6.append(p9);
                        v1_6.append("");
                        v0_5.append(this.div(v1_6.toString(), "1024", 2));
                        v0_5.append("KB");
                        p9 = v0_5.toString();
                        return p9;
                    }
                } else {
                    String v2_4 = new StringBuilder();
                    String v6_1 = new StringBuilder();
                    v6_1.append(p9);
                    v6_1.append("");
                    String v6_2 = v6_1.toString();
                    StringBuilder v7_1 = new StringBuilder();
                    v7_1.append(1048576);
                    v7_1.append("");
                    v2_4.append(this.div(v6_2, v7_1.toString(), 2));
                    v2_4.append("MB");
                    p9 = v2_4.toString();
                    return p9;
                }
            } else {
                String v2_6 = new StringBuilder();
                String v6_4 = new StringBuilder();
                v6_4.append(p9);
                v6_4.append("");
                String v6_5 = v6_4.toString();
                StringBuilder v7_3 = new StringBuilder();
                v7_3.append(1073741824);
                v7_3.append("");
                v2_6.append(this.div(v6_5, v7_3.toString(), 2));
                v2_6.append("GB");
                p9 = v2_6.toString();
                return p9;
            }
        } catch (Throwable) {
            StringBuilder v0_15 = new StringBuilder();
            v0_15.append(p9);
            v0_15.append("KB");
            return v0_15.toString();
        }
    }

    public String div(String p2, String p3, int p4)
    {
        if (p4 < 0) {
            throw new IllegalArgumentException("保留的小数位数必须大于零");
        } else {
            return new java.math.BigDecimal(p2).divide(new java.math.BigDecimal(p3), p4, java.math.RoundingMode.HALF_DOWN).toString();
        }
    }

    public String toString()
    {
        int v1_15;
        String v0_1 = new StringBuilder("Usage{name=\'");
        v0_1.append(this.name);
        v0_1.append("\', pkg=\'");
        v0_1.append(this.pkg);
        v0_1.append("\', cpu=");
        v0_1.append(this.cpu);
        v0_1.append("%, memory=");
        v0_1.append(this.byteToFormat(this.memory));
        v0_1.append(", traffic=");
        v0_1.append(this.byteToFormat(this.traffic));
        v0_1.append(", network=");
        v0_1.append(this.network);
        v0_1.append(", battery=");
        v0_1.append(this.battery);
        v0_1.append("%");
        if (!this.charging) {
            v1_15 = "";
        } else {
            v1_15 = "(充电)";
        }
        v0_1.append(v1_15);
        v0_1.append(", screen=");
        v0_1.append(this.screen);
        v0_1.append(", storageAvail=");
        v0_1.append(this.byteToFormat(this.storageAvail));
        v0_1.append(", threadCount=");
        v0_1.append(this.threadCount);
        v0_1.append(", systemLoad=");
        v0_1.append(this.systemLoad);
        v0_1.append(125);
        return v0_1.toString();
    }
}
