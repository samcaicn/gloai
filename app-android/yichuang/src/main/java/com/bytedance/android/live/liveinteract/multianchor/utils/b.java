package com.bytedance.android.live.liveinteract.multianchor.utils;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ai;
import kotlin.collections.s;
import kotlin.jvm.internal.l;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: GridUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\t"}, d2 = {"getGridsHeight", "", "grids", "Lorg/json/JSONArray;", "getGridsMaxX", "getGridsMaxY", "getGridsMinX", "getGridsMinY", "getGridsWidth", "liveinteract-api_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    public static final double a(JSONArray jSONArray) {
        l.d(jSONArray, "grids");
        return c(jSONArray) - b(jSONArray);
    }

    public static final double b(JSONArray jSONArray) {
        Double d;
        l.d(jSONArray, "grids");
        if (jSONArray.length() <= 0 || jSONArray.opt(0) == null) {
            return 0.0d;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, jSONArray.length()), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object opt = jSONArray.opt(((ai) ZeusTransformUtils.preCheckCast(it, ai.class, "com.byted.broadcast.lite")).nextInt());
            Double d2 = null;
            if (!ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                opt = null;
            }
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
            if (jSONObject != null) {
                float optDouble = (float) jSONObject.optDouble("w");
                float optDouble2 = (float) jSONObject.optDouble("h");
                double optDouble3 = jSONObject.optDouble("x");
                if (optDouble > 0.0f && optDouble2 > 0.0f) {
                    d2 = Double.valueOf(optDouble3);
                }
            }
            if (d2 != null) {
                collection.add(d2);
            }
        }
        List j = s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (j.isEmpty() || (d = (Double) ZeusTransformUtils.preCheckCast(s.h(j), Double.class, "com.byted.broadcast.lite")) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double c(JSONArray jSONArray) {
        Double d;
        l.d(jSONArray, "grids");
        if (jSONArray.length() <= 0 || jSONArray.opt(0) == null) {
            return 0.0d;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, jSONArray.length()), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object opt = jSONArray.opt(((ai) ZeusTransformUtils.preCheckCast(it, ai.class, "com.byted.broadcast.lite")).nextInt());
            Double d2 = null;
            if (!ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                opt = null;
            }
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
            if (jSONObject != null) {
                float optDouble = (float) jSONObject.optDouble("w");
                float optDouble2 = (float) jSONObject.optDouble("h");
                double optDouble3 = jSONObject.optDouble("x");
                if (optDouble > 0.0f && optDouble2 > 0.0f) {
                    d2 = Double.valueOf(optDouble3 + optDouble);
                }
            }
            if (d2 != null) {
                collection.add(d2);
            }
        }
        List j = s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (j.isEmpty() || (d = (Double) ZeusTransformUtils.preCheckCast(s.j(j), Double.class, "com.byted.broadcast.lite")) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double d(JSONArray jSONArray) {
        l.d(jSONArray, "grids");
        return f(jSONArray) - e(jSONArray);
    }

    public static final double e(JSONArray jSONArray) {
        Double d;
        l.d(jSONArray, "grids");
        if (jSONArray.length() <= 0 || jSONArray.opt(0) == null) {
            return 0.0d;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, jSONArray.length()), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object opt = jSONArray.opt(((ai) ZeusTransformUtils.preCheckCast(it, ai.class, "com.byted.broadcast.lite")).nextInt());
            Double d2 = null;
            if (!ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                opt = null;
            }
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
            if (jSONObject != null) {
                float optDouble = (float) jSONObject.optDouble("w");
                float optDouble2 = (float) jSONObject.optDouble("h");
                double optDouble3 = jSONObject.optDouble("y");
                if (optDouble > 0.0f && optDouble2 > 0.0f) {
                    d2 = Double.valueOf(optDouble3);
                }
            }
            if (d2 != null) {
                collection.add(d2);
            }
        }
        List j = s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (j.isEmpty() || (d = (Double) ZeusTransformUtils.preCheckCast(s.h(j), Double.class, "com.byted.broadcast.lite")) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }

    public static final double f(JSONArray jSONArray) {
        Double d;
        l.d(jSONArray, "grids");
        if (jSONArray.length() <= 0 || jSONArray.opt(0) == null) {
            return 0.0d;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, jSONArray.length()), Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Object opt = jSONArray.opt(((ai) ZeusTransformUtils.preCheckCast(it, ai.class, "com.byted.broadcast.lite")).nextInt());
            Double d2 = null;
            if (!ZeusTransformUtils.instanceOf(opt, JSONObject.class)) {
                opt = null;
            }
            JSONObject jSONObject = (JSONObject) ZeusTransformUtils.preCheckCast(opt, JSONObject.class, "com.byted.broadcast.lite");
            if (jSONObject != null) {
                float optDouble = (float) jSONObject.optDouble("w");
                float optDouble2 = (float) jSONObject.optDouble("h");
                double optDouble3 = jSONObject.optDouble("y");
                if (optDouble > 0.0f && optDouble2 > 0.0f) {
                    d2 = Double.valueOf(optDouble3 + optDouble2);
                }
            }
            if (d2 != null) {
                collection.add(d2);
            }
        }
        List j = s.j((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite"));
        if (j.isEmpty() || (d = (Double) ZeusTransformUtils.preCheckCast(s.j(j), Double.class, "com.byted.broadcast.lite")) == null) {
            return 0.0d;
        }
        return d.doubleValue();
    }
}
