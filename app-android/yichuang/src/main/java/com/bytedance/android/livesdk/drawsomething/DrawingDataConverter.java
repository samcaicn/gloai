package com.bytedance.android.livesdk.drawsomething;

import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingExtra;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingLine;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingPoint;
import com.bytedance.android.livesdkapi.depend.model.draw.DrawingSEIData;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: DrawingDataConverter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000bJ\u000e\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000e¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/drawsomething/DrawingDataConverter;", "", "()V", "drawingExtraToProto", "Lcom/bytedance/android/livesdk/drawsomething/proto/DrawingExtra;", "model", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingExtra;", "drawingLineToProto", "Lcom/bytedance/android/livesdk/drawsomething/proto/DrawingLine;", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingLine;", "drawingPointToProto", "Lcom/bytedance/android/livesdk/drawsomething/proto/DrawingPoint;", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingPoint;", "drawingSEIToProto", "Lcom/bytedance/android/livesdk/drawsomething/proto/DrawingSEIData;", "Lcom/bytedance/android/livesdkapi/depend/model/draw/DrawingSEIData;", "protoToDrawingExtra", "proto", "protoToDrawingLine", "protoToDrawingPoint", "protoToDrawingSEI", "liveutility_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.drawsomething.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class DrawingDataConverter {
    public static final DrawingDataConverter a = new DrawingDataConverter();

    private DrawingDataConverter() {
    }

    public final DrawingExtra a(com.bytedance.android.livesdk.drawsomething.a.a aVar) {
        l.d(aVar, "proto");
        DrawingExtra drawingExtra = new DrawingExtra();
        drawingExtra.setAnswer(aVar.c);
        drawingExtra.setHint(aVar.b);
        return drawingExtra;
    }

    public final DrawingLine a(com.bytedance.android.livesdk.drawsomething.a.b bVar) {
        l.d(bVar, "proto");
        DrawingLine drawingLine = new DrawingLine();
        drawingLine.setWidth(bVar.f.intValue());
        Long l = bVar.e;
        drawingLine.setColor(Long.valueOf(l != null ? l.longValue() : 0L));
        if (!Lists.isEmpty(bVar.d)) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.bytedance.android.livesdk.drawsomething.a.c> it = bVar.d.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.drawsomething.a.c cVar = (com.bytedance.android.livesdk.drawsomething.a.c) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.drawsomething.a.c.class, "com.byted.broadcast.lite");
                l.b(cVar, "point");
                arrayList.add(a(cVar));
            }
            drawingLine.setPoints((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
        }
        return drawingLine;
    }

    public final DrawingPoint a(com.bytedance.android.livesdk.drawsomething.a.c cVar) {
        l.d(cVar, "proto");
        DrawingPoint drawingPoint = new DrawingPoint();
        drawingPoint.setX(cVar.d != null ? r1.intValue() : 0.0f);
        drawingPoint.setY(cVar.e != null ? r4.intValue() : 0.0f);
        return drawingPoint;
    }

    public final DrawingSEIData a(com.bytedance.android.livesdk.drawsomething.a.d dVar) {
        l.d(dVar, "proto");
        DrawingSEIData drawingSEIData = new DrawingSEIData();
        Integer num = dVar.g;
        drawingSEIData.setState(num != null ? num.intValue() : 0);
        Integer num2 = dVar.h;
        drawingSEIData.setTime(num2 != null ? num2.intValue() : 0);
        Integer num3 = dVar.k;
        drawingSEIData.setDuration(num3 != null ? num3.intValue() : 0);
        Integer num4 = dVar.m;
        drawingSEIData.setCanvasHeight(num4 != null ? num4.intValue() : 0);
        Integer num5 = dVar.l;
        drawingSEIData.setCanvasWidth(num5 != null ? num5.intValue() : 0);
        if (!Lists.isEmpty(dVar.i)) {
            ArrayList arrayList = new ArrayList();
            Iterator<com.bytedance.android.livesdk.drawsomething.a.b> it = dVar.i.iterator();
            while (it.hasNext()) {
                com.bytedance.android.livesdk.drawsomething.a.b bVar = (com.bytedance.android.livesdk.drawsomething.a.b) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.livesdk.drawsomething.a.b.class, "com.byted.broadcast.lite");
                l.b(bVar, IHostShare.LINE);
                arrayList.add(a(bVar));
            }
            drawingSEIData.setLines((List) ZeusTransformUtils.preCheckCast(arrayList, List.class, "com.byted.broadcast.lite"));
        }
        if (dVar.j != null) {
            drawingSEIData.setExtra(a(dVar.j));
        }
        return drawingSEIData;
    }
}
