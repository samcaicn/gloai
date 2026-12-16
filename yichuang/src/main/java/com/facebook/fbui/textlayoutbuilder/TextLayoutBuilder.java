package com.facebook.fbui.textlayoutbuilder;

import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import androidx.collection.LruCache;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TextLayoutBuilder {
    static final LruCache<Integer, Layout> a = new LruCache<>(100);
    private com.facebook.fbui.textlayoutbuilder.a h;
    private int c = 0;
    private int d = 2;
    private int e = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
    private int f = 2;
    final a b = new a();
    private Layout g = null;
    private boolean i = true;
    private boolean j = false;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public @interface MeasureMode {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        float b;
        float c;
        float d;
        int e;
        int f;
        int g;
        CharSequence h;
        int[] t;
        int[] u;
        TextPaint a = new TextPaint(1);
        float i = 1.0f;
        float j = 0.0f;
        boolean k = true;
        TextUtils.TruncateAt l = null;
        boolean m = false;
        int n = CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        Layout.Alignment o = Layout.Alignment.ALIGN_NORMAL;
        TextDirectionHeuristicCompat p = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
        int q = 0;
        int r = 0;
        int s = 0;
        boolean v = false;

        a() {
        }

        void a() {
            if (this.v) {
                TextPaint textPaint = new TextPaint(this.a);
                textPaint.set(this.a);
                this.a = textPaint;
                this.v = false;
            }
        }

        int b() {
            return Math.round((this.a.getFontMetricsInt(null) * this.i) + this.j);
        }

        public int hashCode() {
            int color = (((((((((((((((((((((((((((((this.a.getColor() + 31) * 31) + Float.floatToIntBits(this.a.getTextSize())) * 31) + (this.a.getTypeface() != null ? this.a.getTypeface().hashCode() : 0)) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c)) * 31) + Float.floatToIntBits(this.d)) * 31) + this.e) * 31) + this.a.linkColor) * 31) + Float.floatToIntBits(this.a.density)) * 31) + Arrays.hashCode(this.a.drawableState)) * 31) + this.f) * 31) + this.g) * 31) + Float.floatToIntBits(this.i)) * 31) + Float.floatToIntBits(this.j)) * 31) + (this.k ? 1 : 0)) * 31;
            TextUtils.TruncateAt truncateAt = this.l;
            int hashCode = (((((color + (truncateAt != null ? truncateAt.hashCode() : 0)) * 31) + (this.m ? 1 : 0)) * 31) + this.n) * 31;
            Layout.Alignment alignment = this.o;
            int hashCode2 = (hashCode + (alignment != null ? alignment.hashCode() : 0)) * 31;
            TextDirectionHeuristicCompat textDirectionHeuristicCompat = this.p;
            int hashCode3 = (((((((((hashCode2 + (textDirectionHeuristicCompat != null ? textDirectionHeuristicCompat.hashCode() : 0)) * 31) + this.q) * 31) + this.r) * 31) + Arrays.hashCode(this.t)) * 31) + Arrays.hashCode(this.u)) * 31;
            CharSequence charSequence = this.h;
            return hashCode3 + (charSequence != null ? charSequence.hashCode() : 0);
        }
    }

    public TextLayoutBuilder a(int i, int i2) {
        if (this.b.f != i || this.b.g != i2) {
            this.b.f = i;
            this.b.g = i2;
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder a(CharSequence charSequence) {
        CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence2 != this.b.h && (charSequence2 == null || this.b.h == null || !charSequence2.equals(this.b.h))) {
            this.b.h = charSequence2;
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder a(int i) {
        float f = i;
        if (this.b.a.getTextSize() != f) {
            this.b.a();
            this.b.a.setTextSize(f);
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder a(float f) {
        if (this.b.j != f) {
            this.b.j = f;
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder a(Layout.Alignment alignment) {
        if (this.b.o != alignment) {
            this.b.o = alignment;
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder a(TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat2 = (TextDirectionHeuristicCompat) ZeusTransformUtils.wrapperContextForParams(textDirectionHeuristicCompat, TextDirectionHeuristicCompat.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b.p != textDirectionHeuristicCompat2) {
            this.b.p = textDirectionHeuristicCompat2;
            this.g = null;
        }
        return this;
    }

    public TextLayoutBuilder b(int i) {
        return a(Typeface.defaultFromStyle(i));
    }

    public TextLayoutBuilder a(Typeface typeface) {
        if (this.b.a.getTypeface() != typeface) {
            this.b.a();
            this.b.a.setTypeface(typeface);
            this.g = null;
        }
        return this;
    }

    public Layout a() {
        int i;
        int ceil;
        int min;
        int max;
        Layout a2;
        com.facebook.fbui.textlayoutbuilder.a aVar;
        Layout layout;
        if (this.i && (layout = this.g) != null) {
            return layout;
        }
        BoringLayout.Metrics metrics = null;
        if (TextUtils.isEmpty(this.b.h)) {
            return null;
        }
        boolean z = false;
        if (this.i && ZeusTransformUtils.instanceOf(this.b.h, Spannable.class) && ((ClickableSpan[]) ((Spannable) ZeusTransformUtils.preCheckCast(this.b.h, Spannable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSpans(0, this.b.h.length() - 1, ClickableSpan.class)).length > 0) {
            z = true;
        }
        if (!this.i || z) {
            i = -1;
        } else {
            int hashCode = this.b.hashCode();
            Layout layout2 = (Layout) ZeusTransformUtils.preCheckCast(a.get(Integer.valueOf(hashCode)), Layout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (layout2 != null) {
                return layout2;
            }
            i = hashCode;
        }
        int i2 = this.b.m ? 1 : this.b.n;
        if (i2 == 1) {
            try {
                metrics = BoringLayout.isBoring(this.b.h, this.b.a);
            } catch (NullPointerException e) {
                if (Build.VERSION.SDK_INT >= 23) {
                    throw e;
                }
            }
        }
        BoringLayout.Metrics metrics2 = metrics;
        int i3 = this.b.g;
        if (i3 == 0) {
            ceil = (int) Math.ceil(Layout.getDesiredWidth(this.b.h, this.b.a));
        } else if (i3 == 1) {
            ceil = this.b.f;
        } else if (i3 == 2) {
            ceil = Math.min((int) Math.ceil(Layout.getDesiredWidth(this.b.h, this.b.a)), this.b.f);
        } else {
            throw new IllegalStateException("Unexpected measure mode " + this.b.g);
        }
        int b = this.b.b();
        if (this.f == 1) {
            min = Math.min(ceil, this.e * b);
        } else {
            min = Math.min(ceil, this.e);
        }
        if (this.d == 1) {
            max = Math.max(min, this.c * b);
        } else {
            max = Math.max(min, this.c);
        }
        int i4 = max;
        if (metrics2 != null) {
            a2 = BoringLayout.make(this.b.h, this.b.a, i4, this.b.o, this.b.i, this.b.j, metrics2, this.b.k, this.b.l, i4);
        } else {
            while (true) {
                try {
                    try {
                        a2 = b.a(this.b.h, 0, this.b.h.length(), this.b.a, i4, this.b.o, this.b.i, this.b.j, this.b.k, this.b.l, i4, i2, this.b.p, this.b.q, this.b.r, this.b.s, this.b.t, this.b.u);
                        break;
                    } catch (IndexOutOfBoundsException e2) {
                        e = e2;
                        if (!ZeusTransformUtils.instanceOf(this.b.h, String.class)) {
                            Log.e("TextLayoutBuilder", "Hit bug #35412, retrying with Spannables removed", e);
                            a aVar2 = this.b;
                            aVar2.h = aVar2.h.toString();
                        } else {
                            throw e;
                        }
                    }
                } catch (IndexOutOfBoundsException e3) {
                    e = e3;
                }
                Log.e("TextLayoutBuilder", "Hit bug #35412, retrying with Spannables removed", e);
                a aVar22 = this.b;
                aVar22.h = aVar22.h.toString();
            }
        }
        if (this.i && !z) {
            this.g = a2;
            a.put(Integer.valueOf(i), a2);
        }
        this.b.v = true;
        if (this.j && (aVar = this.h) != null) {
            aVar.a(a2);
        }
        return a2;
    }
}
