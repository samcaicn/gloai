package com.bytedance.android.livesdk.message.b;

import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.dc;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PrivilegeMessageInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class d implements com.ss.ugc.live.b.a.c_.a {
    private String a = "";

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        String str;
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(bVar2, dc.class)) {
            return false;
        }
        dc dcVar = (dc) ZeusTransformUtils.preCheckCast(bVar2, dc.class, "com.byted.broadcast.lite");
        if (this.a.isEmpty()) {
            this.a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        }
        if (dcVar.a == null) {
            return true;
        }
        return (dcVar.a == null || (str = this.a) == null || !str.equals(dcVar.a.getId())) ? false : true;
    }
}
