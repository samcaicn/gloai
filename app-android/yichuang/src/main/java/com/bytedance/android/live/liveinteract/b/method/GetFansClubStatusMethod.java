package com.bytedance.android.live.liveinteract.b.method;

import com.bytedance.android.live.base.model.FansClubMember;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.jsbridge.base.AbsGetFansClubStatusMethod;
import com.bytedance.android.live.browser.jsbridge.base.GetFansClubStatusResultModel;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: GetFansClubStatusMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u000f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000bH\u0094\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/jsbridge/method/GetFansClubStatusMethod;", "Lcom/bytedance/android/live/browser/jsbridge/base/AbsGetFansClubStatusMethod;", "Lcom/google/gson/JsonObject;", "Lcom/bytedance/android/live/browser/jsbridge/base/GetFansClubStatusResultModel;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "invoke", "", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.b.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class GetFansClubStatusMethod extends AbsGetFansClubStatusMethod<JsonObject, GetFansClubStatusResultModel> {

    /* renamed from: a, reason: collision with root package name */
    private final a f4453a;

    public GetFansClubStatusMethod(a aVar) {
        this.f4453a = aVar;
    }

    public /* synthetic */ void invoke(Object obj, g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(JsonObject jsonObject, g gVar) {
        FansClubMember fansClub;
        FansClubData data;
        FansClubMember fansClub2;
        FansClubData data2;
        l.d(jsonObject, "params");
        l.d(gVar, "context");
        a aVar = this.f4453a;
        String str = null;
        User user = aVar != null ? (User) ZeusTransformUtils.preCheckCast(aVar.e("data_user_in_room"), User.class, "com.byted.broadcast.lite") : null;
        GetFansClubStatusResultModel getFansClubStatusResultModel = new GetFansClubStatusResultModel();
        getFansClubStatusResultModel.a((Number) ZeusTransformUtils.preCheckCast(Integer.valueOf((user == null || (fansClub2 = user.getFansClub()) == null || (data2 = fansClub2.getData()) == null) ? 0 : data2.userFansClubStatus), Number.class, "com.byted.broadcast.lite"));
        getFansClubStatusResultModel.a(GetFansClubStatusResultModel.a.Success);
        finishWithResult(getFansClubStatusResultModel);
        StringBuilder sb = new StringBuilder();
        sb.append("status: ");
        if (user != null && (fansClub = user.getFansClub()) != null && (data = fansClub.getData()) != null) {
            str = String.valueOf(data.userFansClubStatus);
        }
        sb.append(str);
        com.bytedance.android.live.core.b_.a.b("GetFansClubStatusMethod", sb.toString());
    }
}
