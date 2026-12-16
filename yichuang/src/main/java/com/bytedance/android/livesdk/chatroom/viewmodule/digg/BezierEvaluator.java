package com.bytedance.android.livesdk.chatroom.viewmodule.digg;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BezierEvaluator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007J(\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0002J0\u0010\u000f\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0002J \u0010\u0014\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0002H\u0016R\u000e\u0010\u0006\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/BezierEvaluator;", "Landroid/animation/TypeEvaluator;", "Landroid/graphics/PointF;", "controlPoint1", "controlPoint2", "(Landroid/graphics/PointF;Landroid/graphics/PointF;)V", "controlPoint", "(Landroid/graphics/PointF;)V", "extraControlPoint", "calc", "t", "", "p0", "p1", "p2", "calc2", "point0", "point1", "point2", "point3", "evaluate", "startValue", "endValue", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class BezierEvaluator implements TypeEvaluator<PointF> {
    private PointF a;
    private final PointF b;

    public BezierEvaluator(PointF pointF) {
        l.d(pointF, "controlPoint");
        this.b = pointF;
    }

    @Override // android.animation.TypeEvaluator
    public /* synthetic */ PointF evaluate(float f, PointF pointF, PointF pointF2) {
        return a(f, (PointF) ZeusTransformUtils.preCheckCast(pointF, PointF.class, "com.byted.broadcast.lite"), (PointF) ZeusTransformUtils.preCheckCast(pointF2, PointF.class, "com.byted.broadcast.lite"));
    }

    public PointF a(float f, PointF pointF, PointF pointF2) {
        l.d(pointF, "startValue");
        l.d(pointF2, "endValue");
        PointF pointF3 = this.a;
        if (pointF3 != null) {
            PointF pointF4 = this.b;
            if (pointF3 == null) {
                l.a();
            }
            return a(f, pointF, pointF4, pointF3, pointF2);
        }
        return a(f, pointF, this.b, pointF2);
    }

    private final PointF a(float f, PointF pointF, PointF pointF2, PointF pointF3) {
        PointF pointF4 = new PointF();
        float f2 = 1 - f;
        float f3 = f2 * f2;
        float f4 = 2 * f * f2;
        float f5 = f * f;
        pointF4.x = (pointF.x * f3) + (pointF2.x * f4) + (pointF3.x * f5);
        pointF4.y = (f3 * pointF.y) + (f4 * pointF2.y) + (f5 * pointF3.y);
        return pointF4;
    }

    private final PointF a(float f, PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        PointF pointF5 = new PointF();
        float f2 = 1 - f;
        float f3 = 3;
        pointF5.x = (pointF.x * f2 * f2 * f2) + (pointF2.x * f3 * f * f2 * f2) + (pointF3.x * f3 * f * f * f2 * f2) + (pointF4.x * f * f * f);
        pointF5.y = (pointF.y * f2 * f2 * f2) + (pointF2.y * f3 * f * f2 * f2) + (f3 * pointF3.y * f * f * f2 * f2) + (pointF4.y * f * f * f);
        return pointF5;
    }
}
