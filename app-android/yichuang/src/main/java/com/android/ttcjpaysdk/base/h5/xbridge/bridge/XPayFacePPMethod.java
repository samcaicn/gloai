package com.android.ttcjpaysdk.base.h5.xbridge.bridge;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.android.ttcjpaysdk.base.eventbus.BaseEvent;
import com.android.ttcjpaysdk.base.eventbus.EventManager;
import com.android.ttcjpaysdk.base.eventbus.Observer;
import com.android.ttcjpaysdk.base.framework.event.CJPayConfirmAfterGetFaceDataEvent;
import com.android.ttcjpaysdk.base.framework.event.CJPayFinishH5ActivityEvent;
import com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod;
import com.android.ttcjpaysdk.base.service.CJPayServiceManager;
import com.android.ttcjpaysdk.base.service.ICJPayH5Service;
import com.android.ttcjpaysdk.base.service.bean.H5ParamBuilder;
import com.android.ttcjpaysdk.ttcjpayapi.ICJPayXBridgeCallback;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: XPayFacePPMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J \u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0007H\u0016J\u001b\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00140\u0013H\u0016¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u0015H\u0016R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0006X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/android/ttcjpaysdk/base/h5/xbridge/bridge/XPayFacePPMethod;", "Lcom/android/ttcjpaysdk/base/h5/xbridge/base/IXPayBaseMethod;", "Lcom/android/ttcjpaysdk/base/eventbus/Observer;", "()V", "callbackMap", "Ljava/util/HashMap;", "", "Lcom/android/ttcjpaysdk/ttcjpayapi/ICJPayXBridgeCallback;", "name", "getName", "()Ljava/lang/String;", "callNative", "", "context", "Landroid/content/Context;", "bridgeParams", "Lorg/json/JSONObject;", "callback", "listEvents", "", "Ljava/lang/Class;", "Lcom/android/ttcjpaysdk/base/eventbus/BaseEvent;", "()[Ljava/lang/Class;", "onEvent", NotificationCompat.CATEGORY_EVENT, "base-h5_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class XPayFacePPMethod extends IXPayBaseMethod implements Observer {
    private final String name = "ttcjpay.facepp";
    private final HashMap<String, ICJPayXBridgeCallback> callbackMap = new HashMap<>();

    public String getName() {
        return this.name;
    }

    @Override // com.android.ttcjpaysdk.base.h5.xbridge.base.IXPayBaseMethod
    public void callNative(Context context, JSONObject bridgeParams, ICJPayXBridgeCallback callback) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.wrapperContextForParams(callback, ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(bridgeParams, "bridgeParams");
        l.d(iCJPayXBridgeCallback, "callback");
        ((Map) ZeusTransformUtils.preCheckCast(this.callbackMap, Map.class, "com.byted.broadcast.lite")).put("ttcjpay.facepp", iCJPayXBridgeCallback);
        ICJPayH5Service iCJPayH5Service = (ICJPayH5Service) ZeusTransformUtils.preCheckCast(CJPayServiceManager.getInstance().getIService(ICJPayH5Service.class), ICJPayH5Service.class, "com.byted.broadcast.lite");
        String optString = bridgeParams.optString("url");
        l.b(optString, "bridgeParams.optString(\"url\")");
        String optString2 = bridgeParams.optString("returnUrl");
        l.b(optString2, "bridgeParams.optString(\"returnUrl\")");
        if (iCJPayH5Service != null && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, "com.byted.broadcast.lite"))) {
            EventManager.INSTANCE.register((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("return_url", optString2);
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            String valueOf = String.valueOf(1003);
            l.b(valueOf, "java.lang.String.valueOf…eckService.SOURCE_BULLET)");
            map.put("clientSource", valueOf);
            iCJPayH5Service.startH5(new H5ParamBuilder().setContext(context2).setUrl(optString).setTitle(context2.getString(ZeusTransformUtils.mapRes(R.string.cj_pay_face_check, "string", "cj_pay_face_check"))).setDisableH5History(true).setEnterFrom(CJPayFinishH5ActivityEvent.ENTER_FROM_FACE_PLUS_CHECK_BULLET).setExtendParams((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")));
            return;
        }
        HashMap hashMap2 = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("errorMsg", "loadUrl is null");
        iCJPayXBridgeCallback.fail((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public void onEvent(BaseEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        if (ZeusTransformUtils.instanceOf(event, CJPayConfirmAfterGetFaceDataEvent.class) && ((CJPayConfirmAfterGetFaceDataEvent) ZeusTransformUtils.preCheckCast(event, CJPayConfirmAfterGetFaceDataEvent.class, "com.byted.broadcast.lite")).isFromBullet()) {
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("code", 0);
            ICJPayXBridgeCallback iCJPayXBridgeCallback = (ICJPayXBridgeCallback) ZeusTransformUtils.preCheckCast(this.callbackMap.get("ttcjpay.facepp"), ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
            if (iCJPayXBridgeCallback != null) {
                iCJPayXBridgeCallback.success((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
            }
            EventManager.INSTANCE.unregister((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
        if (ZeusTransformUtils.instanceOf(event, CJPayFinishH5ActivityEvent.class) && ((CJPayFinishH5ActivityEvent) ZeusTransformUtils.preCheckCast(event, CJPayFinishH5ActivityEvent.class, "com.byted.broadcast.lite")).isFromBullet()) {
            HashMap hashMap2 = new HashMap();
            ICJPayXBridgeCallback iCJPayXBridgeCallback2 = (ICJPayXBridgeCallback) ZeusTransformUtils.preCheckCast(this.callbackMap.get("ttcjpay.facepp"), ICJPayXBridgeCallback.class, "com.byted.broadcast.lite");
            if (iCJPayXBridgeCallback2 != null) {
                iCJPayXBridgeCallback2.fail((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
            }
            EventManager.INSTANCE.unregister((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        }
    }

    @Override // com.android.ttcjpaysdk.base.eventbus.Observer
    public Class<? extends BaseEvent>[] listEvents() {
        return new Class[]{CJPayFinishH5ActivityEvent.class, CJPayConfirmAfterGetFaceDataEvent.class};
    }
}
