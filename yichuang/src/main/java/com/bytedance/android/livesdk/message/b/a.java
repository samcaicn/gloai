package com.bytedance.android.livesdk.message.b;

import android.text.TextUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.message.model.eg;
import com.bytedance.android.livesdk.message.model.s;
import com.bytedance.android.livesdk.log.m;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ChatInterceptor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a implements com.ss.ugc.live.b.a.c_.a {
    private String a;

    public boolean a(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        ZeusTransformUtils.instanceOf(bVar2, eg.class);
        if (!ZeusTransformUtils.instanceOf(bVar2, s.class)) {
            return false;
        }
        s sVar = (s) ZeusTransformUtils.preCheckCast(bVar2, s.class, "com.byted.broadcast.lite");
        if (TextUtils.isEmpty(this.a)) {
            this.a = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
        }
        if (sVar.b() != null) {
            return sVar.b() != null && TextUtils.equals(this.a, sVar.b().getId());
        }
        new m().a("content", sVar.a()).a("support_display_text", String.valueOf(sVar.supportDisplayText())).a("client_user_id", String.valueOf(this.a)).a("chat_message_exception_log", 0);
        return true;
    }
}
