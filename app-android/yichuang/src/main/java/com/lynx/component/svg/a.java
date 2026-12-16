package com.lynx.component.svg;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.PictureDrawable;
import android.os.Build;
import com.lynx.component.svg.a.e;
import com.lynx.component.svg.a.f;

/* compiled from: SvgDrawable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends PictureDrawable {
    private f a;
    private e b;
    private c c;

    public a(f fVar, e eVar, c cVar) {
        super(null);
        if (Build.VERSION.SDK_INT >= 18) {
            setPicture(fVar.a(eVar, cVar));
            return;
        }
        this.a = fVar;
        this.b = eVar;
        this.c = cVar;
    }

    @Override // android.graphics.drawable.PictureDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        f fVar = this.a;
        if (fVar != null) {
            fVar.a(canvas, this.b, this.c);
        } else if (getPicture() != null) {
            canvas.translate(bounds.left, bounds.top);
            canvas.drawPicture(getPicture());
        }
        canvas.restore();
    }
}
