package com.bytedance.android.livesdk.draw;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingLine;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingPath;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingPoint;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: AbsGuessPathDrawView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\b&\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010%\u001a\u00020&H&J\b\u0010'\u001a\u00020&H\u0002J\u0012\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020,H\u0002J\u0012\u0010-\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010\u0010H\u0014J\u0018\u0010.\u001a\u00020&2\u000e\u0010/\u001a\n\u0012\u0004\u0012\u00020,\u0018\u000100H\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0017\"\u0004\b\u001e\u0010\u0019R\u0011\u0010\u001f\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/bytedance/android/livesdk/draw/AbsGuessPathDrawView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mBitmap", "Landroid/graphics/Bitmap;", "getMBitmap", "()Landroid/graphics/Bitmap;", "setMBitmap", "(Landroid/graphics/Bitmap;)V", "mCanvas", "Landroid/graphics/Canvas;", "getMCanvas", "()Landroid/graphics/Canvas;", "setMCanvas", "(Landroid/graphics/Canvas;)V", "mHeight", "getMHeight", "()I", "setMHeight", "(I)V", "mPaint", "Landroid/graphics/Paint;", "mWidth", "getMWidth", "setMWidth", "paint", "getPaint", "()Landroid/graphics/Paint;", "pathCollections", "", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingPath;", "createBitmap", "", "drawCanvas", "drawOldCanvas", "canvas", "getLinePath", IHostShare.LINE, "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingLine;", "onDraw", "updatePoints", "lines", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.p.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class AbsGuessPathDrawView extends View {
    private List<DrawingPath> a;
    private final Paint b;
    private Paint c;
    private Bitmap d;
    private Canvas e;
    private int f;
    private int g;

    public AbsGuessPathDrawView(Context context, AttributeSet attributeSet) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), 0, 4, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbsGuessPathDrawView(android.content.Context r3, android.util.AttributeSet r4, int r5) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.util.AttributeSet r4 = (android.util.AttributeSet) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r3, r0)
            r2.<init>(r3, r4, r5)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.Class<java.util.List> r4 = java.util.List.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            java.util.List r3 = (java.util.List) r3
            r2.a = r3
            android.graphics.Paint r3 = new android.graphics.Paint
            r4 = 1
            r3.<init>(r4)
            r2.b = r3
            android.graphics.Paint r5 = new android.graphics.Paint
            r5.<init>()
            r2.c = r5
            android.graphics.Paint$Join r5 = android.graphics.Paint.Join.ROUND
            r3.setStrokeJoin(r5)
            android.graphics.Paint r3 = r2.c
            r3.setAntiAlias(r4)
            android.graphics.Paint r3 = r2.c
            r4 = 255(0xff, float:3.57E-43)
            r3.setAlpha(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.draw.AbsGuessPathDrawView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public /* synthetic */ AbsGuessPathDrawView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (i2 & 2) != 0 ? (AttributeSet) ZeusTransformUtils.preCheckCast((Object) null, AttributeSet.class, "com.byted.broadcast.lite") : (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), (i2 & 4) != 0 ? 0 : i);
    }

    /* renamed from: getPaint, reason: from getter */
    public final Paint getB() {
        return this.b;
    }

    /* renamed from: getMBitmap, reason: from getter */
    public final Bitmap getD() {
        return this.d;
    }

    public final void setMBitmap(Bitmap bitmap) {
        this.d = bitmap;
    }

    /* renamed from: getMCanvas, reason: from getter */
    public final Canvas getE() {
        return this.e;
    }

    public final void setMCanvas(Canvas canvas) {
        this.e = canvas;
    }

    /* renamed from: getMWidth, reason: from getter */
    public final int getF() {
        return this.f;
    }

    public final void setMWidth(int i) {
        this.f = i;
    }

    /* renamed from: getMHeight, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final void setMHeight(int i) {
        this.g = i;
    }

    public void a(List<DrawingLine> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.a.clear();
        if (list2 != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                this.a.add(a((DrawingLine) ZeusTransformUtils.preCheckCast(it.next(), DrawingLine.class, "com.byted.broadcast.lite")));
            }
        }
        invalidate();
    }

    private final DrawingPath a(DrawingLine drawingLine) {
        DrawingPath drawingPath = new DrawingPath();
        if (!CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(drawingLine.getPoints(), Collection.class, "com.byted.broadcast.lite"))) {
            Path path = new Path();
            boolean z = false;
            List points = drawingLine.getPoints();
            if (points != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(points, Iterable.class, "com.byted.broadcast.lite")).iterator();
                float f = 0.0f;
                float f2 = 0.0f;
                while (it.hasNext()) {
                    DrawingPoint drawingPoint = (DrawingPoint) ZeusTransformUtils.preCheckCast(it.next(), DrawingPoint.class, "com.byted.broadcast.lite");
                    if (z) {
                        float f3 = 3;
                        if (Math.abs(f - drawingPoint.getX()) < f3 && Math.abs(f2 - drawingPoint.getY()) < f3) {
                            path.lineTo(drawingPoint.getX(), drawingPoint.getY());
                        } else {
                            float f4 = 2;
                            path.quadTo(f, f2, (drawingPoint.getX() + f) / f4, (drawingPoint.getY() + f2) / f4);
                            f = drawingPoint.getX();
                            f2 = drawingPoint.getY();
                        }
                    } else {
                        float x = drawingPoint.getX();
                        float y = drawingPoint.getY();
                        path.setLastPoint(drawingPoint.getX(), drawingPoint.getY());
                        f2 = y;
                        f = x;
                        z = true;
                    }
                }
            }
            drawingPath.setPath(path);
        }
        drawingPath.setColor(drawingLine.getColor());
        drawingPath.setWidth(drawingLine.getWidth());
        return drawingPath;
    }

    private final void a(Canvas canvas) {
        if (CollectionUtils.isEmpty((Collection) ZeusTransformUtils.preCheckCast(this.a, Collection.class, "com.byted.broadcast.lite"))) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(this.a, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            DrawingPath drawingPath = (DrawingPath) ZeusTransformUtils.preCheckCast(it.next(), DrawingPath.class, "com.byted.broadcast.lite");
            Paint paint = this.b;
            Long color = drawingPath.getColor();
            if (color == null) {
                l.a();
            }
            paint.setColor(((int) 4278190080L) | ((int) color.longValue()));
            this.b.setStyle(Paint.Style.STROKE);
            this.b.setStrokeWidth(UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), drawingPath.getWidth()));
            if (drawingPath.getPath() != null && canvas != null) {
                canvas.drawPath(drawingPath.getPath(), this.b);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        a(canvas);
    }
}
