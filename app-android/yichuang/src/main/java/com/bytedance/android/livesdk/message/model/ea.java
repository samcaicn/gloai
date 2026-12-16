package com.bytedance.android.livesdk.message.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;

/* compiled from: RoomNotifyMessageExtra.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ea {

    @SerializedName("background")
    a a;

    @SerializedName("content_list")
    public cv b;

    @SerializedName("duration")
    long c;

    public long a() {
        return this.c;
    }

    public void a(long j) {
        this.c = j;
    }

    public ImageModel b() {
        return this.a;
    }

    public void a(ImageModel imageModel) {
        if (imageModel == null) {
            return;
        }
        this.a = a.b(imageModel);
    }

    /* compiled from: RoomNotifyMessageExtra.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a extends ImageModel {
        /* JADX INFO: Access modifiers changed from: private */
        public static a b(ImageModel imageModel) {
            if (imageModel == null) {
                return null;
            }
            a aVar = new a();
            aVar.width = imageModel.width;
            aVar.height = imageModel.height;
            aVar.setUrls(imageModel.getUrls());
            aVar.setUri(imageModel.getUri());
            return aVar;
        }
    }
}
