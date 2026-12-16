package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectPanelModel;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.effectplatform.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectChannelResponseTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003R2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR2\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\f0\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR2\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000bR*\u0010\u0013\u001a\u0004\u0018\u00010\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R&\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0004\u001a\u00020\u001a8V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010 \u001a\u0004\u0018\u00010\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00068V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0015\"\u0004\b\"\u0010\u0017R2\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020#0\u00058V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\t\"\u0004\b&\u0010\u000b¨\u0006'"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/EffectChannelResponseTemplate;", "Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "kChannelResponse", "(Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;)V", "value", "", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "allCategoryEffects", "getAllCategoryEffects", "()Ljava/util/List;", "setAllCategoryEffects", "(Ljava/util/List;)V", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryResponse;", "categoryResponseList", "getCategoryResponseList", "setCategoryResponseList", "collections", "getCollections", "setCollections", "frontEffect", "getFrontEffect", "()Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "setFrontEffect", "(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", "getKChannelResponse", "()Lcom/ss/ugc/effectplatform/model/EffectChannelResponse;", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectPanelModel;", "panelModel", "getPanelModel", "()Lcom/ss/android/ugc/effectmanager/effect/model/EffectPanelModel;", "setPanelModel", "(Lcom/ss/android/ugc/effectmanager/effect/model/EffectPanelModel;)V", "rearEffect", "getRearEffect", "setRearEffect", "", "urlPrefix", "getUrlPrefix", "setUrlPrefix", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectChannelResponseTemplate extends EffectChannelResponse {
    private List<? extends Effect> allCategoryEffects;
    private List<EffectCategoryResponse> categoryResponseList;
    private List<? extends Effect> collections;
    private Effect frontEffect;
    private final transient EffectChannelResponse kChannelResponse;
    private EffectPanelModel panelModel;
    private Effect rearEffect;
    private List<String> urlPrefix;

    /* JADX WARN: Multi-variable type inference failed */
    public EffectChannelResponseTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EffectChannelResponseTemplate(EffectChannelResponse effectChannelResponse) {
        super(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
        this.kChannelResponse = effectChannelResponse;
        this.allCategoryEffects = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.categoryResponseList = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.collections = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        this.panelModel = new EffectPanelModel(null, 1, 0 == true ? 1 : 0);
        this.urlPrefix = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
    }

    public /* synthetic */ EffectChannelResponseTemplate(EffectChannelResponse effectChannelResponse, int i, g gVar) {
        this((i & 1) != 0 ? (EffectChannelResponse) ZeusTransformUtils.preCheckCast(null, EffectChannelResponse.class, "com.byted.broadcast.lite") : effectChannelResponse);
    }

    public EffectChannelResponse getKChannelResponse() {
        return this.kChannelResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getAllCategoryEffects() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.EffectChannelResponse r0 = r6.getKChannelResponse()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getAll_category_effects()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getAll_category_effects()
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
            r0.setAll_category_effects(r1)
        L82:
            super.setAll_category_effects(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.EffectChannelResponseTemplate.getAllCategoryEffects():java.util.List");
    }

    public void setAllCategoryEffects(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.allCategoryEffects = value;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setAll_category_effects(value);
        }
        super.setAll_category_effects(value);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse> getCategoryResponseList() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.EffectChannelResponse r0 = r6.getKChannelResponse()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getCategory_responses()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getCategory_responses()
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
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse> r4 = com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r2, r4)
            if (r2 == 0) goto L3b
            if (r1 == 0) goto L33
            goto L94
        L33:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse>"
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
            java.lang.Class<com.ss.ugc.effectplatform.model.EffectCategoryResponse> r5 = com.ss.ugc.effectplatform.model.EffectCategoryResponse.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r3)
            com.ss.ugc.effectplatform.model.EffectCategoryResponse r4 = (com.ss.ugc.effectplatform.model.EffectCategoryResponse) r4
            com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse r5 = new com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse
            r5.<init>(r4)
            r2.add(r5)
            goto L5a
        L75:
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r1, r3)
            java.util.List r1 = (java.util.List) r1
            if (r0 == 0) goto L82
            r0.setCategory_responses(r1)
        L82:
            super.setCategory_responses(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.EffectChannelResponseTemplate.getCategoryResponseList():java.util.List");
    }

    public void setCategoryResponseList(List<EffectCategoryResponse> list) {
        List<EffectCategoryResponse> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.categoryResponseList = value;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setCategory_responses(value);
        }
        super.setCategory_responses(value);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000a, code lost:
    
        if (r1 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getCollections() {
        /*
            r6 = this;
            com.ss.ugc.effectplatform.model.EffectChannelResponse r0 = r6.getKChannelResponse()
            if (r0 == 0) goto Ld
            java.util.List r1 = r0.getCollection_list()
            if (r1 == 0) goto Ld
            goto L11
        Ld:
            java.util.List r1 = super.getCollection_list()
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
            r0.setCollection_list(r1)
        L82:
            super.setCollection_list(r1)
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.EffectChannelResponseTemplate.getCollections():java.util.List");
    }

    public void setCollections(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.collections = value;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setCollection_list(value);
        }
        super.setCollection_list(value);
    }

    public EffectPanelModel getPanelModel() {
        com.ss.ugc.effectplatform.model.EffectPanelModel panel_model;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse == null || (panel_model = kChannelResponse.getPanel_model()) == null) {
            panel_model = super.getPanel_model();
        }
        return new EffectPanelModel(panel_model);
    }

    public void setPanelModel(EffectPanelModel value) {
        l.d(value, "value");
        this.panelModel = value;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setPanel_model((com.ss.ugc.effectplatform.model.EffectPanelModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.EffectPanelModel.class, "com.byted.broadcast.lite"));
        }
        super.setPanel_model((com.ss.ugc.effectplatform.model.EffectPanelModel) ZeusTransformUtils.preCheckCast(value, com.ss.ugc.effectplatform.model.EffectPanelModel.class, "com.byted.broadcast.lite"));
    }

    public List<String> getUrlPrefix() {
        List<String> url_prefix;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        return (kChannelResponse == null || (url_prefix = kChannelResponse.getUrl_prefix()) == null) ? super.getUrl_prefix() : url_prefix;
    }

    public void setUrlPrefix(List<String> list) {
        List<String> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.urlPrefix = value;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setUrl_prefix(value);
        }
        super.setUrl_prefix(value);
    }

    public Effect getFrontEffect() {
        com.ss.ugc.effectplatform.model.Effect front_effect;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse == null || (front_effect = kChannelResponse.getFront_effect()) == null) {
            front_effect = super.getFront_effect();
        }
        return new Effect(front_effect);
    }

    public void setFrontEffect(Effect effect) {
        this.frontEffect = effect;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setFront_effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"));
        }
        super.setFront_effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"));
    }

    public Effect getRearEffect() {
        com.ss.ugc.effectplatform.model.Effect rear_effect;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse == null || (rear_effect = kChannelResponse.getRear_effect()) == null) {
            rear_effect = super.getRear_effect();
        }
        return new Effect(rear_effect);
    }

    public void setRearEffect(Effect effect) {
        this.rearEffect = effect;
        EffectChannelResponse kChannelResponse = getKChannelResponse();
        if (kChannelResponse != null) {
            kChannelResponse.setRear_effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"));
        }
        super.setRear_effect((com.ss.ugc.effectplatform.model.Effect) ZeusTransformUtils.preCheckCast(effect, com.ss.ugc.effectplatform.model.Effect.class, "com.byted.broadcast.lite"));
    }
}
