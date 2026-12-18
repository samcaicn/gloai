package com.bytedance.android.live.base.model.d_;

import android.graphics.drawable.Drawable;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BaseEmoji.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private int f2176a;

    /* renamed from: b, reason: collision with root package name */
    private String f2177b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f2178c;
    private String d;
    private EnumC0075a e = EnumC0075a.SmallEmoji;

    /* compiled from: BaseEmoji.java */
    /* renamed from: com.bytedance.android.live.base.model.d_.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public enum EnumC0075a {
        DummyEmoji,
        SmallEmoji,
        DeleteEmoji;

        public static EnumC0075a valueOf(String str) {
            return (EnumC0075a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0075a.class, str), EnumC0075a.class, "com.byted.broadcast.lite");
        }
    }

    public int a() {
        return this.f2176a;
    }

    public void a(int i) {
        this.f2176a = i;
    }

    public String b() {
        return this.f2177b;
    }

    public void a(String str) {
        this.f2177b = str;
    }

    public String c() {
        return this.d;
    }

    public void b(String str) {
        this.d = str;
    }

    public EnumC0075a getType() {
        return this.e;
    }

    public void a(EnumC0075a enumC0075a) {
        this.e = enumC0075a;
    }

    public Drawable d() {
        return this.f2178c;
    }
}
