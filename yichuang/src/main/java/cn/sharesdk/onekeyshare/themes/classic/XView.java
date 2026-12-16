package cn.sharesdk.onekeyshare.themes.classic;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class XView extends View {
    private float ratio;

    public XView(Context context) {
        super(context);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-6250336);
        float f2 = width;
        canvas.drawRect(f2, 0.0f, getWidth(), height, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStrokeWidth(this.ratio * 3.0f);
        paint2.setColor(-1);
        float f3 = this.ratio * 8.0f;
        float f4 = f2 + f3;
        float f5 = f2 - f3;
        canvas.drawLine(f4, f3, getWidth() - f3, f5, paint2);
        canvas.drawLine(f4, f5, getWidth() - f3, f3, paint2);
    }

    public void setRatio(float f2) {
        this.ratio = f2;
    }
}
