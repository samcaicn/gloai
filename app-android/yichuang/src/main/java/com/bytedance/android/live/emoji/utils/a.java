package com.bytedance.android.live.emoji.utils;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BusinessEmojiSPUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f4189a;

    /* renamed from: b, reason: collision with root package name */
    private static volatile String f4190b;

    /* renamed from: c, reason: collision with root package name */
    private SharedPreferences f4191c;
    private SharedPreferences d;

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            String b2 = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")) != null ? ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b() : "0";
            if (f4189a == null || !TextUtils.equals(b2, f4190b)) {
                synchronized (a.class) {
                    if (f4189a == null || !TextUtils.equals(b2, f4190b)) {
                        f4189a = new a();
                    }
                }
            }
            aVar = f4189a;
        }
        return aVar;
    }

    private a() {
        if (((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")) != null) {
            f4190b = ((b) ZeusTransformUtils.preCheckCast(e.a(b.class), b.class, "com.byted.broadcast.lite")).user().b();
        } else {
            f4190b = "0";
        }
        this.f4191c = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSharedPreferences("aweme_emoji_" + f4190b, 0);
        this.d = ((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite")).getSharedPreferences("aweme_emoji", 0);
    }

    public List<String> b() {
        try {
            return GsonUtil.b(this.f4191c.getString("recent_hades_emoji_list", ""), String[].class);
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(ArrayList<String> arrayList) {
        this.f4191c.edit().putString("recent_system_small_emojis", GsonUtil.a(arrayList)).commit();
    }

    public List<String> c() {
        try {
            return GsonUtil.b(this.f4191c.getString("recent_system_small_emojis", ""), String[].class);
        } catch (Exception e) {
            ArrayList arrayList = new ArrayList();
            com.bytedance.android.live.core.b.a.b("BusinessEmojiSPUtils", e);
            return arrayList;
        }
    }

    public void a(String str) {
        this.d.edit().putString("key_small_emoji_md5", str).commit();
    }

    public String d() {
        return this.d.getString("key_small_emoji_md5", "");
    }

    public boolean e() {
        return System.currentTimeMillis() - this.d.getLong("refresh_online_emoji_time", 0L) > 86400000;
    }

    public void f() {
        this.d.edit().putLong("refresh_online_emoji_time", System.currentTimeMillis()).commit();
    }
}
