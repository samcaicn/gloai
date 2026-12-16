package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.net.SearchEffectResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: SearchEffectResponseTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u0016\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016R2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR&\u0010\r\u001a\u00020\f2\u0006\u0010\u0004\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/SearchEffectResponseTemplate;", "Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponse;", "kSearchEffect", "(Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponse;)V", "value", "", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "bindEffects", "getBindEffects", "()Ljava/util/List;", "setBindEffects", "(Ljava/util/List;)V", "", "hasMore", "getHasMore", "()Z", "setHasMore", "(Z)V", "getKSearchEffect", "()Lcom/ss/ugc/effectplatform/model/net/SearchEffectResponse;", "getCollection", "getEffects", "setCollection", "", "setEffects", "effects", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.t, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class SearchEffectResponseTemplate extends SearchEffectResponse {
    private List<? extends Effect> bindEffects;
    private boolean hasMore;
    private final transient SearchEffectResponse kSearchEffect;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchEffectResponseTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public SearchEffectResponseTemplate(SearchEffectResponse searchEffectResponse) {
        super(false, 0, null, null, null, 0, null, 127, null);
        this.kSearchEffect = searchEffectResponse;
        this.bindEffects = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ SearchEffectResponseTemplate(SearchEffectResponse searchEffectResponse, int i, g gVar) {
        this((i & 1) != 0 ? (SearchEffectResponse) ZeusTransformUtils.preCheckCast(null, SearchEffectResponse.class, "com.byted.broadcast.lite") : searchEffectResponse);
    }

    public SearchEffectResponse getKSearchEffect() {
        return this.kSearchEffect;
    }

    public boolean getHasMore() {
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        return kSearchEffect != null ? kSearchEffect.getHas_more() : super.getHas_more();
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect != null) {
            kSearchEffect.setHas_more(z);
        }
        super.setHas_more(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getBindEffects() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.net.SearchEffectResponse r0 = r6.getKSearchEffect()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getBind_effects()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getBind_effects()
        L11:
            java.lang.Class<java.util.Collection> r2 = java.util.Collection.class
            java.lang.String r3 = "com.byted.broadcast.lite"
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            r2 = r2 ^ 1
            if (r2 == 0) goto L86
            r2 = 0
            java.lang.Object r2 = r1.get(r2)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r4 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            if (r2 == 0) goto L3b
            if (r1 == 0) goto L33
            goto L94
        L33:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>"
            r0.<init>(r1)
            throw r0
        L3b:
            java.lang.Class<java.lang.Iterable> r2 = java.lang.Iterable.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r2, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.s.a(r1, r4)
            r2.<init>(r4)
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r4, r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L5a:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L75
            java.lang.Object r4 = r1.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.Effect> r5 = com.ss.ugc.effectplatform.model.Effect.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            com.ss.ugc.effectplatform.model.Effect r4 = (com.ss.ugc.effectplatform.model.Effect) r4
            com.ss.android.ugc.effectmanager.effect.model.Effect r5 = new com.ss.android.ugc.effectmanager.effect.model.Effect
            r5.<init>(r4)
            r2.add(r5)
            goto L5a
        L75:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r0 == 0) goto L82
            r0.setBind_effects(r1)
        L82:
            super.setBind_effects(r1)
            goto L94
        L86:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r3)
            r1 = r0
            java.util.List r1 = (java.util.List) r1
        L94:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.SearchEffectResponseTemplate.getBindEffects():java.util.List");
    }

    public void setBindEffects(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.bindEffects = value;
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect != null) {
            kSearchEffect.setBind_effects(value);
        }
        super.setBind_effects(value);
    }

    public List<Effect> getEffects() {
        List<com.ss.ugc.effectplatform.model.Effect> effect_list;
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect == null || (effect_list = kSearchEffect.getEffect_list()) == null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(super.getEffect_list(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(new Effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite")));
            }
            return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(effect_list, Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            collection2.add(new Effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite")));
        }
        return (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
    }

    public void setEffects(List<? extends Effect> effects) {
        List<? extends com.ss.ugc.effectplatform.model.Effect> effects2 = (List) ZeusTransformUtils.wrapperContextForParams(effects, List.class, "com.byted.broadcast.lite");
        l.d(effects2, "effects");
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect != null) {
            kSearchEffect.setEffect_list(effects2);
        }
        super.setEffect_list(effects2);
    }

    public List<Effect> getCollection() {
        List<com.ss.ugc.effectplatform.model.Effect> collection_list;
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect == null || (collection_list = kSearchEffect.getCollection_list()) == null) {
            Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(super.getCollection_list(), Iterable.class, "com.byted.broadcast.lite");
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                collection.add(new Effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(it.next(), com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite")));
            }
            return (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite");
        }
        Iterable iterable2 = (Iterable) ZeusTransformUtils.preCheckCast(collection_list, Iterable.class, "com.byted.broadcast.lite");
        Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(s.a(iterable2, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            collection2.add(new Effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(it2.next(), com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite")));
        }
        return (List) ZeusTransformUtils.preCheckCast(collection2, List.class, "com.byted.broadcast.lite");
    }

    public void setCollection(List<? extends Effect> value) {
        List<? extends com.ss.ugc.effectplatform.model.Effect> value2 = (List) ZeusTransformUtils.wrapperContextForParams(value, List.class, "com.byted.broadcast.lite");
        l.d(value2, "value");
        SearchEffectResponse kSearchEffect = getKSearchEffect();
        if (kSearchEffect != null) {
            kSearchEffect.setCollection_list(value2);
        }
        super.setCollection_list(value2);
    }
}
