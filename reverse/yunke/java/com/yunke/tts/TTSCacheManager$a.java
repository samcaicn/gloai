package com.yunke.tts;
public final class TTSCacheManager$a {
    public final int a;
    public final long b;
    public final double c;
    public final long d;
    public final long e;
    public final double f;

    public TTSCacheManager$a(int p1, long p2, double p4, long p6, long p8, double p10)
    {
        this.a = p1;
        this.b = p2;
        this.c = p4;
        this.d = p6;
        this.e = p8;
        this.f = p10;
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.TTSCacheManager$a)) {
                if (this.a == ((com.yunke.tts.TTSCacheManager$a) p8).a) {
                    if (this.b == ((com.yunke.tts.TTSCacheManager$a) p8).b) {
                        if (Double.compare(this.c, ((com.yunke.tts.TTSCacheManager$a) p8).c) == 0) {
                            if (this.d == ((com.yunke.tts.TTSCacheManager$a) p8).d) {
                                if (this.e == ((com.yunke.tts.TTSCacheManager$a) p8).e) {
                                    if (Double.compare(this.f, ((com.yunke.tts.TTSCacheManager$a) p8).f) == 0) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return ((((((((((Integer.hashCode(this.a) * 31) + Long.hashCode(this.b)) * 31) + Double.hashCode(this.c)) * 31) + Long.hashCode(this.d)) * 31) + Long.hashCode(this.e)) * 31) + Double.hashCode(this.f));
    }

    public String toString()
    {
        String v0_0 = this.a;
        long v1 = this.b;
        double v3 = this.c;
        long v5 = this.d;
        long v7 = this.e;
        double v9 = this.f;
        String v12_2 = new StringBuilder;
        v12_2();
        v12_2.append("CacheStats(totalCount=");
        v12_2.append(v0_0);
        v12_2.append(", totalSizeBytes=");
        v12_2.append(v1);
        v12_2.append(", totalSizeMB=");
        v12_2.append(v3);
        v12_2.append(", hitCount=");
        v12_2.append(v5);
        v12_2.append(", missCount=");
        v12_2.append(v7);
        v12_2.append(", hitRate=");
        v12_2.append(v9);
        v12_2.append(")");
        return v12_2.toString();
    }
}
