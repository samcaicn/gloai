package com.lynx.component.svg.a;

import android.graphics.Matrix;
import android.util.Log;
import android.util.Xml;
import com.bytedance.android.livesdkapi.roomplayer.RoomErrorKt;
import com.bytedance.android.livesdkapi.sti.framework.IconTemplateKt;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.lynx.component.svg.a.a;
import com.lynx.component.svg.a.d;
import com.lynx.component.svg.a.f;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.utils.ColorUtils;
import com.lynx.tasm.utils.l;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.xml.sax.Attributes;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SVGParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i {
    private f a = null;
    private f.ae b = null;
    private boolean c = false;
    private int d;

    private void b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SVGParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum c {
        svg,
        circle,
        clipPath,
        defs,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        use,
        UNSUPPORTED;

        private static final Map<String, c> t = new HashMap();

        public static c valueOf(String str) {
            return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        static {
            for (c cVar : values()) {
                if (cVar != UNSUPPORTED) {
                    t.put(cVar.name(), cVar);
                }
            }
        }

        public static c a(String str) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(t.get(str), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return cVar != null ? cVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SVGParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        gradientTransform,
        gradientUnits,
        height,
        href,
        image_rendering,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;

        private static final Map<String, b> aq = new HashMap();

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        static {
            for (b bVar : values()) {
                if (bVar != UNSUPPORTED) {
                    aq.put(bVar.name().replace('_', '-'), bVar);
                }
            }
        }

        public static b a(String str) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(aq.get(str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return bVar != null ? bVar : UNSUPPORTED;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SVGParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static final Map<String, d.a> a;

        static {
            HashMap hashMap = new HashMap(10);
            a = hashMap;
            hashMap.put("none", d.a.none);
            hashMap.put("xMinYMin", d.a.xMinYMin);
            hashMap.put("xMidYMin", d.a.xMidYMin);
            hashMap.put("xMaxYMin", d.a.xMaxYMin);
            hashMap.put("xMinYMid", d.a.xMinYMid);
            hashMap.put("xMidYMid", d.a.xMidYMid);
            hashMap.put("xMaxYMid", d.a.xMaxYMid);
            hashMap.put("xMinYMax", d.a.xMinYMax);
            hashMap.put("xMidYMax", d.a.xMidYMax);
            hashMap.put("xMaxYMax", d.a.xMaxYMax);
        }

        static d.a a(String str) {
            return (d.a) ZeusTransformUtils.preCheckCast(a.get(str), d.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f a(InputStream inputStream) throws h {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int read = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (read == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            b(inputStream);
            return this.a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SVGParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class e implements Attributes {
        final /* synthetic */ i a;
        private XmlPullParser b;

        @Override // org.xml.sax.Attributes
        public int getIndex(String str) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public int getIndex(String str, String str2) {
            return -1;
        }

        @Override // org.xml.sax.Attributes
        public String getType(int i) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getType(String str, String str2) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str) {
            return null;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(String str, String str2) {
            return null;
        }

        public e(i iVar, XmlPullParser xmlPullParser) {
            XmlPullParser xmlPullParser2 = (XmlPullParser) ZeusTransformUtils.wrapperContextForParams(xmlPullParser, XmlPullParser.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = iVar;
            this.b = xmlPullParser2;
        }

        @Override // org.xml.sax.Attributes
        public int getLength() {
            return this.b.getAttributeCount();
        }

        @Override // org.xml.sax.Attributes
        public String getURI(int i) {
            return this.b.getAttributeNamespace(i);
        }

        @Override // org.xml.sax.Attributes
        public String getLocalName(int i) {
            return this.b.getAttributeName(i);
        }

        @Override // org.xml.sax.Attributes
        public String getQName(int i) {
            String attributeName = this.b.getAttributeName(i);
            if (this.b.getAttributePrefix(i) == null) {
                return attributeName;
            }
            return this.b.getAttributePrefix(i) + ':' + attributeName;
        }

        @Override // org.xml.sax.Attributes
        public String getValue(int i) {
            return this.b.getAttributeValue(i);
        }
    }

    private void b(InputStream inputStream) throws h {
        try {
            XmlPullParser newPullParser = Xml.newPullParser();
            e eVar = new e(this, newPullParser);
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", true);
            newPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            newPullParser.setInput(inputStream, "utf-8");
            for (int eventType = newPullParser.getEventType(); eventType != 1; eventType = newPullParser.nextToken()) {
                if (eventType == 0) {
                    a();
                } else if (eventType == 2) {
                    String name = newPullParser.getName();
                    if (newPullParser.getPrefix() != null) {
                        name = newPullParser.getPrefix() + ':' + name;
                    }
                    a(newPullParser.getNamespace(), newPullParser.getName(), name, eVar);
                } else if (eventType == 3) {
                    String name2 = newPullParser.getName();
                    if (newPullParser.getPrefix() != null) {
                        name2 = newPullParser.getPrefix() + ':' + name2;
                    }
                    a(newPullParser.getNamespace(), newPullParser.getName(), name2);
                }
            }
            b();
        } catch (XmlPullParserException e2) {
            throw new h("XML parser problem", e2);
        } catch (Exception e3) {
            throw new h("unexpected error", e3);
        }
    }

    private void a() {
        this.a = new f();
    }

    private void a(String str, String str2, String str3, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c) {
            this.d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            switch (AnonymousClass1.a[c.a(str2).ordinal()]) {
                case 1:
                    a(attributes2);
                    return;
                case 2:
                    b(attributes2);
                    return;
                case 3:
                    c(attributes2);
                    return;
                case 4:
                    d(attributes2);
                    return;
                case 5:
                    f(attributes2);
                    return;
                case 6:
                    g(attributes2);
                    return;
                case 7:
                    h(attributes2);
                    return;
                case 8:
                    i(attributes2);
                    return;
                case 9:
                    j(attributes2);
                    return;
                case 10:
                    k(attributes2);
                    return;
                case 11:
                    l(attributes2);
                    return;
                case 12:
                    m(attributes2);
                    return;
                case 13:
                    n(attributes2);
                    return;
                case 14:
                    o(attributes2);
                    return;
                case 15:
                    q(attributes2);
                    return;
                case 16:
                    r(attributes2);
                    return;
                case 17:
                    e(attributes2);
                    return;
                case 18:
                    p(attributes2);
                    return;
                default:
                    this.c = true;
                    this.d = 1;
                    return;
            }
        }
    }

    private void a(String str, String str2, String str3) throws h {
        if (this.c) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                this.c = false;
                return;
            }
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i2 = AnonymousClass1.a[c.a(str2).ordinal()];
            if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4) {
                switch (i2) {
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                        break;
                    default:
                        return;
                }
            }
            f.ae aeVar = this.b;
            if (aeVar == null) {
                throw new h(String.format("Unbalanced end element </%s> found", str2));
            }
            this.b = ((f.ai) ZeusTransformUtils.preCheckCast(aeVar, f.ai.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).p;
        }
    }

    private void a(String str, Object... objArr) {
        LLog.b("SVGParser", String.format(str, objArr));
    }

    private void a(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<svg>", new Object[0]);
        f.ac acVar = new f.ac();
        acVar.o = this.a;
        acVar.p = this.b;
        a((f.ag) acVar, attributes2);
        b(acVar, attributes2);
        a((f.am) acVar, attributes2);
        a(acVar, attributes2);
        f.ae aeVar = this.b;
        if (aeVar == null) {
            this.a.a(acVar);
        } else {
            aeVar.a(acVar);
        }
        this.b = acVar;
    }

    private void a(f.ac acVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 1) {
                acVar.a = a(trim);
            } else if (i2 == 2) {
                acVar.b = a(trim);
            } else if (i2 == 3) {
                acVar.c = a(trim);
                if (acVar.c.c()) {
                    throw new h("Invalid <svg> element. width cannot be negative");
                }
            } else if (i2 == 4) {
                acVar.d = a(trim);
                if (acVar.d.c()) {
                    throw new h("Invalid <svg> element. height cannot be negative");
                }
            } else if (i2 == 5) {
                acVar.e = trim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGParser.java */
    /* renamed from: com.lynx.component.svg.a.i$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            b = iArr;
            try {
                iArr[b.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[b.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[b.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[b.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[b.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[b.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[b.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[b.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[b.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[b.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[b.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[b.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[b.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[b.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[b.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[b.gradientUnits.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[b.gradientTransform.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                b[b.spreadMethod.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                b[b.fx.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                b[b.fy.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                b[b.offset.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                b[b.clipPathUnits.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                b[b.patternUnits.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                b[b.patternContentUnits.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                b[b.patternTransform.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                b[b.style.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                b[b.fill.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                b[b.fill_rule.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                b[b.fill_opacity.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                b[b.stroke.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                b[b.stroke_opacity.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                b[b.stroke_width.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                b[b.stroke_linecap.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                b[b.stroke_linejoin.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                b[b.stroke_miterlimit.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                b[b.stroke_dasharray.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                b[b.stroke_dashoffset.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                b[b.opacity.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                b[b.color.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                b[b.overflow.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                b[b.display.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                b[b.visibility.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                b[b.stop_color.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                b[b.stop_opacity.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                b[b.clip.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                b[b.clip_path.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                b[b.clip_rule.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                b[b.solid_color.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                b[b.solid_opacity.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                b[b.viewport_fill.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                b[b.viewport_fill_opacity.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                b[b.vector_effect.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                b[b.image_rendering.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                b[b.viewBox.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            int[] iArr2 = new int[c.values().length];
            a = iArr2;
            try {
                iArr2[c.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                a[c.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                a[c.defs.ordinal()] = 3;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                a[c.use.ordinal()] = 4;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                a[c.path.ordinal()] = 5;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                a[c.rect.ordinal()] = 6;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                a[c.circle.ordinal()] = 7;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                a[c.ellipse.ordinal()] = 8;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                a[c.line.ordinal()] = 9;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                a[c.polyline.ordinal()] = 10;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                a[c.polygon.ordinal()] = 11;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                a[c.linearGradient.ordinal()] = 12;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                a[c.radialGradient.ordinal()] = 13;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                a[c.stop.ordinal()] = 14;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                a[c.clipPath.ordinal()] = 15;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                a[c.pattern.ordinal()] = 16;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                a[c.image.ordinal()] = 17;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                a[c.solidColor.ordinal()] = 18;
            } catch (NoSuchFieldError unused75) {
            }
        }
    }

    private void b(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<g>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.l lVar = new f.l();
        lVar.o = this.a;
        lVar.p = this.b;
        a((f.ag) lVar, attributes2);
        b(lVar, attributes2);
        a((f.m) lVar, attributes2);
        this.b.a(lVar);
        this.b = lVar;
    }

    private void c(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<defs>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.g gVar = new f.g();
        gVar.o = this.a;
        gVar.p = this.b;
        a((f.ag) gVar, attributes2);
        b(gVar, attributes2);
        a((f.m) gVar, attributes2);
        this.b.a(gVar);
        this.b = gVar;
    }

    private void d(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<use>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.ao aoVar = new f.ao();
        aoVar.o = this.a;
        aoVar.p = this.b;
        a((f.ag) aoVar, attributes2);
        b(aoVar, attributes2);
        a((f.m) aoVar, attributes2);
        a(aoVar, attributes2);
        this.b.a(aoVar);
        this.b = aoVar;
    }

    private void a(f.ao aoVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 1) {
                aoVar.c = a(trim);
            } else if (i2 == 2) {
                aoVar.d = a(trim);
            } else if (i2 == 3) {
                aoVar.e = a(trim);
                if (aoVar.e.c()) {
                    throw new h("Invalid <use> element. width cannot be negative");
                }
            } else if (i2 == 4) {
                aoVar.f = a(trim);
                if (aoVar.f.c()) {
                    throw new h("Invalid <use> element. height cannot be negative");
                }
            } else if (i2 == 6 && ("".equals(attributes2.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes2.getURI(i)))) {
                aoVar.a = trim;
            }
        }
    }

    private void e(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<image>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.n nVar = new f.n();
        nVar.o = this.a;
        nVar.p = this.b;
        a((f.ag) nVar, attributes2);
        b(nVar, attributes2);
        a((f.m) nVar, attributes2);
        a(nVar, attributes2);
        this.b.a(nVar);
        this.b = nVar;
    }

    private void a(f.n nVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 1) {
                nVar.b = a(trim);
            } else if (i2 == 2) {
                nVar.c = a(trim);
            } else if (i2 == 3) {
                nVar.d = a(trim);
                if (nVar.d.c()) {
                    throw new h("Invalid <use> element. width cannot be negative");
                }
            } else if (i2 == 4) {
                nVar.e = a(trim);
                if (nVar.e.c()) {
                    throw new h("Invalid <use> element. height cannot be negative");
                }
            } else if (i2 != 6) {
                if (i2 == 7) {
                    a((f.ak) nVar, trim);
                }
            } else if ("".equals(attributes2.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes2.getURI(i))) {
                nVar.a = trim;
            }
        }
    }

    private void f(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<path>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.s sVar = new f.s();
        sVar.o = this.a;
        sVar.p = this.b;
        a((f.ag) sVar, attributes2);
        b(sVar, attributes2);
        a((f.m) sVar, attributes2);
        a(sVar, attributes2);
        this.b.a(sVar);
    }

    private void a(f.s sVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 8) {
                sVar.a = c(trim);
            } else if (i2 != 9) {
                continue;
            } else {
                sVar.b = Float.valueOf(f(trim));
                if (sVar.b.floatValue() < 0.0f) {
                    throw new h("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void g(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<rect>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.y yVar = new f.y();
        yVar.o = this.a;
        yVar.p = this.b;
        a((f.ag) yVar, attributes2);
        b(yVar, attributes2);
        a((f.m) yVar, attributes2);
        a(yVar, attributes2);
        this.b.a(yVar);
    }

    private void a(f.y yVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 1) {
                yVar.a = a(trim);
            } else if (i2 == 2) {
                yVar.b = a(trim);
            } else if (i2 == 3) {
                yVar.c = a(trim);
                if (yVar.c.c()) {
                    throw new h("Invalid <rect> element. width cannot be negative");
                }
            } else if (i2 == 4) {
                yVar.d = a(trim);
                if (yVar.d.c()) {
                    throw new h("Invalid <rect> element. height cannot be negative");
                }
            } else if (i2 == 10) {
                yVar.f = a(trim);
                if (yVar.f.c()) {
                    throw new h("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i2 != 11) {
                continue;
            } else {
                yVar.g = a(trim);
                if (yVar.g.c()) {
                    throw new h("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void h(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<circle>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.c cVar = new f.c();
        cVar.o = this.a;
        cVar.p = this.b;
        a((f.ag) cVar, attributes2);
        b(cVar, attributes2);
        a((f.m) cVar, attributes2);
        a(cVar, attributes2);
        this.b.a(cVar);
    }

    private void a(f.c cVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            switch (b.a(attributes2.getLocalName(i))) {
                case cx:
                    cVar.a = a(trim);
                    break;
                case cy:
                    cVar.b = a(trim);
                    break;
                case r:
                    cVar.c = a(trim);
                    if (cVar.c.c()) {
                        throw new h("Invalid <circle> element. r cannot be negative");
                    }
                    break;
            }
        }
    }

    private void i(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<ellipse>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.h hVar = new f.h();
        hVar.o = this.a;
        hVar.p = this.b;
        a((f.ag) hVar, attributes2);
        b(hVar, attributes2);
        a((f.m) hVar, attributes2);
        a(hVar, attributes2);
        this.b.a(hVar);
    }

    private void a(f.h hVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            switch (b.a(attributes2.getLocalName(i))) {
                case rx:
                    hVar.c = a(trim);
                    if (hVar.c.c()) {
                        throw new h("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                case ry:
                    hVar.d = a(trim);
                    if (hVar.d.c()) {
                        throw new h("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                case cx:
                    hVar.a = a(trim);
                    break;
                case cy:
                    hVar.b = a(trim);
                    break;
            }
        }
    }

    private void j(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<line>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.p pVar = new f.p();
        pVar.o = this.a;
        pVar.p = this.b;
        a((f.ag) pVar, attributes2);
        b(pVar, attributes2);
        a((f.m) pVar, attributes2);
        a(pVar, attributes2);
        this.b.a(pVar);
    }

    private void a(f.p pVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            switch (b.a(attributes2.getLocalName(i))) {
                case x1:
                    pVar.a = a(trim);
                    break;
                case y1:
                    pVar.b = a(trim);
                    break;
                case x2:
                    pVar.c = a(trim);
                    break;
                case y2:
                    pVar.d = a(trim);
                    break;
            }
        }
    }

    private void k(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<polyline>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.w wVar = new f.w();
        wVar.o = this.a;
        wVar.p = this.b;
        a((f.ag) wVar, attributes2);
        b(wVar, attributes2);
        a((f.m) wVar, attributes2);
        a(wVar, attributes2, "polyline");
        this.b.a(wVar);
    }

    private void a(f.w wVar, Attributes attributes, String str) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            if (b.a(attributes2.getLocalName(i)) == b.points) {
                d dVar = new d(attributes2.getValue(i));
                ArrayList arrayList = new ArrayList();
                dVar.d();
                while (!dVar.c()) {
                    float f = dVar.f();
                    if (Float.isNaN(f)) {
                        throw new h("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    dVar.e();
                    float f2 = dVar.f();
                    if (Float.isNaN(f2)) {
                        throw new h("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    dVar.e();
                    arrayList.add(Float.valueOf(f));
                    arrayList.add(Float.valueOf(f2));
                }
                wVar.a = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    wVar.a[i2] = ((Float) ZeusTransformUtils.preCheckCast(it.next(), Float.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).floatValue();
                    i2++;
                }
            }
        }
    }

    private void l(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<polygon>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.x xVar = new f.x();
        xVar.o = this.a;
        xVar.p = this.b;
        a((f.ag) xVar, attributes2);
        b(xVar, attributes2);
        a((f.m) xVar, attributes2);
        a(xVar, attributes2, "polygon");
        this.b.a(xVar);
    }

    private void m(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<linearGradient>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.ah ahVar = new f.ah();
        ahVar.o = this.a;
        ahVar.p = this.b;
        a((f.ag) ahVar, attributes2);
        b(ahVar, attributes2);
        a((f.i) ahVar, attributes2);
        a(ahVar, attributes2);
        this.b.a(ahVar);
        this.b = ahVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x009c, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.lynx.component.svg.a.f.i r6, org.xml.sax.Attributes r7) throws com.lynx.component.svg.a.h {
        /*
            r5 = this;
            java.lang.Class<org.xml.sax.Attributes> r0 = org.xml.sax.Attributes.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            org.xml.sax.Attributes r7 = (org.xml.sax.Attributes) r7
            r0 = 0
            r1 = 0
        Lc:
            int r2 = r7.getLength()
            if (r1 >= r2) goto La0
            java.lang.String r2 = r7.getValue(r1)
            java.lang.String r2 = r2.trim()
            int[] r3 = com.lynx.component.svg.a.i.AnonymousClass1.b
            java.lang.String r4 = r7.getLocalName(r1)
            com.lynx.component.svg.a.i$b r4 = com.lynx.component.svg.a.i.b.a(r4)
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 6
            if (r3 == r4) goto L82
            switch(r3) {
                case 19: goto L5b;
                case 20: goto L54;
                case 21: goto L31;
                default: goto L30;
            }
        L30:
            goto L9c
        L31:
            com.lynx.component.svg.a.f$j r3 = com.lynx.component.svg.a.f.j.valueOf(r2)     // Catch: java.lang.IllegalArgumentException -> L38
            r6.d = r3     // Catch: java.lang.IllegalArgumentException -> L38
            goto L9c
        L38:
            com.lynx.component.svg.a.h r6 = new com.lynx.component.svg.a.h
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r0 = "Invalid spreadMethod attribute. \""
            r7.append(r0)
            r7.append(r2)
            java.lang.String r0 = "\" is not a valid value."
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L54:
            android.graphics.Matrix r2 = r5.e(r2)
            r6.c = r2
            goto L9c
        L5b:
            java.lang.String r3 = "objectBoundingBox"
            boolean r3 = r3.equals(r2)
            if (r3 == 0) goto L6a
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            r6.b = r2
            goto L9c
        L6a:
            java.lang.String r3 = "userSpaceOnUse"
            boolean r2 = r3.equals(r2)
            if (r2 == 0) goto L7a
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r6.b = r2
            goto L9c
        L7a:
            com.lynx.component.svg.a.h r6 = new com.lynx.component.svg.a.h
            java.lang.String r7 = "Invalid value for attribute gradientUnits"
            r6.<init>(r7)
            throw r6
        L82:
            java.lang.String r3 = r7.getURI(r1)
            java.lang.String r4 = ""
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L9a
            java.lang.String r3 = r7.getURI(r1)
            java.lang.String r4 = "http://www.w3.org/1999/xlink"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L9c
        L9a:
            r6.e = r2
        L9c:
            int r1 = r1 + 1
            goto Lc
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.a.i.a(com.lynx.component.svg.a.f$i, org.xml.sax.Attributes):void");
    }

    private void a(f.ah ahVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            switch (b.a(attributes2.getLocalName(i))) {
                case x1:
                    ahVar.f = a(trim);
                    break;
                case y1:
                    ahVar.g = a(trim);
                    break;
                case x2:
                    ahVar.h = a(trim);
                    break;
                case y2:
                    ahVar.i = a(trim);
                    break;
            }
        }
    }

    private void n(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<radialGradient>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.al alVar = new f.al();
        alVar.o = this.a;
        alVar.p = this.b;
        a((f.ag) alVar, attributes2);
        b(alVar, attributes2);
        a((f.i) alVar, attributes2);
        a(alVar, attributes2);
        this.b.a(alVar);
        this.b = alVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(com.lynx.component.svg.a.f.al r5, org.xml.sax.Attributes r6) throws com.lynx.component.svg.a.h {
        /*
            r4 = this;
            java.lang.Class<org.xml.sax.Attributes> r0 = org.xml.sax.Attributes.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            org.xml.sax.Attributes r6 = (org.xml.sax.Attributes) r6
            r0 = 0
        Lb:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L6a
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.lynx.component.svg.a.i.AnonymousClass1.b
            java.lang.String r3 = r6.getLocalName(r0)
            com.lynx.component.svg.a.i$b r3 = com.lynx.component.svg.a.i.b.a(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 22
            if (r2 == r3) goto L61
            r3 = 23
            if (r2 == r3) goto L5a
            switch(r2) {
                case 12: goto L53;
                case 13: goto L4c;
                case 14: goto L35;
                default: goto L34;
            }
        L34:
            goto L67
        L35:
            com.lynx.component.svg.a.f$o r1 = a(r1)
            r5.h = r1
            com.lynx.component.svg.a.f$o r1 = r5.h
            boolean r1 = r1.c()
            if (r1 != 0) goto L44
            goto L67
        L44:
            com.lynx.component.svg.a.h r5 = new com.lynx.component.svg.a.h
            java.lang.String r6 = "Invalid <radialGradient> element. r cannot be negative"
            r5.<init>(r6)
            throw r5
        L4c:
            com.lynx.component.svg.a.f$o r1 = a(r1)
            r5.g = r1
            goto L67
        L53:
            com.lynx.component.svg.a.f$o r1 = a(r1)
            r5.f = r1
            goto L67
        L5a:
            com.lynx.component.svg.a.f$o r1 = a(r1)
            r5.j = r1
            goto L67
        L61:
            com.lynx.component.svg.a.f$o r1 = a(r1)
            r5.i = r1
        L67:
            int r0 = r0 + 1
            goto Lb
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.a.i.a(com.lynx.component.svg.a.f$al, org.xml.sax.Attributes):void");
    }

    private void o(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<stop>", new Object[0]);
        f.ae aeVar = this.b;
        if (aeVar == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        if (!ZeusTransformUtils.instanceOf(aeVar, f.i.class)) {
            throw new h("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
        }
        f.aa aaVar = new f.aa();
        aaVar.o = this.a;
        aaVar.p = this.b;
        a((f.ag) aaVar, attributes2);
        b(aaVar, attributes2);
        a(aaVar, attributes2);
        this.b.a(aaVar);
        this.b = aaVar;
    }

    private void a(f.aa aaVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            if (AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()] == 24) {
                aaVar.a = d(trim);
            }
        }
    }

    private Float d(String str) throws h {
        if (str.length() == 0) {
            throw new h("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z = false;
        }
        try {
            float a2 = a(str, 0, length);
            float f = 100.0f;
            if (z) {
                a2 /= 100.0f;
            }
            if (a2 < 0.0f) {
                f = 0.0f;
            } else if (a2 <= 100.0f) {
                f = a2;
            }
            return Float.valueOf(f);
        } catch (NumberFormatException e2) {
            throw new h("Invalid offset value in <stop>: " + str, e2);
        }
    }

    private void p(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<solidColor>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.z zVar = new f.z();
        zVar.o = this.a;
        zVar.p = this.b;
        a(zVar, attributes2);
        b(zVar, attributes2);
        this.b.a(zVar);
        this.b = zVar;
    }

    private void q(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<clipPath>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.d dVar = new f.d();
        dVar.o = this.a;
        dVar.p = this.b;
        a((f.ag) dVar, attributes2);
        b(dVar, attributes2);
        a((f.m) dVar, attributes2);
        a(dVar, attributes2);
        this.b.a(dVar);
        this.b = dVar;
    }

    private void a(f.d dVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            if (AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()] == 25) {
                if ("objectBoundingBox".equals(trim)) {
                    dVar.a = false;
                } else if ("userSpaceOnUse".equals(trim)) {
                    dVar.a = true;
                } else {
                    throw new h("Invalid value for attribute clipPathUnits");
                }
            }
        }
    }

    private void r(Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a("<pattern>", new Object[0]);
        if (this.b == null) {
            throw new h("Invalid document. Root element must be <svg>");
        }
        f.v vVar = new f.v();
        vVar.o = this.a;
        vVar.p = this.b;
        a((f.ag) vVar, attributes2);
        b(vVar, attributes2);
        a((f.am) vVar, attributes2);
        a(vVar, attributes2);
        this.b.a(vVar);
        this.b = vVar;
    }

    private void a(f.v vVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 1) {
                vVar.d = a(trim);
            } else if (i2 == 2) {
                vVar.e = a(trim);
            } else if (i2 == 3) {
                vVar.f = a(trim);
                if (vVar.f.c()) {
                    throw new h("Invalid <pattern> element. width cannot be negative");
                }
            } else if (i2 == 4) {
                vVar.g = a(trim);
                if (vVar.g.c()) {
                    throw new h("Invalid <pattern> element. height cannot be negative");
                }
            } else if (i2 != 6) {
                switch (i2) {
                    case 26:
                        if ("objectBoundingBox".equals(trim)) {
                            vVar.a = false;
                            break;
                        } else if ("userSpaceOnUse".equals(trim)) {
                            vVar.a = true;
                            break;
                        } else {
                            break;
                        }
                    case 27:
                        if ("objectBoundingBox".equals(trim)) {
                            vVar.b = false;
                            break;
                        } else if ("userSpaceOnUse".equals(trim)) {
                            vVar.b = true;
                            break;
                        } else {
                            break;
                        }
                    case 28:
                        vVar.c = e(trim);
                        break;
                }
            } else if ("".equals(attributes2.getURI(i)) || "http://www.w3.org/1999/xlink".equals(attributes2.getURI(i))) {
                vVar.h = trim;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SVGParser.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class d {
        String a;
        int c;
        int b = 0;
        private com.lynx.component.svg.a.c d = new com.lynx.component.svg.a.c();

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean a(int i) {
            return i == 32 || i == 10 || i == 13 || i == 9;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b(int i) {
            return i == 10 || i == 13;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(String str) {
            this.c = 0;
            String trim = str.trim();
            this.a = trim;
            this.c = trim.length();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean c() {
            return this.b == this.c;
        }

        void d() {
            while (true) {
                int i = this.b;
                if (i >= this.c || !a((int) this.a.charAt(i))) {
                    return;
                } else {
                    this.b++;
                }
            }
        }

        boolean e() {
            d();
            int i = this.b;
            if (i == this.c || this.a.charAt(i) != ',') {
                return false;
            }
            this.b++;
            d();
            return true;
        }

        float f() {
            float a = this.d.a(this.a, this.b, this.c);
            if (!Float.isNaN(a)) {
                this.b = this.d.a();
            }
            return a;
        }

        float g() {
            e();
            float a = this.d.a(this.a, this.b, this.c);
            if (!Float.isNaN(a)) {
                this.b = this.d.a();
            }
            return a;
        }

        float a(float f) {
            if (Float.isNaN(f)) {
                return Float.NaN;
            }
            e();
            return f();
        }

        float a(Boolean bool) {
            if (bool == null) {
                return Float.NaN;
            }
            e();
            return f();
        }

        Integer h() {
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            String str = this.a;
            this.b = i + 1;
            return Integer.valueOf(str.charAt(i));
        }

        f.o i() {
            float f = f();
            if (Float.isNaN(f)) {
                return null;
            }
            f.an n = n();
            if (n == null) {
                return new f.o(f, f.an.px);
            }
            return new f.o(f, n);
        }

        Boolean j() {
            int i = this.b;
            if (i == this.c) {
                return null;
            }
            char charAt = this.a.charAt(i);
            if (charAt != '0' && charAt != '1') {
                return null;
            }
            this.b++;
            return Boolean.valueOf(charAt == '1');
        }

        Boolean a(Object obj) {
            if (obj == null) {
                return null;
            }
            e();
            return j();
        }

        boolean a(char c) {
            int i = this.b;
            boolean z = i < this.c && this.a.charAt(i) == c;
            if (z) {
                this.b++;
            }
            return z;
        }

        boolean a(String str) {
            int length = str.length();
            int i = this.b;
            boolean z = i <= this.c - length && this.a.substring(i, i + length).equals(str);
            if (z) {
                this.b += length;
            }
            return z;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public int k() {
            int i = this.b;
            int i2 = this.c;
            if (i == i2) {
                return -1;
            }
            int i3 = i + 1;
            this.b = i3;
            if (i3 < i2) {
                return this.a.charAt(i3);
            }
            return -1;
        }

        String l() {
            return a(' ', false);
        }

        String a(char c, boolean z) {
            if (c()) {
                return null;
            }
            char charAt = this.a.charAt(this.b);
            if ((!z && a((int) charAt)) || charAt == c) {
                return null;
            }
            int i = this.b;
            int k = k();
            while (k != -1 && k != c && (z || !a(k))) {
                k = k();
            }
            return this.a.substring(i, this.b);
        }

        String m() {
            if (c()) {
                return null;
            }
            int i = this.b;
            int charAt = this.a.charAt(i);
            while (true) {
                if ((charAt < 97 || charAt > 122) && (charAt < 65 || charAt > 90)) {
                    break;
                }
                charAt = k();
            }
            int i2 = this.b;
            while (a(charAt)) {
                charAt = k();
            }
            if (charAt == 40) {
                this.b++;
                return this.a.substring(i, i2);
            }
            this.b = i;
            return null;
        }

        f.an n() {
            if (c()) {
                return null;
            }
            if (this.a.charAt(this.b) == '%') {
                this.b++;
                return f.an.percent;
            }
            int i = this.b;
            int i2 = this.c;
            if (i > i2 - 2) {
                return null;
            }
            if (i <= i2 - 3) {
                try {
                    String substring = this.a.substring(i, i + 3);
                    if ("rem".equals(substring)) {
                        this.b += 3;
                        return f.an.rem;
                    }
                    if ("rpx".equals(substring)) {
                        this.b += 3;
                        return f.an.rpx;
                    }
                } catch (IllegalArgumentException unused) {
                    return null;
                }
            }
            String str = this.a;
            int i3 = this.b;
            f.an valueOf = f.an.valueOf(str.substring(i3, i3 + 2).toLowerCase(Locale.US));
            this.b += 2;
            return valueOf;
        }

        boolean o() {
            int i = this.b;
            if (i == this.c) {
                return false;
            }
            char charAt = this.a.charAt(i);
            return (charAt >= 'a' && charAt <= 'z') || (charAt >= 'A' && charAt <= 'Z');
        }
    }

    private void a(f.ag agVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String qName = attributes2.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                agVar.k = attributes2.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String trim = attributes2.getValue(i).trim();
                if (Constants.DEFAULT_GROUP.equals(trim)) {
                    agVar.l = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(trim)) {
                        agVar.l = Boolean.TRUE;
                        return;
                    }
                    throw new h("Invalid value for \"xml:space\" attribute: " + trim);
                }
            }
        }
    }

    private void b(f.ag agVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            if (trim.length() != 0) {
                if (AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()] == 29) {
                    a(agVar, trim);
                } else {
                    if (agVar.m == null) {
                        agVar.m = new f.ab();
                    }
                    a(agVar.m, attributes2.getLocalName(i), attributes2.getValue(i).trim());
                }
            }
        }
    }

    private static void a(f.ag agVar, String str) {
        a.C0139a c0139a = new a.C0139a(str.replaceAll("/\\*.*?\\*/", ""));
        while (!c0139a.c()) {
            c0139a.d();
            String a2 = c0139a.a();
            c0139a.d();
            if (!c0139a.a(';')) {
                if (!c0139a.a(':')) {
                    return;
                }
                c0139a.d();
                String b2 = c0139a.b();
                if (b2 != null) {
                    c0139a.d();
                    if (c0139a.c() || c0139a.a(';')) {
                        if (agVar.n == null) {
                            agVar.n = new f.ab();
                        }
                        a(agVar.n, a2, b2);
                        c0139a.d();
                    }
                }
            }
        }
    }

    static void a(f.ab abVar, String str, String str2) {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        try {
            switch (AnonymousClass1.b[b.a(str).ordinal()]) {
                case 30:
                    abVar.b = i(str2);
                    if (abVar.b != null) {
                        abVar.a |= 1;
                        return;
                    }
                    return;
                case Constants.EventMessageType.SubType.ACTIVE_UNZIP /* 31 */:
                    abVar.c = l(str2);
                    if (abVar.c != null) {
                        abVar.a |= 2;
                        return;
                    }
                    return;
                case 32:
                    abVar.d = g(str2);
                    if (abVar.d != null) {
                        abVar.a |= 4;
                        return;
                    }
                    return;
                case 33:
                    abVar.e = i(str2);
                    if (abVar.e != null) {
                        abVar.a |= 8;
                        return;
                    }
                    return;
                case 34:
                    abVar.f = g(str2);
                    if (abVar.f != null) {
                        abVar.a |= 16;
                        return;
                    }
                    return;
                case 35:
                    abVar.g = a(str2);
                    abVar.a |= 32;
                    break;
                case IconTemplateKt.STI_ICON_SIZE_DP /* 36 */:
                    abVar.h = m(str2);
                    if (abVar.h != null) {
                        abVar.a |= 64;
                        return;
                    }
                    return;
                case 37:
                    abVar.i = n(str2);
                    if (abVar.i != null) {
                        abVar.a |= 128;
                        return;
                    }
                    return;
                case 38:
                    abVar.j = Float.valueOf(f(str2));
                    abVar.a |= 256;
                    break;
                case 39:
                    if ("none".equals(str2)) {
                        abVar.k = null;
                        abVar.a |= 512;
                        return;
                    } else {
                        abVar.k = o(str2);
                        if (abVar.k != null) {
                            abVar.a |= 512;
                            return;
                        }
                        return;
                    }
                case 40:
                    abVar.l = a(str2);
                    abVar.a |= 1024;
                    break;
                case 41:
                    abVar.m = g(str2);
                    abVar.a |= 2048;
                    return;
                case 42:
                    abVar.n = k(str2);
                    abVar.a |= 4096;
                    break;
                case 43:
                    abVar.o = p(str2);
                    if (abVar.o != null) {
                        abVar.a |= 524288;
                        return;
                    }
                    return;
                case 44:
                    if (str2.indexOf(RoomErrorKt.ERROR_CODE_EMPTY_LIST_PROVIDER) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains('|' + str2 + '|')) {
                            abVar.q = Boolean.valueOf(!str2.equals("none"));
                            abVar.a |= 16777216;
                            return;
                        }
                        return;
                    }
                    return;
                case 45:
                    if (str2.indexOf(RoomErrorKt.ERROR_CODE_EMPTY_LIST_PROVIDER) < 0) {
                        if ("|visible|hidden|collapse|".contains('|' + str2 + '|')) {
                            abVar.r = Boolean.valueOf(str2.equals("visible"));
                            abVar.a |= 33554432;
                            return;
                        }
                        return;
                    }
                    return;
                case 46:
                    if (str2.equals("currentColor")) {
                        abVar.s = f.C0140f.a();
                    } else {
                        try {
                            abVar.s = k(str2);
                        } catch (h e2) {
                            Log.w("SVGParser", e2.getMessage());
                            return;
                        }
                    }
                    abVar.a |= 67108864;
                    return;
                case 47:
                    abVar.t = g(str2);
                    abVar.a |= 134217728;
                    return;
                case Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT /* 48 */:
                    abVar.p = q(str2);
                    if (abVar.p != null) {
                        abVar.a |= 1048576;
                        return;
                    }
                    return;
                case Constants.EventMessageType.SubType.BLOCK_IO_ERROR /* 49 */:
                    abVar.u = a(str2, str);
                    abVar.a |= 268435456;
                    return;
                case Constants.EventMessageType.SubType.BLOCK_DOWNLOAD_ERROR /* 50 */:
                    abVar.v = l(str2);
                    abVar.a |= 536870912;
                    return;
                case 51:
                    if (str2.equals("currentColor")) {
                        abVar.w = f.C0140f.a();
                    } else {
                        try {
                            abVar.w = k(str2);
                        } catch (h e3) {
                            Log.w("SVGParser", e3.getMessage());
                            return;
                        }
                    }
                    abVar.a |= 2147483648L;
                    return;
                case 52:
                    abVar.x = g(str2);
                    abVar.a |= 4294967296L;
                    return;
                case 53:
                    if (str2.equals("currentColor")) {
                        abVar.y = f.C0140f.a();
                    } else {
                        try {
                            abVar.y = k(str2);
                        } catch (h e4) {
                            Log.w("SVGParser", e4.getMessage());
                            return;
                        }
                    }
                    abVar.a |= 8589934592L;
                    return;
                case 54:
                    abVar.z = g(str2);
                    abVar.a |= 17179869184L;
                    return;
                case 55:
                    abVar.A = r(str2);
                    if (abVar.A != null) {
                        abVar.a |= 34359738368L;
                        return;
                    }
                    return;
                case 56:
                    abVar.B = s(str2);
                    if (abVar.B != null) {
                        abVar.a |= 137438953472L;
                        return;
                    }
                    return;
                default:
            }
        } catch (h unused) {
        }
    }

    private void a(f.am amVar, Attributes attributes) throws h {
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            String trim = attributes2.getValue(i).trim();
            int i2 = AnonymousClass1.b[b.a(attributes2.getLocalName(i)).ordinal()];
            if (i2 == 7) {
                a((f.ak) amVar, trim);
            } else if (i2 == 57) {
                amVar.r = h(trim);
            }
        }
    }

    private void a(f.m mVar, Attributes attributes) throws h {
        f.m mVar2 = (f.m) ZeusTransformUtils.wrapperContextForParams(mVar, f.m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Attributes attributes2 = (Attributes) ZeusTransformUtils.wrapperContextForParams(attributes, Attributes.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (int i = 0; i < attributes2.getLength(); i++) {
            if (b.a(attributes2.getLocalName(i)) == b.transform) {
                mVar2.a(e(attributes2.getValue(i)));
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0029. Please report as an issue. */
    private Matrix e(String str) throws h {
        Matrix matrix = new Matrix();
        d dVar = new d(str);
        dVar.d();
        while (!dVar.c()) {
            String m = dVar.m();
            if (m == null) {
                throw new h("Bad transform function encountered in transform list: " + str);
            }
            m.hashCode();
            char c2 = 65535;
            switch (m.hashCode()) {
                case -1081239615:
                    if (m.equals("matrix")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -925180581:
                    if (m.equals("rotate")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case 109250890:
                    if (m.equals("scale")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case 109493390:
                    if (m.equals("skewX")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 109493391:
                    if (m.equals("skewY")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case 1052832078:
                    if (m.equals("translate")) {
                        c2 = 5;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    dVar.d();
                    float f = dVar.f();
                    dVar.e();
                    float f2 = dVar.f();
                    dVar.e();
                    float f3 = dVar.f();
                    dVar.e();
                    float f4 = dVar.f();
                    dVar.e();
                    float f5 = dVar.f();
                    dVar.e();
                    float f6 = dVar.f();
                    dVar.d();
                    if (Float.isNaN(f6) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{f, f3, f5, f2, f4, f6, 0.0f, 0.0f, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case 1:
                    dVar.d();
                    float f7 = dVar.f();
                    float g = dVar.g();
                    float g2 = dVar.g();
                    dVar.d();
                    if (Float.isNaN(f7) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(g)) {
                        matrix.preRotate(f7);
                        break;
                    } else if (!Float.isNaN(g2)) {
                        matrix.preRotate(f7, g, g2);
                        break;
                    } else {
                        throw new h("Invalid transform list: " + str);
                    }
                case 2:
                    dVar.d();
                    float f8 = dVar.f();
                    float g3 = dVar.g();
                    dVar.d();
                    if (Float.isNaN(f8) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(g3)) {
                        matrix.preScale(f8, f8);
                        break;
                    } else {
                        matrix.preScale(f8, g3);
                        break;
                    }
                    break;
                case 3:
                    dVar.d();
                    float f9 = dVar.f();
                    dVar.d();
                    if (Float.isNaN(f9) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(f9)), 0.0f);
                    break;
                case 4:
                    dVar.d();
                    float f10 = dVar.f();
                    dVar.d();
                    if (Float.isNaN(f10) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(f10)));
                    break;
                case 5:
                    dVar.d();
                    float f11 = dVar.f();
                    float g4 = dVar.g();
                    dVar.d();
                    if (Float.isNaN(f11) || !dVar.a(')')) {
                        throw new h("Invalid transform list: " + str);
                    }
                    if (Float.isNaN(g4)) {
                        matrix.preTranslate(f11, 0.0f);
                        break;
                    } else {
                        matrix.preTranslate(f11, g4);
                        break;
                    }
                    break;
                default:
                    throw new h("Invalid transform list fn: " + m + ")");
            }
            if (dVar.c()) {
                return matrix;
            }
            dVar.e();
        }
        return matrix;
    }

    static f.o a(String str) throws h {
        if (str.length() == 0) {
            throw new h("Invalid length value (empty string)");
        }
        int length = str.length();
        f.an anVar = f.an.px;
        char charAt = str.charAt(length - 1);
        if (charAt == '%') {
            length--;
            anVar = f.an.percent;
        } else {
            if (str.endsWith("rpx")) {
                anVar = f.an.rpx;
            } else if (str.endsWith("rem")) {
                anVar = f.an.rem;
            } else if (str.endsWith("em")) {
                anVar = f.an.em;
                length -= 2;
            } else if (length > 2 && Character.isLetter(charAt) && Character.isLetter(str.charAt(length - 2))) {
                length -= 2;
                try {
                    anVar = f.an.valueOf(str.substring(length).toLowerCase(Locale.US));
                } catch (IllegalArgumentException unused) {
                    throw new h("Invalid length unit specifier: " + str);
                }
            }
            length -= 3;
        }
        try {
            return new f.o(a(str, 0, length), anVar);
        } catch (NumberFormatException e2) {
            throw new h("Invalid length value: " + str, e2);
        }
    }

    private static float f(String str) throws h {
        int length = str.length();
        if (length == 0) {
            throw new h("Invalid float value (empty string)");
        }
        return a(str, 0, length);
    }

    private static float a(String str, int i, int i2) throws h {
        float a2 = new com.lynx.component.svg.a.c().a(str, i, i2);
        if (!Float.isNaN(a2)) {
            return a2;
        }
        throw new h("Invalid float value: " + str);
    }

    private static Float g(String str) {
        try {
            float f = f(str);
            if (f < 0.0f) {
                f = 0.0f;
            } else if (f > 1.0f) {
                f = 1.0f;
            }
            return Float.valueOf(f);
        } catch (h unused) {
            return null;
        }
    }

    private static f.a h(String str) throws h {
        d dVar = new d(str);
        dVar.d();
        float a2 = l.a(dVar.l(), 0.0f);
        dVar.e();
        float a3 = l.a(dVar.l(), 0.0f);
        dVar.e();
        float a4 = l.a(dVar.l(), 0.0f);
        dVar.e();
        float a5 = l.a(dVar.l(), 0.0f);
        if (Float.isNaN(a2) || Float.isNaN(a3) || Float.isNaN(a4) || Float.isNaN(a5)) {
            throw new h("Invalid viewBox definition - should have four numbers");
        }
        if (a4 < 0.0f) {
            throw new h("Invalid viewBox. width cannot be negative");
        }
        if (a5 < 0.0f) {
            throw new h("Invalid viewBox. height cannot be negative");
        }
        return new f.a(a2, a3, a4, a5);
    }

    private static void a(f.ak akVar, String str) throws h {
        akVar.q = b(str);
    }

    static com.lynx.component.svg.a.d b(String str) throws h {
        d dVar = new d(str);
        dVar.d();
        String l = dVar.l();
        if ("defer".equals(l)) {
            dVar.d();
            l = dVar.l();
        }
        d.a a2 = a.a(l);
        d.b bVar = null;
        dVar.d();
        if (!dVar.c()) {
            String l2 = dVar.l();
            l2.hashCode();
            if (l2.equals("meet")) {
                bVar = d.b.meet;
            } else if (l2.equals("slice")) {
                bVar = d.b.slice;
            } else {
                throw new h("Invalid preserveAspectRatio definition: " + str);
            }
        }
        return new com.lynx.component.svg.a.d(a2, bVar);
    }

    private static f.aj i(String str) {
        if (str.startsWith("url(")) {
            int indexOf = str.indexOf(")");
            if (indexOf != -1) {
                String trim = str.substring(4, indexOf).trim();
                String trim2 = str.substring(indexOf + 1).trim();
                return new f.r(trim, trim2.length() > 0 ? j(trim2) : null);
            }
            return new f.r(str.substring(4).trim(), null);
        }
        return j(str);
    }

    private static f.aj j(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return f.e.c;
        }
        if (str.equals("currentColor")) {
            return f.C0140f.a();
        }
        try {
            return k(str);
        } catch (h unused) {
            return null;
        }
    }

    private static f.e k(String str) throws h {
        try {
            return new f.e(ColorUtils.a(str));
        } catch (Exception e2) {
            throw new h(e2.toString());
        }
    }

    private static f.ab.a l(String str) {
        if ("nonzero".equals(str)) {
            return f.ab.a.NonZero;
        }
        if ("evenodd".equals(str)) {
            return f.ab.a.EvenOdd;
        }
        return null;
    }

    private static f.ab.b m(String str) {
        if ("butt".equals(str)) {
            return f.ab.b.Butt;
        }
        if ("round".equals(str)) {
            return f.ab.b.Round;
        }
        if ("square".equals(str)) {
            return f.ab.b.Square;
        }
        return null;
    }

    private static f.ab.c n(String str) {
        if ("miter".equals(str)) {
            return f.ab.c.Miter;
        }
        if ("round".equals(str)) {
            return f.ab.c.Round;
        }
        if ("bevel".equals(str)) {
            return f.ab.c.Bevel;
        }
        return null;
    }

    private static f.o[] o(String str) {
        f.o i;
        d dVar = new d(str);
        dVar.d();
        if (dVar.c() || (i = dVar.i()) == null || i.c()) {
            return null;
        }
        float a2 = i.a();
        ArrayList arrayList = new ArrayList();
        arrayList.add(i);
        while (!dVar.c()) {
            dVar.e();
            f.o i2 = dVar.i();
            if (i2 == null || i2.c()) {
                return null;
            }
            arrayList.add(i2);
            a2 += i2.a();
        }
        if (a2 == 0.0f) {
            return null;
        }
        return (f.o[]) arrayList.toArray(new f.o[arrayList.size()]);
    }

    private static Boolean p(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1217487446:
                if (str.equals("hidden")) {
                    c2 = 0;
                    break;
                }
                break;
            case -907680051:
                if (str.equals("scroll")) {
                    c2 = 1;
                    break;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    c2 = 2;
                    break;
                }
                break;
            case 466743410:
                if (str.equals("visible")) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
            case 1:
                return Boolean.FALSE;
            case 2:
            case 3:
                return Boolean.TRUE;
            default:
                return null;
        }
    }

    private static f.b q(String str) {
        if ("auto".equals(str) || !str.startsWith("rect(")) {
            return null;
        }
        d dVar = new d(str.substring(5));
        dVar.d();
        f.o a2 = a(dVar);
        dVar.e();
        f.o a3 = a(dVar);
        dVar.e();
        f.o a4 = a(dVar);
        dVar.e();
        f.o a5 = a(dVar);
        dVar.d();
        if (dVar.a(')') || dVar.c()) {
            return new f.b(a2, a3, a4, a5);
        }
        return null;
    }

    private static f.o a(d dVar) {
        if (dVar.a("auto")) {
            return new f.o(0.0f);
        }
        return dVar.i();
    }

    private static f.ab.e r(String str) {
        str.hashCode();
        if (str.equals("none")) {
            return f.ab.e.None;
        }
        if (str.equals("non-scaling-stroke")) {
            return f.ab.e.NonScalingStroke;
        }
        return null;
    }

    private static f.ab.d s(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -933002398:
                if (str.equals("optimizeQuality")) {
                    c2 = 0;
                    break;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    c2 = 1;
                    break;
                }
                break;
            case 362741610:
                if (str.equals("optimizeSpeed")) {
                    c2 = 2;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return f.ab.d.optimizeQuality;
            case 1:
                return f.ab.d.auto;
            case 2:
                return f.ab.d.optimizeSpeed;
            default:
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x02a6, code lost:
    
        return r9;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0038. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x027d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.lynx.component.svg.a.f.t c(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.component.svg.a.i.c(java.lang.String):com.lynx.component.svg.a.f$t");
    }

    private static String a(String str, String str2) {
        if (str.equals("none") || !str.startsWith("url(")) {
            return null;
        }
        if (str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        return str.substring(4).trim();
    }
}
