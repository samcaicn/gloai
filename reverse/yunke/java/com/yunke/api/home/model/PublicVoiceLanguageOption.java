package com.yunke.api.home.model;
public final class PublicVoiceLanguageOption {
    private final String label;
    private final String value;

    public PublicVoiceLanguageOption(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "value");
        this.label = p2;
        this.value = p3;
        return;
    }

    public static synthetic com.yunke.api.home.model.PublicVoiceLanguageOption copy$default(com.yunke.api.home.model.PublicVoiceLanguageOption p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.label;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.value;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.label;
    }

    public final String component2()
    {
        return this.value;
    }

    public final com.yunke.api.home.model.PublicVoiceLanguageOption copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "value");
        com.yunke.api.home.model.PublicVoiceLanguageOption v0_2 = new com.yunke.api.home.model.PublicVoiceLanguageOption;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.home.model.PublicVoiceLanguageOption)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.label, ((com.yunke.api.home.model.PublicVoiceLanguageOption) p5).label)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.value, ((com.yunke.api.home.model.PublicVoiceLanguageOption) p5).value)) {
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

    public final String getLabel()
    {
        return this.label;
    }

    public final String getValue()
    {
        return this.value;
    }

    public int hashCode()
    {
        return ((this.label.hashCode() * 31) + this.value.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.label;
        String v3_1 = this.value;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PublicVoiceLanguageOption(label=");
        v1_1.append(v0_0);
        v1_1.append(", value=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
