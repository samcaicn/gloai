package com.bytedance.android.livesdk.aq;

import android.app.Activity;
import android.app.Dialog;
import com.bytedance.android.livesdk.al.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: OfficialRoomService.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements com.bytedance.android.livesdk.ae.b {
    @Override // com.bytedance.android.livesdk.ae.b
    public Dialog a(Activity activity, Room room, boolean z) {
        return new com.bytedance.android.livesdk.official.taskpacket.c((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), room, z);
    }

    /* compiled from: OfficialRoomService.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a implements g.b<com.bytedance.android.livesdk.ae.b> {
        @Override // com.bytedance.android.livesdk.al.g.b
        public g.b.a<com.bytedance.android.livesdk.ae.b> setup(g.b.a<com.bytedance.android.livesdk.ae.b> aVar) {
            return aVar.a(new b()).a();
        }
    }
}
