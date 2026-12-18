package com.bytedance.android.livesdk.chatroom.widget;

import android.content.Context;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.message.model.em;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class ToastWidget extends LiveRecyclableWidget implements com.ss.ugc.live.b.a.c_.g {
    protected com.ss.ugc.live.b.a.c_.d a;

    public void a(Object[] objArr) {
    }

    public void b(Object[] objArr) {
        if (this.dataCenter == null) {
            return;
        }
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_message_manager"), com.ss.ugc.live.b.a.c_.d.class, "com.byted.broadcast.lite");
        this.a = dVar;
        dVar.a(MessageType.TOAST_MESSAGE.getIntType(), this);
    }

    public void a_() {
        com.ss.ugc.live.b.a.c_.d dVar = this.a;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar2, em.class)) {
            em emVar = (em) ZeusTransformUtils.preCheckCast(bVar2, em.class, "com.byted.broadcast.lite");
            com.bytedance.android.uicomponent.c.b.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), emVar.a(), 0, false);
            au.a(emVar.a());
        }
    }
}
