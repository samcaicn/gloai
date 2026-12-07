package com.yunke.home.ui.timbre;
public final class RecordSoundViewModel$a$a extends com.yunke.home.ui.timbre.RecordSoundViewModel$a {
    public final String a;

    public RecordSoundViewModel$a$a(String p2)
    {
        super(0);
        super.a = p2;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.home.ui.timbre.RecordSoundViewModel$a$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.timbre.RecordSoundViewModel$a$a) p4).a)) {
                    return 1;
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
        int v0_1 = this.a;
        if (v0_1 != 0) {
            return v0_1.hashCode();
        } else {
            return 0;
        }
    }

    public String toString()
    {
        String v2_1 = this.a;
        StringBuilder v0_1 = new StringBuilder();
        v0_1.append("Error(message=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
