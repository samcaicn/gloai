package com.yunke.enterprise.service.common.performance;
public class Usage {
    public final long cpu;
    public final long memory;
    public final String name;
    public final String pkg;
    public final String time;
    public final long traffic;

    public Usage(String p1, String p2, String p3, long p4, long p6, long p8)
    {
        this.time = p1;
        this.name = p2;
        this.pkg = p3;
        this.cpu = p4;
        this.memory = p6;
        this.traffic = p8;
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
        return new StringBuilder("Usage{name=\'").append(this.name).append("\', pkg=\'").append(this.pkg).append("\', cpu=").append(this.cpu).append(", memory=").append(this.byteToFormat(this.memory)).append(", traffic=").append(this.byteToFormat(this.traffic)).append(125).toString();
    }
}
