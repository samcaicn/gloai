package com.ss.ugc.effectplatform.model.net;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.x;

/* compiled from: EffectListPreloadResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/PreloadEffectModel;", "", "effect_id", "", "md5", "(Ljava/lang/String;Ljava/lang/String;)V", "getEffect_id", "()Ljava/lang/String;", "getMd5", "equals", "", "other", "hashCode", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class PreloadEffectModel {
    private final String effect_id;
    private final String md5;

    public PreloadEffectModel(String effect_id, String md5) {
        l.d(effect_id, "effect_id");
        l.d(md5, "md5");
        this.effect_id = effect_id;
        this.md5 = md5;
    }

    public final String getEffect_id() {
        return this.effect_id;
    }

    public final String getMd5() {
        return this.md5;
    }

    public boolean equals(Object other) {
        if (((PreloadEffectModel) ZeusTransformUtils.preCheckCast(this, PreloadEffectModel.class, "com.byted.broadcast.lite")) == other) {
            return true;
        }
        if (other == null || (!l.a(x.b(getClass()), x.b(other.getClass())))) {
            return false;
        }
        return ((l.a((Object) this.effect_id, (Object) ((PreloadEffectModel) ZeusTransformUtils.preCheckCast(other, PreloadEffectModel.class, "com.byted.broadcast.lite")).effect_id) ^ true) || (l.a((Object) this.md5, (Object) ((PreloadEffectModel) ZeusTransformUtils.preCheckCast(other, PreloadEffectModel.class, "com.byted.broadcast.lite")).md5) ^ true)) ? false : true;
    }

    public int hashCode() {
        return (this.effect_id.hashCode() * 31) + this.md5.hashCode();
    }
}
