package WV;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.a3, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C0681a3 extends ImageView {
    public final T2 a;
    public final Z2 b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0681a3(Context context, int i) {
        super(context, null, i);
        AbstractC1418lV.a(context);
        this.c = false;
        AbstractC2248yU.a(getContext(), this);
        T2 t2 = new T2(this);
        this.a = t2;
        t2.b(null, i);
        Z2 z2 = new Z2(this);
        this.b = z2;
        z2.b(i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        T2 t2 = this.a;
        if (t2 != null) {
            t2.a();
        }
        Z2 z2 = this.b;
        if (z2 != null) {
            z2.a();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (!(this.b.a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        T2 t2 = this.a;
        if (t2 != null) {
            t2.c();
        }
    }

    @Override // android.view.View
    public final void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        T2 t2 = this.a;
        if (t2 != null) {
            t2.d(i);
        }
    }

    @Override // android.widget.ImageView
    public final void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        Z2 z2 = this.b;
        if (z2 != null) {
            z2.a();
        }
    }

    @Override // android.widget.ImageView
    public final void setImageDrawable(Drawable drawable) {
        Z2 z2 = this.b;
        if (z2 != null && drawable != null && !this.c) {
            z2.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (z2 != null) {
            z2.a();
            if (!this.c) {
                ImageView imageView = z2.a;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(z2.b);
                }
            }
        }
    }

    @Override // android.widget.ImageView
    public final void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public final void setImageResource(int i) {
        Z2 z2 = this.b;
        if (z2 != null) {
            ImageView imageView = z2.a;
            if (i != 0) {
                Drawable b = AbstractC0810c3.b(imageView.getContext(), i);
                if (b != null) {
                    AbstractC1880sk.a(b);
                }
                imageView.setImageDrawable(b);
            } else {
                imageView.setImageDrawable(null);
            }
            z2.a();
        }
    }

    @Override // android.widget.ImageView
    public final void setImageURI(Uri uri) {
        super.setImageURI(uri);
        Z2 z2 = this.b;
        if (z2 != null) {
            z2.a();
        }
    }
}
