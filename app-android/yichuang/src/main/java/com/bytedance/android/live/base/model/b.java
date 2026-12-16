package com.bytedance.android.live.base.model;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;

/* compiled from: FansClubMedal.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("anchor")
    private User f2162a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("intimacy")
    private int f2163b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("level")
    private int f2164c;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    private int d;

    @SerializedName("badge")
    private a e;
    private boolean f = false;

    public boolean a() {
        return this.f;
    }

    public void a(boolean z) {
        this.f = z;
    }

    public User b() {
        return this.f2162a;
    }

    public int c() {
        return this.f2164c;
    }

    public a d() {
        return this.e;
    }
}
