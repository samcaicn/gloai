package com.k2fsa.sherpa.onnx;

import l.m.b.d;
import l.m.b.f;

/* compiled from: HomophoneReplacerConfig.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class HomophoneReplacerConfig {
    private String dictDir;
    private String lexicon;
    private String ruleFsts;

    public HomophoneReplacerConfig() {
        this(null, null, null, 7, null);
    }

    public HomophoneReplacerConfig(String str, String str2, String str3) {
        glide.e(str, "dictDir");
        glide.e(str2, "lexicon");
        glide.e(str3, "ruleFsts");
        this.dictDir = str;
        this.lexicon = str2;
        this.ruleFsts = str3;
    }

    public /* synthetic */ HomophoneReplacerConfig(String str, String str2, String str3, int i2, d dVar) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ HomophoneReplacerConfig copy$default(HomophoneReplacerConfig homophoneReplacerConfig, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = homophoneReplacerConfig.dictDir;
        }
        if ((i2 & 2) != 0) {
            str2 = homophoneReplacerConfig.lexicon;
        }
        if ((i2 & 4) != 0) {
            str3 = homophoneReplacerConfig.ruleFsts;
        }
        return homophoneReplacerConfig.copy(str, str2, str3);
    }

    public final String component1() {
        return this.dictDir;
    }

    public final String component2() {
        return this.lexicon;
    }

    public final String component3() {
        return this.ruleFsts;
    }

    public final HomophoneReplacerConfig copy(String str, String str2, String str3) {
        glide.e(str, "dictDir");
        glide.e(str2, "lexicon");
        glide.e(str3, "ruleFsts");
        return new HomophoneReplacerConfig(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomophoneReplacerConfig)) {
            return false;
        }
        HomophoneReplacerConfig homophoneReplacerConfig = (HomophoneReplacerConfig) obj;
        return glide.a(this.dictDir, homophoneReplacerConfig.dictDir) && glide.a(this.lexicon, homophoneReplacerConfig.lexicon) && glide.a(this.ruleFsts, homophoneReplacerConfig.ruleFsts);
    }

    public final String getDictDir() {
        return this.dictDir;
    }

    public final String getLexicon() {
        return this.lexicon;
    }

    public final String getRuleFsts() {
        return this.ruleFsts;
    }

    public int hashCode() {
        return (((this.dictDir.hashCode() * 31) + this.lexicon.hashCode()) * 31) + this.ruleFsts.hashCode();
    }

    public final void setDictDir(String str) {
        glide.e(str, "<set-?>");
        this.dictDir = str;
    }

    public final void setLexicon(String str) {
        glide.e(str, "<set-?>");
        this.lexicon = str;
    }

    public final void setRuleFsts(String str) {
        glide.e(str, "<set-?>");
        this.ruleFsts = str;
    }

    public String toString() {
        return "HomophoneReplacerConfig(dictDir=" + this.dictDir + ", lexicon=" + this.lexicon + ", ruleFsts=" + this.ruleFsts + ')';
    }
}
