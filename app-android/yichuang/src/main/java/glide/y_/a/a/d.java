package glide.y_.a.a;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.ImageView;
import com.theartofdev.edmodo.cropper.CropOverlayView;

/* compiled from: CropImageAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends Animation implements Animation.AnimationListener {
    public final ImageView a;
    public final CropOverlayView b;
    public final float[] c = new float[8];
    public final float[] d = new float[8];
    public final RectF e = new RectF();

    /* renamed from: f, reason: collision with root package name */
    public final RectF f427f = new RectF();
    public final float[] g = new float[9];
    public final float[] h = new float[9];
    public final RectF i = new RectF();
    public final float[] j = new float[8];
    public final float[] k = new float[9];

    public d(ImageView imageView, CropOverlayView cropOverlayView) {
        this.a = imageView;
        this.b = cropOverlayView;
        setDuration(300L);
        setFillAfter(true);
        setInterpolator(new AccelerateDecelerateInterpolator());
        setAnimationListener(this);
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f2, Transformation transformation) {
        float[] fArr;
        RectF rectF = this.i;
        RectF rectF2 = this.e;
        float f3 = rectF2.left;
        RectF rectF3 = this.f427f;
        rectF.left = f3 + ((rectF3.left - f3) * f2);
        float f4 = rectF2.top;
        rectF.top = f4 + ((rectF3.top - f4) * f2);
        float f5 = rectF2.right;
        rectF.right = f5 + ((rectF3.right - f5) * f2);
        float f6 = rectF2.bottom;
        rectF.bottom = f6 + ((rectF3.bottom - f6) * f2);
        this.b.setCropWindowRect(rectF);
        int i = 0;
        int i2 = 0;
        while (true) {
            fArr = this.j;
            if (i2 >= fArr.length) {
                break;
            }
            float[] fArr2 = this.c;
            fArr[i2] = fArr2[i2] + ((this.d[i2] - fArr2[i2]) * f2);
            i2++;
        }
        this.b.setBounds(fArr, this.a.getWidth(), this.a.getHeight());
        while (true) {
            float[] fArr3 = this.k;
            if (i < fArr3.length) {
                float[] fArr4 = this.g;
                fArr3[i] = fArr4[i] + ((this.h[i] - fArr4[i]) * f2);
                i++;
            } else {
                Matrix imageMatrix = this.a.getImageMatrix();
                imageMatrix.setValues(this.k);
                this.a.setImageMatrix(imageMatrix);
                this.a.invalidate();
                this.b.invalidate();
                return;
            }
        }
    }

    public void b(float[] fArr, Matrix matrix) {
        System.arraycopy(fArr, 0, this.d, 0, 8);
        this.f427f.set(this.b.getCropWindowRect());
        matrix.getValues(this.h);
    }

    public void c(float[] fArr, Matrix matrix) {
        reset();
        System.arraycopy(fArr, 0, this.c, 0, 8);
        this.e.set(this.b.getCropWindowRect());
        matrix.getValues(this.g);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        this.a.clearAnimation();
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
