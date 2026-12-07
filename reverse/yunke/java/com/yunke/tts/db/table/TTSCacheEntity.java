package com.yunke.tts.db.table;
public final class TTSCacheEntity {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final long j;
    public final long k;
    public final String l;
    public final long m;
    public final long n;
    public final int o;

    public TTSCacheEntity(long p2, String p4, String p5, String p6, String p7, String p8, String p9, String p10, String p11, long p12, long p14, String p16, long p17, long p19, int p21)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "cacheKey");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "audioParams");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "audioFilePath");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "audioFormat");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        this.i = p11;
        this.j = p12;
        this.k = p14;
        this.l = p16;
        this.m = p17;
        this.n = p19;
        this.o = p21;
        return;
    }

    public synthetic TTSCacheEntity(long p25, String p27, String p28, String p29, String p30, String p31, String p32, String p33, String p34, long p35, long p37, String p39, long p40, long p42, int p44, int p45, kotlin.jvm.internal.DefaultConstructorMarker p46)
    {
        long v4;
        if ((p45 & 1) == 0) {
            v4 = p25;
        } else {
            v4 = 0;
        }
        String v6;
        if ((p45 & 2) == 0) {
            v6 = p27;
        } else {
            v6 = "";
        }
        String v10;
        if ((p45 & 32) == 0) {
            v10 = p31;
        } else {
            v10 = 0;
        }
        String v18;
        if ((p45 & 2048) == 0) {
            v18 = p39;
        } else {
            v18 = 0;
        }
        long v19;
        if ((p45 & 4096) == 0) {
            v19 = p40;
        } else {
            v19 = System.currentTimeMillis();
        }
        long v21;
        if ((p45 & 8192) == 0) {
            v21 = p42;
        } else {
            v21 = System.currentTimeMillis();
        }
        int v23;
        if ((p45 & 16384) == 0) {
            v23 = p44;
        } else {
            v23 = 1;
        }
        this(v4, v6, p28, p29, p30, v10, p32, p33, p34, p35, p37, v18, v19, v21, v23);
        return;
    }

    public final int a()
    {
        return this.o;
    }

    public final String b()
    {
        return this.h;
    }

    public final String c()
    {
        return this.i;
    }

    public final String d()
    {
        return this.g;
    }

    public final String e()
    {
        return this.c;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.db.table.TTSCacheEntity)) {
                if (this.a == ((com.yunke.tts.db.table.TTSCacheEntity) p8).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.db.table.TTSCacheEntity) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.db.table.TTSCacheEntity) p8).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.tts.db.table.TTSCacheEntity) p8).d)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.e, ((com.yunke.tts.db.table.TTSCacheEntity) p8).e)) {
                                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.f, ((com.yunke.tts.db.table.TTSCacheEntity) p8).f)) {
                                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.g, ((com.yunke.tts.db.table.TTSCacheEntity) p8).g)) {
                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, ((com.yunke.tts.db.table.TTSCacheEntity) p8).h)) {
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.i, ((com.yunke.tts.db.table.TTSCacheEntity) p8).i)) {
                                                    if (this.j == ((com.yunke.tts.db.table.TTSCacheEntity) p8).j) {
                                                        if (this.k == ((com.yunke.tts.db.table.TTSCacheEntity) p8).k) {
                                                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.l, ((com.yunke.tts.db.table.TTSCacheEntity) p8).l)) {
                                                                if (this.m == ((com.yunke.tts.db.table.TTSCacheEntity) p8).m) {
                                                                    if (this.n == ((com.yunke.tts.db.table.TTSCacheEntity) p8).n) {
                                                                        if (this.o == ((com.yunke.tts.db.table.TTSCacheEntity) p8).o) {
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

    public final long f()
    {
        return this.m;
    }

    public final long g()
    {
        return this.j;
    }

    public final long h()
    {
        return this.k;
    }

    public int hashCode()
    {
        int v1_6;
        int v0_7 = (((((((((Long.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31);
        int v1_5 = this.f;
        int v2 = 0;
        if (v1_5 != 0) {
            v1_6 = v1_5.hashCode();
        } else {
            v1_6 = 0;
        }
        int v0_20 = ((((((((((((v0_7 + v1_6) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + Long.hashCode(this.j)) * 31) + Long.hashCode(this.k)) * 31);
        int v1_16 = this.l;
        if (v1_16 != 0) {
            v2 = v1_16.hashCode();
        }
        return (((((((v0_20 + v2) * 31) + Long.hashCode(this.m)) * 31) + Long.hashCode(this.n)) * 31) + Integer.hashCode(this.o));
    }

    public final long i()
    {
        return this.a;
    }

    public final long j()
    {
        return this.n;
    }

    public final String k()
    {
        return this.e;
    }

    public final String l()
    {
        return this.f;
    }

    public final String m()
    {
        return this.b;
    }

    public final String n()
    {
        return this.d;
    }

    public final String o()
    {
        return this.l;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v3 = this.b;
        String v4 = this.c;
        String v5 = this.d;
        String v6 = this.e;
        String v7 = this.f;
        String v8 = this.g;
        String v9 = this.h;
        String v10 = this.i;
        long v11 = this.j;
        String v15 = this.l;
        long v16 = this.k;
        long v18 = this.m;
        String v13_2 = this.n;
        int v22_1 = this.o;
        String v0_3 = new StringBuilder();
        long v20 = v13_2;
        v0_3.append("TTSCacheEntity(id=");
        v0_3.append(v1_0);
        v0_3.append(", taskId=");
        v0_3.append(v3);
        v0_3.append(", cacheKey=");
        v0_3.append(v4);
        v0_3.append(", text=");
        v0_3.append(v5);
        v0_3.append(", speakerId=");
        v0_3.append(v6);
        v0_3.append(", speakerVersion=");
        v0_3.append(v7);
        v0_3.append(", audioParams=");
        v0_3.append(v8);
        v0_3.append(", audioFilePath=");
        v0_3.append(v9);
        v0_3.append(", audioFormat=");
        v0_3.append(v10);
        v0_3.append(", durationMs=");
        v0_3.append(v11);
        v0_3.append(", fileSizeBytes=");
        v0_3.append(v16);
        v0_3.append(", timestampJson=");
        v0_3.append(v15);
        v0_3.append(", createdAt=");
        v0_3.append(v18);
        v0_3.append(", lastAccessedAt=");
        v0_3.append(v20);
        v0_3.append(", accessCount=");
        v0_3.append(v22_1);
        v0_3.append(")");
        return v0_3.toString();
    }
}
