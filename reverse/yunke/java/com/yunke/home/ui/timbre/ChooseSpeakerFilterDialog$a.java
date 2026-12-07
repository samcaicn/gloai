package com.yunke.home.ui.timbre;
public final class ChooseSpeakerFilterDialog$a {
    public final String a;
    public final String b;

    public ChooseSpeakerFilterDialog$a(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "label");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        return this.a;
    }

    public final String b()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a) p5).b)) {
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
        int v1_2;
        int v0_2 = (this.a.hashCode() * 31);
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v1_2 = v1_1.hashCode();
        } else {
            v1_2 = 0;
        }
        return (v0_2 + v1_2);
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("FilterOption(label=");
        v1_1.append(v0_0);
        v1_1.append(", value=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
