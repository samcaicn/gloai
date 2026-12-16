package com.lynx.tasm.behavior.shadow.text;

import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: TextRenderer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class v {
    private static final BoringLayout.Metrics c = new BoringLayout.Metrics();
    final x a;
    boolean b;
    private Layout d;
    private Typeface e;
    private float f;
    private int g;
    private int h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(com.lynx.tasm.behavior.j jVar, x xVar) throws b {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = -1.0f;
        this.g = -1;
        this.h = -1;
        this.a = xVar;
        b(jVar2);
        if (xVar.g && !xVar.h) {
            d(jVar2);
        }
        g();
    }

    public Layout a() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TextRenderer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private CharSequence a;
        private boolean b;
        private float c;
        private int d;
        private int e;
        private TextPaint f;
        private final boolean g = false;

        a() {
        }

        static /* synthetic */ CharSequence a(a aVar, CharSequence charSequence) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            aVar.a = charSequence2;
            return charSequence2;
        }
    }

    private a a(com.lynx.tasm.behavior.j jVar) throws b {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar = new a();
        aVar.f = c(jVar2);
        aVar.b = e();
        aVar.d = f();
        a.a(aVar, a(aVar.d, false));
        aVar.c = a(aVar.a, aVar.f);
        aVar.e = aVar.b ? 1 : this.a.a().a;
        return aVar;
    }

    private CharSequence a(int i, boolean z) {
        CharSequence b2 = this.a.b();
        int i2 = this.a.a().b;
        int length = b2.length();
        if (i2 == -1 || i2 >= length) {
            return b2;
        }
        if (!z) {
            i = 0;
        }
        return a(i2, i);
    }

    public CharSequence a(int i, int i2) {
        j[] jVarArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.a.a.subSequence(0, i));
        if (i2 != -1) {
            if (this.a.a().j() == TextDirectionHeuristics.LTR) {
                spannableStringBuilder.append((CharSequence) "\u200e");
            } else if (this.a.a().j() == TextDirectionHeuristics.RTL) {
                spannableStringBuilder.append((CharSequence) "\u200f");
            }
        }
        spannableStringBuilder.append((CharSequence) "…");
        if (this.a.g && (jVarArr = (j[]) spannableStringBuilder.getSpans(0, 1, j.class)) != null && jVarArr.length != 0) {
            spannableStringBuilder.setSpan(new j(jVarArr[0].a()), i, spannableStringBuilder.length(), 17);
        }
        return spannableStringBuilder;
    }

    private float a(CharSequence charSequence, TextPaint textPaint) {
        float ceil = (float) Math.ceil(Layout.getDesiredWidth((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), textPaint));
        return (this.a.b == com.lynx.tasm.behavior.shadow.i.EXACTLY || (this.a.b == com.lynx.tasm.behavior.shadow.i.AT_MOST && ceil > this.a.d)) ? this.a.d : ceil;
    }

    private boolean e() {
        return this.a.a().i == 1 || this.a.a().a == 1;
    }

    private int f() {
        boolean z = this.a.a().j == 1;
        int i = this.a.a().i == 1 ? 1 : this.a.a().a;
        if (z) {
            return i != -1 ? 0 : 1;
        }
        return -1;
    }

    private void a(a aVar, com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Layout.Alignment d = this.a.a().d();
        if (Build.VERSION.SDK_INT >= 23) {
            StaticLayout.Builder a2 = a(aVar.a, d, aVar.f, aVar.c);
            if (aVar.d == 0) {
                a2.setEllipsize(TextUtils.TruncateAt.END).setEllipsizedWidth((int) Math.floor(aVar.c)).setMaxLines(aVar.e);
            }
            if (aVar.e > 0) {
                a2.setMaxLines(aVar.e);
            }
            if (aVar.b) {
                a2.setMaxLines(1);
                if (aVar.d == -1) {
                    a2.setEllipsizedWidth(jVar2.c().widthPixels * 2).setEllipsize(TextUtils.TruncateAt.END);
                }
            }
            StaticLayout build = a2.build();
            this.d = build;
            if (build.getLineWidth(build.getLineCount() - 1) <= aVar.c || aVar.d != 0) {
                return;
            }
            StaticLayout.Builder a3 = a(aVar.a, d, aVar.f, aVar.c);
            a3.setMaxLines(aVar.e);
            a3.setEllipsize(TextUtils.TruncateAt.END);
            double floor = Math.floor(aVar.c) * 2.0d;
            Layout layout = this.d;
            a3.setEllipsizedWidth((int) (floor - layout.getLineWidth(layout.getLineCount() - 1)));
            this.d = a3.build();
            return;
        }
        this.d = q.a(aVar.a, 0, aVar.a.length(), aVar.f, (int) Math.floor(aVar.c), d, 1.0f, this.a.a().m, this.a.a().r, aVar.d == 0 ? TextUtils.TruncateAt.END : null, aVar.e, this.a.a().j());
    }

    private void b(a aVar, com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((aVar.d == -1 || this.a.a().j() == TextDirectionHeuristics.FIRSTSTRONG_LTR) && !this.a.g) {
            return;
        }
        int lineCount = this.d.getLineCount() - 1;
        if (this.d.getEllipsisCount(lineCount) > 0) {
            a.a(aVar, a(this.d.getLineStart(lineCount) + this.d.getEllipsisStart(lineCount), aVar.d));
            aVar.d = -1;
            a(aVar, jVar2);
        }
    }

    private void c(a aVar, com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a.h) {
            d(aVar, jVar2);
        } else {
            e(aVar, jVar2);
        }
    }

    private void d(a aVar, com.lynx.tasm.behavior.j jVar) {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar.d == -1 || this.a.c == com.lynx.tasm.behavior.shadow.i.UNDEFINED || this.d.getHeight() <= this.a.e || aVar.b) {
            return;
        }
        int lineCount = this.d.getLineCount() - 1;
        while (lineCount > 0 && this.d.getLineBottom(lineCount) > this.a.e) {
            lineCount--;
        }
        aVar.e = lineCount + 1;
        aVar.d = 0;
        a(aVar, jVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void e(com.lynx.tasm.behavior.shadow.text.v.a r19, com.lynx.tasm.behavior.j r20) {
        /*
            Method dump skipped, instructions count: 563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.shadow.text.v.e(com.lynx.tasm.behavior.shadow.text.v$a, com.lynx.tasm.behavior.j):void");
    }

    private void b(com.lynx.tasm.behavior.j jVar) throws b {
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c(jVar2);
        if (this.a.a.a == null) {
            throw new RuntimeException("prepareSpan() should be called!");
        }
        a a2 = a(jVar2);
        a(a2);
        a(a2, jVar2);
        c(a2, jVar2);
        b(a2, jVar2);
    }

    private StaticLayout.Builder a(CharSequence charSequence, Layout.Alignment alignment, TextPaint textPaint, float f) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence2, 0, charSequence2.length(), textPaint, (int) Math.floor(f));
        obtain.setAlignment(alignment);
        obtain.setLineSpacing(this.a.a().m, 1.0f);
        obtain.setIncludePad(this.a.a().r);
        obtain.setTextDirection(this.a.a().j());
        obtain.setBreakStrategy(this.a.f);
        if (Build.VERSION.SDK_INT >= 28) {
            obtain.setUseLineSpacingFromFallbacks(true);
        }
        return obtain;
    }

    public int b() {
        return this.d.getWidth();
    }

    public int c() {
        int c2 = this.a.a().c();
        if (c2 == -1 || c2 > this.d.getLineCount()) {
            return this.d.getHeight();
        }
        return this.d.getLineBottom(c2 - 1);
    }

    private TextPaint c(com.lynx.tasm.behavior.j jVar) throws b {
        this.e = s.b((com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.a.a(), null);
        return s.a(this.a.a(), this.e);
    }

    /* compiled from: TextRenderer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class b extends Exception {
        private String a;

        public b(String str) {
            this.a = str;
        }
    }

    private void d(com.lynx.tasm.behavior.j jVar) throws b {
        j[] jVarArr;
        com.lynx.tasm.behavior.j jVar2 = (com.lynx.tasm.behavior.j) ZeusTransformUtils.wrapperContextForParams(jVar, com.lynx.tasm.behavior.j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Layout layout = this.d;
        if (layout.getEllipsisCount(layout.getLineCount() - 1) != 0 && ZeusTransformUtils.instanceOf(this.a.b(), SpannableStringBuilder.class)) {
            int lineCount = this.d.getLineCount() - 1;
            int lineStart = this.d.getLineStart(lineCount) + this.d.getEllipsisStart(lineCount);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.a.b());
            j[] jVarArr2 = (j[]) spannableStringBuilder.getSpans(0, 1, j.class);
            if (jVarArr2 == null || jVarArr2.length == 0 || (jVarArr = (j[]) spannableStringBuilder.getSpans(lineStart, lineStart + 1, j.class)) == null || jVarArr.length == 0) {
                return;
            }
            j jVar3 = jVarArr[jVarArr.length - 1];
            int spanStart = spannableStringBuilder.getSpanStart(jVar3);
            int spanEnd = spannableStringBuilder.getSpanEnd(jVar3);
            spannableStringBuilder.removeSpan(jVar3);
            if (spanStart < lineStart) {
                spannableStringBuilder.setSpan(jVar3, spanStart, lineStart, 33);
            }
            spannableStringBuilder.setSpan(new j(jVarArr2[0].a()), lineStart, spanEnd, 34);
            this.a.a(spannableStringBuilder);
            this.d = null;
            b(jVar2);
        }
    }

    private void g() {
        if (this.d.getWidth() == 0 || this.d.getHeight() == 0) {
            return;
        }
        Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(this.d.getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (m mVar : (m[]) spanned.getSpans(0, spanned.length(), m.class)) {
            int spanStart = spanned.getSpanStart(mVar);
            int spanEnd = spanned.getSpanEnd(mVar);
            if (spanStart == 0 && spanEnd == spanned.length()) {
                mVar.a(new Rect(0, 0, this.d.getWidth(), this.d.getHeight()));
            } else {
                int lineForOffset = this.d.getLineForOffset(spanStart);
                int lineForOffset2 = this.d.getLineForOffset(spanEnd);
                Rect rect = new Rect();
                for (int i = lineForOffset; i <= lineForOffset2; i++) {
                    Rect rect2 = new Rect();
                    this.d.getLineBounds(i, rect2);
                    if (i == lineForOffset) {
                        rect2.left = Math.max(rect2.left, (int) this.d.getPrimaryHorizontal(spanStart));
                    }
                    if (i == lineForOffset2) {
                        rect2.right = Math.min(rect2.right, (int) this.d.getPrimaryHorizontal(spanEnd));
                    }
                    if (rect2.right != 0) {
                        rect.union(rect2);
                    }
                }
                mVar.a(rect);
            }
        }
    }

    public boolean d() {
        if (this.a.a.b.q) {
            return false;
        }
        Spanned spanned = (Spanned) ZeusTransformUtils.preCheckCast(this.d.getText(), Spanned.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        h[] hVarArr = (h[]) spanned.getSpans(0, spanned.length(), h.class);
        return hVarArr == null || hVarArr.length <= 0;
    }

    private void a(a aVar) {
        if (this.a.a().i != 1) {
            return;
        }
        String charSequence = aVar.a.toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(aVar.a);
        int indexOf = charSequence.indexOf(10);
        if (indexOf > 0) {
            spannableStringBuilder.delete(indexOf, spannableStringBuilder.length());
        }
        a.a(aVar, spannableStringBuilder);
    }
}
