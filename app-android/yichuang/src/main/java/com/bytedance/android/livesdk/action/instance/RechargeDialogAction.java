package com.bytedance.android.livesdk.action.instance;

import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdk.action.BaseActionMethod;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: RechargeDialogAction.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0096\u0002J\b\u0010\n\u001a\u00020\u0005H\u0014¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/action/instance/RechargeDialogAction;", "Lcom/bytedance/android/livesdk/action/BaseActionMethod;", "Ljava/lang/Void;", "()V", "invoke", "", "params", "", "", "", "onTerminate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
@ActionMethod("webcast_inroom_chargepanel")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class RechargeDialogAction extends BaseActionMethod<Void> {
    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.android.livesdk.action.BaseActionMethod
    public void invoke(Map<String, Object> params) {
        Map map = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
        Object obj = map != null ? map.get("enter_from") : null;
        if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
            obj = null;
        }
        Object obj2 = map != null ? map.get("click_type") : null;
        if (!ZeusTransformUtils.instanceOf(obj2, String.class)) {
            obj2 = null;
        }
        Object obj3 = map != null ? map.get("charge_reason") : null;
        if (!ZeusTransformUtils.instanceOf(obj3, String.class)) {
            obj3 = null;
        }
        finishWithResult(null);
    }
}
