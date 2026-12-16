package com.ss.ugc.effectplatform.model;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: PlatformEffect.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J \u0010%\u001a\u00020&2\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0006\u0010(\u001a\u00020\u0003H\u0002Jc\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\u0016\u0010/\u001a\u0002002\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bJ\t\u00101\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001b¨\u00062"}, d2 = {"Lcom/ss/ugc/effectplatform/model/PlatformEffect;", "", "name", "", "hint", "file_uri", "icon_uri", "types", "", "hint_uri", "requirements", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "getFile_uri", "()Ljava/lang/String;", "setFile_uri", "(Ljava/lang/String;)V", "getHint", "setHint", "getHint_uri", "setHint_uri", "getIcon_uri", "setIcon_uri", "getName", "setName", "getRequirements", "()Ljava/util/List;", "setRequirements", "(Ljava/util/List;)V", "getTypes", "setTypes", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "concatPrefixWithUri", "Lcom/ss/ugc/effectplatform/model/UrlModel;", "url_prefix", "uri", "copy", "equals", "", "other", "hashCode", "", "toEffect", "Lcom/ss/ugc/effectplatform/model/Effect;", "toString", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final /* data */ class PlatformEffect {
    private String file_uri;
    private String hint;
    private String hint_uri;
    private String icon_uri;
    private String name;
    private List<String> requirements;
    private List<String> types;

    public PlatformEffect() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ PlatformEffect copy$default(PlatformEffect platformEffect, String str, String str2, String str3, String str4, List list, String str5, List list2, int i, Object obj) {
        List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<String> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        String str6 = (i & 1) != 0 ? platformEffect.name : str;
        String str7 = (i & 2) != 0 ? platformEffect.hint : str2;
        String str8 = (i & 4) != 0 ? platformEffect.file_uri : str3;
        String str9 = (i & 8) != 0 ? platformEffect.icon_uri : str4;
        if ((i & 16) != 0) {
            list3 = platformEffect.types;
        }
        String str10 = (i & 32) != 0 ? platformEffect.hint_uri : str5;
        if ((i & 64) != 0) {
            list4 = platformEffect.requirements;
        }
        return platformEffect.copy(str6, str7, str8, str9, list3, str10, list4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHint() {
        return this.hint;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFile_uri() {
        return this.file_uri;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final List<String> component5() {
        return this.types;
    }

    /* renamed from: component6, reason: from getter */
    public final String getHint_uri() {
        return this.hint_uri;
    }

    public final List<String> component7() {
        return this.requirements;
    }

    public final PlatformEffect copy(String name, String hint, String file_uri, String icon_uri, List<String> types, String hint_uri, List<String> requirements) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(types, List.class, "com.byted.broadcast.lite");
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(requirements, List.class, "com.byted.broadcast.lite");
        l.d(file_uri, "file_uri");
        l.d(icon_uri, "icon_uri");
        l.d(hint_uri, "hint_uri");
        return new PlatformEffect(name, hint, file_uri, icon_uri, list, hint_uri, list2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(other, PlatformEffect.class)) {
            return false;
        }
        PlatformEffect platformEffect = (PlatformEffect) ZeusTransformUtils.preCheckCast(other, PlatformEffect.class, "com.byted.broadcast.lite");
        return l.a((Object) this.name, (Object) platformEffect.name) && l.a((Object) this.hint, (Object) platformEffect.hint) && l.a((Object) this.file_uri, (Object) platformEffect.file_uri) && l.a((Object) this.icon_uri, (Object) platformEffect.icon_uri) && l.a(this.types, platformEffect.types) && l.a((Object) this.hint_uri, (Object) platformEffect.hint_uri) && l.a(this.requirements, platformEffect.requirements);
    }

    public int hashCode() {
        String str = this.name;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.hint;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.file_uri;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.icon_uri;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        List<String> list = this.types;
        int hashCode5 = (hashCode4 + (list != null ? list.hashCode() : 0)) * 31;
        String str5 = this.hint_uri;
        int hashCode6 = (hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        List<String> list2 = this.requirements;
        return hashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "PlatformEffect(name=" + this.name + ", hint=" + this.hint + ", file_uri=" + this.file_uri + ", icon_uri=" + this.icon_uri + ", types=" + this.types + ", hint_uri=" + this.hint_uri + ", requirements=" + this.requirements + ")";
    }

    public PlatformEffect(String str, String str2, String file_uri, String icon_uri, List<String> list, String hint_uri, List<String> list2) {
        List<String> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        List<String> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
        l.d(file_uri, "file_uri");
        l.d(icon_uri, "icon_uri");
        l.d(hint_uri, "hint_uri");
        this.name = str;
        this.hint = str2;
        this.file_uri = file_uri;
        this.icon_uri = icon_uri;
        this.types = list3;
        this.hint_uri = hint_uri;
        this.requirements = list4;
    }

    public /* synthetic */ PlatformEffect(String str, String str2, String str3, String str4, List list, String str5, List list2, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str, (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 32) == 0 ? str5 : "", (i & 64) != 0 ? (List) ZeusTransformUtils.preCheckCast(null, List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite"));
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final String getHint() {
        return this.hint;
    }

    public final void setHint(String str) {
        this.hint = str;
    }

    public final String getFile_uri() {
        return this.file_uri;
    }

    public final void setFile_uri(String str) {
        l.d(str, "<set-?>");
        this.file_uri = str;
    }

    public final String getIcon_uri() {
        return this.icon_uri;
    }

    public final void setIcon_uri(String str) {
        l.d(str, "<set-?>");
        this.icon_uri = str;
    }

    public final List<String> getTypes() {
        return this.types;
    }

    public final void setTypes(List<String> list) {
        this.types = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final String getHint_uri() {
        return this.hint_uri;
    }

    public final void setHint_uri(String str) {
        l.d(str, "<set-?>");
        this.hint_uri = str;
    }

    public final List<String> getRequirements() {
        return this.requirements;
    }

    public final void setRequirements(List<String> list) {
        this.requirements = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final Effect toEffect(List<String> url_prefix) {
        List<String> list = (List) ZeusTransformUtils.wrapperContextForParams(url_prefix, List.class, "com.byted.broadcast.lite");
        Effect effect = new Effect(null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, 0, 0, null, null, null, null, null, null, null, null, null, false, null, false, null, null, 0L, null, null, null, null, null, false, null, null, null, null, null, null, -1, 32767, null);
        String str = this.name;
        if (str == null) {
            str = "";
        }
        effect.setName(str);
        String str2 = this.hint;
        if (str2 == null) {
            str2 = "";
        }
        effect.setHint(str2);
        effect.setFile_url(concatPrefixWithUri(list, this.file_uri));
        List<String> list2 = this.types;
        if (list2 == null) {
            list2 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        effect.setTypes(list2);
        effect.setHint_icon(concatPrefixWithUri(list, this.hint_uri));
        effect.setIcon_url(concatPrefixWithUri(list, this.icon_uri));
        List<String> list3 = this.requirements;
        if (list3 == null) {
            list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        }
        effect.setRequirements(list3);
        String str3 = this.file_uri;
        effect.setId(str3 != null ? str3 : "");
        return effect;
    }

    private final UrlModel concatPrefixWithUri(List<String> url_prefix, String uri) {
        List list = (List) ZeusTransformUtils.wrapperContextForParams(url_prefix, List.class, "com.byted.broadcast.lite");
        UrlModel urlModel = new UrlModel(null, null, 3, null);
        urlModel.setUri(uri);
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i = 0; i < size; i++) {
                arrayList.add(((String) ZeusTransformUtils.preCheckCast(list.get(i), String.class, "com.byted.broadcast.lite")) + uri);
            }
            urlModel.setUrl_list((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
        }
        return urlModel;
    }
}
