package com.ss.ugc.effectplatform.model;

import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: CategoryEffectModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0017\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\u000fR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R0\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\t\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001a\u0010\u0004\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001b¨\u0006*"}, d2 = {"Lcom/ss/ugc/effectplatform/model/CategoryEffectModel;", "", "category_key", "", "version", "has_more", "", "cursor", "", "sorting_position", "collection", "", "Lcom/ss/ugc/effectplatform/model/Effect;", "effects", "bind_effects", "(Ljava/lang/String;Ljava/lang/String;ZIILjava/util/List;Ljava/util/List;Ljava/util/List;)V", "getBind_effects", "()Ljava/util/List;", "setBind_effects", "(Ljava/util/List;)V", "value", "category_effects", "getCategory_effects", "setCategory_effects", "getCategory_key", "()Ljava/lang/String;", "setCategory_key", "(Ljava/lang/String;)V", "getCollection", "setCollection", "getCursor", "()I", "setCursor", "(I)V", "getHas_more", "()Z", "setHas_more", "(Z)V", "getSorting_position", "setSorting_position", "getVersion", "setVersion", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class CategoryEffectModel {
    private List<? extends Effect> bind_effects;
    private String category_key;
    private List<? extends Effect> collection;
    private int cursor;
    private List<? extends Effect> effects;
    private boolean has_more;
    private int sorting_position;
    private String version;

    public CategoryEffectModel() {
        this(null, null, false, 0, 0, null, null, null, 255, null);
    }

    public CategoryEffectModel(String category_key, String version, boolean z, int i, int i2, List<? extends Effect> list, List<? extends Effect> list2, List<? extends Effect> list3) {
        List<? extends Effect> collection = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> effects = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> bind_effects = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        l.d(category_key, "category_key");
        l.d(version, "version");
        l.d(collection, "collection");
        l.d(effects, "effects");
        l.d(bind_effects, "bind_effects");
        this.category_key = category_key;
        this.version = version;
        this.has_more = z;
        this.cursor = i;
        this.sorting_position = i2;
        this.collection = collection;
        this.effects = effects;
        this.bind_effects = bind_effects;
    }

    public String getCategory_key() {
        return this.category_key;
    }

    public void setCategory_key(String str) {
        l.d(str, "<set-?>");
        this.category_key = str;
    }

    public String getVersion() {
        return this.version;
    }

    public void setVersion(String str) {
        l.d(str, "<set-?>");
        this.version = str;
    }

    public boolean getHas_more() {
        return this.has_more;
    }

    public void setHas_more(boolean z) {
        this.has_more = z;
    }

    public int getCursor() {
        return this.cursor;
    }

    public void setCursor(int i) {
        this.cursor = i;
    }

    public int getSorting_position() {
        return this.sorting_position;
    }

    public void setSorting_position(int i) {
        this.sorting_position = i;
    }

    public /* synthetic */ CategoryEffectModel(String str, String str2, boolean z, int i, int i2, List list, List list2, List list3, int i3, kotlin.jvm.internal.g gVar) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) == 0 ? str2 : "", (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? 0 : i, (i3 & 16) == 0 ? i2 : 0, (i3 & 32) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i3 & 64) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i3 & MainDexIgnore.IGNORE_METHODS_STATIC) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"));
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

    public final List<Effect> getCategory_effects() {
        return this.effects;
    }

    public final void setCategory_effects(List<? extends Effect> list) {
        List<? extends Effect> value = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(value, "value");
        this.effects = value;
    }
}
