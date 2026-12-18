package com.lynx.tasm.behavior.shadow.text;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.NativeLayoutNodeRef;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.text.Bidi;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class BaseTextShadowNode extends ShadowNode {
    private boolean g = false;
    private boolean h = false;
    private float i = 1.0E21f;
    private boolean j = false;
    private boolean k = false;
    protected int b = 0;
    private r a = new r();

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void a(com.lynx.tasm.behavior.j jVar) {
        super.a((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.j = ((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).u();
        this.a.a(((com.lynx.tasm.behavior.j) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).w());
    }

    public r v() {
        return this.a;
    }

    public boolean w() {
        return this.j;
    }

    @LynxProp(defaultInt = 0, name = "white-space")
    public void setWhiteSpace(int i) {
        this.a.i = i;
        g();
    }

    @LynxProp(name = "include-font-padding")
    public void setIncludeFontPadding(boolean z) {
        this.a.a(z);
        g();
    }

    @LynxProp(defaultInt = 0, name = "text-overflow")
    public void setTextOverflow(int i) {
        this.a.j = i;
        g();
    }

    @LynxProp(defaultInt = 0, name = "font-weight")
    public void setFontWeight(int i) {
        int i2 = 0;
        switch (i) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                i2 = 1;
                break;
        }
        if (i != this.a.g) {
            this.a.g = i;
            this.a.h = i2;
            g();
        }
    }

    @LynxProp(defaultInt = 0, name = "font-style")
    public void setFontStyle(int i) {
        if (i == 0 && this.a.h != 0) {
            this.a.h = 0;
            g();
        }
        if ((i == 1 || i == 2) && this.a.h != 2) {
            this.a.h = 2;
            g();
        }
    }

    @LynxProp(name = "font-family")
    public void setFontFamily(String str) {
        if (str == null && !TextUtils.isEmpty(this.a.s)) {
            this.a.s = null;
            g();
        } else {
            if (str == null || str.equals(this.a.s)) {
                return;
            }
            this.a.s = str;
            g();
        }
    }

    @LynxProp(name = "use-web-line-height")
    public void setUseWebLineHeight(boolean z) {
        if (this.h != z) {
            this.h = z;
            float f = this.i;
            if (f != 1.0E21f) {
                setLineHeight(f);
            }
        }
    }

    @LynxProp(name = "custom-baseline-shift")
    public void setBaselineShift(String str) {
        try {
            try {
                if (str.contains("px")) {
                    float parseFloat = Float.parseFloat(str.substring(0, str.indexOf("px")).trim());
                    this.a.p = com.lynx.tasm.utils.h.a(parseFloat);
                    this.a.f = 3;
                } else if (str.contains("%")) {
                    String trim = str.substring(0, str.indexOf("%")).trim();
                    this.a.p = Float.parseFloat(trim) * 0.01f * this.a.n;
                    this.a.f = 3;
                } else {
                    float parseFloat2 = Float.parseFloat(str.trim());
                    r rVar = this.a;
                    rVar.p = parseFloat2 * rVar.n;
                    this.a.f = 3;
                }
            } catch (Exception e) {
                LLog.e("BaseTextShadowNode", e.toString());
                this.a.p = 0.0f;
                this.a.f = -1;
            }
        } finally {
            g();
        }
    }

    public void a(float f) {
        this.i = f;
        if (this.h && f != 1.0E21f && !w()) {
            f = com.lynx.tasm.utils.h.a((int) com.lynx.tasm.utils.h.c(f));
        } else if (this.g) {
            f = com.lynx.tasm.utils.h.b(com.lynx.tasm.utils.h.c(f)) * ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConfiguration().fontScale;
        }
        if (this.a.k != f) {
            this.a.k = f;
            g();
        }
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "line-height")
    public void setLineHeight(float f) {
        if (w()) {
            return;
        }
        a(f);
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "font-size")
    public void setFontSize(float f) {
        if (f != 1.0E21f) {
            f = Math.round(f);
        }
        if (this.g) {
            f = com.lynx.tasm.utils.h.b(com.lynx.tasm.utils.h.c(f)) * ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getConfiguration().fontScale;
        }
        float f2 = (int) f;
        if (this.a.n != f2) {
            this.a.n = f2;
        }
        g();
    }

    @LynxProp(name = "enable-font-scaling")
    public void setEnableFontScaling(String str) {
        a(Boolean.parseBoolean(str));
    }

    @LynxProp(name = "color")
    public void setColor(com.lynx.react.bridge.a aVar) {
        com.lynx.react.bridge.a aVar2 = (com.lynx.react.bridge.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.react.bridge.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2.getType() == ReadableType.Array) {
            a(aVar2.g());
        } else if (aVar2.getType() == ReadableType.Int) {
            this.a.c = Integer.valueOf(aVar2.d());
            this.a.v = null;
        } else if (aVar2.getType() == ReadableType.Long) {
            this.a.c = Integer.valueOf((int) aVar2.e());
            this.a.v = null;
        } else {
            this.a.c = null;
            this.a.v = null;
        }
        g();
    }

    private void a(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2.size() < 2 || readableArray2.getType(1) != ReadableType.Array) {
            this.a.v = null;
            return;
        }
        int i = readableArray2.getInt(0);
        if (i == 2) {
            this.a.v = new com.lynx.tasm.behavior.ui.a_.e(readableArray2.getArray(1));
            if (this.k) {
                this.a.v.a(true);
                return;
            }
            return;
        }
        if (i == 3) {
            this.a.v = new com.lynx.tasm.behavior.ui.a_.h(readableArray2.getArray(1));
        } else {
            this.a.v = null;
        }
    }

    @LynxProp(defaultFloat = 1.0E21f, name = "letter-spacing")
    public void setLetterSpacing(float f) {
        this.a.l = f;
        g();
    }

    @LynxProp(defaultFloat = 0.0f, name = "line-spacing")
    public void setLineSpacing(float f) {
        if (w()) {
            this.a.m = f;
        } else {
            this.a.m = com.lynx.tasm.utils.h.c(f);
        }
        g();
    }

    @LynxProp(name = "text-shadow")
    public void setTextShadow(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.t = null;
        if (readableArray2 == null) {
            return;
        }
        List<com.lynx.tasm.behavior.ui.e> a2 = com.lynx.tasm.behavior.ui.e.a(readableArray2);
        if (a2.size() == 0) {
            return;
        }
        this.a.t = (com.lynx.tasm.behavior.ui.e) ZeusTransformUtils.preCheckCast(a2.get(0), com.lynx.tasm.behavior.ui.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @LynxProp(defaultInt = 0, name = "text-decoration")
    public void setTextDecoration(int i) {
        this.a.u = i;
        g();
    }

    @LynxProp(defaultInt = 3, name = "text-align")
    public void setTextAlign(int i) {
        this.a.d = i;
        g();
    }

    @LynxProp(defaultInt = 0, name = "direction")
    public void setDirection(int i) {
        this.a.e = i;
        g();
    }

    @LynxProp(name = "text-vertical-align")
    public void setTextVerticalAlign(String str) {
        if ("top".equals(str)) {
            this.a.f = 0;
        } else if ("center".equals(str)) {
            this.a.f = 1;
        } else if ("bottom".equals(str)) {
            this.a.f = 2;
        }
        g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r2.a.a < 0) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        return;
     */
    @com.lynx.tasm.behavior.LynxProp(name = "text-maxline")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setTextMaxLine(java.lang.String r3) {
        /*
            r2 = this;
            r0 = -1
            com.lynx.tasm.behavior.shadow.text.r r1 = r2.a     // Catch: java.lang.Throwable -> L14
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L14
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> L14
            r1.a = r3     // Catch: java.lang.Throwable -> L14
            com.lynx.tasm.behavior.shadow.text.r r3 = r2.a
            int r3 = r3.a
            if (r3 >= 0) goto L22
            goto L1e
        L14:
            com.lynx.tasm.behavior.shadow.text.r r3 = r2.a     // Catch: java.lang.Throwable -> L26
            r3.a = r0     // Catch: java.lang.Throwable -> L26
            com.lynx.tasm.behavior.shadow.text.r r3 = r2.a
            int r3 = r3.a
            if (r3 >= 0) goto L22
        L1e:
            com.lynx.tasm.behavior.shadow.text.r r3 = r2.a
            r3.a = r0
        L22:
            r2.g()
            return
        L26:
            r3 = move-exception
            com.lynx.tasm.behavior.shadow.text.r r1 = r2.a
            int r1 = r1.a
            if (r1 >= 0) goto L31
            com.lynx.tasm.behavior.shadow.text.r r1 = r2.a
            r1.a = r0
        L31:
            r2.g()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode.setTextMaxLine(java.lang.String):void");
    }

    @LynxProp(name = "text-maxlength")
    public void setTextMaxLength(String str) {
        try {
            try {
                this.a.b = Integer.valueOf(str).intValue();
                g();
                if (this.a.b >= 0) {
                }
            } finally {
                if (this.a.b < 0) {
                    this.a.b = -1;
                }
            }
        } catch (Throwable unused) {
            this.a.b = -1;
        }
    }

    @LynxProp(name = "word-break")
    public void setWordBreakStrategy(int i) {
        if (i == 1) {
            this.b = 1;
        } else if (i == 0) {
            this.b = 2;
        } else {
            this.b = 0;
        }
        g();
    }

    public int x() {
        return this.a.a();
    }

    public void a(SpannableStringBuilder spannableStringBuilder, List<b> list) {
        List<b> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int length = spannableStringBuilder.length();
        int n = n();
        for (int i = 0; i < n; i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, RawTextShadowNode.class)) {
                if (((RawTextShadowNode) ZeusTransformUtils.preCheckCast(b2, RawTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a() != null) {
                    a(spannableStringBuilder, (RawTextShadowNode) ZeusTransformUtils.preCheckCast(b2, RawTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
            } else if (ZeusTransformUtils.instanceOf(b2, AbsInlineImageShadowNode.class)) {
                spannableStringBuilder.append("I");
                ((AbsInlineImageShadowNode) ZeusTransformUtils.preCheckCast(b2, AbsInlineImageShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), list2);
                this.a.q = true;
            } else if (ZeusTransformUtils.instanceOf(b2, NativeLayoutNodeRef.class)) {
                spannableStringBuilder.append("B");
                ((NativeLayoutNodeRef) ZeusTransformUtils.preCheckCast(b2, NativeLayoutNodeRef.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder.length() - 1, spannableStringBuilder.length(), list2);
            } else if (ZeusTransformUtils.instanceOf(b2, BaseTextShadowNode.class)) {
                ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(b2, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder, list2);
                r rVar = this.a;
                rVar.q = ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(b2, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.q | rVar.q;
            } else {
                throw new RuntimeException("Unexpected view type nested under text node: " + b2.getClass());
            }
        }
        int length2 = spannableStringBuilder.length();
        if (length2 > length) {
            b(length, length2, list2);
        }
    }

    public void a(SpannableStringBuilder spannableStringBuilder, com.lynx.tasm.behavior.shadow.k kVar, com.lynx.tasm.behavior.shadow.g gVar) {
        for (int i = 0; i < n(); i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, NativeLayoutNodeRef.class)) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) ZeusTransformUtils.preCheckCast(b2, NativeLayoutNodeRef.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.lynx.tasm.behavior.shadow.l a2 = nativeLayoutNodeRef.a(gVar, kVar);
                for (o oVar : (o[]) spannableStringBuilder.getSpans(nativeLayoutNodeRef.a, nativeLayoutNodeRef.b, o.class)) {
                    oVar.a((int) Math.ceil(a2.a()), (int) Math.ceil(a2.b()));
                }
            } else if (ZeusTransformUtils.instanceOf(b2, BaseTextShadowNode.class)) {
                ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(b2, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(spannableStringBuilder, kVar, gVar);
            }
        }
    }

    public void a(Layout layout, SpannableStringBuilder spannableStringBuilder, com.lynx.tasm.behavior.shadow.b bVar, com.lynx.tasm.behavior.shadow.a aVar) {
        for (int i = 0; i < n(); i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, NativeLayoutNodeRef.class)) {
                NativeLayoutNodeRef nativeLayoutNodeRef = (NativeLayoutNodeRef) ZeusTransformUtils.preCheckCast(b2, NativeLayoutNodeRef.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.lynx.tasm.behavior.shadow.b bVar2 = new com.lynx.tasm.behavior.shadow.b();
                int lineForOffset = layout.getLineForOffset(nativeLayoutNodeRef.a);
                bVar2.a(layout.getPrimaryHorizontal(nativeLayoutNodeRef.a));
                o[] oVarArr = (o[]) spannableStringBuilder.getSpans(nativeLayoutNodeRef.a, nativeLayoutNodeRef.b, o.class);
                if ((oVarArr.length == 1 ? oVarArr[0] : null) != null) {
                    bVar2.b(r5.a(layout.getLineTop(lineForOffset), layout.getLineBottom(lineForOffset), layout.getLineAscent(lineForOffset), layout.getLineDescent(lineForOffset)));
                }
                nativeLayoutNodeRef.a(aVar, bVar2);
            } else if (ZeusTransformUtils.instanceOf(b2, InlineTextShadowNode.class)) {
                ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(b2, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(layout, spannableStringBuilder, bVar, aVar);
            }
        }
    }

    public void a(SpannableStringBuilder spannableStringBuilder, RawTextShadowNode rawTextShadowNode) {
        if (rawTextShadowNode.c()) {
            spannableStringBuilder.append((CharSequence) com.lynx.tasm.behavior.utils.f.a(rawTextShadowNode.a()));
        } else {
            spannableStringBuilder.append((CharSequence) com.lynx.tasm.behavior.utils.f.b(rawTextShadowNode.a()));
        }
    }

    public void b(int i, int i2, List<b> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (v().c != null) {
            list2.add(new b(i, i2, new j(v().c.intValue())));
        }
        if ((this.a.u & 2) != 0) {
            list2.add(new b(i, i2, new l()));
        }
        if ((this.a.u & 1) != 0) {
            list2.add(new b(i, i2, new n()));
        }
        if (this.a.e == 0 && !this.j) {
            list2.add(new a(i, i2, this.a.d(), this.a.e, this.a.d == 3));
        }
        if (this.a.f != -1 && Build.VERSION.SDK_INT > 25) {
            list2.add(new b(i, i2, new c(i, i2, this.a.f, this.a.p)));
        }
        if (!com.lynx.tasm.behavior.shadow.m.a(this.a.k)) {
            list2.add(new b(i, i2, new e(this.a.k, w())));
        }
        if (this.a.t != null) {
            list2.add(new b(i, i2, new p(this.a.t)));
        }
        if (v().l != 1.0E21f && Build.VERSION.SDK_INT >= 21) {
            list2.add(new b(i, i2, new d(v().l)));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            list2.add(new b(i, i2, new f(v().h, v().g)));
        } else if (v().h == 1 || v().h == 2) {
            list2.add(new b(i, i2, new StyleSpan(x())));
        }
        if (v().v != null) {
            list2.add(new b(i, i2, new m(v().v)));
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b {
        protected int a;
        protected int b;
        protected Object c;

        public b(int i, int i2, Object obj) {
            this.a = i;
            this.b = i2;
            this.c = obj;
        }

        public void a(SpannableStringBuilder spannableStringBuilder) {
            int i = this.a;
            spannableStringBuilder.setSpan(this.c, i, this.b, i == 0 ? 18 : 34);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends b {
        private final Layout.Alignment d;
        private final int e;
        private final boolean f;

        public a(int i, int i2, Layout.Alignment alignment, int i3, boolean z) {
            super(i, i2, null);
            this.d = alignment;
            this.e = i3;
            this.f = z;
        }

        @Override // com.lynx.tasm.behavior.shadow.text.BaseTextShadowNode.b
        public void a(SpannableStringBuilder spannableStringBuilder) {
            int i = this.a == 0 ? 18 : 34;
            Layout.Alignment alignment = this.d;
            if (this.e == 0 && !this.f && !new Bidi(spannableStringBuilder.subSequence(this.a, this.b).toString(), -2).baseIsLeftToRight()) {
                alignment = alignment == Layout.Alignment.ALIGN_NORMAL ? Layout.Alignment.ALIGN_OPPOSITE : alignment == Layout.Alignment.ALIGN_OPPOSITE ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
            }
            spannableStringBuilder.setSpan(new k(alignment), this.a, this.b, i);
        }
    }

    private void a(boolean z) {
        this.g = z;
        setFontSize(this.a.n);
        for (int i = 0; i < n(); i++) {
            ShadowNode b2 = b(i);
            if (ZeusTransformUtils.instanceOf(b2, BaseTextShadowNode.class)) {
                ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(b2, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.g);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.shadow.ShadowNode
    public void a(ShadowNode shadowNode, int i) {
        super.a(shadowNode, i);
        if (ZeusTransformUtils.instanceOf(shadowNode, BaseTextShadowNode.class)) {
            ((BaseTextShadowNode) ZeusTransformUtils.preCheckCast(shadowNode, BaseTextShadowNode.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.g);
        }
    }

    @LynxProp(name = "bitmap-gradient")
    public void setEnableBitmapGradient(boolean z) {
        this.k = z;
        if (this.a.v != null) {
            this.a.v.a(z);
        }
    }

    @LynxProp(name = "text-indent")
    public void setTextIndent(ReadableArray readableArray) {
        ReadableArray readableArray2 = (ReadableArray) ZeusTransformUtils.wrapperContextForParams(readableArray, ReadableArray.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (readableArray2 == null || readableArray2.size() != 2) {
            this.a.o = null;
        } else {
            this.a.o = new t(readableArray2);
        }
        g();
    }
}
