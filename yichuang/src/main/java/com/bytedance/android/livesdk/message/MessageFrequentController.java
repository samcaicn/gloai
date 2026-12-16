package com.bytedance.android.livesdk.message;

import com.bytedance.android.live.core.utils.af;
import com.bytedance.android.live.core.utils.at;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.eo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MessageFrequentController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\u0006\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010J0\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002JH\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00162\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/livesdk/message/MessageFrequentController;", "", "()V", "DIARY_LIMIT_BY_DID_AND_KEY", "", "DIARY_LIMIT_BY_UID_AND_KEY", "LIMIT_BY_DID_AND_KEY", "LIMIT_BY_UID_AND_KEY", "ROOM_LIMIT_BY_DID_AND_KEY", "ROOM_LIMIT_BY_UID_AND_KEY", "canAction", "", "userId", "", "roomId", "behaviourParams", "Lcom/bytedance/android/livesdk/message/BehaviourParams;", "getSecondKeyByType", "type", "key", "currentDate", "increaseRecord", "", "", "map", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.message.h, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class MessageFrequentController {
    public static final MessageFrequentController a = new MessageFrequentController();

    private MessageFrequentController() {
    }

    public final boolean a(String str, String str2, BehaviourParams behaviourParams) {
        String str3;
        l.d(str, "userId");
        l.d(str2, "roomId");
        l.d(behaviourParams, "behaviourParams");
        try {
            if (af.a(behaviourParams.b)) {
                return true;
            }
            String str4 = behaviourParams.a;
            String a2 = at.a();
            Map<String, Map<String, Double>> map = (Map) ZeusTransformUtils.preCheckCast(behaviourParams.a().getValue(), Map.class, "com.byted.broadcast.lite");
            Map<String, Double> map2 = (Map) ZeusTransformUtils.preCheckCast(map.get(str4), Map.class, "com.byted.broadcast.lite");
            String str5 = "currentDate";
            if (map2 == null) {
                l.b(map, "map");
                Map<String, Double> map3 = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
                l.b(a2, "currentDate");
                map.put(str4, a(map3, str4, a2, str, str2));
                behaviourParams.a().setValue(map);
                return true;
            }
            Iterator<eo.b> it = behaviourParams.b.iterator();
            while (it.hasNext()) {
                eo.b bVar = (eo.b) ZeusTransformUtils.preCheckCast(it.next(), eo.b.class, "com.byted.broadcast.lite");
                if (af.a(bVar.a())) {
                    str3 = str5;
                } else {
                    long longValue = ((Number) ZeusTransformUtils.preCheckCast(bVar.a().get(0), Number.class, "com.byted.broadcast.lite")).longValue();
                    int i = bVar.a;
                    l.b(a2, str5);
                    str3 = str5;
                    Double d = (Double) ZeusTransformUtils.preCheckCast(map2.get(a(i, str4, a2, str, str2)), Double.class, "com.byted.broadcast.lite");
                    if (d != null && d.doubleValue() >= longValue) {
                        return false;
                    }
                }
                str5 = str3;
            }
            l.b(map, "map");
            l.b(a2, str5);
            map.put(str4, a(map2, str4, a2, str, str2));
            behaviourParams.a().setValue(map);
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    private final String a(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append(str3);
            sb.append(str2);
        } else if (i == 2) {
            sb.append(str2);
        } else if (i == 3) {
            sb.append(str3);
            sb.append(str4);
        } else if (i == 4) {
            sb.append(str4);
        } else if (i == 5) {
            sb.append(str3);
        }
        String sb2 = sb.toString();
        l.b(sb2, "secondKey.toString()");
        return sb2;
    }

    private final Map<String, Double> a(Map<String, Double> map, String str, String str2, String str3, String str4) {
        Map<String, Double> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        String a2 = a(1, str, str2, str3, str4);
        Double d = map2.get(a2);
        Double valueOf = Double.valueOf(0.0d);
        if (d == null) {
            d = valueOf;
        }
        double d2 = 1;
        map2.put(a2, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(d, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        String a3 = a(2, str, str2, str3, str4);
        Double d3 = map2.get(a3);
        if (d3 == null) {
            d3 = valueOf;
        }
        map2.put(a3, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(d3, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        String a4 = a(3, str, str2, str3, str4);
        Double d4 = map2.get(a4);
        if (d4 == null) {
            d4 = valueOf;
        }
        map2.put(a4, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(d4, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        String a5 = a(4, str, str2, str3, str4);
        Double d5 = map2.get(a5);
        if (d5 == null) {
            d5 = valueOf;
        }
        map2.put(a5, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(d5, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        String a6 = a(5, str, str2, str3, str4);
        Double d6 = map2.get(a6);
        if (d6 == null) {
            d6 = valueOf;
        }
        map2.put(a6, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(d6, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        String a7 = a(6, str, str2, str3, str4);
        Double d7 = map2.get(a7);
        if (d7 != null) {
            valueOf = d7;
        }
        map2.put(a7, Double.valueOf(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).doubleValue() + d2));
        return map2;
    }
}
