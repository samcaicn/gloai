package com.bytedance.android.livesdk.chatroom.presenter;

import android.text.TextUtils;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.message.model.eu;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: UserStatsPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class m extends com.bytedance.ies.a.b<com.bytedance.ies.a.a> implements com.ss.ugc.live.b.a.c_.g {
    private com.ss.ugc.live.b.a.c_.d a;
    private com.bytedance.ies.sdk.widgets.a b;

    public m(com.bytedance.ies.sdk.widgets.a aVar) {
        this.b = aVar;
    }

    public void attachView(com.bytedance.ies.a.a aVar) {
        super.attachView((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"));
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.b.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.a = dVar;
        if (dVar != null) {
            dVar.a(MessageType.USER_STATS.getIntType(), this);
        }
    }

    public void detachView() {
        super.detachView();
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        eu euVar;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (bVar2 != null && (euVar = (eu) ZeusTransformUtils.preCheckCast(bVar2, eu.class, "com.byted.broadcast.lite")) != null && TextUtils.equals(euVar.a(), TTLiveSDKContext.getHostService().g().b()) && 1 == euVar.b()) {
            TTLiveSDKContext.getHostService().g().j().subscribe(new com.bytedance.android.livesdk.user.g());
            this.b.a("cmd_refresh_user_in_room", new Object());
        }
    }
}
