package com.bytedance.android.live.liveinteract.plantform.model;

import com.bytedance.android.live.base.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* compiled from: ListTag.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {

    @SerializedName("list_tag_type")
    public int a;

    @SerializedName("fans_club_tag")
    public a b;

    @SerializedName("honor_level_tag")
    public d c;

    @SerializedName("friend_tag")
    public c d;

    @SerializedName("fans_tag")
    public b e;

    /* compiled from: ListTag.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {

        @SerializedName("icons")
        public Map<Integer, ImageModel> a;

        @SerializedName("club_name")
        public String b;
    }

    /* compiled from: ListTag.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class b {

        @SerializedName("fans_tag")
        public ImageModel a;
    }

    /* compiled from: ListTag.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class c {

        @SerializedName("friend_tag")
        public ImageModel a;
    }

    /* compiled from: ListTag.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class d {

        @SerializedName("new_im_icon_with_level")
        public ImageModel a;
    }
}
