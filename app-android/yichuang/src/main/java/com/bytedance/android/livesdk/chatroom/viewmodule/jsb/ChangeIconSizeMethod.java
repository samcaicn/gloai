package com.bytedance.android.livesdk.chatroom.viewmodule.jsb;

import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.livesdk.chatroom.viewmodule.shortterm.CommonIconModel;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: ChangeIconSizeMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002J\b\u0010\f\u001a\u00020\bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/ChangeIconSizeMethod;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/AbsChangeShortTouchSizeMethod;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/ChangeShortTouchSizeParamModel;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/jsb/ChangeShortTouchSizeResultModel;", "commonIconModel", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;", "(Lcom/bytedance/android/livesdk/chatroom/viewmodule/shortterm/CommonIconModel;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ChangeIconSizeMethod extends AbsChangeShortTouchSizeMethod<ChangeShortTouchSizeParamModel, Object> {
    private final CommonIconModel a;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.jsb.AbsChangeShortTouchSizeMethod
    public void onTerminate() {
    }

    public ChangeIconSizeMethod(CommonIconModel commonIconModel) {
        l.d(commonIconModel, "commonIconModel");
        this.a = commonIconModel;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((ChangeShortTouchSizeParamModel) ZeusTransformUtils.preCheckCast(obj, ChangeShortTouchSizeParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(ChangeShortTouchSizeParamModel changeShortTouchSizeParamModel, g gVar) {
        l.d(changeShortTouchSizeParamModel, "params");
        l.d(gVar, "context");
        Integer a = changeShortTouchSizeParamModel.getA();
        if (a == null) {
            finishWithFailure();
            return;
        }
        int intValue = ((Number) ZeusTransformUtils.preCheckCast(a, Number.class, "com.byted.broadcast.lite")).intValue();
        if (intValue > 0) {
            this.a.c((int) ay.a(intValue));
            finishWithSuccess();
        } else {
            finishWithFailure();
        }
    }
}
