package com.yunke.aivoicerecorder.data.remote;
public final class AiShareChapter {
    public final String a;
    public final String b;

    public AiShareChapter(String p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.data.remote.AiShareChapter)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.data.remote.AiShareChapter) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.data.remote.AiShareChapter) p5).b)) {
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

    public final int hashCode()
    {
        return (this.b.hashCode() + (this.a.hashCode() * 31));
    }

    public final String toString()
    {
        return A.u.k("AiShareChapter(time=", this.a, ", title=", this.b, ")");
    }
}
