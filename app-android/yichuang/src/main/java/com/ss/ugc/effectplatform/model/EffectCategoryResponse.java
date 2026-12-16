package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.dex.maindexslimming.annotation.MainDexIgnore;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EffectCategoryResponse.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B¥\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\f\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\t\u00105\u001a\u000206HÖ\u0001J\u0019\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000206HÖ\u0001R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0019\"\u0004\b%\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010&\"\u0004\b'\u0010(R\u001a\u0010\u0005\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0019\"\u0004\b*\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0019\"\u0004\b,\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001d\"\u0004\b.\u0010\u001fR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0015\"\u0004\b0\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0019\"\u0004\b2\u0010\u001bR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u0010\u0017¨\u0006<"}, d2 = {"Lcom/ss/ugc/effectplatform/model/EffectCategoryResponse;", "Lcom/ss/ugc/effectplatform/model/AndroidParcelable;", "id", "", "name", "key", "icon_normal_url", "icon_selected_url", "front_effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "rear_effect", "total_effects", "", "tags", "tags_update_time", "collection_effect", "is_default", "", "extra", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ss/ugc/effectplatform/model/Effect;Lcom/ss/ugc/effectplatform/model/Effect;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;ZLjava/lang/String;)V", "getCollection_effect", "()Ljava/util/List;", "setCollection_effect", "(Ljava/util/List;)V", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "getFront_effect", "()Lcom/ss/ugc/effectplatform/model/Effect;", "setFront_effect", "(Lcom/ss/ugc/effectplatform/model/Effect;)V", "getIcon_normal_url", "setIcon_normal_url", "getIcon_selected_url", "setIcon_selected_url", "getId", "setId", "()Z", "set_default", "(Z)V", "getKey", "setKey", "getName", "setName", "getRear_effect", "setRear_effect", "getTags", "setTags", "getTags_update_time", "setTags_update_time", "getTotal_effects", "setTotal_effects", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class EffectCategoryResponse implements AndroidParcelable {
    public static final Parcelable.Creator CREATOR = new a();
    private List<? extends Effect> collection_effect;
    private String extra;
    private Effect front_effect;
    private String icon_normal_url;
    private String icon_selected_url;
    private String id;
    private boolean is_default;
    private String key;
    private String name;
    private Effect rear_effect;
    private List<String> tags;
    private String tags_update_time;
    private List<? extends Effect> total_effects;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            Parcel in = parcel;
            l.d(in, "in");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            String readString5 = parcel.readString();
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(in.readParcelable(EffectCategoryResponse.class.getClassLoader()), Effect.class, "com.byted.broadcast.lite");
            Effect effect2 = (Effect) ZeusTransformUtils.preCheckCast(in.readParcelable(EffectCategoryResponse.class.getClassLoader()), Effect.class, "com.byted.broadcast.lite");
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            while (readInt != 0) {
                arrayList.add((Effect) ZeusTransformUtils.preCheckCast(in.readParcelable(EffectCategoryResponse.class.getClassLoader()), Effect.class, "com.byted.broadcast.lite"));
                readInt--;
            }
            List list = (List) ZeusTransformUtils.preCheckCast(parcel.createStringArrayList(), List.class, "com.byted.broadcast.lite");
            String readString6 = parcel.readString();
            int readInt2 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt2);
            while (readInt2 != 0) {
                arrayList2.add((Effect) ZeusTransformUtils.preCheckCast(in.readParcelable(EffectCategoryResponse.class.getClassLoader()), Effect.class, "com.byted.broadcast.lite"));
                readInt2--;
                in = parcel;
            }
            return new EffectCategoryResponse(readString, readString2, readString3, readString4, readString5, effect, effect2, arrayList, list, readString6, arrayList2, parcel.readInt() != 0, parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new EffectCategoryResponse[i];
        }
    }

    public EffectCategoryResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, false, null, 8191, null);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.key);
        parcel.writeString(this.icon_normal_url);
        parcel.writeString(this.icon_selected_url);
        parcel.writeParcelable(this.front_effect, flags);
        parcel.writeParcelable(this.rear_effect, flags);
        List<? extends Effect> list = this.total_effects;
        parcel.writeInt(list.size());
        Iterator<? extends Effect> it = list.iterator();
        while (it.hasNext()) {
            parcel.writeParcelable((Effect) ZeusTransformUtils.preCheckCast(it.next(), Effect.class, "com.byted.broadcast.lite"), flags);
        }
        parcel.writeStringList(this.tags);
        parcel.writeString(this.tags_update_time);
        List<? extends Effect> list2 = this.collection_effect;
        parcel.writeInt(list2.size());
        Iterator<? extends Effect> it2 = list2.iterator();
        while (it2.hasNext()) {
            parcel.writeParcelable((Effect) ZeusTransformUtils.preCheckCast(it2.next(), Effect.class, "com.byted.broadcast.lite"), flags);
        }
        parcel.writeInt(this.is_default ? 1 : 0);
        parcel.writeString(this.extra);
    }

    public EffectCategoryResponse(String id, String name, String key, String str, String str2, Effect effect, Effect effect2, List<? extends Effect> list, List<String> list2, String str3, List<? extends Effect> list3, boolean z, String str4) {
        List<? extends Effect> total_effects = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<String> tags = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        List<? extends Effect> collection_effect = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite");
        l.d(id, "id");
        l.d(name, "name");
        l.d(key, "key");
        l.d(total_effects, "total_effects");
        l.d(tags, "tags");
        l.d(collection_effect, "collection_effect");
        this.id = id;
        this.name = name;
        this.key = key;
        this.icon_normal_url = str;
        this.icon_selected_url = str2;
        this.front_effect = effect;
        this.rear_effect = effect2;
        this.total_effects = total_effects;
        this.tags = tags;
        this.tags_update_time = str3;
        this.collection_effect = collection_effect;
        this.is_default = z;
        this.extra = str4;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        l.d(str, "<set-?>");
        this.id = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        l.d(str, "<set-?>");
        this.name = str;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String str) {
        l.d(str, "<set-?>");
        this.key = str;
    }

    public /* synthetic */ EffectCategoryResponse(String str, String str2, String str3, String str4, String str5, Effect effect, Effect effect2, List list, List list2, String str6, List list3, boolean z, String str7, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) == 0 ? str3 : "", (i & 8) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str4, (i & 16) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str5, (i & 32) != 0 ? (Effect) ZeusTransformUtils.preCheckCast(null, Effect.class, "com.byted.broadcast.lite") : effect, (i & 64) != 0 ? (Effect) ZeusTransformUtils.preCheckCast(null, Effect.class, "com.byted.broadcast.lite") : effect2, (i & MainDexIgnore.IGNORE_METHODS_STATIC) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 256) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"), (i & 512) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str6, (i & MainDexIgnore.IGNORE_METHODS_INSTANCE_PARAMETERS_RUNTIME_ANNOTATION) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, "com.byted.broadcast.lite"), (i & 2048) != 0 ? false : z, (i & 4096) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str7);
    }

    public String getIcon_normal_url() {
        return this.icon_normal_url;
    }

    public void setIcon_normal_url(String str) {
        this.icon_normal_url = str;
    }

    public String getIcon_selected_url() {
        return this.icon_selected_url;
    }

    public void setIcon_selected_url(String str) {
        this.icon_selected_url = str;
    }

    public Effect getFront_effect() {
        return this.front_effect;
    }

    public void setFront_effect(Effect effect) {
        this.front_effect = effect;
    }

    public Effect getRear_effect() {
        return this.rear_effect;
    }

    public void setRear_effect(Effect effect) {
        this.rear_effect = effect;
    }

    public List<Effect> getTotal_effects() {
        return this.total_effects;
    }

    public void setTotal_effects(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.total_effects = list2;
    }

    public List<String> getTags() {
        return this.tags;
    }

    public void setTags(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.tags = list2;
    }

    public String getTags_update_time() {
        return this.tags_update_time;
    }

    public void setTags_update_time(String str) {
        this.tags_update_time = str;
    }

    public List<Effect> getCollection_effect() {
        return this.collection_effect;
    }

    public void setCollection_effect(List<? extends Effect> list) {
        List<? extends Effect> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.collection_effect = list2;
    }

    /* renamed from: is_default, reason: from getter */
    public boolean getIs_default() {
        return this.is_default;
    }

    public void set_default(boolean z) {
        this.is_default = z;
    }

    public String getExtra() {
        return this.extra;
    }

    public void setExtra(String str) {
        this.extra = str;
    }
}
