package com.yunke.aivoicerecorder.data.remote;
public final class TranscriptArchiveSeg {
    public final String a;
    public final String b;
    public final long c;
    public final long d;

    public TranscriptArchiveSeg(String p2, String p3, long p4, long p6)
    {
        z4.j.f("speaker", p2);
        z4.j.f("text", p3);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p8).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.data.remote.TranscriptArchiveSeg) p8).d) {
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
            return 1;
        }
    }

    public final int hashCode()
    {
        return (Long.hashCode(this.d) + R.Z.d(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("TranscriptArchiveSeg(speaker=", this.a, ", text=", this.b, ", startMs=");
        v0_1.append(this.c);
        v0_1.append(", endMs=");
        v0_1.append(this.d);
        v0_1.append(")");
        return v0_1.toString();
    }
}
