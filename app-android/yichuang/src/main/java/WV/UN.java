package WV;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UN implements Comparable {
    public final int a;
    public final Drawable b;
    public final int c;
    public final CharSequence d;
    public final int e;
    public final Character f;
    public final int g;
    public final int h;
    public final CharSequence i;
    public final View.OnClickListener j;
    public final Intent k;
    public final boolean l;
    public final boolean m;

    public UN(int i, int i2, Drawable drawable, int i3, CharSequence charSequence, Character ch, int i4, int i5, CharSequence charSequence2, View.OnClickListener onClickListener, Intent intent, boolean z, boolean z2) {
        this.a = i2;
        this.b = drawable;
        this.c = i3;
        this.d = charSequence;
        this.e = i;
        this.f = ch;
        this.g = i4;
        this.h = i5;
        this.i = charSequence2;
        this.j = onClickListener;
        this.k = intent;
        this.l = z;
        this.m = z2;
    }

    public final Drawable a(Context context) {
        Drawable b;
        int i = this.a;
        if (i != 0) {
            try {
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{i});
                int resourceId = obtainStyledAttributes.getResourceId(0, 0);
                if (resourceId == 0) {
                    b = null;
                } else {
                    b = AbstractC0810c3.b(context, resourceId);
                }
                obtainStyledAttributes.recycle();
                return b;
            } catch (Resources.NotFoundException unused) {
                return null;
            }
        }
        return this.b;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.g - ((UN) obj).g;
    }
}
