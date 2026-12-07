package com.yunke.module_auxiliary.bean;
public final class SentencesBean implements java.io.Serializable {
    private final java.util.List sentences;

    public SentencesBean(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sentences");
        this.sentences = p2;
        return;
    }

    public static synthetic com.yunke.module_auxiliary.bean.SentencesBean copy$default(com.yunke.module_auxiliary.bean.SentencesBean p0, java.util.List p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.sentences;
        }
        return p0.copy(p1);
    }

    public final java.util.List component1()
    {
        return this.sentences;
    }

    public final com.yunke.module_auxiliary.bean.SentencesBean copy(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sentences");
        return new com.yunke.module_auxiliary.bean.SentencesBean(p2);
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.module_auxiliary.bean.SentencesBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sentences, ((com.yunke.module_auxiliary.bean.SentencesBean) p4).sentences)) {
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

    public final java.util.List getSentences()
    {
        return this.sentences;
    }

    public int hashCode()
    {
        return this.sentences.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.sentences;
        StringBuilder v1_1 = new StringBuilder("SentencesBean(sentences=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
