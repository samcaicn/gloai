package com.facebook.drawee.d;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* compiled from: OrientedDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i extends g {
    final Matrix a;
    private int c;
    private int d;
    private final Matrix e;
    private final RectF f;

    public i(Drawable drawable, int i, int i2) {
        super(drawable);
        this.e = new Matrix();
        this.f = new RectF();
        com.facebook.common.internal.h.a(i % 90 == 0);
        com.facebook.common.internal.h.a(i2 >= 0 && i2 <= 8);
        this.a = new Matrix();
        this.c = i;
        this.d = i2;
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int i;
        if (this.c <= 0 && ((i = this.d) == 0 || i == 1)) {
            super.draw(canvas);
            return;
        }
        int save = canvas.save();
        canvas.concat(this.a);
        super.draw(canvas);
        canvas.restoreToCount(save);
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        int i = this.d;
        if (i == 5 || i == 7 || this.c % 180 != 0) {
            return super.getIntrinsicHeight();
        }
        return super.getIntrinsicWidth();
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        int i = this.d;
        if (i == 5 || i == 7 || this.c % 180 != 0) {
            return super.getIntrinsicWidth();
        }
        return super.getIntrinsicHeight();
    }

    @Override // com.facebook.drawee.d.g, android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        int i;
        Drawable current = getCurrent();
        int i2 = this.c;
        if (i2 > 0 || ((i = this.d) != 0 && i != 1)) {
            int i3 = this.d;
            if (i3 == 2) {
                this.a.setScale(-1.0f, 1.0f);
            } else if (i3 == 7) {
                this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
                this.a.postScale(-1.0f, 1.0f);
            } else if (i3 == 4) {
                this.a.setScale(1.0f, -1.0f);
            } else if (i3 == 5) {
                this.a.setRotate(270.0f, rect.centerX(), rect.centerY());
                this.a.postScale(1.0f, -1.0f);
            } else {
                this.a.setRotate(i2, rect.centerX(), rect.centerY());
            }
            this.e.reset();
            this.a.invert(this.e);
            this.f.set(rect);
            this.e.mapRect(this.f);
            current.setBounds((int) this.f.left, (int) this.f.top, (int) this.f.right, (int) this.f.bottom);
            return;
        }
        current.setBounds(rect);
    }

    @Override // com.facebook.drawee.d.g, com.facebook.drawee.d.s
    public void a(Matrix matrix) {
        b(matrix);
        if (this.a.isIdentity()) {
            return;
        }
        matrix.preConcat(this.a);
    }
}
