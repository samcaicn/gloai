package com.bytedance.android.live.saas.middleware.monitor;

import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import org.json.JSONObject;

/* compiled from: ApmInsightStrategy.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0003*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
final class ApmInsightStrategy$checkDimension$info$1 extends m implements Function1<String, String> {
    final /* synthetic */ JSONObject $extra;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApmInsightStrategy$checkDimension$info$1(JSONObject jSONObject) {
        super(1);
        this.$extra = jSONObject;
    }

    public /* synthetic */ Object invoke(Object obj) {
        return invoke((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
    }

    public final String invoke(String str) {
        return str + ':' + this.$extra.get(str);
    }
}
