package com.yunke.aivoicerecorder.domain.model;
public final class XyChatLine {
    public final String a;
    public final String b;

    public XyChatLine(String p2, String p3)
    {
        z4.j.f("text", p3);
        this.a = p2;
        this.b = p3;
        return;
    }

    public final boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.aivoicerecorder.domain.model.XyChatLine)) {
                if (z4.j.a(this.a, ((com.yunke.aivoicerecorder.domain.model.XyChatLine) p5).a)) {
                    if (z4.j.a(this.b, ((com.yunke.aivoicerecorder.domain.model.XyChatLine) p5).b)) {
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
        return A.u.k("XyChatLine(role=", this.a, ", text=", this.b, ")");
    }
}
