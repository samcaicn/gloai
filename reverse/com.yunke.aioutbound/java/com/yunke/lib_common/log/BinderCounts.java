package com.yunke.lib_common.log;
public final class BinderCounts {
    private final int local;
    private final int proxy;

    public BinderCounts(int p1, int p2)
    {
        this.proxy = p1;
        this.local = p2;
        return;
    }

    public static synthetic com.yunke.lib_common.log.BinderCounts copy$default(com.yunke.lib_common.log.BinderCounts p0, int p1, int p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.proxy;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.local;
        }
        return p0.copy(p1, p2);
    }

    public final int component1()
    {
        return this.proxy;
    }

    public final int component2()
    {
        return this.local;
    }

    public final com.yunke.lib_common.log.BinderCounts copy(int p1, int p2)
    {
        this = new com.yunke.lib_common.log.BinderCounts;
        this(p1, p2);
        return this;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.lib_common.log.BinderCounts)) {
                if (this.proxy == ((com.yunke.lib_common.log.BinderCounts) p5).proxy) {
                    if (this.local == ((com.yunke.lib_common.log.BinderCounts) p5).local) {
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
            return 1;
        }
    }

    public final int getLocal()
    {
        return this.local;
    }

    public final int getPeak()
    {
        return Math.max(this.proxy, this.local);
    }

    public final int getProxy()
    {
        return this.proxy;
    }

    public final boolean getReadable()
    {
        if ((this.proxy < 0) && (this.local < 0)) {
            return 0;
        } else {
            return 1;
        }
    }

    public int hashCode()
    {
        return (Integer.hashCode(this.local) + (Integer.hashCode(this.proxy) * 31));
    }

    public String toString()
    {
        return s12.i("BinderCounts(proxy=", this.proxy, this.local, ", local=", ")");
    }
}
