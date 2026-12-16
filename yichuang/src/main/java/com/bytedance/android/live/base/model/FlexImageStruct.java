package com.bytedance.android.live.base.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class FlexImageStruct implements Parcelable {
    public static final Parcelable.Creator<FlexImageStruct> CREATOR = new Parcelable.Creator<FlexImageStruct>() { // from class: com.bytedance.android.live.base.model.FlexImageStruct.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FlexImageStruct createFromParcel(Parcel parcel) {
            return new FlexImageStruct(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FlexImageStruct[] newArray(int i) {
            return new FlexImageStruct[i];
        }
    };

    @SerializedName("flex_setting")
    List<Long> flexSetting;

    @SerializedName("uri")
    String uri;

    @SerializedName("url_list")
    public List<String> urlList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.urlList);
        parcel.writeString(this.uri);
        parcel.writeList(this.flexSetting);
    }

    public FlexImageStruct() {
    }

    public FlexImageStruct(Parcel parcel) {
        this.urlList = parcel.createStringArrayList();
        this.uri = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.flexSetting = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
    }

    public List<String> getUrlList() {
        return this.urlList;
    }

    public String getUri() {
        return this.uri;
    }

    public List<Long> getFlexSetting() {
        return this.flexSetting;
    }
}
