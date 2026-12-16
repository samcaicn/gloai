package com.bytedance.android.livesdk.chatroom.viewmodule.jsb;

import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.DynamicCommonIconModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LoadShortTouchMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/LoadShortTouchMethod;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/AbsLoadShortTouchMethod;", "Lcom/google/gson/JsonObject;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/LoadShortTouchResultModel;", "commonIconModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/DynamicCommonIconModel;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/DynamicCommonIconModel;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class LoadShortTouchMethod extends AbsLoadShortTouchMethod<JsonObject, Object> {
    private final DynamicCommonIconModel a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.jsb.AbsLoadShortTouchMethod
    public void onTerminate() {
    }

    public LoadShortTouchMethod(DynamicCommonIconModel dynamicCommonIconModel) {
        l.d(dynamicCommonIconModel, "commonIconModel");
        this.a = dynamicCommonIconModel;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JsonObject jsonObject, g gVar) {
        l.d(jsonObject, "params");
        l.d(gVar, "context");
        this.a.k();
        finishWithSuccess();
    }
}
