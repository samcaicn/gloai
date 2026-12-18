package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.message.model.aa;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: ControlMessagePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class e implements com.ss.ugc.live.b.a.c_.g {
    private com.bytedance.android.livesdk.chatroom.view.a a;
    private com.bytedance.ies.sdk.widgets.a b;
    private com.ss.ugc.live.b.a.c_.d c;

    public e(com.bytedance.ies.sdk.widgets.a aVar) {
        this.b = aVar;
    }

    public void a(com.bytedance.android.livesdk.chatroom.view.a aVar) {
        this.a = (com.bytedance.android.livesdk.chatroom.view.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.livesdk.chatroom.view.a.class, "com.byted.broadcast.lite");
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.b.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.c = dVar;
        if (dVar != null) {
            dVar.a(MessageType.CONTROL.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.chatroom.view.a aVar = this.a;
        if (aVar != null) {
            aVar.c((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite"));
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("action", Integer.valueOf(((aa) ZeusTransformUtils.preCheckCast(bVar2, aa.class, "com.byted.broadcast.lite")).a()));
        com.bytedance.android.live.core.monitor.f.a("ttlive_control_message_status", 1, hashMap);
    }

    public void a() {
        com.ss.ugc.live.b.a.c_.d dVar = this.c;
        if (dVar != null) {
            dVar.a(this);
        }
        this.a = null;
    }
}
