package com.bytedance.android.live.browser.jsbridge.newmethods;

import com.bytedance.android.live.browser.jsbridge.AbsMuteLiveRoomMethod;
import com.bytedance.android.live.browser.jsbridge.MuteLiveRoomParamModel;
import com.bytedance.android.live.browser.jsbridge.MuteLiveRoomResultModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;

/* compiled from: MuteLiveRoomMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0094\u0002¨\u0006\n"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/MuteLiveRoomMethod;", "Lcom/bytedance/android/live/browser/jsbridge/AbsMuteLiveRoomMethod;", "Lcom/bytedance/android/live/browser/jsbridge/MuteLiveRoomParamModel;", "Lcom/bytedance/android/live/browser/jsbridge/MuteLiveRoomResultModel;", "()V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.am, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class MuteLiveRoomMethod extends AbsMuteLiveRoomMethod<MuteLiveRoomParamModel, MuteLiveRoomResultModel> {
    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((MuteLiveRoomParamModel) ZeusTransformUtils.preCheckCast(obj, MuteLiveRoomParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(MuteLiveRoomParamModel muteLiveRoomParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        kotlin.jvm.internal.l.d(muteLiveRoomParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        Boolean f3071a = muteLiveRoomParamModel.getF3071a();
        if (f3071a != null) {
            if (f3071a.booleanValue()) {
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(47));
            } else {
                com.bytedance.android.livesdk.ak.a.a().a(new com.bytedance.android.livesdk.chatroom.event.y(48));
            }
            MuteLiveRoomResultModel muteLiveRoomResultModel = new MuteLiveRoomResultModel();
            muteLiveRoomResultModel.a(MuteLiveRoomResultModel.a.Success);
            finishWithResult(muteLiveRoomResultModel);
            return;
        }
        MuteLiveRoomResultModel muteLiveRoomResultModel2 = new MuteLiveRoomResultModel();
        muteLiveRoomResultModel2.a(MuteLiveRoomResultModel.a.Failed);
        finishWithResult(muteLiveRoomResultModel2);
    }
}
