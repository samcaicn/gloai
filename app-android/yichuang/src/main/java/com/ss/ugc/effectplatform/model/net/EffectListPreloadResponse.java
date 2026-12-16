package com.ss.ugc.effectplatform.model.net;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: EffectListPreloadResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001Bi\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\rJ\b\u0010!\u001a\u00020\"H\u0016J\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003J\n\u0010$\u001a\u0004\u0018\u00010\u0000H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010&\u001a\u00020\u000bH\u0016R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000f\"\u0004\b\u0015\u0010\u0011R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000fR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011¨\u0006'"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/EffectListPreloadResponse;", "Lcom/ss/ugc/effectplatform/model/NetResponseChecker;", "preloading_effect_id_list", "", "", "data", "Lcom/ss/ugc/effectplatform/model/Effect;", "collection", "bind_effects", "url_prefix", MonitorConstants.STATUS_CODE, "", "message", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;)V", "getBind_effects", "()Ljava/util/List;", "setBind_effects", "(Ljava/util/List;)V", "getCollection", "setCollection", "getData", "setData", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getPreloading_effect_id_list", "getStatus_code", "()I", "setStatus_code", "(I)V", "getUrl_prefix", "setUrl_prefix", "checkValue", "", "getPreloadEffectList", "getResponseData", "getResponseMessage", "getStatusCode", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectListPreloadResponse extends NetResponseChecker<EffectListPreloadResponse> {
    private List<? extends Effect> bind_effects;
    private List<? extends Effect> collection;
    private List<? extends Effect> data;
    private String message;
    private final List<String> preloading_effect_id_list;
    private int status_code;
    private List<String> url_prefix;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public EffectListPreloadResponse getResponseData() {
        return this;
    }

    public final List<String> getPreloading_effect_id_list() {
        return this.preloading_effect_id_list;
    }

    public /* synthetic */ EffectListPreloadResponse(List list, List list2, List list3, List list4, List list5, int i, String str, int i2, g gVar) {
        this((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"), (i2 & 8) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite"), (i2 & 16) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list5, List.class, "com.byted.broadcast.lite"), (i2 & 32) != 0 ? 0 : i, (i2 & 64) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str);
    }

    public final List<Effect> getData() {
        return this.data;
    }

    public final void setData(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.data = list2;
    }

    public final List<Effect> getCollection() {
        return this.collection;
    }

    public final void setCollection(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.collection = list2;
    }

    public final List<Effect> getBind_effects() {
        return this.bind_effects;
    }

    public final void setBind_effects(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.bind_effects = list2;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final void setUrl_prefix(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.url_prefix = list2;
    }

    public final int getStatus_code() {
        return this.status_code;
    }

    public final void setStatus_code(int i) {
        this.status_code = i;
    }

    public EffectListPreloadResponse(List<String> list, List<? extends Effect> list2, List<? extends Effect> list3, List<? extends Effect> list4, List<String> list5, int i, String str) {
        List<String> preloading_effect_id_list = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> data = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> collection = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> bind_effects = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite");
        List<String> url_prefix = (List) ZeusTransformUtils.wrapperContextForParams(list5, List.class, "com.byted.broadcast.lite");
        l.d(preloading_effect_id_list, "preloading_effect_id_list");
        l.d(data, "data");
        l.d(collection, "collection");
        l.d(bind_effects, "bind_effects");
        l.d(url_prefix, "url_prefix");
        this.preloading_effect_id_list = preloading_effect_id_list;
        this.data = data;
        this.collection = collection;
        this.bind_effects = bind_effects;
        this.url_prefix = url_prefix;
        this.status_code = i;
        this.message = str;
    }

    public final String getMessage() {
        return this.message;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public String getResponseMessage() {
        return this.message;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    /* renamed from: getStatusCode, reason: from getter */
    public int getStatus_code() {
        return this.status_code;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public boolean checkValue() {
        return !((Collection) ZeusTransformUtils.preCheckCast(this.data, Collection.class, "com.byted.broadcast.lite")).isEmpty();
    }

    public final List<Effect> getPreloadEffectList() {
        ArrayList arrayList = new ArrayList();
        List<? extends Effect> list = this.data;
        if (list != null) {
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite"));
        }
        List<? extends Effect> list2 = this.collection;
        if (list2 != null) {
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
        }
        List<? extends Effect> list3 = this.bind_effects;
        if (list3 != null) {
            arrayList.addAll((Collection) ZeusTransformUtils.preCheckCast(list3, Collection.class, "com.byted.broadcast.lite"));
        }
        return (List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite");
    }
}
