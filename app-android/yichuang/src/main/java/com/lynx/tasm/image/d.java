package com.lynx.tasm.image;

import android.graphics.Bitmap;
import android.graphics.PaintFlagsDrawFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.lynx.b.b;
import com.lynx.devtoolwrapper.LynxDevtoolGlobalHelper;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.f;
import com.lynx.tasm.behavior.j;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.utils.k;
import com.lynx.tasm.utils.l;
import com.lynx.tasm.utils.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import javax.xml.transform.Transformer;

/* compiled from: ImageDelegate.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
class d {
    private volatile boolean A;
    private int B;
    private int C;
    private int D;
    private boolean E;
    private com.lynx.tasm.behavior.ui.d F;
    private boolean G;
    private String H;
    private String I;
    private final c a;
    private final com.lynx.b.f b;
    private final com.lynx.b.f c;

    /* renamed from: d, reason: collision with root package name */
    private final LynxBaseUI f25d;

    /* renamed from: e, reason: collision with root package name */
    private final j f26e;

    /* renamed from: f, reason: collision with root package name */
    private final a f27f;

    /* renamed from: g, reason: collision with root package name */
    private String f28g;
    private String h;
    private int i;
    private int j;
    private int k;
    private boolean l;
    private boolean m;
    private Boolean n;
    private Bitmap.Config o;
    private boolean p;
    private boolean q;
    private int r;
    private int s;
    private com.lynx.d.b<Bitmap> t;
    private boolean u;
    private m[] v;
    private float[] w;
    private int[] x;
    private Boolean y;
    private final i z;

    /* compiled from: ImageDelegate.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    interface a {
        void a(String str, com.lynx.d.b<Bitmap> bVar, boolean z);

        void b(String str, com.lynx.d.b<Bitmap> bVar, boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(j jVar, LynxBaseUI lynxBaseUI, a aVar) {
        j jVar2 = (j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, "com.byted.broadcast.lite");
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        this.a = new c();
        this.o = Bitmap.Config.ARGB_8888;
        this.z = new i();
        this.D = 0;
        TraceEvent.a("image.ImageDelegate.constructor");
        this.f26e = jVar2;
        this.f25d = lynxBaseUI;
        if (LynxEnv.e().r()) {
            this.f27f = new b(aVar2);
        } else {
            this.f27f = aVar2;
        }
        com.lynx.b.f a2 = com.lynx.b.h.a().a();
        this.b = a2;
        com.lynx.b.f a3 = com.lynx.b.h.a().a();
        this.c = a3;
        if (a2 == null || a3 == null) {
            throw new RuntimeException("set image loader first!");
        }
        TraceEvent.b("image.ImageDelegate.constructor");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c a() {
        return this.a;
    }

    private void a(String str) {
        Bitmap.Config b2 = com.lynx.tasm.image.b_.b(str);
        if (b2 == null) {
            b2 = Bitmap.Config.ARGB_8888;
        }
        this.o = b2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(q qVar) {
        char c;
        TraceEvent.a("image.ImageDelegate.updateProps");
        ReadableMap readableMap = qVar.a;
        ReadableMapKeySetIterator keySetIterator = readableMap.keySetIterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = true;
        while (keySetIterator.hasNextKey()) {
            String nextKey = keySetIterator.nextKey();
            try {
                switch (nextKey.hashCode()) {
                    case -1937917490:
                        if (nextKey.equals("cap-insets-scale")) {
                            c = 14;
                            break;
                        }
                        break;
                    case -1820411228:
                        if (nextKey.equals("border-bottom-right-radius")) {
                            c = 19;
                            break;
                        }
                        break;
                    case -1338903714:
                        if (nextKey.equals("skip-redirection")) {
                            c = 6;
                            break;
                        }
                        break;
                    case -1138223116:
                        if (nextKey.equals("image-config")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -1032412580:
                        if (nextKey.equals("border-top-right-radius")) {
                            c = 18;
                            break;
                        }
                        break;
                    case -992552514:
                        if (nextKey.equals("drop-shadow")) {
                            c = 15;
                            break;
                        }
                        break;
                    case -629825370:
                        if (nextKey.equals("loop-count")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -567450431:
                        if (nextKey.equals("border-left-width")) {
                            c = 21;
                            break;
                        }
                        break;
                    case -256430480:
                        if (nextKey.equals("prefetch-width")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -186418428:
                        if (nextKey.equals("skip-placeholder-redirection")) {
                            c = 7;
                            break;
                        }
                        break;
                    case 114148:
                        if (nextKey.equals("src")) {
                            c = 0;
                            break;
                        }
                        break;
                    case 3357091:
                        if (nextKey.equals("mode")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 162135789:
                        if (nextKey.equals("border-top-width")) {
                            c = 22;
                            break;
                        }
                        break;
                    case 207594941:
                        if (nextKey.equals("prefetch-height")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 313009824:
                        if (nextKey.equals("local-cache")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 437428916:
                        if (nextKey.equals("border-right-width")) {
                            c = 23;
                            break;
                        }
                        break;
                    case 516005201:
                        if (nextKey.equals("cap-insets")) {
                            c = '\r';
                            break;
                        }
                        break;
                    case 598246771:
                        if (nextKey.equals("placeholder")) {
                            c = 1;
                            break;
                        }
                        break;
                    case 609634231:
                        if (nextKey.equals("border-bottom-left-radius")) {
                            c = 20;
                            break;
                        }
                        break;
                    case 681292984:
                        if (nextKey.equals("blur-radius")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 881039699:
                        if (nextKey.equals("border-radius")) {
                            c = 16;
                            break;
                        }
                        break;
                    case 902281110:
                        if (nextKey.equals("suspendable")) {
                            c = 26;
                            break;
                        }
                        break;
                    case 974989221:
                        if (nextKey.equals("border-bottom-width")) {
                            c = 24;
                            break;
                        }
                        break;
                    case 1247404858:
                        if (nextKey.equals("mask-image")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 1466337535:
                        if (nextKey.equals("border-top-left-radius")) {
                            c = 17;
                            break;
                        }
                        break;
                    case 1515751784:
                        if (nextKey.equals("capInsets")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1615092063:
                        if (nextKey.equals("auto-size")) {
                            c = 25;
                            break;
                        }
                        break;
                }
                c = 65535;
                switch (c) {
                    case 0:
                        a aVar = this.f27f;
                        if (aVar != null) {
                            aVar.a(null, null, false);
                        }
                        this.H = readableMap.getString(nextKey);
                        this.u = true;
                        z = true;
                        break;
                    case 1:
                        this.I = readableMap.getString(nextKey);
                        z2 = true;
                        break;
                    case 2:
                        a(readableMap.getInt(nextKey, 0));
                        break;
                    case 3:
                        d(readableMap.getString(nextKey));
                        break;
                    case 4:
                        e(readableMap.getString(nextKey));
                        break;
                    case 5:
                        d(readableMap.getBoolean(nextKey, false));
                        break;
                    case 6:
                        e(readableMap.getBoolean(nextKey, false));
                        break;
                    case 7:
                        this.n = Boolean.valueOf(readableMap.getBoolean(nextKey, false));
                        break;
                    case '\b':
                        a(readableMap.getString(nextKey));
                        break;
                    case '\t':
                        a(readableMap.getArray(nextKey));
                        break;
                    case '\n':
                        b(readableMap.getString(nextKey));
                        break;
                    case 11:
                        c(readableMap.getString(nextKey));
                        break;
                    case '\f':
                    case '\r':
                        this.a.a(readableMap.getString(nextKey));
                        break;
                    case 14:
                        this.a.b(readableMap.getString(nextKey));
                        break;
                    case 15:
                        this.a.a(com.lynx.tasm.image.b_.a(readableMap.getString(nextKey), this.f25d));
                        break;
                    case 16:
                        b(-1, readableMap, nextKey);
                        break;
                    case 17:
                        b(0, readableMap, nextKey);
                        break;
                    case 18:
                        b(2, readableMap, nextKey);
                        break;
                    case 19:
                        b(4, readableMap, nextKey);
                        break;
                    case 20:
                        b(6, readableMap, nextKey);
                        break;
                    case 21:
                        a(0, readableMap, nextKey);
                        break;
                    case 22:
                        a(1, readableMap, nextKey);
                        break;
                    case 23:
                        a(2, readableMap, nextKey);
                        break;
                    case 24:
                        a(3, readableMap, nextKey);
                        break;
                    case 25:
                        a(readableMap.getDynamic(nextKey));
                        if (!this.y.booleanValue() || this.t != null) {
                            d();
                            z3 = false;
                            break;
                        } else {
                            break;
                        }
                    case 26:
                        b(readableMap.getDynamic(nextKey));
                        break;
                }
            } catch (Exception e2) {
                throw new RuntimeException("setProperty error: " + nextKey + "\n" + Log.getStackTraceString(e2));
            }
        }
        if (z) {
            a(true);
        }
        if (z2) {
            a(false);
        }
        e();
        this.a.a(this.x);
        if (z3) {
            b();
        }
        TraceEvent.b("image.ImageDelegate.updateProps");
    }

    private void a(boolean z) {
        boolean booleanValue;
        if (z) {
            booleanValue = this.m;
        } else {
            Boolean bool = this.n;
            if (bool == null) {
                booleanValue = this.m;
            } else {
                booleanValue = bool.booleanValue();
            }
        }
        if (booleanValue) {
            if (z) {
                this.f28g = this.H;
                return;
            } else {
                this.h = this.I;
                return;
            }
        }
        if (this.f26e.a()) {
            c(z);
        } else {
            b(z);
        }
    }

    private void b(boolean z) {
        if (z) {
            try {
                this.f28g = com.lynx.tasm.behavior.ui.image.a.a(this.f26e, this.H);
                return;
            } catch (Throwable th) {
                LLog.e("Lynx-Image", "redirect url failed, url:" + this.H + ", msg:" + th.getMessage());
                this.f28g = this.H;
                return;
            }
        }
        try {
            this.h = com.lynx.tasm.behavior.ui.image.a.a(this.f26e, this.I);
        } catch (Throwable th2) {
            LLog.e("Lynx-Image", "redirect url failed, url:" + this.I + ", msg:" + th2.getMessage());
            this.h = this.I;
        }
    }

    private void c(final boolean z) {
        final String str;
        if (z) {
            this.f28g = null;
            str = this.H;
        } else {
            this.h = null;
            str = this.I;
        }
        com.lynx.tasm.core.a.a().execute(new Runnable() { // from class: com.lynx.tasm.image.d.1
            @Override // java.lang.Runnable
            public void run() {
                final String str2;
                try {
                    str2 = com.lynx.tasm.behavior.ui.image.a.a((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(d.this.f26e, "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite"), str);
                } catch (Throwable th) {
                    LLog.e("Lynx-Image", "async redirect url failed, url:" + str + ", msg:" + th.getMessage());
                    str2 = str;
                }
                k.a(new Runnable() { // from class: com.lynx.tasm.image.d.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (z) {
                            d.this.f28g = str2;
                        } else {
                            d.this.h = str2;
                        }
                        d.this.b();
                    }
                });
            }
        });
    }

    private void a(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            this.y = false;
            return;
        }
        int i = AnonymousClass9.a[aVar2.getType().ordinal()];
        if (i == 1) {
            this.y = Boolean.valueOf("true".equals(aVar2.f()));
        } else if (i == 2) {
            this.y = Boolean.valueOf(aVar2.b());
        } else {
            this.y = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageDelegate.java */
    /* renamed from: com.lynx.tasm.image.d$9, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.String.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        com.lynx.d.b<Bitmap> bVar;
        if (this.y == null || (bVar = this.t) == null || bVar.c() == null) {
            return;
        }
        ShadowNode c = ((j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f25d.getLynxContext(), "com.byted.broadcast.lite"), j.class, "com.byted.broadcast.lite")).c(this.f25d.getSign());
        if (ZeusTransformUtils.instanceOf(c, AutoSizeImage.class)) {
            ((AutoSizeImage) ZeusTransformUtils.preCheckCast(c, AutoSizeImage.class, "com.byted.broadcast.lite")).a(this.y.booleanValue(), this.B, this.C, this.f25d.getWidth(), this.f25d.getHeight());
        }
    }

    private void e() {
        this.a.a((float[]) null);
        if (com.lynx.tasm.utils.d.a(this.r, 0.0f) || com.lynx.tasm.utils.d.a(this.s, 0.0f) || !g()) {
            return;
        }
        if (this.w == null) {
            this.w = new float[8];
        }
        this.a.a(this.w);
        int i = 0;
        while (true) {
            m[] mVarArr = this.v;
            if (i < mVarArr.length) {
                if (mVarArr[i] == null) {
                    this.w[i] = 0.0f;
                } else if (mVarArr[i].b == m.a.PERCENTAGE) {
                    this.w[i] = (this.v[i].a / 100.0f) * (i % 2 == 0 ? this.r : this.s);
                } else {
                    this.w[i] = this.v[i].a;
                }
                i++;
            } else {
                f();
                return;
            }
        }
    }

    private void f() {
        float[] fArr = this.w;
        float f2 = fArr[0] + fArr[2];
        int i = this.r;
        float min = f2 > ((float) i) ? Math.min(i / (fArr[0] + fArr[2]), 1.0f) : 1.0f;
        float f3 = fArr[4] + fArr[6];
        int i2 = this.r;
        if (f3 > i2) {
            min = Math.min(i2 / (fArr[4] + fArr[6]), min);
        }
        float f4 = fArr[1] + fArr[7];
        int i3 = this.s;
        if (f4 > i3) {
            min = Math.min(i3 / (fArr[1] + fArr[7]), min);
        }
        float f5 = fArr[3] + fArr[5];
        int i4 = this.s;
        if (f5 > i4) {
            min = Math.min(i4 / (fArr[3] + fArr[5]), min);
        }
        if (min < 1.0f) {
            for (int i5 = 0; i5 < 8; i5++) {
                fArr[i5] = fArr[i5] * min;
            }
        }
    }

    private boolean g() {
        if (this.v != null) {
            int i = 0;
            while (true) {
                m[] mVarArr = this.v;
                if (i >= mVarArr.length) {
                    break;
                }
                if (mVarArr[i] != null && mVarArr[i].a > 0.0f) {
                    m[] mVarArr2 = this.v;
                    int i2 = i + 1;
                    if (mVarArr2[i2] != null && mVarArr2[i2].a > 0.0f) {
                        return true;
                    }
                }
                i += 2;
            }
        }
        return false;
    }

    private void a(int i, ReadableMap readableMap, String str) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        if (this.x == null) {
            this.x = new int[4];
        }
        this.x[i] = readableMap2.getInt(str, 0);
        int[] iArr = this.x;
        if (iArr[i] < 0) {
            iArr[i] = (int) com.lynx.tasm.utils.h.a(3.0f);
        }
    }

    private void b(int i, ReadableMap readableMap, String str) {
        ReadableMap readableMap2 = (ReadableMap) ZeusTransformUtils.wrapperContextForParams(readableMap, ReadableMap.class, "com.byted.broadcast.lite");
        if (this.v == null) {
            this.v = new m[8];
        }
        ReadableArray array = readableMap2.getArray(str);
        int i2 = 0;
        if (i == -1) {
            if (array == null || array.size() != 16) {
                while (i2 < 8) {
                    this.v[i2] = null;
                    i2++;
                }
                return;
            } else {
                while (i2 < 8) {
                    this.v[i2] = a(array, i2 * 2);
                    i2++;
                }
                return;
            }
        }
        if (array == null || array.size() != 4) {
            m[] mVarArr = this.v;
            mVarArr[i] = null;
            mVarArr[i + 1] = null;
        } else {
            this.v[i] = a(array, 0);
            this.v[i + 1] = a(array, 2);
        }
    }

    public void a(int i, float f2, float f3) {
        if (this.v == null) {
            this.v = new m[8];
        }
        int i2 = (i - 1) * 2;
        this.v[i2 + 0] = new m(f2, m.a.PX);
        this.v[i2 + 1] = new m(f3, m.a.PX);
    }

    private m a(ReadableArray readableArray, int i) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, "com.byted.broadcast.lite");
        float f2 = (float) readableArray2.getDouble(i);
        if (f2 <= 0.0f) {
            return null;
        }
        return new m(f2, readableArray2.getInt(i + 1) == 1 ? m.a.PERCENTAGE : m.a.PX);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        if (i5 != this.r || i6 != this.s || i5 <= 0 || i6 <= 0) {
            this.r = i;
            this.s = i2;
            this.a.f(i);
            this.a.g(this.s);
            this.a.h(i3);
            this.a.i(i4);
            this.a.j(i5);
            this.a.k(i6);
            if (this.x == null) {
                this.x = new int[4];
            }
            int[] iArr = this.x;
            iArr[0] = i7;
            iArr[1] = i8;
            iArr[2] = i9;
            iArr[3] = i10;
            this.a.a(iArr);
            e();
            b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Map<String, com.lynx.tasm.b_.a> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (map2 == null) {
            this.q = false;
            this.p = false;
        } else {
            this.p = map2.containsKey("load");
            this.q = map2.containsKey("error");
        }
    }

    void b() {
        Boolean bool;
        if (this.G && this.D != 0) {
            this.E = true;
            return;
        }
        int i = this.r;
        int i2 = this.s;
        int i3 = i <= 0 ? this.j : i;
        int i4 = i2 <= 0 ? this.k : i2;
        if (i3 > 0 || i4 > 0 || ((bool = this.y) != null && bool.booleanValue())) {
            float f2 = this.f26e.c().widthPixels;
            float f3 = this.f26e.c().heightPixels;
            if (f2 <= 0.0f) {
                f2 = 1080.0f;
            }
            if (f3 <= 0.0f) {
                f3 = 1920.0f;
            }
            if (i3 > f2) {
                i4 = (int) (((i4 / r5) * f2) + 0.5d);
                i3 = (int) f2;
            }
            if (i4 > f3) {
                i3 = (int) (((i3 / r3) * f3) + 0.5d);
                i4 = (int) f3;
            }
            int i5 = i3;
            int i6 = i4;
            if (this.l) {
                if (this.t == null && !TextUtils.isEmpty(this.h)) {
                    a(this.h, i5, i6, i, i2);
                }
                if (!TextUtils.isEmpty(this.f28g)) {
                    b(this.f28g, i5, i6, i, i2);
                }
            }
            if (this.t == null && !TextUtils.isEmpty(this.h)) {
                c(this.h, i5, i6, i, i2);
            }
            if (TextUtils.isEmpty(this.f28g)) {
                return;
            }
            d(this.f28g, i5, i6, i, i2);
        }
    }

    private void a(final String str, final int i, final int i2, final int i3, final int i4) {
        com.lynx.tasm.behavior.ui.image.a.a(this.f26e, (String) null, str, i, i2, (Transformer) null, new glide.a() { // from class: com.lynx.tasm.image.d.2
            public void a(Object obj, Throwable th) {
                com.lynx.d.b convert;
                com.lynx.b.d c = com.lynx.b.h.c();
                if (c != null && (convert = c.convert(obj)) != null) {
                    d.this.a(convert, str, i, i2, i3, i4, true, false);
                    return;
                }
                LLog.e("LynxImage", "maybe convert failed " + th);
            }
        });
    }

    private void b(final String str, final int i, final int i2, final int i3, final int i4) {
        com.lynx.tasm.behavior.ui.image.a.a(this.f26e, (String) null, str, i, i2, (Transformer) null, new glide.a() { // from class: com.lynx.tasm.image.d.3
            public void a(Object obj, Throwable th) {
                com.lynx.d.b convert;
                com.lynx.b.d c = com.lynx.b.h.c();
                if (c != null && (convert = c.convert(obj)) != null) {
                    d.this.a(convert, str, i, i2, i3, i4, true, false);
                    return;
                }
                LLog.e("LynxImage", "maybe convert failed " + th);
            }
        });
    }

    private void c(final String str, final int i, final int i2, final int i3, final int i4) {
        this.c.load(this.f26e, str == null ? null : Uri.parse(str), new b.a().a(this.o).c(this.i).a(i).b(i2).a(), new com.lynx.b.e() { // from class: com.lynx.tasm.image.d.4
            public void b(Uri uri, com.lynx.d.b<Bitmap> bVar) {
                d.this.a(bVar, str, i, i2, i3, i4, true, true);
            }

            public void c(Uri uri, com.lynx.d.b<Bitmap> bVar) {
                d.this.a(bVar, str, i, i2, i3, i4, false, true);
            }

            public void c(Uri uri, Throwable th) {
                d.this.a(str, th, true, true);
            }

            public void d(Uri uri, Throwable th) {
                d.this.a(str, th, false, true);
            }
        });
    }

    private void d(final String str, final int i, final int i2, final int i3, final int i4) {
        TraceEvent.a("image.ImageDelegate.loadByImageLoader");
        this.b.load(this.f26e, str == null ? null : Uri.parse(str), new b.a().a(this.o).c(this.i).a(i).b(i2).a(this.a.q() != null).a(), new com.lynx.b.e() { // from class: com.lynx.tasm.image.d.5
            public void b(Uri uri, com.lynx.d.b<Bitmap> bVar) {
                d.this.a(bVar, str, i, i2, i3, i4, true, false);
            }

            public void c(Uri uri, com.lynx.d.b<Bitmap> bVar) {
                d.this.a(bVar, str, i, i2, i3, i4, false, false);
            }

            public void c(Uri uri, Throwable th) {
                d.this.a(str, th, true, false);
            }

            public void d(Uri uri, Throwable th) {
                d.this.a(str, th, false, false);
            }
        });
        TraceEvent.b("image.ImageDelegate.loadByImageLoader");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final String str, final Throwable th, final boolean z, final boolean z2) {
        if (this.A) {
            return;
        }
        if (z2) {
            if (!TextUtils.equals(str, this.h)) {
                return;
            }
        } else if (!TextUtils.equals(str, this.f28g)) {
            return;
        }
        this.z.a(new Runnable() { // from class: com.lynx.tasm.image.d.6
            @Override // java.lang.Runnable
            public void run() {
                k.b(new Runnable() { // from class: com.lynx.tasm.image.d.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (d.this.A) {
                            return;
                        }
                        if (z2) {
                            if (!TextUtils.equals(str, d.this.h)) {
                                return;
                            }
                        } else if (!TextUtils.equals(str, d.this.f28g)) {
                            return;
                        }
                        if (z2) {
                            if (d.this.f27f != null) {
                                d.this.f27f.b(str, null, false);
                                return;
                            }
                            return;
                        }
                        if (d.this.f27f != null) {
                            d.this.f27f.a(str, null, false);
                        }
                        if (d.this.t != null) {
                            d.this.t.d();
                            d.this.t = null;
                        }
                        if (z) {
                            d.this.a(th, str);
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final com.lynx.d.b<Bitmap> bVar, final String str, final int i, final int i2, final int i3, final int i4, final boolean z, final boolean z2) {
        if (this.A || (!z2 ? !TextUtils.equals(str, this.f28g) : !TextUtils.equals(str, this.h))) {
            bVar.d();
        } else {
            this.z.a(new Runnable() { // from class: com.lynx.tasm.image.d.7
                @Override // java.lang.Runnable
                public void run() {
                    e b2;
                    final com.lynx.d.b bVar2;
                    final boolean z3;
                    if (d.this.A || (!z2 ? !TextUtils.equals(str, d.this.f28g) : !TextUtils.equals(str, d.this.h))) {
                        bVar.d();
                        return;
                    }
                    d.this.B = ((Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite")).getWidth();
                    d.this.C = ((Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite")).getHeight();
                    final int i5 = d.this.B;
                    final int i6 = d.this.C;
                    int i7 = i;
                    int i8 = i2;
                    if (i7 <= 0 && i8 <= 0) {
                        i7 = i5;
                        i8 = i6;
                    } else if (i7 <= 0) {
                        i7 = (int) (((i5 / i6) * i8) + 0.5d);
                    } else if (i8 <= 0) {
                        i8 = (int) (((i6 / i5) * i7) + 0.5d);
                    }
                    if (i7 > i5 && i8 > i6) {
                        float min = Math.min(i7 / i5, i8 / i6);
                        i7 = (int) ((r0 / min) + 0.5d);
                        i8 = (int) ((r1 / min) + 0.5d);
                    }
                    com.lynx.d.b require = com.lynx.b.h.b().require(i7, i8, d.this.o);
                    if (require == null) {
                        LLog.d("Image", "apply bitmap failed, fall back to main thread:" + str);
                        bVar2 = bVar;
                        z3 = true;
                    } else {
                        if (!z2) {
                            b2 = com.lynx.tasm.image.b_.c.a();
                        } else {
                            b2 = com.lynx.tasm.image.b_.c.b();
                        }
                        com.lynx.tasm.image.a aVar = new com.lynx.tasm.image.a((Bitmap) ZeusTransformUtils.preCheckCast(require.c(), Bitmap.class, "com.byted.broadcast.lite"));
                        aVar.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
                        float f2 = 1.0f;
                        int i9 = i3;
                        if (i9 > 0) {
                            f2 = i7 / i9;
                        } else {
                            int i10 = i4;
                            if (i10 > 0) {
                                f2 = i8 / i10;
                            }
                        }
                        aVar.scale(f2, f2);
                        b2.a(aVar, bVar, d.this.a);
                        b2.b();
                        bVar.d();
                        bVar2 = require;
                        z3 = false;
                    }
                    k.b(new Runnable() { // from class: com.lynx.tasm.image.d.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (d.this.A || (!z2 ? !TextUtils.equals(str, d.this.f28g) : !TextUtils.equals(str, d.this.h))) {
                                bVar2.d();
                                return;
                            }
                            if (z2) {
                                if (d.this.f27f != null) {
                                    d.this.f27f.b(str, bVar2, z3);
                                    return;
                                }
                                return;
                            }
                            com.lynx.d.b bVar3 = d.this.t;
                            d.this.t = bVar2;
                            if (d.this.f27f != null) {
                                d.this.f27f.a(str, bVar2, z3);
                            }
                            if (z) {
                                d.this.d();
                                d.this.a(i5, i6, str);
                            }
                            if (bVar3 != null) {
                                bVar3.d();
                            }
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, String str) {
        if (this.p && TextUtils.equals(this.f28g, str)) {
            this.u = false;
            com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(this.f25d.getSign(), "load");
            cVar.a("width", Integer.valueOf(i));
            cVar.a("height", Integer.valueOf(i2));
            this.f26e.j().a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th, String str) {
        if (this.q && this.u && TextUtils.equals(this.f28g, str)) {
            this.u = false;
            com.lynx.tasm.b_.c cVar = new com.lynx.tasm.b_.c(this.f25d.getSign(), "error");
            cVar.a("errMsg", th != null ? th.getCause() : "unknown reason");
            this.f26e.j().a(cVar);
            this.f26e.j().a(new com.lynx.tasm.b_.f(this.f25d.getSign(), 0));
            this.f26e.a(str, "image", Log.getStackTraceString(th));
        }
    }

    private void b(String str) {
        this.a.a(com.lynx.tasm.image.b_.a(str));
    }

    private void c(String str) {
        this.a.e(Math.round(l.a(str, this.f26e.p().getFontSize(), this.f25d.getFontSize(), r0.getWidth(), r0.getHeight(), this.f26e.c())));
    }

    private void a(int i) {
        this.i = i;
    }

    private void d(String str) {
        this.j = (int) l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.f26e.c());
    }

    private void e(String str) {
        this.k = (int) l.a(str, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, this.f26e.c());
    }

    private void d(boolean z) {
        this.l = z;
    }

    private void e(boolean z) {
        this.m = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.lynx.react.bridge.ReadableArray r6) {
        /*
            r5 = this;
            java.lang.Class<com.lynx.react.bridge.ReadableArray> r0 = com.lynx.react.bridge.ReadableArray.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            com.lynx.react.bridge.ReadableArray r6 = (com.lynx.react.bridge.ReadableArray) r6
            r0 = 0
            if (r6 == 0) goto L3f
            int r1 = r6.size()
            java.lang.String r2 = "mask-image"
            r3 = 2
            if (r1 >= r3) goto L1c
            java.lang.String r6 = "native parser error, gradient array is less than 2 element"
            com.lynx.tasm.base.LLog.e(r2, r6)
            return
        L1c:
            r1 = 0
            int r1 = r6.getInt(r1)
            r4 = 1
            com.lynx.react.bridge.ReadableArray r6 = r6.getArray(r4)
            if (r6 != 0) goto L2e
            java.lang.String r6 = "gradient arguments is null"
            com.lynx.tasm.base.LLog.e(r2, r6)
            return
        L2e:
            if (r1 != r3) goto L36
            com.lynx.tasm.behavior.ui.a_.e r1 = new com.lynx.tasm.behavior.ui.a_.e
            r1.<init>(r6)
            goto L40
        L36:
            r2 = 3
            if (r1 != r2) goto L3f
            com.lynx.tasm.behavior.ui.a_.h r1 = new com.lynx.tasm.behavior.ui.a_.h
            r1.<init>(r6)
            goto L40
        L3f:
            r1 = r0
        L40:
            if (r1 != 0) goto L48
            com.lynx.tasm.image.c r6 = r5.a
            r6.a(r0)
            return
        L48:
            com.lynx.tasm.image.c r6 = r5.a
            com.lynx.tasm.image.a_.a r0 = new com.lynx.tasm.image.a_.a
            r0.<init>(r1)
            r6.a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.image.d.a(com.lynx.react.bridge.ReadableArray):void");
    }

    private void b(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, "com.byted.broadcast.lite");
        this.G = false;
        if (aVar2 != null) {
            int i = AnonymousClass9.a[aVar2.getType().ordinal()];
            if (i == 1) {
                this.G = TextUtils.equals("true", aVar2.f());
            } else if (i == 2) {
                this.G = aVar2.b();
            }
        }
        if (!this.G) {
            this.f25d.unRegisterScrollStateListener(this.F);
            return;
        }
        if (this.F == null) {
            this.F = new com.lynx.tasm.behavior.ui.d() { // from class: com.lynx.tasm.image.d.8
                public void a(int i2) {
                    d.this.D = i2;
                    if (d.this.E && i2 == 0) {
                        d.this.E = false;
                        d.this.b();
                    }
                }
            };
        }
        this.f25d.registerScrollStateListener(this.F);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        this.A = true;
        com.lynx.d.b<Bitmap> bVar = this.t;
        if (bVar != null) {
            bVar.d();
            this.t = null;
        }
        this.b.destroy();
        this.c.destroy();
    }

    /* compiled from: ImageDelegate.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static class b implements a {
        private final a a;

        b(a aVar) {
            this.a = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        }

        @Override // com.lynx.tasm.image.d.a
        public void a(String str, com.lynx.d.b<Bitmap> bVar, boolean z) {
            if (bVar != null) {
                LynxDevtoolGlobalHelper.getInstance().recordResourceWithImage(str, (Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite"));
            }
            this.a.a(str, bVar, z);
        }

        @Override // com.lynx.tasm.image.d.a
        public void b(String str, com.lynx.d.b<Bitmap> bVar, boolean z) {
            if (bVar != null) {
                LynxDevtoolGlobalHelper.getInstance().recordResourceWithImage(str, (Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite"));
            }
            this.a.b(str, bVar, z);
        }
    }
}
