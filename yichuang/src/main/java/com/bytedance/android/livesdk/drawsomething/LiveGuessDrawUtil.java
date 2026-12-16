package com.bytedance.android.livesdk.drawsomething;

import android.text.TextUtils;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingExtra;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingLine;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingPoint;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingSEIData;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveGuessDrawUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001a\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004¨\u0006\f"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/LiveGuessDrawUtil;", "", "()V", "adapterLinesForCanvas", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "data", "targetHeight", "", "targetWidth", "appendData", "oldData", "newData", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.drawsomething.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LiveGuessDrawUtil {
    public static final LiveGuessDrawUtil a = new LiveGuessDrawUtil();

    private LiveGuessDrawUtil() {
    }

    public final DrawingSEIData a(DrawingSEIData drawingSEIData, int i, int i2) {
        if (drawingSEIData != null && drawingSEIData.getCanvasHeight() > 0 && drawingSEIData.getCanvasWidth() > 0 && i > 0 && i2 > 0 && !Lists.isEmpty(drawingSEIData.getLines())) {
            List lines = drawingSEIData.getLines();
            if (lines == null) {
                l.a();
            }
            Iterator it = lines.iterator();
            while (it.hasNext()) {
                DrawingLine drawingLine = (DrawingLine) ZeusTransformUtils.preCheckCast(it.next(), DrawingLine.class, "com.byted.broadcast.lite");
                if (!Lists.isEmpty(drawingLine.getPoints())) {
                    List points = drawingLine.getPoints();
                    if (points == null) {
                        l.a();
                    }
                    Iterator it2 = points.iterator();
                    while (it2.hasNext()) {
                        DrawingPoint drawingPoint = (DrawingPoint) ZeusTransformUtils.preCheckCast(it2.next(), DrawingPoint.class, "com.byted.broadcast.lite");
                        drawingPoint.setX((drawingPoint.getX() / drawingSEIData.getCanvasWidth()) * i2);
                        drawingPoint.setY((drawingPoint.getY() / drawingSEIData.getCanvasHeight()) * i);
                    }
                }
            }
        }
        return drawingSEIData;
    }

    public final DrawingSEIData a(DrawingSEIData drawingSEIData, DrawingSEIData drawingSEIData2) {
        List lines;
        DrawingExtra extra;
        DrawingExtra extra2;
        l.d(drawingSEIData2, "newData");
        if (drawingSEIData == null || Lists.isEmpty(drawingSEIData.getLines())) {
            return drawingSEIData2;
        }
        DrawingExtra extra3 = drawingSEIData2.getExtra();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(extra3 != null ? extra3.getHint() : null, CharSequence.class, "com.byted.broadcast.lite")) && (extra2 = drawingSEIData.getExtra()) != null) {
            DrawingExtra extra4 = drawingSEIData2.getExtra();
            extra2.setHint(extra4 != null ? extra4.getHint() : null);
        }
        DrawingExtra extra5 = drawingSEIData2.getExtra();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(extra5 != null ? extra5.getAnswer() : null, CharSequence.class, "com.byted.broadcast.lite")) && (extra = drawingSEIData.getExtra()) != null) {
            DrawingExtra extra6 = drawingSEIData2.getExtra();
            extra.setAnswer(extra6 != null ? extra6.getAnswer() : null);
        }
        drawingSEIData.setState(drawingSEIData2.getState());
        drawingSEIData.setTime(drawingSEIData2.getTime());
        drawingSEIData.setDuration(drawingSEIData2.getDuration());
        if (!Lists.isEmpty(drawingSEIData2.getLines()) && (lines = drawingSEIData.getLines()) != null) {
            List lines2 = drawingSEIData2.getLines();
            if (lines2 == null) {
                l.a();
            }
            lines.addAll((Collection) ZeusTransformUtils.preCheckCast(lines2, Collection.class, "com.byted.broadcast.lite"));
        }
        return drawingSEIData;
    }
}
