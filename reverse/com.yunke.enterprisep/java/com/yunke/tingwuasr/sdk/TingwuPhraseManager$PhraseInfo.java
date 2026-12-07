package com.yunke.tingwuasr.sdk;
public final class TingwuPhraseManager$PhraseInfo {
    private final String description;
    private final String name;
    private final String phraseId;
    private final java.util.Map wordWeights;

    public TingwuPhraseManager$PhraseInfo(String p2, String p3, String p4, java.util.Map p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phraseId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wordWeights");
        this.phraseId = p2;
        this.name = p3;
        this.description = p4;
        this.wordWeights = p5;
        return;
    }

    public static synthetic com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo copy$default(com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo p0, String p1, String p2, String p3, java.util.Map p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.phraseId;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.description;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.wordWeights;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.phraseId;
    }

    public final String component2()
    {
        return this.name;
    }

    public final String component3()
    {
        return this.description;
    }

    public final java.util.Map component4()
    {
        return this.wordWeights;
    }

    public final com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo copy(String p2, String p3, String p4, java.util.Map p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phraseId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "description");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "wordWeights");
        return new com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo(p2, p3, p4, p5);
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phraseId, ((com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo) p5).phraseId)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.name, ((com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo) p5).name)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.description, ((com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo) p5).description)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.wordWeights, ((com.yunke.tingwuasr.sdk.TingwuPhraseManager$PhraseInfo) p5).wordWeights)) {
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

    public final String getDescription()
    {
        return this.description;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPhraseId()
    {
        return this.phraseId;
    }

    public final java.util.Map getWordWeights()
    {
        return this.wordWeights;
    }

    public int hashCode()
    {
        return (this.wordWeights.hashCode() + androidx.constraintlayout.core.motion.utils.a.d(this.description, androidx.constraintlayout.core.motion.utils.a.d(this.name, (this.phraseId.hashCode() * 31), 31), 31));
    }

    public String toString()
    {
        String v2 = this.description;
        java.util.Map v3 = this.wordWeights;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("PhraseInfo(phraseId=", this.phraseId, ", name=", this.name, ", description=");
        v0_2.append(v2);
        v0_2.append(", wordWeights=");
        v0_2.append(v3);
        v0_2.append(")");
        return v0_2.toString();
    }
}
