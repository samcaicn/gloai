package com.android.ttcjpaysdk.base.h5.jsb;

import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAfterGetFaceDataEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: BridgeContextManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006J\u001b\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e0\rH\u0016¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000fH\u0016J\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005R.\u0010\u0003\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/jsb/BridgeContextManager;", "Lcom/android/ttcjpaysdk/base/eventbus/Observer;", "()V", "contextMap", "Ljava/util/HashMap;", "", "Lcom/bytedance/sdk/bridge/model/IBridgeContext;", "Lkotlin/collections/HashMap;", "addContext", "", "key", "context", "listEvents", "", "Ljava/lang/Class;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onEvent", NotificationCompat.CATEGORY_EVENT, "removeContext", "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class BridgeContextManager implements Observer {
    public static final BridgeContextManager INSTANCE = new BridgeContextManager();
    private static final HashMap<String, d> contextMap = new HashMap<>();

    private BridgeContextManager() {
    }

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public void onEvent(BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        if (ZeusTransformUtils.instanceOf(event, CJPayConfirmAfterGetFaceDataEvent.class)) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(contextMap.get("ttcjpay.facepp"), d.class, "com.byted.broadcast.lite");
            if (dVar != null) {
                b.b bVar = b.a;
                JSONObject jSONObject = new JSONObject();
                KtSafeMethodExtensionKt.safePut(jSONObject, "code", 0);
                dVar.a(b.b.a(bVar, jSONObject, (String) null, 2, (Object) null));
            }
            removeContext("ttcjpay.facepp");
            return;
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayFinishH5ActivityEvent.class)) {
            if (!((CJPayFinishH5ActivityEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivityEvent.class, "com.byted.broadcast.lite")).isFromFaceH5()) {
                event = null;
            }
            if (((CJPayFinishH5ActivityEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivityEvent.class, "com.byted.broadcast.lite")) != null) {
                d dVar2 = (d) ZeusTransformUtils.preCheckCast(contextMap.get("ttcjpay.facepp"), d.class, "com.byted.broadcast.lite");
                if (dVar2 != null) {
                    dVar2.a(b.b.a(b.a, (String) null, (JSONObject) null, 3, (Object) null));
                }
                INSTANCE.removeContext("ttcjpay.facepp");
            }
        }
    }

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public Class<? extends BaseEvent>[] listEvents() {
        return new Class[]{CJPayConfirmAfterGetFaceDataEvent.class, CJPayFinishH5ActivityEvent.class};
    }

    public final void addContext(String str, d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        l.d(str, "key");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            if (str.hashCode() == 1756589898 && str.equals("ttcjpay.facepp")) {
                EventManager.INSTANCE.register((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            }
            ((Map) ZeusTransformUtils.preCheckCast(contextMap, Map.class, "com.byted.broadcast.lite")).put(str, dVar2);
        }
    }

    public final void removeContext(String key) {
        l.d(key, "key");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(key, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            if (key.hashCode() == 1756589898 && key.equals("ttcjpay.facepp")) {
                EventManager.INSTANCE.unregister((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            }
            contextMap.remove(key);
        }
    }
}
