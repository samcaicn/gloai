package com.bytedance.android.livesdk.jsbridge.methods;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.OnLiveDouPlusDialogListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.NetworkUtils;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ShowDouPlusMethod.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ae extends com.bytedance.ies.web.jsbridge2.f<a, Object> {
    public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), gVar);
    }

    public Object a(final a aVar, final com.bytedance.ies.web.jsbridge2.g gVar) throws Exception {
        Room currentRoom;
        final ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite");
        if (iLiveDouPlusService == null || (currentRoom = ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).getCurrentRoom()) == null) {
            return null;
        }
        ((ILiveDouPlusService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(ILiveDouPlusService.class), ILiveDouPlusService.class, "com.byted.broadcast.lite")).showDouPlusLiveEntry(currentRoom.author().getId(), currentRoom.getId(), aVar.b, new Observer() { // from class: com.bytedance.android.livesdk.jsbridge.methods.-$$Lambda$ae$ZJf1hpOTEapJe6670M2kNnABJz0
            public final void onChanged(Object obj) {
                ae.this.a(gVar, aVar, iLiveDouPlusService, (com.bytedance.android.live.base.model.c_.a) obj);
            }
        });
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.ies.web.jsbridge2.g gVar, a aVar, ILiveDouPlusService iLiveDouPlusService, com.bytedance.android.live.base.model.c_.a aVar2) {
        ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ZeusTransformUtils.wrapperContextForParams(iLiveDouPlusService, ILiveDouPlusService.class, "com.byted.broadcast.lite");
        if (aVar2 == null || !aVar2.a) {
            if (NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_has_no_douplus_permission, "string", "ttlive_has_no_douplus_permission"));
                return;
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_toast_network_exception_and_retry_later, "string", "ttlive_toast_network_exception_and_retry_later"));
                return;
            }
        }
        OnLiveDouPlusDialogListener onLiveDouPlusDialogListener = new OnLiveDouPlusDialogListener() { // from class: com.bytedance.android.livesdk.jsbridge.methods.ae.1
            public void onLiveDouPlusDialogDismiss() {
            }

            public void onLiveDouPlusDialogShow() {
            }
        };
        HashMap hashMap = new HashMap();
        hashMap.put("is_live", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        hashMap.put("scene", "dou_plus");
        hashMap.put("sec_anchor_id", String.valueOf(aVar.a));
        iLiveDouPlusService2.showDouPlusDialog((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(gVar.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), hashMap, aVar2.b, onLiveDouPlusDialogListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ShowDouPlusMethod.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {

        @SerializedName("sec_anchor_id")
        String a;

        @SerializedName("enter_from")
        String b;

        a() {
        }
    }
}
