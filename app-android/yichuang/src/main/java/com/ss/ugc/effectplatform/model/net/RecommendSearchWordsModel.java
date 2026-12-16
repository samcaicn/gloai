package com.ss.ugc.effectplatform.model.net;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: RecommendSearchWordsResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/RecommendSearchWordsModel;", "", "search_tips", "", "effects", "", "Lcom/ss/ugc/effectplatform/model/net/EffectNameModel;", "(Ljava/lang/String;Ljava/util/List;)V", "getEffects", "()Ljava/util/List;", "setEffects", "(Ljava/util/List;)V", "getSearch_tips", "()Ljava/lang/String;", "setSearch_tips", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* data */ class RecommendSearchWordsModel {
    private List<EffectNameModel> effects;
    private String search_tips;

    /* JADX WARN: Multi-variable type inference failed */
    public RecommendSearchWordsModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ RecommendSearchWordsModel copy$default(RecommendSearchWordsModel recommendSearchWordsModel, String str, List list, int i, Object obj) {
        List<EffectNameModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if ((i & 1) != 0) {
            str = recommendSearchWordsModel.search_tips;
        }
        if ((i & 2) != 0) {
            list2 = recommendSearchWordsModel.effects;
        }
        return recommendSearchWordsModel.copy(str, list2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSearch_tips() {
        return this.search_tips;
    }

    public final List<EffectNameModel> component2() {
        return this.effects;
    }

    public final RecommendSearchWordsModel copy(String search_tips, List<EffectNameModel> effects) {
        return new RecommendSearchWordsModel(search_tips, (List) ZeusTransformUtils.wrapperContextForParams(effects, List.class, "com.byted.broadcast.lite"));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, RecommendSearchWordsModel.class)) {
            return false;
        }
        RecommendSearchWordsModel recommendSearchWordsModel = (RecommendSearchWordsModel) ZeusTransformUtils.preCheckCast(other, RecommendSearchWordsModel.class, "com.byted.broadcast.lite");
        return l.a((Object) this.search_tips, (Object) recommendSearchWordsModel.search_tips) && l.a(this.effects, recommendSearchWordsModel.effects);
    }

    public int hashCode() {
        String str = this.search_tips;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        List<EffectNameModel> list = this.effects;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "RecommendSearchWordsModel(search_tips=" + this.search_tips + ", effects=" + this.effects + ")";
    }

    public RecommendSearchWordsModel(String str, List<EffectNameModel> list) {
        List<EffectNameModel> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.search_tips = str;
        this.effects = list2;
    }

    public /* synthetic */ RecommendSearchWordsModel(String str, List list, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public final String getSearch_tips() {
        return this.search_tips;
    }

    public final void setSearch_tips(String str) {
        this.search_tips = str;
    }

    public final List<EffectNameModel> getEffects() {
        return this.effects;
    }

    public final void setEffects(List<EffectNameModel> list) {
        this.effects = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }
}
