package com.bytedance.android.livesdk.chatroom.viewmodule.digg;

import android.animation.TypeEvaluator;
import android.graphics.PointF;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: SEvaluator.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H\u0002J \u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0016¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/digg/SEvaluator;", "Landroid/animation/TypeEvaluator;", "Landroid/graphics/PointF;", "()V", "calcX", "", "t", "start", "control", "end", "evaluate", "startValue", "endValue", "livebarrage-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.digg.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class SEvaluator implements TypeEvaluator<PointF> {
    private final float a(float f, float f2, float f3, float f4) {
        float f5 = 1 - f;
        return (f5 * f5 * f2) + (2 * f * f5 * f3) + (f * f * f4);
    }

    @Override // android.animation.TypeEvaluator
    public /* synthetic */ PointF evaluate(float f, PointF pointF, PointF pointF2) {
        return a(f, (PointF) ZeusTransformUtils.preCheckCast(pointF, PointF.class, "com.byted.broadcast.lite"), (PointF) ZeusTransformUtils.preCheckCast(pointF2, PointF.class, "com.byted.broadcast.lite"));
    }

    public PointF a(float f, PointF pointF, PointF pointF2) {
        l.d(pointF, "startValue");
        l.d(pointF2, "endValue");
        float f2 = pointF2.y - pointF.y;
        if (f < 0.5f) {
            return new PointF(a(2 * f, pointF.x, pointF.x - 8, pointF.x), pointF.y + (f2 * f));
        }
        return new PointF(a((float) ((f - 0.5d) * 2), pointF.x, pointF.x + 8, pointF.x), pointF.y + (f2 * f));
    }
}
