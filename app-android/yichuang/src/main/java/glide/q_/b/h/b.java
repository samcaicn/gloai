package glide.q_.b.h;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.BoringLayout;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.HashMap;

/* compiled from: SVGADynamicEntity.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b {
    public HashMap<String, Boolean> a = new HashMap<>();
    public HashMap<String, Bitmap> b = new HashMap<>();
    public HashMap<String, String> c = new HashMap<>();
    public HashMap<String, TextPaint> d = new HashMap<>();
    public HashMap<String, StaticLayout> e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public HashMap<String, BoringLayout> f347f = new HashMap<>();
    public HashMap<String, l.m.a.b<Canvas, Integer, Boolean>> g = new HashMap<>();
    public HashMap<String, glide.q_.b.a> h;
    public HashMap<String, l.m.a.c<Canvas, Integer, Integer, Integer, Boolean>> i;
    public boolean j;

    public b() {
        new HashMap();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
    }

    public final HashMap<String, BoringLayout> a() {
        return this.f347f;
    }

    public final HashMap<String, l.m.a.b<Canvas, Integer, Boolean>> b() {
        return this.g;
    }

    public final HashMap<String, l.m.a.c<Canvas, Integer, Integer, Integer, Boolean>> c() {
        return this.i;
    }

    public final HashMap<String, Boolean> d() {
        return this.a;
    }

    public final HashMap<String, glide.q_.b.a> e() {
        return this.h;
    }

    public final HashMap<String, Bitmap> f() {
        return this.b;
    }

    public final HashMap<String, StaticLayout> g() {
        return this.e;
    }

    public final HashMap<String, String> h() {
        return this.c;
    }

    public final HashMap<String, TextPaint> i() {
        return this.d;
    }

    public final boolean j() {
        return this.j;
    }

    public final void k(boolean z) {
        this.j = z;
    }
}
