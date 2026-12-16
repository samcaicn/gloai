package com.facebook.fbui.textlayoutbuilder;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.text.TextDirectionHeuristicCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: StaticLayoutHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class b {
    private static StaticLayout a(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, Layout.Alignment alignment, float f, float f2, boolean z, TextUtils.TruncateAt truncateAt, int i4, int i5, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            return com.facebook.fbui.textlayoutbuilder.a.a.a(charSequence2, i, i2, textPaint, i3, alignment, f, f2, z, truncateAt, i4, i5, (TextDirectionHeuristicCompat) ZeusTransformUtils.wrapperContextForParams(textDirectionHeuristicCompat, TextDirectionHeuristicCompat.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        } catch (LinkageError unused) {
            return a(charSequence2, i, i2, textPaint, i3, alignment, f, f2, z, truncateAt, i4);
        }
    }

    private static StaticLayout a(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, Layout.Alignment alignment, float f, float f2, boolean z, TextUtils.TruncateAt truncateAt, int i4) {
        return new StaticLayout((CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i, i2, textPaint, i3, alignment, f, f2, z, truncateAt, i4);
    }

    public static StaticLayout a(CharSequence charSequence, int i, int i2, TextPaint textPaint, int i3, Layout.Alignment alignment, float f, float f2, boolean z, TextUtils.TruncateAt truncateAt, int i4, int i5, TextDirectionHeuristicCompat textDirectionHeuristicCompat, int i6, int i7, int i8, int[] iArr, int[] iArr2) {
        int lineStart;
        int i9;
        int i10 = i;
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        TextDirectionHeuristicCompat textDirectionHeuristicCompat2 = (TextDirectionHeuristicCompat) ZeusTransformUtils.wrapperContextForParams(textDirectionHeuristicCompat, TextDirectionHeuristicCompat.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (Build.VERSION.SDK_INT >= 23) {
            StaticLayout.Builder indents = StaticLayout.Builder.obtain(charSequence2, i10, i2, textPaint, i3).setAlignment(alignment).setLineSpacing(f2, f).setIncludePad(z).setEllipsize(truncateAt).setEllipsizedWidth(i4).setMaxLines(i5).setTextDirection(com.facebook.fbui.textlayoutbuilder.a.a.a(textDirectionHeuristicCompat2)).setBreakStrategy(i6).setHyphenationFrequency(i7).setIndents(iArr, iArr2);
            if (Build.VERSION.SDK_INT >= 26) {
                indents.setJustificationMode(i8);
            }
            return indents.build();
        }
        StaticLayout a = a(charSequence2, i, i2, textPaint, i3, alignment, f, f2, z, truncateAt, i4, i5, textDirectionHeuristicCompat2);
        if (i5 > 0) {
            StaticLayout staticLayout = a;
            int i11 = i2;
            while (staticLayout.getLineCount() > i5 && (lineStart = staticLayout.getLineStart(i5)) < i11) {
                int i12 = lineStart;
                while (i12 > i10 && Character.isSpace(charSequence2.charAt(i12 - 1))) {
                    i12--;
                }
                int i13 = i12;
                StaticLayout a2 = a(charSequence2, i, i12, textPaint, i3, alignment, f, f2, z, truncateAt, i4, i5, textDirectionHeuristicCompat2);
                if (a2.getLineCount() < i5 || a2.getEllipsisCount(i5 - 1) != 0) {
                    i9 = i13;
                    i10 = i;
                } else {
                    StringBuilder sb = new StringBuilder();
                    i10 = i;
                    sb.append((Object) charSequence2.subSequence(i10, i13));
                    sb.append(" …");
                    String sb2 = sb.toString();
                    i9 = i13;
                    a2 = a(sb2, 0, sb2.length(), textPaint, i3, alignment, f, f2, z, truncateAt, i4, i5, textDirectionHeuristicCompat2);
                }
                staticLayout = a2;
                i11 = i9;
            }
            a = staticLayout;
        }
        do {
        } while (!a(a));
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0038, code lost:
    
        r5 = (r7 * r3) + r2;
        a(r1, r5, r5 + r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        r1 = android.text.StaticLayout.class.getDeclaredField("mLines");
        r1.setAccessible(true);
        r2 = android.text.StaticLayout.class.getDeclaredField("mColumns");
        r2.setAccessible(true);
        r1 = (int[]) r1.get(r7);
        r7 = r2.getInt(r7);
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0036, code lost:
    
        if (r2 >= r7) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.text.StaticLayout r7) {
        /*
            r0 = 0
            int r1 = r7.getLineStart(r0)
            int r2 = r7.getLineCount()
            r3 = 0
        La:
            r4 = 1
            if (r3 >= r2) goto L48
            int r5 = r7.getLineEnd(r3)
            if (r5 >= r1) goto L44
            java.lang.Class<android.text.StaticLayout> r1 = android.text.StaticLayout.class
            java.lang.String r2 = "mLines"
            java.lang.reflect.Field r1 = r1.getDeclaredField(r2)     // Catch: java.lang.Exception -> L48
            r1.setAccessible(r4)     // Catch: java.lang.Exception -> L48
            java.lang.Class<android.text.StaticLayout> r2 = android.text.StaticLayout.class
            java.lang.String r5 = "mColumns"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r5)     // Catch: java.lang.Exception -> L48
            r2.setAccessible(r4)     // Catch: java.lang.Exception -> L48
            java.lang.Object r1 = r1.get(r7)     // Catch: java.lang.Exception -> L48
            int[] r1 = (int[]) r1     // Catch: java.lang.Exception -> L48
            int[] r1 = (int[]) r1     // Catch: java.lang.Exception -> L48
            int r7 = r2.getInt(r7)     // Catch: java.lang.Exception -> L48
            r2 = 0
        L36:
            if (r2 >= r7) goto L43
            int r5 = r7 * r3
            int r5 = r5 + r2
            int r6 = r5 + r7
            a(r1, r5, r6)     // Catch: java.lang.Exception -> L48
            int r2 = r2 + 1
            goto L36
        L43:
            return r0
        L44:
            int r3 = r3 + 1
            r1 = r5
            goto La
        L48:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.fbui.textlayoutbuilder.b.a(android.text.StaticLayout):boolean");
    }

    private static void a(int[] iArr, int i, int i2) {
        int i3 = iArr[i];
        iArr[i] = iArr[i2];
        iArr[i2] = i3;
    }
}
