package com.yunke.tts;
public final class InterruptPhraseManager$PhraseItem {
    public static final com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion Companion;
    public final long a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;
    public final long h;

    static InterruptPhraseManager$PhraseItem()
    {
        com.yunke.tts.InterruptPhraseManager$PhraseItem.Companion = new com.yunke.tts.InterruptPhraseManager$PhraseItem$Companion(0);
        return;
    }

    public InterruptPhraseManager$PhraseItem(long p2, String p4, String p5, boolean p6, boolean p7, int p8, int p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "displayName");
        this.a = p2;
        this.b = p4;
        this.c = p5;
        this.d = p6;
        this.e = p7;
        this.f = p8;
        this.g = p9;
        this.h = p10;
        return;
    }

    public boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.tts.InterruptPhraseManager$PhraseItem)) {
                if (this.a == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).a) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).b)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.c, ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).c)) {
                            if (this.d == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).d) {
                                if (this.e == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).e) {
                                    if (this.f == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).f) {
                                        if (this.g == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).g) {
                                            if (this.h == ((com.yunke.tts.InterruptPhraseManager$PhraseItem) p8).h) {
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
            return 1;
        }
    }

    public int hashCode()
    {
        return ((((((((((((((Long.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d)) * 31) + Boolean.hashCode(this.e)) * 31) + Integer.hashCode(this.f)) * 31) + Integer.hashCode(this.g)) * 31) + Long.hashCode(this.h));
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v2 = this.b;
        String v3 = this.c;
        boolean v4 = this.d;
        boolean v5 = this.e;
        int v6 = this.f;
        int v7 = this.g;
        long v8 = this.h;
        String v11_2 = new StringBuilder;
        v11_2();
        v11_2.append("PhraseItem(id=");
        v11_2.append(v0_0);
        v11_2.append(", text=");
        v11_2.append(v2);
        v11_2.append(", displayName=");
        v11_2.append(v3);
        v11_2.append(", isPreset=");
        v11_2.append(v4);
        v11_2.append(", isEnabled=");
        v11_2.append(v5);
        v11_2.append(", sortOrder=");
        v11_2.append(v6);
        v11_2.append(", useCount=");
        v11_2.append(v7);
        v11_2.append(", pauseDurationMs=");
        v11_2.append(v8);
        v11_2.append(")");
        return v11_2.toString();
    }
}
