package com.yunke.lib_speech.bean;
public final class SentencesBean implements java.io.Serializable {
    private final java.util.List sentences;

    public SentencesBean(java.util.List p1)
    {
        p1.getClass();
        this.sentences = p1;
        return;
    }

    public static synthetic com.yunke.lib_speech.bean.SentencesBean copy$default(com.yunke.lib_speech.bean.SentencesBean p0, java.util.List p1, int p2, Object p3)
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

    public final com.yunke.lib_speech.bean.SentencesBean copy(java.util.List p1)
    {
        p1.getClass();
        this = new com.yunke.lib_speech.bean.SentencesBean;
        this(p1);
        return this;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.lib_speech.bean.SentencesBean)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sentences, ((com.yunke.lib_speech.bean.SentencesBean) p4).sentences)) {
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
        String v2_1 = this.sentences;
        StringBuilder v0_1 = new StringBuilder("SentencesBean(sentences=");
        v0_1.append(v2_1);
        v0_1.append(")");
        return v0_1.toString();
    }
}
