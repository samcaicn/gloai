package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FetchFavoriteListResponseTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0011B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007H\u0016J\u0016\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0012"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/FetchFavoriteListResponseTemplate;", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "kFavoriteModel", "(Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;)V", "getKFavoriteModel", "()Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "getBindEffects", "", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "getCollectEffects", "getEffects", "getType", "", "getUrlPrefix", "setEffects", "", "value", "DataTemplate", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.m, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FetchFavoriteListResponseTemplate extends FetchFavoriteListResponse {
    private final transient FetchFavoriteListResponse kFavoriteModel;

    /* JADX WARN: Multi-variable type inference failed */
    public FetchFavoriteListResponseTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FetchFavoriteListResponseTemplate(FetchFavoriteListResponse fetchFavoriteListResponse) {
        super(null, null, 0, 7, null);
        this.kFavoriteModel = fetchFavoriteListResponse;
    }

    public /* synthetic */ FetchFavoriteListResponseTemplate(FetchFavoriteListResponse fetchFavoriteListResponse, int i, g gVar) {
        this((i & 1) != 0 ? (FetchFavoriteListResponse) ZeusTransformUtils.preCheckCast(null, FetchFavoriteListResponse.class, "com.byted.broadcast.lite") : fetchFavoriteListResponse);
    }

    public FetchFavoriteListResponse getKFavoriteModel() {
        return this.kFavoriteModel;
    }

    public String getType() {
        List<FetchFavoriteListResponse.Data> data;
        FetchFavoriteListResponse.Data data2;
        String type;
        FetchFavoriteListResponse kFavoriteModel = getKFavoriteModel();
        return (kFavoriteModel == null || (data = kFavoriteModel.getData()) == null || (data2 = (FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(data.get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")) == null || (type = data2.getType()) == null) ? ((FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(super.getData().get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")).getType() : type;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getEffects() {
        /*
            r7 = this;
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse r0 = r7.getKFavoriteModel()
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r0 == 0) goto L24
            java.util.List r3 = r0.getData()
            if (r3 == 0) goto L24
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            if (r3 == 0) goto L24
            java.util.List r3 = r3.getEffects()
            if (r3 == 0) goto L24
            goto L38
        L24:
            java.util.List r3 = super.getData()
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            java.util.List r3 = r3.getEffects()
        L38:
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto Le3
            java.lang.Object r4 = r3.get(r1)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r5 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            boolean r4 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r4 == 0) goto L60
            if (r3 == 0) goto L58
            goto Lf1
        L58:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>"
            r0.<init>(r1)
            throw r0
        L60:
            java.lang.Class<java.lang.Iterable> r4 = java.lang.Iterable.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.s.a(r3, r5)
            r4.<init>(r5)
            java.lang.Class<java.util.Collection> r5 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r3 = r3.iterator()
        L7f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r3.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.Effect> r6 = com.ss.ugc.effectplatform.model.Effect.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r2)
            com.ss.ugc.effectplatform.model.Effect r5 = (com.ss.ugc.effectplatform.model.Effect) r5
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = new com.ss.android.ugc.effectmanager.effect.model.Effect
            r6.<init>(r5)
            r4.add(r6)
            goto L7f
        L9a:
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r2)
            java.util.List r3 = (java.util.List) r3
            if (r0 == 0) goto Lbb
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            if (r0 == 0) goto Lbb
            r0.setEffects(r3)
        Lbb:
            java.util.List r0 = super.getData()
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf1
            java.util.List r0 = super.getData()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r1 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            r0.setEffects(r3)
            goto Lf1
        Le3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            r3 = r0
            java.util.List r3 = (java.util.List) r3
        Lf1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.FetchFavoriteListResponseTemplate.getEffects():java.util.List");
    }

    public void setEffects(List<? extends Effect> value) {
        List<FetchFavoriteListResponse.Data> data;
        FetchFavoriteListResponse.Data data2;
        List<? extends com.ss.ugc.effectplatform.model.Effect> value2 = (List) ZeusTransformUtils.wrapperContextForParams(value, List.class, "com.byted.broadcast.lite");
        l.d(value2, "value");
        FetchFavoriteListResponse kFavoriteModel = getKFavoriteModel();
        if (kFavoriteModel != null && (data = kFavoriteModel.getData()) != null && (data2 = (FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(data.get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")) != null) {
            data2.setEffects(value2);
        }
        if (!((Collection) ZeusTransformUtils.preCheckCast(super.getData(), Collection.class, "com.byted.broadcast.lite")).isEmpty()) {
            ((FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(super.getData().get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")).setEffects(value2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getCollectEffects() {
        /*
            r7 = this;
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse r0 = r7.getKFavoriteModel()
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r0 == 0) goto L24
            java.util.List r3 = r0.getData()
            if (r3 == 0) goto L24
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            if (r3 == 0) goto L24
            java.util.List r3 = r3.getCollection()
            if (r3 == 0) goto L24
            goto L38
        L24:
            java.util.List r3 = super.getData()
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            java.util.List r3 = r3.getCollection()
        L38:
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto Le3
            java.lang.Object r4 = r3.get(r1)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r5 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            boolean r4 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r4 == 0) goto L60
            if (r3 == 0) goto L58
            goto Lf1
        L58:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>"
            r0.<init>(r1)
            throw r0
        L60:
            java.lang.Class<java.lang.Iterable> r4 = java.lang.Iterable.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.s.a(r3, r5)
            r4.<init>(r5)
            java.lang.Class<java.util.Collection> r5 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r3 = r3.iterator()
        L7f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r3.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.Effect> r6 = com.ss.ugc.effectplatform.model.Effect.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r2)
            com.ss.ugc.effectplatform.model.Effect r5 = (com.ss.ugc.effectplatform.model.Effect) r5
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = new com.ss.android.ugc.effectmanager.effect.model.Effect
            r6.<init>(r5)
            r4.add(r6)
            goto L7f
        L9a:
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r2)
            java.util.List r3 = (java.util.List) r3
            if (r0 == 0) goto Lbb
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            if (r0 == 0) goto Lbb
            r0.setCollection(r3)
        Lbb:
            java.util.List r0 = super.getData()
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf1
            java.util.List r0 = super.getData()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r1 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            r0.setCollection(r3)
            goto Lf1
        Le3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            r3 = r0
            java.util.List r3 = (java.util.List) r3
        Lf1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.FetchFavoriteListResponseTemplate.getCollectEffects():java.util.List");
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (r3 != null) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.ss.android.ugc.effectmanager.effect.model.Effect> getBindEffects() {
        /*
            r7 = this;
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse r0 = r7.getKFavoriteModel()
            r1 = 0
            java.lang.String r2 = "com.byted.broadcast.lite"
            if (r0 == 0) goto L24
            java.util.List r3 = r0.getData()
            if (r3 == 0) goto L24
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            if (r3 == 0) goto L24
            java.util.List r3 = r3.getBind_effects()
            if (r3 == 0) goto L24
            goto L38
        L24:
            java.util.List r3 = super.getData()
            java.lang.Object r3 = r3.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r3 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r3
            java.util.List r3 = r3.getBind_effects()
        L38:
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            r4 = r4 ^ 1
            if (r4 == 0) goto Le3
            java.lang.Object r4 = r3.get(r1)
            java.lang.Class<com.ss.android.ugc.effectmanager.effect.model.Effect> r5 = com.ss.android.ugc.effectmanager.effect.model.Effect.class
            boolean r4 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r5)
            if (r4 == 0) goto L60
            if (r3 == 0) goto L58
            goto Lf1
        L58:
            kotlin.u r0 = new kotlin.u
            java.lang.String r1 = "null cannot be cast to non-null type kotlin.collections.List<com.ss.android.ugc.effectmanager.effect.model.Effect>"
            r0.<init>(r1)
            throw r0
        L60:
            java.lang.Class<java.lang.Iterable> r4 = java.lang.Iterable.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r2)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            int r5 = kotlin.collections.s.a(r3, r5)
            r4.<init>(r5)
            java.lang.Class<java.util.Collection> r5 = java.util.Collection.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r2)
            java.util.Collection r4 = (java.util.Collection) r4
            java.util.Iterator r3 = r3.iterator()
        L7f:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r3.next()
            java.lang.Class<com.ss.ugc.effectplatform.model.Effect> r6 = com.ss.ugc.effectplatform.model.Effect.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r2)
            com.ss.ugc.effectplatform.model.Effect r5 = (com.ss.ugc.effectplatform.model.Effect) r5
            com.ss.android.ugc.effectmanager.effect.model.Effect r6 = new com.ss.android.ugc.effectmanager.effect.model.Effect
            r6.<init>(r5)
            r4.add(r6)
            goto L7f
        L9a:
            java.lang.Class<java.util.List> r3 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r3, r2)
            java.util.List r3 = (java.util.List) r3
            if (r0 == 0) goto Lbb
            java.util.List r0 = r0.getData()
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r4 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            if (r0 == 0) goto Lbb
            r0.setBind_effects(r3)
        Lbb:
            java.util.List r0 = super.getData()
            java.lang.Class<java.util.Collection> r4 = java.util.Collection.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r4, r2)
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lf1
            java.util.List r0 = super.getData()
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class<com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data> r1 = com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse$Data r0 = (com.ss.ugc.effectplatform.model.net.FetchFavoriteListResponse.Data) r0
            r0.setBind_effects(r3)
            goto Lf1
        Le3:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.Class<java.util.List> r1 = java.util.List.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
            r3 = r0
            java.util.List r3 = (java.util.List) r3
        Lf1:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.effectmanager.effect.model.template.FetchFavoriteListResponseTemplate.getBindEffects():java.util.List");
    }

    public List<String> getUrlPrefix() {
        List<FetchFavoriteListResponse.Data> data;
        FetchFavoriteListResponse.Data data2;
        List<String> url_prefix;
        FetchFavoriteListResponse kFavoriteModel = getKFavoriteModel();
        return (kFavoriteModel == null || (data = kFavoriteModel.getData()) == null || (data2 = (FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(data.get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")) == null || (url_prefix = data2.getUrl_prefix()) == null) ? ((FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(super.getData().get(0), FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite")).getUrl_prefix() : url_prefix;
    }

    /* compiled from: FetchFavoriteListResponseTemplate.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/FetchFavoriteListResponseTemplate$DataTemplate;", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse$Data;", "kData", "(Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse$Data;)V", "getKData", "()Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse$Data;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.m$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a extends FetchFavoriteListResponse.Data {
        private final transient FetchFavoriteListResponse.Data kData;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public a(FetchFavoriteListResponse.Data data) {
            super(null, null, null, null, null, 31, null);
            this.kData = data;
        }

        public /* synthetic */ a(FetchFavoriteListResponse.Data data, int i, g gVar) {
            this((i & 1) != 0 ? (FetchFavoriteListResponse.Data) ZeusTransformUtils.preCheckCast(null, FetchFavoriteListResponse.Data.class, "com.byted.broadcast.lite") : data);
        }

        public FetchFavoriteListResponse.Data getKData() {
            return this.kData;
        }
    }
}
