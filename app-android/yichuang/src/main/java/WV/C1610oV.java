package WV;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oV, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1610oV {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public C1610oV(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static C1610oV d(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new C1610oV(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public final ColorStateList a(int i) {
        int resourceId;
        ColorStateList a;
        TypedArray typedArray = this.b;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (a = AbstractC0810c3.a(this.a, resourceId)) != null) {
            return a;
        }
        return typedArray.getColorStateList(i);
    }

    public final Drawable b(int i) {
        int resourceId;
        TypedArray typedArray = this.b;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return AbstractC0810c3.b(this.a, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    public final Typeface c(int i, int i2, C0875d3 c0875d3) {
        C0875d3 c0875d32;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId != 0) {
            if (this.c == null) {
                this.c = new TypedValue();
            }
            TypedValue typedValue = this.c;
            ThreadLocal threadLocal = AbstractC2047vL.a;
            Context context = this.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        c0875d3.a();
                        return null;
                    }
                    Typeface typeface = (Typeface) AbstractC2186xW.b.a(AbstractC2186xW.d(resources, resourceId, charSequence2, typedValue.assetCookie, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new RunnableC1919tL(c0875d3, typeface));
                        return typeface;
                    }
                    try {
                        try {
                            if (charSequence2.toLowerCase().endsWith(".xml")) {
                                InterfaceC0377Oo a = AbstractC0481So.a(resources.getXml(resourceId), resources);
                                if (a == null) {
                                    try {
                                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                                        c0875d3.a();
                                        return null;
                                    } catch (IOException e) {
                                        iOException = e;
                                        c0875d32 = c0875d3;
                                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                        c0875d32.a();
                                        return null;
                                    } catch (XmlPullParserException e2) {
                                        xmlPullParserException = e2;
                                        c0875d32 = c0875d3;
                                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                        c0875d32.a();
                                        return null;
                                    }
                                }
                                return AbstractC2186xW.b(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, c0875d3);
                            }
                            Typeface c = AbstractC2186xW.c(resources, resourceId, charSequence2, typedValue.assetCookie, i2);
                            if (c != null) {
                                new Handler(Looper.getMainLooper()).post(new RunnableC1919tL(c0875d3, c));
                            } else {
                                c0875d3.a();
                            }
                            return c;
                        } catch (IOException e3) {
                            e = e3;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            c0875d32.a();
                            return null;
                        } catch (XmlPullParserException e4) {
                            e = e4;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            c0875d32.a();
                            return null;
                        }
                    } catch (IOException e5) {
                        e = e5;
                        c0875d32 = c0875d3;
                    } catch (XmlPullParserException e6) {
                        e = e6;
                        c0875d32 = c0875d3;
                    }
                } else {
                    throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(resourceId) + "\" (" + Integer.toHexString(resourceId) + ") is not a Font: " + typedValue);
                }
            }
        }
        return null;
    }

    public final void e() {
        this.b.recycle();
    }
}
