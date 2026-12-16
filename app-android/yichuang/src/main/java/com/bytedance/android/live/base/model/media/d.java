package com.bytedance.android.live.base.model.media;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.i;
import com.google.gson.annotations.SerializedName;

/* compiled from: Music.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("id")
    long f2239a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("id_str")
    String f2240b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("album")
    String f2241c;

    @SerializedName("title")
    String d;

    @SerializedName("cover_hd")
    ImageModel e;

    @SerializedName("cover_large")
    ImageModel f;

    @SerializedName("cover_medium")
    ImageModel g;

    @SerializedName("cover_thumb")
    ImageModel h;

    @SerializedName("play_url")
    i i;

    @SerializedName("author")
    String j;

    @SerializedName("schema_url")
    String k;

    @SerializedName("source_platform")
    int l;

    @SerializedName("start_time")
    int m;

    @SerializedName("end_time")
    int n;

    @SerializedName("duration")
    int o;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    int p;

    @SerializedName("extra")
    String q;

    @SerializedName("share_url")
    String r;

    @SerializedName("share_title")
    String s;

    @SerializedName("share_description")
    String t;

    @SerializedName("original_user_id")
    long u;

    @SerializedName("original_titel_tpl")
    String v;

    @SerializedName("is_user_favorite")
    boolean w;

    @SerializedName("audio_track")
    ImageModel x;
    String y;

    @SerializedName("video_cnt")
    private long z;

    public String toString() {
        return "Music{id=" + this.f2239a + ", mid='" + this.f2240b + "', album='" + this.f2241c + "', musicName='" + this.d + "', converHd=" + this.e + ", coverLarge=" + this.f + ", coverMedium=" + this.g + ", coverThumb=" + this.h + ", playUrl=" + this.i + ", authorName='" + this.j + "', schema='" + this.k + "', source=" + this.l + ", startTime=" + this.m + ", endTime=" + this.n + ", duration=" + this.o + ", status=" + this.p + ", extra='" + this.q + "', shareUrl='" + this.r + "', shareTitle='" + this.s + "', shareDescription='" + this.t + "', oroginalUserId=" + this.u + ", originalTitelTpl='" + this.v + "', songId='" + this.y + "'}";
    }

    public String a() {
        return this.d;
    }

    public long b() {
        return this.f2239a;
    }
}
