package com.bytedance.android.livesdk.message;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.e.n;

/* compiled from: MessageFrequentController.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdk/message/BehaviourParam;", "", "()V", "behaviourType", "", "values", "", "getValuesList", "", "", "livemessage-api_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.message.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class BehaviourParam {

    @SerializedName("behaviour_type")
    public int a;

    @SerializedName("values")
    public String b = "";

    public final List<Long> a() {
        List<Long> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, "com.byted.broadcast.lite"), new String[]{","}, false, 0, 6, (Object) null), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            try {
                list.add(Long.valueOf(Long.parseLong((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return list;
    }
}
