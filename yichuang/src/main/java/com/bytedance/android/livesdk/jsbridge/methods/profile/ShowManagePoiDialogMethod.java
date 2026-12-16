package com.bytedance.android.livesdk.jsbridge.methods.profile;

import android.content.Context;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: ShowManagePoiDialogMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0096\u0002R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/jsbridge/methods/profile/ShowManagePoiDialogMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lorg/json/JSONObject;", "", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "getDisposable", "()Lio/reactivex/disposables/Disposable;", "setDisposable", "(Lio/reactivex/disposables/Disposable;)V", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.jsbridge.methods.b.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ShowManagePoiDialogMethod extends f<JSONObject, ab> {
    public /* synthetic */ Object invoke(Object obj, g gVar) {
        a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), gVar);
        return ab.a;
    }

    public void a(JSONObject jSONObject, g gVar) {
        l.d(jSONObject, "params");
        l.d(gVar, "context");
        int optInt = jSONObject.optInt("is_in_room", 0);
        String optString = jSONObject.optString(DefaultLivePlayerActivity.ROOM_ID);
        IHostBusiness iHostBusiness = (IHostBusiness) ZeusTransformUtils.preCheckCast(e.a(IHostBusiness.class), IHostBusiness.class, "com.byted.broadcast.lite");
        if (iHostBusiness != null) {
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            boolean z = optInt == 1;
            l.b(optString, "roomId");
            Long d = n.d(optString);
            iHostBusiness.showManagePoiDialog(context, z, d != null ? d.longValue() : 0L, null);
        }
    }
}
