package com.bytedance.android.live.base.model.media;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* compiled from: HashTag.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("enable_community")
    boolean f2236a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("title_img")
    ImageModel f2237b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("update_cnt")
    int f2238c;

    @SerializedName("bulletin")
    String d;

    @SerializedName("id")
    private long e;

    @SerializedName("title")
    private String f;

    @SerializedName("type")
    private int g;

    @SerializedName("video_cnt")
    private long h;

    @SerializedName("author")
    private User i;

    @SerializedName("song")
    private d j;

    @SerializedName("desc_h5")
    private b k;

    @SerializedName("share_h5_url")
    private String l;

    @SerializedName("sticker_id")
    private String m;

    @SerializedName("is_user_favorite")
    private boolean n;

    @SerializedName("tips_time")
    private int o;

    @SerializedName("schema")
    private String p;

    @SerializedName("fav_cnt")
    private int q;

    @SerializedName("pop_tips")
    private String r;

    @SerializedName("record_enable_community")
    private boolean s;

    @SerializedName("activity_text")
    private String t;

    @SerializedName("manager")
    private User u;

    public long a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }

    public int getType() {
        return this.g;
    }
}
