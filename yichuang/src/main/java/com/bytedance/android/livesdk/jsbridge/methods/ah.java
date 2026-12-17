package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: SyncReplayStatusMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ah extends com.bytedance.ies.web.jsbridge2.e<a, Object> {
    public void onTerminate() {
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(a aVar, com.bytedance.ies.web.jsbridge2.g gVar) {
        com.bytedance.android.livesdk.ao.b.dI.setValue(Boolean.valueOf(aVar.a()));
        HashMap hashMap = new HashMap();
        hashMap.put("is_open", aVar.a() ? "open" : "close");
        hashMap.put("request_page", "live_end");
        hashMap.put("room_orientation", a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        hashMap.put("live_type", com.bytedance.android.livesdk.utils.b.a(com.bytedance.android.livesdk.utils.b.a()));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_record_status", hashMap, new Object[0]);
    }

    public boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        return context2 != null && ZeusTransformUtils.getResources(context2, "com.byted.broadcast.lite").getConfiguration().orientation == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SyncReplayStatusMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("replay")
        int a;

        a() {
        }

        public boolean a() {
            return this.a == 1;
        }
    }
}
