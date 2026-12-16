package com.ss.ugc.effectplatform.model.net;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.android.socialbase.downloader.setting.DownloadSettingKeys;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.model.NetResponseChecker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: FetchFavoriteListResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001#B+\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001e\u001a\u00020\u001fH\u0016J\n\u0010 \u001a\u0004\u0018\u00010\u0000H\u0016J\n\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\"\u001a\u00020\bH\u0016R0\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006$"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse;", "Lcom/ss/ugc/effectplatform/model/NetResponseChecker;", "data", "", "Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse$Data;", "message", "", MonitorConstants.STATUS_CODE, "", "(Ljava/util/List;Ljava/lang/String;I)V", "value", "Lcom/ss/ugc/effectplatform/model/Effect;", "collection_effects", "getCollection_effects", "()Ljava/util/List;", "setCollection_effects", "(Ljava/util/List;)V", "getData", "setData", "effect_list", "getEffect_list", "setEffect_list", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getStatus_code", "()I", "setStatus_code", "(I)V", "checkValue", "", "getResponseData", "getResponseMessage", "getStatusCode", "Data", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class FetchFavoriteListResponse extends NetResponseChecker<FetchFavoriteListResponse> {
    private List<? extends Data> data;
    private String message;
    private int status_code;

    public FetchFavoriteListResponse() {
        this(null, null, 0, 7, null);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public FetchFavoriteListResponse getResponseData() {
        return this;
    }

    public /* synthetic */ FetchFavoriteListResponse(List list, String str, int i, int i2, g gVar) {
        this((i2 & 1) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str, (i2 & 4) != 0 ? 0 : i);
    }

    public List<Data> getData() {
        return this.data;
    }

    public void setData(List<? extends Data> list) {
        List<? extends Data> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.data = list2;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public int getStatus_code() {
        return this.status_code;
    }

    public void setStatus_code(int i) {
        this.status_code = i;
    }

    public FetchFavoriteListResponse(List<? extends Data> list, String str, int i) {
        List<? extends Data> data = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(data, "data");
        this.data = data;
        this.message = str;
        this.status_code = i;
    }

    public final List<Effect> getEffect_list() {
        List<Data> data = getData();
        if (data == null) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        return ((Data) ZeusTransformUtils.preCheckCast(data.get(0), Data.class, "com.byted.broadcast.lite")).getEffects();
    }

    public final void setEffect_list(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(getData(), Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            setData((List) ZeusTransformUtils.preCheckCast(s.d(new Data(null, null, null, null, null, 31, null)), List.class, "com.byted.broadcast.lite"));
        }
        ((Data) ZeusTransformUtils.preCheckCast(getData().get(0), Data.class, "com.byted.broadcast.lite")).setEffects(value);
    }

    public final List<Effect> getCollection_effects() {
        List<Data> data = getData();
        if (data == null) {
            return (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        return ((Data) ZeusTransformUtils.preCheckCast(data.get(0), Data.class, "com.byted.broadcast.lite")).getCollection();
    }

    public final void setCollection_effects(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(getData(), Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            setData((List) ZeusTransformUtils.preCheckCast(s.d(new Data(null, null, null, null, null, 31, null)), List.class, "com.byted.broadcast.lite"));
        }
        ((Data) ZeusTransformUtils.preCheckCast(getData().get(0), Data.class, "com.byted.broadcast.lite")).setCollection(value);
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public String getResponseMessage() {
        return getMessage();
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    public boolean checkValue() {
        if (getData() != null) {
            return !((Collection) ZeusTransformUtils.preCheckCast(r0, Collection.class, "com.byted.broadcast.lite")).isEmpty();
        }
        return false;
    }

    @Override // com.ss.ugc.effectplatform.model.NetResponseChecker
    /* renamed from: getStatusCode */
    public int getStatus_code() {
        return getStatus_code();
    }

    /* compiled from: FetchFavoriteListResponse.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\nR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/FetchFavoriteListResponse$Data;", "", DownloadSettingKeys.AhPlans.KEY_AH_PLAN_TYPE, "", "effects", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "collection", "bind_effects", "url_prefix", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBind_effects", "()Ljava/util/List;", "setBind_effects", "(Ljava/util/List;)V", "getCollection", "setCollection", "getEffects", "setEffects", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getUrl_prefix", "setUrl_prefix", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class Data {
        private List<? extends Effect> bind_effects;
        private List<? extends Effect> collection;
        private List<? extends Effect> effects;
        private String type;
        private List<String> url_prefix;

        public Data() {
            this(null, null, null, null, null, 31, null);
        }

        public Data(String type, List<? extends Effect> list, List<? extends Effect> list2, List<? extends Effect> list3, List<String> list4) {
            List<? extends Effect> effects = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            List<? extends Effect> collection = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
            List<? extends Effect> bind_effects = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
            List<String> url_prefix = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite");
            l.d(type, "type");
            l.d(effects, "effects");
            l.d(collection, "collection");
            l.d(bind_effects, "bind_effects");
            l.d(url_prefix, "url_prefix");
            this.type = type;
            this.effects = effects;
            this.collection = collection;
            this.bind_effects = bind_effects;
            this.url_prefix = url_prefix;
        }

        public String getType() {
            return this.type;
        }

        public void setType(String str) {
            l.d(str, "<set-?>");
            this.type = str;
        }

        public /* synthetic */ Data(String str, List list, List list2, List list3, List list4, int i, g gVar) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"), (i & 16) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite"));
        }

        public List<Effect> getEffects() {
            return this.effects;
        }

        public void setEffects(List<? extends Effect> list) {
            List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "<set-?>");
            this.effects = list2;
        }

        public List<Effect> getCollection() {
            return this.collection;
        }

        public void setCollection(List<? extends Effect> list) {
            List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "<set-?>");
            this.collection = list2;
        }

        public List<Effect> getBind_effects() {
            return this.bind_effects;
        }

        public void setBind_effects(List<? extends Effect> list) {
            List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "<set-?>");
            this.bind_effects = list2;
        }

        public List<String> getUrl_prefix() {
            return this.url_prefix;
        }

        public void setUrl_prefix(List<String> list) {
            List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            l.d(list2, "<set-?>");
            this.url_prefix = list2;
        }
    }
}
