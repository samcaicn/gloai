package com.yunke.tts.db.table;
public final class TTSPhraseEntity {
    public static final com.yunke.tts.db.table.TTSPhraseEntity$Companion Companion;
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final boolean e;
    public final boolean f;
    public final int g;
    public final int h;
    public final long i;
    public final long j;
    public final long k;

    static TTSPhraseEntity()
    {
        com.yunke.tts.db.table.TTSPhraseEntity.Companion = new com.yunke.tts.db.table.TTSPhraseEntity$Companion(0);
        return;
    }

    public TTSPhraseEntity(long p2, String p4, String p5, String p6, boolean p7, boolean p8, int p9, int p10, long p11, long p13, long p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "phraseType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        this.i = p11;
        this.j = p13;
        this.k = p15;
        return;
    }

    public synthetic TTSPhraseEntity(long p20, String p22, String p23, String p24, boolean p25, boolean p26, int p27, int p28, long p29, long p31, long p33, int p35, kotlin.jvm.internal.DefaultConstructorMarker p36)
    {
        long v4;
        if ((p35 & 1) == 0) {
            v4 = p20;
        } else {
            v4 = 0;
        }
        String v8;
        if ((p35 & 8) == 0) {
            v8 = p24;
        } else {
            v8 = 0;
        }
        boolean v9;
        if ((p35 & 16) == 0) {
            v9 = p25;
        } else {
            v9 = 0;
        }
        boolean v10;
        if ((p35 & 32) == 0) {
            v10 = p26;
        } else {
            v10 = 1;
        }
        int v11;
        if ((p35 & 64) == 0) {
            v11 = p27;
        } else {
            v11 = 0;
        }
        int v12;
        if ((p35 & 128) == 0) {
            v12 = p28;
        } else {
            v12 = 0;
        }
        long v13;
        if ((p35 & 256) == 0) {
            v13 = p29;
        } else {
            v13 = 300;
        }
        long v15;
        if ((p35 & 512) == 0) {
            v15 = p31;
        } else {
            v15 = System.currentTimeMillis();
        }
        long v17;
        if ((p35 & 1024) == 0) {
            v17 = p33;
        } else {
            v17 = System.currentTimeMillis();
        }
        this(v4, p22, p23, v8, v9, v10, v11, v12, v13, v15, v17);
        return;
    }

    public static synthetic com.yunke.tts.db.table.TTSPhraseEntity b(com.yunke.tts.db.table.TTSPhraseEntity p17, long p18, String p20, String p21, String p22, boolean p23, boolean p24, int p25, int p26, long p27, long p29, long p31, int p33, Object p34)
    {
        long v2_1;
        if ((p33 & 1) == 0) {
            v2_1 = p18;
        } else {
            v2_1 = p17.a;
        }
        String v4_1;
        if ((p33 & 2) == 0) {
            v4_1 = p20;
        } else {
            v4_1 = p17.b;
        }
        String v5_1;
        if ((p33 & 4) == 0) {
            v5_1 = p21;
        } else {
            v5_1 = p17.c;
        }
        String v6_1;
        if ((p33 & 8) == 0) {
            v6_1 = p22;
        } else {
            v6_1 = p17.d;
        }
        boolean v7_1;
        if ((p33 & 16) == 0) {
            v7_1 = p23;
        } else {
            v7_1 = p17.e;
        }
        boolean v8_1;
        if ((p33 & 32) == 0) {
            v8_1 = p24;
        } else {
            v8_1 = p17.f;
        }
        int v9_1;
        if ((p33 & 64) == 0) {
            v9_1 = p25;
        } else {
            v9_1 = p17.g;
        }
        int v10_1;
        if ((p33 & 128) == 0) {
            v10_1 = p26;
        } else {
            v10_1 = p17.h;
        }
        long v11_1;
        if ((p33 & 256) == 0) {
            v11_1 = p27;
        } else {
            v11_1 = p17.i;
        }
        long v13_1;
        if ((p33 & 512) == 0) {
            v13_1 = p29;
        } else {
            v13_1 = p17.j;
        }
        long v32;
        long v19;
        if ((p33 & 1024) == 0) {
            v32 = p31;
            v19 = v2_1;
        } else {
            v32 = p17.k;
            v19 = v2_1;
        }
        return p17.a(v19, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v13_1, v32);
    }

