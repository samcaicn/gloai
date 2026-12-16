package com.lynx.component.svg.a;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.jato.shrinker.Shrinker;
import com.lynx.tasm.base.LLog;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: SVG.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private ac a = null;
    private String b = "";
    private float c = 96.0f;
    private Map<String, ag> d = new HashMap();
    private com.lynx.component.svg.a.e e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ac extends am {
        o a;
        o b;
        o c;
        o d;
        public String e;

        @Override // com.lynx.component.svg.a.f.ai
        String a() {
            return "svg";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface ae {
        void a(ai aiVar) throws com.lynx.component.svg.a.h;

        List<ai> b();
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class ah extends i {
        o f;
        o g;
        o h;
        o i;

        @Override // com.lynx.component.svg.a.f.ai
        String a() {
            return "linearGradient";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class al extends i {
        o f;
        o g;
        o h;
        o i;
        o j;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "radialGradient";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class ao extends l {
        String a;
        o c;
        o d;
        o e;
        o f;

        @Override // com.lynx.component.svg.a.f.l, com.lynx.component.svg.a.f.ai
        String a() {
            return "use";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class c extends k {
        o a;
        o b;
        o c;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "circle";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class d extends l implements q {
        Boolean a;

        @Override // com.lynx.component.svg.a.f.l, com.lynx.component.svg.a.f.ai
        String a() {
            return "clipPath";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class g extends l implements q {
        @Override // com.lynx.component.svg.a.f.l, com.lynx.component.svg.a.f.ai
        String a() {
            return "defs";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class h extends k {
        o a;
        o b;
        o c;
        o d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "ellipse";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface m {
        void a(Matrix matrix);
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class p extends k {
        o a;
        o b;
        o c;
        o d;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "line";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    interface q {
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class s extends k {
        t a;
        Float b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "path";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface u {
        void a(float f, float f2);

        void a(float f, float f2, float f3, float f4);

        void a(float f, float f2, float f3, float f4, float f5, float f6);

        void a(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5);

        void b();

        void b(float f, float f2);
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class v extends am implements q {
        Boolean a;
        Boolean b;
        Matrix c;
        o d;
        o e;
        o f;
        o g;
        String h;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "pattern";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class w extends k {
        float[] a;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "polyline";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class x extends w {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.w, com.lynx.component.svg.a.f.ai
        public String a() {
            return "polygon";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class y extends k {
        o a;
        o b;
        o c;
        o d;
        o f;
        o g;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "rect";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum an {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent,
        rpx,
        rem;

        public static an valueOf(String str) {
            return (an) ZeusTransformUtils.preCheckCast(Enum.valueOf(an.class, str), an.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    enum j {
        pad,
        reflect,
        repeat;

        public static j valueOf(String str) {
            return (j) ZeusTransformUtils.preCheckCast(Enum.valueOf(j.class, str), j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    public static f a(String str) throws com.lynx.component.svg.a.h {
        return new com.lynx.component.svg.a.i().a(new ByteArrayInputStream(str.getBytes()));
    }

    public static f a(Context context, int i2) throws com.lynx.component.svg.a.h {
        return a(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i2);
    }

    public static f a(Resources resources, int i2) throws com.lynx.component.svg.a.h {
        com.lynx.component.svg.a.i iVar = new com.lynx.component.svg.a.i();
        InputStream openRawResource = resources.openRawResource(i2);
        try {
            return iVar.a(openRawResource);
        } finally {
            try {
                openRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    public Picture a(com.lynx.component.svg.a.e eVar, com.lynx.component.svg.c cVar) {
        this.e = eVar;
        ac acVar = this.a;
        if (acVar == null) {
            LLog.e("SVG", " bad format SVG, rootElement is null");
            return null;
        }
        a aVar = acVar.r;
        if (eVar != null && eVar.a()) {
            return a((int) Math.ceil(eVar.b.a()), (int) Math.ceil(eVar.b.b()), eVar, cVar);
        }
        if (this.a.c != null && this.a.c.b != an.percent && this.a.d != null && this.a.d.b != an.percent) {
            return a((int) Math.ceil(this.a.c.a(this.c, eVar.b(), eVar.c())), (int) Math.ceil(this.a.d.a(this.c, eVar.b(), eVar.c())), eVar, cVar);
        }
        if (this.a.c != null && aVar != null) {
            return a((int) Math.ceil(this.a.c.a(this.c, eVar.b(), eVar.c())), (int) Math.ceil((aVar.d * r1) / aVar.c), eVar, cVar);
        }
        if (this.a.d != null && aVar != null) {
            return a((int) Math.ceil((aVar.c * r1) / aVar.d), (int) Math.ceil(this.a.d.a(this.c, eVar.b(), eVar.c())), eVar, cVar);
        }
        return a(Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, Shrinker.DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, eVar, cVar);
    }

    public Picture a(int i2, int i3, com.lynx.component.svg.a.e eVar, com.lynx.component.svg.c cVar) {
        this.e = eVar;
        Picture picture = new Picture();
        Canvas beginRecording = picture.beginRecording(i2, i3);
        if (eVar == null || eVar.b == null) {
            eVar = eVar == null ? new com.lynx.component.svg.a.e(14.0f, 14.0f) : new com.lynx.component.svg.a.e(eVar);
            eVar.a(0.0f, 0.0f, i2, i3);
        }
        new com.lynx.component.svg.a.g(beginRecording, this.c, eVar.b(), eVar.c(), cVar).a(this, eVar);
        picture.endRecording();
        return picture;
    }

    public void a(Canvas canvas, com.lynx.component.svg.a.e eVar, com.lynx.component.svg.c cVar) {
        if (eVar == null) {
            eVar = new com.lynx.component.svg.a.e(14.0f, 14.0f);
        }
        this.e = eVar;
        if (!eVar.a()) {
            eVar.a(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
        }
        new com.lynx.component.svg.a.g(canvas, this.c, eVar.b(), eVar.c(), cVar).a(this, eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ac a() {
        return this.a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(ac acVar) {
        this.a = acVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ai b(String str) {
        if (str == null) {
            return null;
        }
        String d2 = d(str);
        if (d2.length() <= 1 || !d2.startsWith("#")) {
            return null;
        }
        return c(d2.substring(1));
    }

    private String d(String str) {
        if (str.startsWith("\"") && str.endsWith("\"")) {
            str = str.substring(1, str.length() - 1).replace("\\\"", "\"");
        } else if (str.startsWith("'") && str.endsWith("'")) {
            str = str.substring(1, str.length() - 1).replace("\\'", "'");
        }
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        float a;
        float b;
        float c;
        float d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.d = aVar.d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static a a(float f, float f2, float f3, float f4) {
            return new a(f, f2, f3 - f, f4 - f2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float a() {
            return this.a + this.c;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float b() {
            return this.b + this.d;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(a aVar) {
            float f = aVar.a;
            if (f < this.a) {
                this.a = f;
            }
            float f2 = aVar.b;
            if (f2 < this.b) {
                this.b = f2;
            }
            if (aVar.a() > a()) {
                this.c = aVar.a() - this.a;
            }
            if (aVar.b() > b()) {
                this.d = aVar.b() - this.b;
            }
        }

        public String toString() {
            return "[" + this.a + " " + this.b + " " + this.c + " " + this.d + "]";
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class ab implements Cloneable {
        e A;
        d B;
        long a = 0;
        aj b;
        a c;
        Float d;
        aj e;
        Float f;
        o g;
        b h;
        c i;
        Float j;
        o[] k;
        o l;
        Float m;
        e n;
        Boolean o;
        b p;
        Boolean q;
        Boolean r;
        aj s;
        Float t;
        String u;
        a v;
        aj w;
        Float x;
        aj y;
        Float z;

        /* compiled from: SVG.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum a {
            NonZero,
            EvenOdd;

            public static a valueOf(String str) {
                return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        /* compiled from: SVG.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum b {
            Butt,
            Round,
            Square;

            public static b valueOf(String str) {
                return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        /* compiled from: SVG.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum c {
            Miter,
            Round,
            Bevel;

            public static c valueOf(String str) {
                return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        /* compiled from: SVG.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum e {
            None,
            NonScalingStroke;

            public static e valueOf(String str) {
                return (e) ZeusTransformUtils.preCheckCast(Enum.valueOf(e.class, str), e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        /* compiled from: SVG.java */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public enum d {
            auto,
            optimizeQuality,
            optimizeSpeed;

            public static d valueOf(String str) {
                return (d) ZeusTransformUtils.preCheckCast(Enum.valueOf(d.class, str), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static ab a() {
            ab abVar = new ab();
            abVar.a = -1L;
            abVar.b = e.b;
            abVar.c = a.NonZero;
            Float valueOf = Float.valueOf(1.0f);
            abVar.d = valueOf;
            abVar.e = null;
            abVar.f = valueOf;
            abVar.g = new o(0.0f);
            abVar.h = b.Butt;
            abVar.i = c.Miter;
            abVar.j = Float.valueOf(4.0f);
            abVar.k = null;
            abVar.l = new o(0.0f);
            abVar.m = valueOf;
            abVar.n = e.b;
            abVar.o = true;
            abVar.p = null;
            abVar.q = Boolean.TRUE;
            abVar.r = Boolean.TRUE;
            abVar.s = e.b;
            abVar.t = valueOf;
            abVar.u = null;
            abVar.v = a.NonZero;
            abVar.w = null;
            abVar.x = valueOf;
            abVar.y = null;
            abVar.z = valueOf;
            abVar.A = e.None;
            abVar.B = d.auto;
            return abVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(boolean z) {
            this.q = Boolean.TRUE;
            this.o = z ? Boolean.TRUE : Boolean.FALSE;
            this.p = null;
            this.u = null;
            this.m = Float.valueOf(1.0f);
            this.s = e.b;
            this.t = Float.valueOf(1.0f);
            this.w = null;
            this.x = Float.valueOf(1.0f);
            this.y = null;
            this.z = Float.valueOf(1.0f);
            this.A = e.None;
        }

        public Object clone() throws CloneNotSupportedException {
            ab abVar = (ab) ZeusTransformUtils.preCheckCast(super.clone(), ab.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            o[] oVarArr = this.k;
            if (oVarArr != null) {
                abVar.k = (o[]) oVarArr.clone();
            }
            return abVar;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class aj implements Cloneable {
        aj() {
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class e extends aj {
        static final e b = new e(-16777216);
        static final e c = new e(0);
        int a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public e(int i) {
            this.a = i;
        }

        public String toString() {
            return String.format("#%08x", Integer.valueOf(this.a));
        }
    }

    /* compiled from: SVG.java */
    /* renamed from: com.lynx.component.svg.a.f$f, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class C0140f extends aj {
        private static C0140f a = new C0140f();

        private C0140f() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static C0140f a() {
            return a;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class r extends aj {
        String a;
        aj b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public r(String str, aj ajVar) {
            this.a = str;
            this.b = ajVar;
        }

        public String toString() {
            return this.a + " " + this.b;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class o implements Cloneable {
        float a;
        an b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public o(float f, an anVar) {
            this.a = f;
            this.b = anVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public o(float f) {
            this.a = f;
            this.b = an.px;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float a() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float a(com.lynx.component.svg.a.g gVar) {
            switch (AnonymousClass1.a[this.b.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return com.lynx.tasm.utils.l.a(this.a + this.b.toString(), gVar.c(), gVar.b(), 0.0f, 0.0f);
                case 4:
                    return this.a * gVar.d();
                case 5:
                    return this.a * gVar.a();
                case 6:
                    return (this.a * gVar.a()) / 2.54f;
                case 7:
                    return (this.a * gVar.a()) / 25.4f;
                case 8:
                    return (this.a * gVar.a()) / 72.0f;
                case 9:
                    return (this.a * gVar.a()) / 6.0f;
                case 10:
                    a e = gVar.e();
                    if (e == null) {
                        return this.a;
                    }
                    return (this.a * e.c) / 100.0f;
                default:
                    return this.a;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float b(com.lynx.component.svg.a.g gVar) {
            if (this.b == an.percent) {
                a e = gVar.e();
                if (e == null) {
                    return this.a;
                }
                return (this.a * e.d) / 100.0f;
            }
            return a(gVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float c(com.lynx.component.svg.a.g gVar) {
            if (this.b == an.percent) {
                a e = gVar.e();
                if (e == null) {
                    return this.a;
                }
                float f = e.c;
                if (f == e.d) {
                    return (this.a * f) / 100.0f;
                }
                return (this.a * ((float) (Math.sqrt((f * f) + (r7 * r7)) / 1.414213562373095d))) / 100.0f;
            }
            return a(gVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public float a(com.lynx.component.svg.a.g gVar, float f) {
            if (this.b == an.percent) {
                return (this.a * f) / 100.0f;
            }
            return a(gVar);
        }

        float a(float f, float f2, float f3) {
            switch (AnonymousClass1.a[this.b.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    return com.lynx.tasm.utils.l.a(this.a + this.b.toString(), f2, f3, 0.0f, 0.0f);
                case 4:
                default:
                    return this.a;
                case 5:
                    return this.a * f;
                case 6:
                    return (this.a * f) / 2.54f;
                case 7:
                    return (this.a * f) / 25.4f;
                case 8:
                    return (this.a * f) / 72.0f;
                case 9:
                    return (this.a * f) / 6.0f;
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.a == 0.0f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c() {
            return this.a < 0.0f;
        }

        public String toString() {
            return String.valueOf(this.a) + this.b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* renamed from: com.lynx.component.svg.a.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[an.values().length];
            a = iArr;
            try {
                iArr[an.em.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[an.rem.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[an.rpx.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[an.ex.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[an.in.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[an.cm.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[an.mm.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[an.pt.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[an.pc.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[an.percent.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[an.px.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class b {
        o a;
        o b;
        o c;
        o d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(o oVar, o oVar2, o oVar3, o oVar4) {
            this.a = oVar;
            this.b = oVar2;
            this.c = oVar3;
            this.d = oVar4;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ai {
        f o;
        ae p;

        /* JADX INFO: Access modifiers changed from: package-private */
        public String a() {
            return "";
        }

        ai() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class ag extends ai {
        String k = null;
        Boolean l = null;
        ab m = null;
        ab n = null;

        ag() {
        }

        public String toString() {
            return a();
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class af extends ag {
        a j = null;

        af() {
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class ad extends af implements ae {
        List<ai> i = new ArrayList();

        ad() {
        }

        @Override // com.lynx.component.svg.a.f.ae
        public List<ai> b() {
            return this.i;
        }

        @Override // com.lynx.component.svg.a.f.ae
        public void a(ai aiVar) throws com.lynx.component.svg.a.h {
            this.i.add(aiVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class ak extends ad {
        com.lynx.component.svg.a.d q = null;

        ak() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static abstract class am extends ak {
        a r;

        am() {
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class l extends ad implements m {
        Matrix b;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "group";
        }

        @Override // com.lynx.component.svg.a.f.m
        public void a(Matrix matrix) {
            this.b = matrix;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class k extends af implements m {
        Matrix e;

        k() {
        }

        @Override // com.lynx.component.svg.a.f.m
        public void a(Matrix matrix) {
            this.e = matrix;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static abstract class i extends ag implements ae {
        List<ai> a = new ArrayList();
        Boolean b;
        Matrix c;
        j d;
        String e;

        i() {
        }

        @Override // com.lynx.component.svg.a.f.ae
        public List<ai> b() {
            return this.a;
        }

        @Override // com.lynx.component.svg.a.f.ae
        public void a(ai aiVar) throws com.lynx.component.svg.a.h {
            if (ZeusTransformUtils.instanceOf(aiVar, aa.class)) {
                this.a.add(aiVar);
                return;
            }
            throw new com.lynx.component.svg.a.h("Gradient elements cannot contain " + aiVar + " elements.");
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class aa extends ag implements ae {
        Float a;

        @Override // com.lynx.component.svg.a.f.ai
        String a() {
            return "stop";
        }

        @Override // com.lynx.component.svg.a.f.ae
        public void a(ai aiVar) {
        }

        @Override // com.lynx.component.svg.a.f.ae
        public List<ai> b() {
            return Collections.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class n extends ak implements m {
        String a;
        o b;
        o c;
        o d;
        o e;
        Matrix f;

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "image";
        }

        @Override // com.lynx.component.svg.a.f.m
        public void a(Matrix matrix) {
            this.f = matrix;
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class z extends ag implements ae {
        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.lynx.component.svg.a.f.ai
        public String a() {
            return "solidColor";
        }

        @Override // com.lynx.component.svg.a.f.ae
        public void a(ai aiVar) {
        }

        @Override // com.lynx.component.svg.a.f.ae
        public List<ai> b() {
            return Collections.emptyList();
        }
    }

    /* compiled from: SVG.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static class t implements u {
        private int b = 0;
        private int d = 0;
        private byte[] a = new byte[8];
        private float[] c = new float[16];

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a() {
            return this.b == 0;
        }

        private void a(byte b) {
            int i = this.b;
            byte[] bArr = this.a;
            if (i == bArr.length) {
                byte[] bArr2 = new byte[bArr.length * 2];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.a = bArr2;
            }
            byte[] bArr3 = this.a;
            int i2 = this.b;
            this.b = i2 + 1;
            bArr3[i2] = b;
        }

        private void a(int i) {
            float[] fArr = this.c;
            if (fArr.length < this.d + i) {
                float[] fArr2 = new float[fArr.length * 2];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.c = fArr2;
            }
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2) {
            a((byte) 0);
            a(2);
            float[] fArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            fArr[i] = f;
            this.d = i2 + 1;
            fArr[i2] = f2;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void b(float f, float f2) {
            a((byte) 1);
            a(2);
            float[] fArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            fArr[i] = f;
            this.d = i2 + 1;
            fArr[i2] = f2;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, float f4, float f5, float f6) {
            a((byte) 2);
            a(6);
            float[] fArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            fArr[i] = f;
            int i3 = i2 + 1;
            this.d = i3;
            fArr[i2] = f2;
            int i4 = i3 + 1;
            this.d = i4;
            fArr[i3] = f3;
            int i5 = i4 + 1;
            this.d = i5;
            fArr[i4] = f4;
            int i6 = i5 + 1;
            this.d = i6;
            fArr[i5] = f5;
            this.d = i6 + 1;
            fArr[i6] = f6;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, float f4) {
            a((byte) 3);
            a(4);
            float[] fArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            fArr[i] = f;
            int i3 = i2 + 1;
            this.d = i3;
            fArr[i2] = f2;
            int i4 = i3 + 1;
            this.d = i4;
            fArr[i3] = f3;
            this.d = i4 + 1;
            fArr[i4] = f4;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void a(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
            a((byte) ((z ? 2 : 0) | 4 | (z2 ? 1 : 0)));
            a(5);
            float[] fArr = this.c;
            int i = this.d;
            int i2 = i + 1;
            this.d = i2;
            fArr[i] = f;
            int i3 = i2 + 1;
            this.d = i3;
            fArr[i2] = f2;
            int i4 = i3 + 1;
            this.d = i4;
            fArr[i3] = f3;
            int i5 = i4 + 1;
            this.d = i5;
            fArr[i4] = f4;
            this.d = i5 + 1;
            fArr[i5] = f5;
        }

        @Override // com.lynx.component.svg.a.f.u
        public void b() {
            a((byte) 8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(u uVar) {
            int i;
            int i2;
            u uVar2 = (u) ZeusTransformUtils.wrapperContextForParams(uVar, u.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i3 = 0;
            for (int i4 = 0; i4 < this.b; i4++) {
                byte b = this.a[i4];
                if (b == 0) {
                    float[] fArr = this.c;
                    int i5 = i3 + 1;
                    i = i5 + 1;
                    uVar2.a(fArr[i3], fArr[i5]);
                } else if (b != 1) {
                    if (b != 2) {
                        if (b == 3) {
                            float[] fArr2 = this.c;
                            int i6 = i3 + 1;
                            int i7 = i6 + 1;
                            int i8 = i7 + 1;
                            uVar2.a(fArr2[i3], fArr2[i6], fArr2[i7], fArr2[i8]);
                            i3 = i8 + 1;
                        } else if (b == 8) {
                            uVar2.b();
                        } else {
                            boolean z = (b & 2) != 0;
                            boolean z2 = (b & 1) != 0;
                            float[] fArr3 = this.c;
                            int i9 = i3 + 1;
                            float f = fArr3[i3];
                            int i10 = i9 + 1;
                            float f2 = fArr3[i9];
                            int i11 = i10 + 1;
                            float f3 = fArr3[i10];
                            int i12 = i11 + 1;
                            i2 = i12 + 1;
                            uVar2.a(f, f2, f3, z, z2, fArr3[i11], fArr3[i12]);
                        }
                    } else {
                        float[] fArr4 = this.c;
                        int i13 = i3 + 1;
                        float f4 = fArr4[i3];
                        int i14 = i13 + 1;
                        float f5 = fArr4[i13];
                        int i15 = i14 + 1;
                        float f6 = fArr4[i14];
                        int i16 = i15 + 1;
                        int i17 = i16 + 1;
                        i2 = i17 + 1;
                        uVar2.a(f4, f5, f6, fArr4[i15], fArr4[i16], fArr4[i17]);
                    }
                    i3 = i2;
                } else {
                    float[] fArr5 = this.c;
                    int i18 = i3 + 1;
                    i = i18 + 1;
                    uVar2.b(fArr5[i3], fArr5[i18]);
                }
                i3 = i;
            }
        }
    }

    ag c(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.a.k)) {
            return this.a;
        }
        if (this.d.containsKey(str)) {
            return (ag) ZeusTransformUtils.preCheckCast(this.d.get(str), ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        ag a2 = a(this.a, str);
        this.d.put(str, a2);
        return a2;
    }

    private ag a(ae aeVar, String str) {
        ag a2;
        ae aeVar2 = (ae) ZeusTransformUtils.wrapperContextForParams(aeVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ag agVar = (ag) ZeusTransformUtils.preCheckCast(aeVar2, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (str.equals(agVar.k)) {
            return agVar;
        }
        Iterator<ai> it = aeVar2.b().iterator();
        while (it.hasNext()) {
            ai aiVar = (ai) ZeusTransformUtils.preCheckCast(it.next(), ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(aiVar, ag.class)) {
                ag agVar2 = (ag) ZeusTransformUtils.preCheckCast(aiVar, ag.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (str.equals(agVar2.k)) {
                    return agVar2;
                }
                if (ZeusTransformUtils.instanceOf(aiVar, ae.class) && (a2 = a((ae) ZeusTransformUtils.preCheckCast(aiVar, ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str)) != null) {
                    return a2;
                }
            }
        }
        return null;
    }
}
