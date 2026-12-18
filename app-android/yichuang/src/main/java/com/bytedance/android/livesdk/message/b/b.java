package com.bytedance.android.livesdk.message.b;

import com.bytedance.android.livesdk.message.model.dx;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: CurrentRoomInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b implements com.ss.ugc.live.b.a.c_.a {
    private long a;

    public b(long j) {
        this.a = j;
    }

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        BaseMessage baseMessage = (BaseMessage) ZeusTransformUtils.preCheckCast((com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite"), BaseMessage.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(baseMessage, dx.class)) {
            return (baseMessage.getBaseMessage() == null || baseMessage.getBaseMessage().roomId == this.a) ? false : true;
        }
        baseMessage.getBaseMessage().roomId = this.a;
        return false;
    }
}
