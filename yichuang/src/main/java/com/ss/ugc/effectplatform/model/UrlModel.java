package com.ss.ugc.effectplatform.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: UrlModel.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/ss/ugc/effectplatform/model/UrlModel;", "Lcom/ss/ugc/effectplatform/model/AndroidParcelable;", "url_list", "", "", "uri", "(Ljava/util/List;Ljava/lang/String;)V", "getUri", "()Ljava/lang/String;", "setUri", "(Ljava/lang/String;)V", "getUrl_list", "()Ljava/util/List;", "setUrl_list", "(Ljava/util/List;)V", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "effect_model_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class UrlModel implements AndroidParcelable {
    public static final Parcelable.Creator CREATOR = new a();
    private String uri;
    private List<String> url_list;

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel in) {
            l.d(in, "in");
            return new UrlModel((List) ZeusTransformUtils.preCheckCast(in.createStringArrayList(), List.class, "com.byted.broadcast.lite"), in.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new UrlModel[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UrlModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        l.d(parcel, "parcel");
        parcel.writeStringList(this.url_list);
        parcel.writeString(this.uri);
    }

    public UrlModel(List<String> list, String str) {
        List<String> url_list = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(url_list, "url_list");
        this.url_list = url_list;
        this.uri = str;
    }

    public /* synthetic */ UrlModel(List list, String str, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite") : (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), (i & 2) != 0 ? (String) ZeusTransformUtils.preCheckCast(null, String.class, "com.byted.broadcast.lite") : str);
    }

    public List<String> getUrl_list() {
        return this.url_list;
    }

    public void setUrl_list(List<String> list) {
        List<String> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "<set-?>");
        this.url_list = list2;
    }

    public String getUri() {
        return this.uri;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public String toString() {
        return "UrlModel(url_list=" + getUrl_list() + ", uri=" + getUri() + ')';
    }

    public boolean equals(Object other) {
        if (((UrlModel) ZeusTransformUtils.preCheckCast(this, UrlModel.class, "com.byted.broadcast.lite")) == other) {
            return true;
        }
        return (!ZeusTransformUtils.instanceOf(other, UrlModel.class) || (l.a(getUrl_list(), ((UrlModel) ZeusTransformUtils.preCheckCast(other, UrlModel.class, "com.byted.broadcast.lite")).getUrl_list()) ^ true) || (l.a((Object) getUri(), (Object) ((UrlModel) ZeusTransformUtils.preCheckCast(other, UrlModel.class, "com.byted.broadcast.lite")).getUri()) ^ true)) ? false : true;
    }

    public int hashCode() {
        List<String> url_list = getUrl_list();
        int intValue = (url_list != null ? Integer.valueOf(url_list.hashCode()) : null).intValue() * 31;
        String uri = getUri();
        return intValue + (uri != null ? uri.hashCode() : 0);
    }
}
