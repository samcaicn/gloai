package com.bytedance.android.livesdk.chatroom.viewmodule.shortterm;

import android.util.SparseArray;
import com.bytedance.android.live.base.model.g;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.Gson;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.n;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ShortTouchUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\n\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\f\u0010\r\u001a\u0004\u0018\u00010\u000e*\u00020\u0001J\u0010\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0010*\u00020\u0011J\u0016\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u0013*\u00020\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/ShortTouchUtils;", "", "()V", "canShowAnimation", "", "type", "", "serverTime", "", "limitTimes", "isBigCardValid", "bigCard", "Lcom/bytedance/android/live/base/model/ShortTouchBigCard;", "toJson", "", "toList", "", "Lorg/json/JSONArray;", "toMap", "", "Lorg/json/JSONObject;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.c.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShortTouchUtils {
    public static final ShortTouchUtils a = new ShortTouchUtils();

    private ShortTouchUtils() {
    }

    public final boolean a(g gVar) {
        if (gVar == null) {
            return false;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(gVar.a, CharSequence.class, "com.byted.broadcast.lite");
        return !(charSequence == null || charSequence.length() == 0);
    }

    public final Map<String, Object> a(JSONObject jSONObject) throws JSONException {
        l.d(jSONObject, "$this$toMap");
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            Object obj = jSONObject.get(str);
            if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                obj = a((JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                obj = a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            }
            l.b(str, "key");
            l.b(obj, "value");
            map.put(str, obj);
        }
        return map;
    }

    public final List<Object> a(JSONArray jSONArray) throws JSONException {
        l.d(jSONArray, "$this$toList");
        List<Object> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jSONArray.get(i);
            if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                obj = a((JSONArray) ZeusTransformUtils.preCheckCast(obj, JSONArray.class, "com.byted.broadcast.lite"));
            } else if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                obj = a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
            }
            l.b(obj, "value");
            list.add(obj);
        }
        return list;
    }

    public final String a(Object obj) {
        l.d(obj, "$this$toJson");
        return new Gson().toJson(obj);
    }

    @JvmStatic
    public static final boolean a(int i, long j, int i2) {
        boolean z;
        c<SparseArray<n<Long, Integer>>> cVar = b.gI;
        l.b(cVar, "LIVE_SHORT_TOUCH_ANIMATION_SHOW_TIMES");
        n nVar = (n) ZeusTransformUtils.preCheckCast(((SparseArray) ZeusTransformUtils.preCheckCast(cVar.getValue(), SparseArray.class, "com.byted.broadcast.lite")).get(i), n.class, "com.byted.broadcast.lite");
        int i3 = 1;
        if (nVar != null) {
            Object a2 = nVar.a();
            l.b(a2, "pair.first");
            if (at.a(((Number) ZeusTransformUtils.preCheckCast(a2, Number.class, "com.byted.broadcast.lite")).longValue(), j)) {
                int intValue = ((Number) ZeusTransformUtils.preCheckCast(nVar.b(), Number.class, "com.byted.broadcast.lite")).intValue() + 1;
                if (intValue > i2) {
                    i3 = intValue;
                    z = false;
                    n nVar2 = new n(Long.valueOf(j), Integer.valueOf(i3));
                    c<SparseArray<n<Long, Integer>>> cVar2 = b.gI;
                    l.b(cVar2, "LIVE_SHORT_TOUCH_ANIMATION_SHOW_TIMES");
                    ((SparseArray) ZeusTransformUtils.preCheckCast(cVar2.getValue(), SparseArray.class, "com.byted.broadcast.lite")).put(i, nVar2);
                    return z;
                }
                i3 = intValue;
            }
        }
        z = true;
        n nVar22 = new n(Long.valueOf(j), Integer.valueOf(i3));
        c<SparseArray<n<Long, Integer>>> cVar22 = b.gI;
        l.b(cVar22, "LIVE_SHORT_TOUCH_ANIMATION_SHOW_TIMES");
        ((SparseArray) ZeusTransformUtils.preCheckCast(cVar22.getValue(), SparseArray.class, "com.byted.broadcast.lite")).put(i, nVar22);
        return z;
    }
}
