package WV;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Z2 {
    public final ImageView a;
    public int b = 0;

    public Z2(ImageView imageView) {
        this.a = imageView;
    }

    public final void a() {
        Drawable drawable = this.a.getDrawable();
        if (drawable != null) {
            AbstractC1880sk.a(drawable);
        }
    }

    public final void b(int i) {
        int resourceId;
        ImageView imageView = this.a;
        Context context = imageView.getContext();
        int[] iArr = AbstractC0892dK.l;
        C1610oV d = C1610oV.d(context, null, iArr, i);
        Context context2 = imageView.getContext();
        ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
        imageView.saveAttributeDataForStyleable(context2, iArr, null, d.b, i, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = d.b;
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = AbstractC0810c3.b(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC1880sk.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(d.a(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(AbstractC1880sk.b(typedArray.getInt(3, -1), null));
            }
            d.e();
        } catch (Throwable th) {
            d.e();
            throw th;
        }
    }
}
