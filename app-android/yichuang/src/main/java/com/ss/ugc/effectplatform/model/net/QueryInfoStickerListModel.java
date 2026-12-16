package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.ss.ugc.effectplatform.model.EffectCategoryModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: QueryInfoStickerListModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0002\u0010\u000eJ\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0011\u0010'\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u0081\u0001\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001a¨\u00062"}, d2 = {"Lcom/ss/ugc/effectplatform/model/net/QueryInfoStickerListModel;", "", "version", "", "panel", "effects", "", "Lcom/ss/ugc/effectplatform/model/net/InfoStickerEffect;", "collection", "category", "Lcom/ss/ugc/effectplatform/model/EffectCategoryModel;", "front_effect_id", "rear_effect_id", "url_prefix", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCategory", "()Ljava/util/List;", "setCategory", "(Ljava/util/List;)V", "getCollection", "setCollection", "getEffects", "setEffects", "getFront_effect_id", "()Ljava/lang/String;", "setFront_effect_id", "(Ljava/lang/String;)V", "getPanel", "setPanel", "getRear_effect_id", "setRear_effect_id", "getUrl_prefix", "setUrl_prefix", "getVersion", "setVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* data */ class QueryInfoStickerListModel {
    private List<? extends EffectCategoryModel> category;
    private List<InfoStickerEffect> collection;
    private List<InfoStickerEffect> effects;
    private String front_effect_id;
    private String panel;
    private String rear_effect_id;
    private List<String> url_prefix;
    private String version;

    public QueryInfoStickerListModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ QueryInfoStickerListModel copy$default(QueryInfoStickerListModel queryInfoStickerListModel, String str, String str2, List list, List list2, List list3, String str3, String str4, List list4, int i, Object obj) {
        List<InfoStickerEffect> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<InfoStickerEffect> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<? extends EffectCategoryModel> list7 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        List<String> list8 = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite");
        String str5 = (i & 1) != 0 ? queryInfoStickerListModel.version : str;
        String str6 = (i & 2) != 0 ? queryInfoStickerListModel.panel : str2;
        if ((i & 4) != 0) {
            list5 = queryInfoStickerListModel.effects;
        }
        if ((i & 8) != 0) {
            list6 = queryInfoStickerListModel.collection;
        }
        if ((i & 16) != 0) {
            list7 = queryInfoStickerListModel.category;
        }
        return queryInfoStickerListModel.copy(str5, str6, list5, list6, list7, (i & 32) != 0 ? queryInfoStickerListModel.front_effect_id : str3, (i & 64) != 0 ? queryInfoStickerListModel.rear_effect_id : str4, (i & MainDexIgnore.IGNORE_METHODS_STATIC) != 0 ? queryInfoStickerListModel.url_prefix : list8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPanel() {
        return this.panel;
    }

    public final List<InfoStickerEffect> component3() {
        return this.effects;
    }

    public final List<InfoStickerEffect> component4() {
        return this.collection;
    }

    public final List<EffectCategoryModel> component5() {
        return this.category;
    }

    /* renamed from: component6, reason: from getter */
    public final String getFront_effect_id() {
        return this.front_effect_id;
    }

    /* renamed from: component7, reason: from getter */
    public final String getRear_effect_id() {
        return this.rear_effect_id;
    }

    public final List<String> component8() {
        return this.url_prefix;
    }

    public final QueryInfoStickerListModel copy(String version, String panel, List<InfoStickerEffect> effects, List<InfoStickerEffect> collection, List<? extends EffectCategoryModel> category, String front_effect_id, String rear_effect_id, List<String> url_prefix) {
        return new QueryInfoStickerListModel(version, panel, (List) ZeusTransformUtils.wrapperContextForParams(effects, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(collection, List.class, "com.byted.broadcast.lite"), (List) ZeusTransformUtils.wrapperContextForParams(category, List.class, "com.byted.broadcast.lite"), front_effect_id, rear_effect_id, (List) ZeusTransformUtils.wrapperContextForParams(url_prefix, List.class, "com.byted.broadcast.lite"));
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, QueryInfoStickerListModel.class)) {
            return false;
        }
        QueryInfoStickerListModel queryInfoStickerListModel = (QueryInfoStickerListModel) ZeusTransformUtils.preCheckCast(other, QueryInfoStickerListModel.class, "com.byted.broadcast.lite");
        return l.a((Object) this.version, (Object) queryInfoStickerListModel.version) && l.a((Object) this.panel, (Object) queryInfoStickerListModel.panel) && l.a(this.effects, queryInfoStickerListModel.effects) && l.a(this.collection, queryInfoStickerListModel.collection) && l.a(this.category, queryInfoStickerListModel.category) && l.a((Object) this.front_effect_id, (Object) queryInfoStickerListModel.front_effect_id) && l.a((Object) this.rear_effect_id, (Object) queryInfoStickerListModel.rear_effect_id) && l.a(this.url_prefix, queryInfoStickerListModel.url_prefix);
    }

    public int hashCode() {
        String str = this.version;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.panel;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<InfoStickerEffect> list = this.effects;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        List<InfoStickerEffect> list2 = this.collection;
        int hashCode4 = (hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31;
        List<? extends EffectCategoryModel> list3 = this.category;
        int hashCode5 = (hashCode4 + (list3 != null ? list3.hashCode() : 0)) * 31;
        String str3 = this.front_effect_id;
        int hashCode6 = (hashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.rear_effect_id;
        int hashCode7 = (hashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List<String> list4 = this.url_prefix;
        return hashCode7 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "QueryInfoStickerListModel(version=" + this.version + ", panel=" + this.panel + ", effects=" + this.effects + ", collection=" + this.collection + ", category=" + this.category + ", front_effect_id=" + this.front_effect_id + ", rear_effect_id=" + this.rear_effect_id + ", url_prefix=" + this.url_prefix + ")";
    }

    public QueryInfoStickerListModel(String str, String str2, List<InfoStickerEffect> list, List<InfoStickerEffect> list2, List<? extends EffectCategoryModel> list3, String str3, String str4, List<String> list4) {
        List<InfoStickerEffect> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<InfoStickerEffect> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<? extends EffectCategoryModel> list7 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        List<String> list8 = (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite");
        this.version = str;
        this.panel = str2;
        this.effects = list5;
        this.collection = list6;
        this.category = list7;
        this.front_effect_id = str3;
        this.rear_effect_id = str4;
        this.url_prefix = list8;
    }

    public /* synthetic */ QueryInfoStickerListModel(String str, String str2, List list, List list2, List list3, String str3, String str4, List list4, int i, g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str2, (i & 4) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 8) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i & 16) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"), (i & 32) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str3, (i & 64) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str4, (i & MainDexIgnore.IGNORE_METHODS_STATIC) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list4, List.class, "com.byted.broadcast.lite"));
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final String getPanel() {
        return this.panel;
    }

    public final void setPanel(String str) {
        this.panel = str;
    }

    public final List<InfoStickerEffect> getEffects() {
        return this.effects;
    }

    public final void setEffects(List<InfoStickerEffect> list) {
        this.effects = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final List<InfoStickerEffect> getCollection() {
        return this.collection;
    }

    public final void setCollection(List<InfoStickerEffect> list) {
        this.collection = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final List<EffectCategoryModel> getCategory() {
        return this.category;
    }

    public final void setCategory(List<? extends EffectCategoryModel> list) {
        this.category = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final String getFront_effect_id() {
        return this.front_effect_id;
    }

    public final void setFront_effect_id(String str) {
        this.front_effect_id = str;
    }

    public final String getRear_effect_id() {
        return this.rear_effect_id;
    }

    public final void setRear_effect_id(String str) {
        this.rear_effect_id = str;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final void setUrl_prefix(List<String> list) {
        this.url_prefix = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }
}
