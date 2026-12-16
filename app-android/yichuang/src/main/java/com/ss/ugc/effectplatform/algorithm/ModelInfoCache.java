package com.ss.ugc.effectplatform.algorithm;

import com.ss.ugc.effectplatform.model.LocalModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AlgorithmModelInfoMemoryCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/ModelInfoCache;", "", "localModelInfo", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "serverModelInfo", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "(Lcom/ss/ugc/effectplatform/model/LocalModelInfo;Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;)V", "getLocalModelInfo", "()Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "setLocalModelInfo", "(Lcom/ss/ugc/effectplatform/model/LocalModelInfo;)V", "getServerModelInfo", "()Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "setServerModelInfo", "(Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.h, reason: from Kotlin metadata and from toString */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* data */ class ModelInfoCache {

    /* renamed from: a, reason: from toString */
    private LocalModelInfo localModelInfo;

    /* renamed from: b, reason: from toString */
    private ModelInfo serverModelInfo;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, ModelInfoCache.class)) {
            return false;
        }
        ModelInfoCache modelInfoCache = (ModelInfoCache) ZeusTransformUtils.preCheckCast(other, ModelInfoCache.class, "com.byted.broadcast.lite");
        return l.a(this.localModelInfo, modelInfoCache.localModelInfo) && l.a(this.serverModelInfo, modelInfoCache.serverModelInfo);
    }

    public int hashCode() {
        LocalModelInfo localModelInfo = this.localModelInfo;
        int hashCode = (localModelInfo != null ? localModelInfo.hashCode() : 0) * 31;
        ModelInfo modelInfo = this.serverModelInfo;
        return hashCode + (modelInfo != null ? modelInfo.hashCode() : 0);
    }

    public String toString() {
        return "ModelInfoCache(localModelInfo=" + this.localModelInfo + ", serverModelInfo=" + this.serverModelInfo + ")";
    }

    public ModelInfoCache(LocalModelInfo localModelInfo, ModelInfo serverModelInfo) {
        l.d(localModelInfo, "localModelInfo");
        l.d(serverModelInfo, "serverModelInfo");
        this.localModelInfo = localModelInfo;
        this.serverModelInfo = serverModelInfo;
    }

    /* renamed from: a, reason: from getter */
    public final LocalModelInfo getLocalModelInfo() {
        return this.localModelInfo;
    }

    /* renamed from: b, reason: from getter */
    public final ModelInfo getServerModelInfo() {
        return this.serverModelInfo;
    }
}
