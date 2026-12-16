package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LiveLogAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u0016\u0012\f\u0012\n \u0003*\u0004\u0018\u00010\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00012\u000e\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "kotlin.jvm.PlatformType", "it", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class LiveLogAction$asMap$1 extends m implements Function1<String, n<? extends String, ? extends String>> {
    final /* synthetic */ JSONObject $this_asMap;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLogAction$asMap$1(JSONObject jSONObject) {
        super(1);
        this.$this_asMap = jSONObject;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return invoke((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
    }

    public final n<String, String> invoke(String str) {
        String str2;
        Object obj = this.$this_asMap.get(str);
        if (obj == null || (str2 = obj.toString()) == null) {
            str2 = "";
        }
        return t.a(str, str2);
    }
}
