package com.yunke.aivoicerecorder.data.remote;
public final class AiSubmitLiveForm {
    public final String a;
    public final String b;
    public final long c;
    public final long d;
    public final java.util.List e;

    public AiSubmitLiveForm(String p2, String p3, long p4, long p6, java.util.List p8)
    {
        z4.j.f("recordingId", p2);
        z4.j.f("title", p3);
        z4.j.f("segments", p8);
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p6;
        this.e = p8;
        return;
    }

    public final boolean equals(Object p8)
    {
        if (this != p8) {
            if ((p8 instanceof com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p8).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p8).b)) {
                        if (this.c == ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p8).c) {
                            if (this.d == ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p8).d) {
                                if (z4.j.a(this.e, ((com.yunke.aivoicerecorder.data.remote.AiSubmitLiveForm) p8).e)) {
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

    public final int hashCode()
    {
        return (this.e.hashCode() + R.Z.d(this.d, R.Z.d(this.c, A.u.a((this.a.hashCode() * 31), 31, this.b), 31), 31));
    }

    public final String toString()
    {
        StringBuilder v0_1 = R.Z.t("AiSubmitLiveForm(recordingId=", this.a, ", title=", this.b, ", durationMs=");
        v0_1.append(this.c);
        v0_1.append(", startTimeMs=");
        v0_1.append(this.d);
        v0_1.append(", segments=");
        v0_1.append(this.e);
        v0_1.append(")");
        return v0_1.toString();
    }
}
