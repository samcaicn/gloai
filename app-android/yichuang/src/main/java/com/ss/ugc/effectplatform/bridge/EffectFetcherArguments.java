package com.ss.ugc.effectplatform.bridge;

import com.ss.ugc.effectplatform.model.Effect;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EffectFetcherArguments.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0006HÖ\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "downloadUrl", "", "", "effectDir", "(Lcom/ss/ugc/effectplatform/model/Effect;Ljava/util/List;Ljava/lang/String;)V", "getDownloadUrl", "()Ljava/util/List;", "getEffect", "()Lcom/ss/ugc/effectplatform/model/Effect;", "getEffectDir", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.a.b, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* data */ class EffectFetcherArguments {

    /* renamed from: a, reason: from toString */
    private final Effect effect;

    /* renamed from: b, reason: from toString */
    private final List<String> downloadUrl;

    /* renamed from: c, reason: from toString */
    private final String effectDir;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, EffectFetcherArguments.class)) {
            return false;
        }
        EffectFetcherArguments effectFetcherArguments = (EffectFetcherArguments) ZeusTransformUtils.preCheckCast(other, EffectFetcherArguments.class, "com.byted.broadcast.lite");
        return l.a(this.effect, effectFetcherArguments.effect) && l.a(this.downloadUrl, effectFetcherArguments.downloadUrl) && l.a((Object) this.effectDir, (Object) effectFetcherArguments.effectDir);
    }

    public int hashCode() {
        Effect effect = this.effect;
        int hashCode = (effect != null ? effect.hashCode() : 0) * 31;
        List<String> list = this.downloadUrl;
        int hashCode2 = (hashCode + (list != null ? list.hashCode() : 0)) * 31;
        String str = this.effectDir;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "EffectFetcherArguments(effect=" + this.effect + ", downloadUrl=" + this.downloadUrl + ", effectDir=" + this.effectDir + ")";
    }

    public EffectFetcherArguments(Effect effect, List<String> list, String str) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(effect, "effect");
        this.effect = effect;
        this.downloadUrl = list2;
        this.effectDir = str;
    }

    /* renamed from: a, reason: from getter */
    public final Effect getEffect() {
        return this.effect;
    }

    public final List<String> b() {
        return this.downloadUrl;
    }

    /* renamed from: c, reason: from getter */
    public final String getEffectDir() {
        return this.effectDir;
    }
}
