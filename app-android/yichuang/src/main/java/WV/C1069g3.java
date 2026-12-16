package WV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.g3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1069g3 {
    public final TextView a;
    public C1482mV b;
    public C1482mV c;
    public C1482mV d;
    public C1482mV e;
    public C1482mV f;
    public C1482mV g;
    public final C1518n3 h;
    public Typeface k;
    public boolean m;
    public int i = 0;
    public int j = -1;
    public String l = null;

    public C1069g3(TextView textView) {
        this.a = textView;
        this.h = new C1518n3(textView);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [WV.mV, java.lang.Object] */
    public static C1482mV d(Context context, V2 v2, int i) {
        ColorStateList f;
        synchronized (v2) {
            f = v2.a.f(context, i);
        }
        if (f != null) {
            ?? obj = new Object();
            obj.d = true;
            obj.a = f;
            return obj;
        }
        return null;
    }

    public final void a(Drawable drawable, C1482mV c1482mV) {
        if (drawable != null && c1482mV != null) {
            V2.c(drawable, c1482mV, this.a.getDrawableState());
        }
    }

    public final void b() {
        C1482mV c1482mV = this.b;
        TextView textView = this.a;
        if (c1482mV != null || this.c != null || this.d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f == null && this.g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f);
        a(compoundDrawablesRelative[2], this.g);
    }

    public final void c(boolean z) {
        Typeface typeface = this.k;
        TextView textView = this.a;
        if (typeface != null) {
            if (this.j == -1) {
                textView.setTypeface(typeface, this.i);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            textView.setTypeface(null);
        }
        String str = this.l;
        if (str != null) {
            AbstractC1004f3.a(textView, str);
        }
    }

    public final void e(AttributeSet attributeSet, int i) {
        V2 v2;
        boolean z;
        boolean z2;
        String str;
        float f;
        float f2;
        float f3;
        boolean z3;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        Drawable drawable5;
        Drawable drawable6;
        int i2;
        int i3;
        int i4;
        float f4;
        int i5;
        ColorStateList colorStateList;
        int resourceId;
        int i6;
        int resourceId2;
        boolean z4;
        TextView textView = this.a;
        Context context = textView.getContext();
        synchronized (V2.class) {
            try {
                if (V2.c == null) {
                    V2.b();
                }
                v2 = V2.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        int[] iArr = AbstractC0892dK.n;
        C1610oV d = C1610oV.d(context, attributeSet, iArr, i);
        TextView textView2 = this.a;
        Context context2 = textView2.getContext();
        ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
        textView2.saveAttributeDataForStyleable(context2, iArr, attributeSet, d.b, i, 0);
        TypedArray typedArray = d.b;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.b = d(context, v2, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.c = d(context, v2, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.d = d(context, v2, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.e = d(context, v2, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f = d(context, v2, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.g = d(context, v2, typedArray.getResourceId(6, 0));
        }
        d.e();
        boolean z5 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = AbstractC0892dK.Z;
        if (resourceId3 != -1) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            C1610oV c1610oV = new C1610oV(context, obtainStyledAttributes);
            if (!z5 && obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, false);
                z2 = true;
            } else {
                z = false;
                z2 = false;
            }
            g(context, c1610oV);
            if (obtainStyledAttributes.hasValue(15)) {
                str = obtainStyledAttributes.getString(15);
            } else {
                str = null;
            }
            c1610oV.e();
        } else {
            z = false;
            z2 = false;
            str = null;
        }
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        C1610oV c1610oV2 = new C1610oV(context, obtainStyledAttributes2);
        if (!z5 && obtainStyledAttributes2.hasValue(14)) {
            z = obtainStyledAttributes2.getBoolean(14, false);
            z2 = true;
        }
        boolean z6 = z;
        if (obtainStyledAttributes2.hasValue(15)) {
            str = obtainStyledAttributes2.getString(15);
        }
        if (obtainStyledAttributes2.hasValue(0) && obtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        g(context, c1610oV2);
        c1610oV2.e();
        if (!z5 && z2) {
            this.a.setAllCaps(z6);
        }
        c(false);
        if (str != null) {
            textView.setTextLocales(LocaleList.forLanguageTags(str));
        }
        int[] iArr3 = AbstractC0892dK.o;
        C1518n3 c1518n3 = this.h;
        Context context3 = c1518n3.h;
        TypedArray obtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr3, i, 0);
        TextView textView3 = c1518n3.g;
        textView3.saveAttributeDataForStyleable(textView3.getContext(), iArr3, attributeSet, obtainStyledAttributes3, i, 0);
        if (obtainStyledAttributes3.hasValue(5)) {
            c1518n3.a = obtainStyledAttributes3.getInt(5, 0);
        }
        if (obtainStyledAttributes3.hasValue(4)) {
            f = obtainStyledAttributes3.getDimension(4, -1.0f);
        } else {
            f = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(2)) {
            f2 = obtainStyledAttributes3.getDimension(2, -1.0f);
        } else {
            f2 = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(1)) {
            f3 = obtainStyledAttributes3.getDimension(1, -1.0f);
        } else {
            f3 = -1.0f;
        }
        if (obtainStyledAttributes3.hasValue(3) && (resourceId2 = obtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray obtainTypedArray = obtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = obtainTypedArray.length();
            z3 = false;
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i7 = 0; i7 < length; i7++) {
                    iArr4[i7] = obtainTypedArray.getDimensionPixelSize(i7, -1);
                }
                int[] a = C1518n3.a(iArr4);
                c1518n3.e = a;
                if (a.length > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                c1518n3.f = z4;
                if (z4) {
                    c1518n3.a = 1;
                    c1518n3.c = a[0];
                    c1518n3.d = a[r7 - 1];
                    c1518n3.b = -1.0f;
                }
            }
            obtainTypedArray.recycle();
        } else {
            z3 = false;
        }
        obtainStyledAttributes3.recycle();
        if (c1518n3.a == 1) {
            if (!c1518n3.f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (f2 == -1.0f) {
                    i6 = 2;
                    f2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i6 = 2;
                }
                if (f3 == -1.0f) {
                    f3 = TypedValue.applyDimension(i6, 112.0f, displayMetrics);
                }
                if (f == -1.0f) {
                    f = 1.0f;
                }
                if (f2 > 0.0f) {
                    if (f3 > f2) {
                        if (f > 0.0f) {
                            c1518n3.a = 1;
                            c1518n3.c = f2;
                            c1518n3.d = f3;
                            c1518n3.b = f;
                            c1518n3.f = z3;
                        } else {
                            throw new IllegalArgumentException("The auto-size step granularity (" + f + "px) is less or equal to (0px)");
                        }
                    } else {
                        throw new IllegalArgumentException("Maximum auto-size text size (" + f3 + "px) is less or equal to minimum auto-size text size (" + f2 + "px)");
                    }
                } else {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + f2 + "px) is less or equal to (0px)");
                }
            }
            if (c1518n3.a == 1 && (!c1518n3.f || c1518n3.e.length == 0)) {
                int floor = ((int) Math.floor((c1518n3.d - c1518n3.c) / c1518n3.b)) + 1;
                int[] iArr5 = new int[floor];
                for (int i8 = 0; i8 < floor; i8++) {
                    iArr5[i8] = Math.round((i8 * c1518n3.b) + c1518n3.c);
                }
                c1518n3.e = C1518n3.a(iArr5);
            }
        }
        if (c1518n3.a != 0) {
            int[] iArr6 = c1518n3.e;
            if (iArr6.length > 0) {
                NA na = AbstractC1004f3.a;
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(Math.round(c1518n3.c), Math.round(c1518n3.d), Math.round(c1518n3.b), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr6, 0);
                }
            }
        }
        TypedArray obtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = obtainStyledAttributes4.getResourceId(8, -1);
        if (resourceId4 != -1) {
            drawable = v2.a(context, resourceId4);
        } else {
            drawable = null;
        }
        int resourceId5 = obtainStyledAttributes4.getResourceId(13, -1);
        if (resourceId5 != -1) {
            drawable2 = v2.a(context, resourceId5);
        } else {
            drawable2 = null;
        }
        int resourceId6 = obtainStyledAttributes4.getResourceId(9, -1);
        if (resourceId6 != -1) {
            drawable3 = v2.a(context, resourceId6);
        } else {
            drawable3 = null;
        }
        int resourceId7 = obtainStyledAttributes4.getResourceId(6, -1);
        if (resourceId7 != -1) {
            drawable4 = v2.a(context, resourceId7);
        } else {
            drawable4 = null;
        }
        int resourceId8 = obtainStyledAttributes4.getResourceId(10, -1);
        if (resourceId8 != -1) {
            drawable5 = v2.a(context, resourceId8);
        } else {
            drawable5 = null;
        }
        int resourceId9 = obtainStyledAttributes4.getResourceId(7, -1);
        if (resourceId9 != -1) {
            drawable6 = v2.a(context, resourceId9);
        } else {
            drawable6 = null;
        }
        if (drawable5 == null && drawable6 == null) {
            if (drawable != null || drawable2 != null || drawable3 != null || drawable4 != null) {
                Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                Drawable drawable7 = compoundDrawablesRelative[0];
                if (drawable7 == null && compoundDrawablesRelative[2] == null) {
                    Drawable[] compoundDrawables = textView.getCompoundDrawables();
                    if (drawable == null) {
                        drawable = compoundDrawables[0];
                    }
                    if (drawable2 == null) {
                        drawable2 = compoundDrawables[1];
                    }
                    if (drawable3 == null) {
                        drawable3 = compoundDrawables[2];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawables[3];
                    }
                    textView.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
                } else {
                    if (drawable2 == null) {
                        drawable2 = compoundDrawablesRelative[1];
                    }
                    if (drawable4 == null) {
                        drawable4 = compoundDrawablesRelative[3];
                    }
                    textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative[2], drawable4);
                }
            }
        } else {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative2[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative2[2];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
        }
        if (obtainStyledAttributes4.hasValue(11)) {
            if (!obtainStyledAttributes4.hasValue(11) || (resourceId = obtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = AbstractC0810c3.a(context, resourceId)) == null) {
                colorStateList = obtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            i2 = -1;
            textView.setCompoundDrawableTintMode(AbstractC1880sk.b(obtainStyledAttributes4.getInt(12, -1), null));
        } else {
            i2 = -1;
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, i2);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, i2);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue != null && peekValue.type == 5) {
                int i9 = peekValue.data;
                int i10 = i9 & 15;
                f4 = TypedValue.complexToFloat(i9);
                i4 = i10;
                i3 = -1;
            } else {
                i3 = -1;
                f4 = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
                i4 = -1;
            }
        } else {
            i3 = -1;
            i4 = -1;
            f4 = -1.0f;
        }
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i3) {
            textView.setFirstBaselineToTopHeight(dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i3) {
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i5 = fontMetricsInt.bottom;
            } else {
                i5 = fontMetricsInt.descent;
            }
            if (dimensionPixelSize2 > Math.abs(i5)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize2 - i5);
            }
        }
        if (f4 != -1.0f) {
            if (i4 == -1) {
                AbstractC2184xU.a(textView, (int) f4);
            } else if (Build.VERSION.SDK_INT >= 34) {
                AbstractC2120wU.a(textView, i4, f4);
            } else {
                AbstractC2184xU.a(textView, Math.round(TypedValue.applyDimension(i4, f4, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void f(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC0892dK.Z);
        C1610oV c1610oV = new C1610oV(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        boolean g = g(context, c1610oV);
        c1610oV.e();
        c(g);
    }

    public final boolean g(Context context, C1610oV c1610oV) {
        String string;
        boolean z;
        boolean z2;
        Typeface typeface;
        int i = this.i;
        TypedArray typedArray = c1610oV.b;
        this.i = typedArray.getInt(2, i);
        int i2 = typedArray.getInt(11, -1);
        this.j = i2;
        if (i2 != -1) {
            this.i &= 2;
        }
        if (typedArray.hasValue(13)) {
            this.l = typedArray.getString(13);
        }
        int i3 = 10;
        boolean z3 = false;
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.m = false;
                int i4 = typedArray.getInt(1, 1);
                if (i4 != 1) {
                    if (i4 != 2) {
                        if (i4 == 3) {
                            this.k = Typeface.MONOSPACE;
                            return true;
                        }
                    } else {
                        this.k = Typeface.SERIF;
                        return true;
                    }
                } else {
                    this.k = Typeface.SANS_SERIF;
                    return true;
                }
            } else {
                int i5 = this.j;
                if (i5 == -1 || (typeface = this.k) == null) {
                    return false;
                }
                if ((this.i & 2) != 0) {
                    z3 = true;
                }
                this.k = Typeface.create(typeface, i5, z3);
                return true;
            }
        } else {
            this.k = null;
            if (typedArray.hasValue(12)) {
                i3 = 12;
            }
            int i6 = this.j;
            int i7 = this.i;
            if (!context.isRestricted()) {
                try {
                    Typeface c = c1610oV.c(i3, this.i, new C0875d3(this, i6, i7, new WeakReference(this.a)));
                    if (c != null) {
                        if (this.j != -1) {
                            Typeface create = Typeface.create(c, 0);
                            int i8 = this.j;
                            if ((this.i & 2) != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            this.k = Typeface.create(create, i8, z2);
                        } else {
                            this.k = c;
                        }
                    }
                    if (this.k == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.m = z;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.k == null && (string = typedArray.getString(i3)) != null) {
                if (this.j != -1) {
                    Typeface create2 = Typeface.create(string, 0);
                    int i9 = this.j;
                    if ((this.i & 2) != 0) {
                        z3 = true;
                    }
                    this.k = Typeface.create(create2, i9, z3);
                } else {
                    this.k = Typeface.create(string, this.i);
                }
            }
        }
        return true;
    }
}
