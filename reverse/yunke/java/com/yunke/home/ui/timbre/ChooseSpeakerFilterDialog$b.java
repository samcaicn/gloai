package com.yunke.home.ui.timbre;
public final class ChooseSpeakerFilterDialog$b {
    public final com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a a;
    public final android.widget.TextView b;

    public ChooseSpeakerFilterDialog$b(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a p2, android.widget.TextView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "option");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a a()
    {
        return this.a;
    }

    public final android.widget.TextView b()
    {
        return this.b;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$b)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$b) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$b) p5).b)) {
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
        v1_1.append("OptionView(option=");
        v1_1.append(v0_0);
        v1_1.append(", view=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
