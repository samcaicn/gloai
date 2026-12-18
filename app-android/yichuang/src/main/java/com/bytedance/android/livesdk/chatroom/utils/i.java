package com.bytedance.android.livesdk.chatroom.utils;

import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.a_.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: GifDrawableManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i {
    private static i a;
    private c<String, Drawable> b = new c<>(10);

    private i() {
    }

    public static i a() {
        if (a == null) {
            a = new i();
        }
        return a;
    }

    public void a(String str, Drawable drawable) {
        this.b.a(str, drawable);
    }

    public Drawable a(String str) {
        return (Drawable) ZeusTransformUtils.preCheckCast(this.b.a(str), Drawable.class, "com.byted.broadcast.lite");
    }
}