    public final com.yunke.tts.db.table.TTSPhraseEntity a(long p18, String p20, String p21, String p22, boolean p23, boolean p24, int p25, int p26, long p27, long p29, long p31)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "phraseType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "text");
        return new com.yunke.tts.db.table.TTSPhraseEntity(p18, p20, p21, p22, p23, p24, p25, p26, p27, p29, p31);
    }

    public final long c()
    {
        return this.j;
    }

    public final String d()
    {
        return this.d;
    }

    public final String e()
    {
        String v0 = this.d;
        if (v0 != null) {
            return v0;
        } else {
            return this.c;
        }
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.db.table.TTSPhraseEntity)) {
                if (this.a == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.db.table.TTSPhraseEntity) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.db.table.TTSPhraseEntity) p8).c)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.d, ((com.yunke.tts.db.table.TTSPhraseEntity) p8).d)) {
                                if (this.e == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).e) {
                                    if (this.f == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).f) {
                                        if (this.g == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).g) {
                                            if (this.h == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).h) {
                                                if (this.i == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).i) {
                                                    if (this.j == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).j) {
                                                        if (this.k == ((com.yunke.tts.db.table.TTSPhraseEntity) p8).k) {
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
            return 1;
        }
    }

    public final long f()
    {
        return this.a;
    }

    public final long g()
    {
        return this.i;
    }

    public final String h()
    {
        return this.b;
    }

    public int hashCode()
    {
        long v1_2;
        int v0_2 = (((((Long.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31);
        long v1_1 = this.d;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (((((((((((((((v0_2 + v1_2) * 31) + Boolean.hashCode(this.e)) * 31) + Boolean.hashCode(this.f)) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.h)) * 31) + Long.hashCode(this.i)) * 31) + Long.hashCode(this.j)) * 31) + Long.hashCode(this.k));
    }

    public final int i()
    {
        return this.g;
    }

    public final String j()
    {
        return this.c;
    }

    public final long k()
    {
        return this.k;
    }

    public final int l()
    {
        return this.h;
    }

    public final boolean m()
    {
        return this.f;
    }

    public final boolean n()
    {
        return this.e;
    }

    public String toString()
    {
        String v1_0 = this.a;
        String v3 = this.b;
        String v4 = this.c;
        String v5 = this.d;
        boolean v6 = this.e;
        boolean v7 = this.f;
        int v8 = this.g;
        int v9 = this.h;
        long v10 = this.i;
        long v12 = this.j;
        String v14_0 = this.k;
        String v0_2 = new StringBuilder();
        long v16 = v14_0;
        v0_2.append("TTSPhraseEntity(id=");
        v0_2.append(v1_0);
        v0_2.append(", phraseType=");
        v0_2.append(v3);
        v0_2.append(", text=");
        v0_2.append(v4);
        v0_2.append(", displayName=");
        v0_2.append(v5);
        v0_2.append(", isPreset=");
        v0_2.append(v6);
        v0_2.append(", isEnabled=");
        v0_2.append(v7);
        v0_2.append(", sortOrder=");
        v0_2.append(v8);
        v0_2.append(", useCount=");
        v0_2.append(v9);
        v0_2.append(", pauseDurationMs=");
        v0_2.append(v10);
        v0_2.append(", createdAt=");
        v0_2.append(v12);
        v0_2.append(", updatedAt=");
        v0_2.append(v16);
        v0_2.append(")");
        return v0_2.toString();
    }
}
