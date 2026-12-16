package com.bytedance.android.livesdk.chatroom.barrage.setting;

import android.content.res.Resources;
import com.bytedance.android.livesdk.model.BarrageSettingArea;
import com.bytedance.android.livesdk.model.BarrageSettingFont;

/* compiled from: DanmakuSettingConfig.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    private C0055a a;
    private final int b = 14;
    private BarrageSettingArea c;
    private BarrageSettingFont d;
    private int e;
    private boolean f;

    /* compiled from: DanmakuSettingConfig.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.setting.a$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[BarrageSettingFont.values().length];
            a = iArr;
            try {
                iArr[BarrageSettingFont.BIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[BarrageSettingFont.MID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[BarrageSettingFont.SMALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a(BarrageSettingArea barrageSettingArea, BarrageSettingFont barrageSettingFont, int i, boolean z) {
        a aVar;
        BarrageSettingArea barrageSettingArea2;
        a aVar2 = this;
        int i2 = AnonymousClass1.a[barrageSettingFont.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                C0055a c0055a = new C0055a(aVar2.a(28.0f), aVar2.a(28.0f), aVar2.a(24.0f), aVar2.a(14.0f), aVar2.a(12.0f), aVar2.a(18.0f), aVar2.a(12.0f), aVar2.a(10.0f), aVar2.a(16.0f), aVar2.a(16.0f), aVar2.a(24.0f), aVar2.a(24.0f), aVar2.a(16.0f));
                aVar2 = this;
                aVar2.a = c0055a;
            } else if (i2 == 3) {
                C0055a c0055a2 = new C0055a(aVar2.a(24.0f), aVar2.a(24.0f), aVar2.a(18.0f), aVar2.a(10.0f), aVar2.a(10.0f), aVar2.a(14.0f), aVar2.a(10.0f), aVar2.a(8.0f), aVar2.a(12.0f), aVar2.a(12.0f), aVar2.a(18.0f), aVar2.a(20.0f), aVar2.a(12.0f));
                aVar2 = this;
                aVar2.a = c0055a2;
            }
            barrageSettingArea2 = barrageSettingArea;
            aVar = aVar2;
        } else {
            aVar = this;
            aVar.a = new C0055a(aVar2.a(32.0f), aVar2.a(32.0f), aVar2.a(30.0f), aVar2.a(18.0f), aVar2.a(14.0f), aVar2.a(22.0f), aVar2.a(14.0f), aVar2.a(12.0f), aVar2.a(20.0f), aVar2.a(20.0f), aVar2.a(30.0f), aVar2.a(32.0f), aVar2.a(20.0f));
            barrageSettingArea2 = barrageSettingArea;
        }
        aVar.c = barrageSettingArea2;
        aVar.d = barrageSettingFont;
        aVar.e = i;
        aVar.f = z;
    }

    public boolean a() {
        return this.f;
    }

    public C0055a b() {
        return this.a;
    }

    public BarrageSettingArea c() {
        return this.c;
    }

    public BarrageSettingFont d() {
        return this.d;
    }

    public int e() {
        return this.e;
    }

    public int a(float f) {
        return (int) ((f * Resources.getSystem().getDisplayMetrics().density) - 0.5f);
    }

    /* compiled from: DanmakuSettingConfig.java */
    /* renamed from: com.bytedance.android.livesdk.chatroom.barrage.setting.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public class C0055a {
        private int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;
        private int l;
        private int m;
        private int n;

        public C0055a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = i5;
            this.g = i6;
            this.h = i7;
            this.i = i8;
            this.j = i9;
            this.k = i10;
            this.l = i11;
            this.m = i12;
            this.n = i13;
        }

        public int a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }

        public int c() {
            return this.d;
        }

        public int d() {
            return this.e;
        }

        public int e() {
            return this.f;
        }

        public int f() {
            return this.g;
        }

        public int g() {
            return this.h;
        }

        public int h() {
            return this.i;
        }

        public int i() {
            return this.j;
        }

        public int j() {
            return this.l;
        }
    }
}
