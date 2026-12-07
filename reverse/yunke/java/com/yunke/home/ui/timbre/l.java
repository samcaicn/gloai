package com.yunke.home.ui.timbre;
public final class l {
    public final com.yunke.api.home.model.SpeakInfo a;
    public final com.yunke.home.ui.timbre.ChooseSpeakerSource b;

    public l(com.yunke.api.home.model.SpeakInfo p2, com.yunke.home.ui.timbre.ChooseSpeakerSource p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakInfo");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "source");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final com.yunke.home.ui.timbre.ChooseSpeakerSource a()
    {
        return this.b;
    }

    public final com.yunke.api.home.model.SpeakInfo b()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.timbre.l)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.timbre.l) p5).a)) {
                    if (this.b == ((com.yunke.home.ui.timbre.l) p5).b) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ChooseSpeakerListItem(speakInfo=");
        v1_1.append(v0_0);
        v1_1.append(", source=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
