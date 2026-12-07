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

    public Usage(String p4, String p5, String p6, long p7, long p9, long p11, String p13, int p14, boolean p15, String p16, long p17, int p19, String p20)
    {
        this.time = p4;
        this.name = p5;
        this.pkg = p6;
        this.cpu = p7;
        this.memory = p9;
        this.traffic = p11;
        this.network = p13;
        this.battery = p14;
        this.charging = p15;
        this.screen = p16;
        this.storageAvail = p17;
        this.threadCount = p19;
        this.systemLoad = p20;
        return;
    }

    public String byteToFormat(long p9)
    {
        try {
            if (p9 < 1073741824) {
                if (p9 < 1048576) {
                    if (p9 <= 1024) {
                        return new StringBuilder().append(this.div(new StringBuilder().append(p9).append("").toString(), "1", 2)).append("B").toString();
                    } else {
                        p9 = new StringBuilder().append(this.div(new StringBuilder().append(p9).append("").toString(), "1024", 2)).append("KB").toString();
                        return p9;
                    }
                } else {
                    p9 = new StringBuilder().append(this.div(new StringBuilder().append(p9).append("").toString(), new StringBuilder().append(1048576).append("").toString(), 2)).append("MB").toString();
                    return p9;
                }
            } else {
                p9 = new StringBuilder().append(this.div(new StringBuilder().append(p9).append("").toString(), new StringBuilder().append(1073741824).append("").toString(), 2)).append("GB").toString();
                return p9;
            }
        } catch (Throwable) {
            return new StringBuilder().append(p9).append("KB").toString();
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
        int v1_16;
        StringBuilder vtmp16 = new StringBuilder("Usage{name=\'").append(this.name).append("\', pkg=\'").append(this.pkg).append("\', cpu=").append(this.cpu).append("%, memory=").append(this.byteToFormat(this.memory)).append(", traffic=").append(this.byteToFormat(this.traffic)).append(", network=").append(this.network).append(", battery=").append(this.battery).append("%");
        if (!this.charging) {
            v1_16 = "";
        } else {
            v1_16 = "(充电)";
        }
        return vtmp16.append(v1_16).append(", screen=").append(this.screen).append(", storageAvail=").append(this.byteToFormat(this.storageAvail)).append(", threadCount=").append(this.threadCount).append(", systemLoad=").append(this.systemLoad).append(125).toString();
    }
}
