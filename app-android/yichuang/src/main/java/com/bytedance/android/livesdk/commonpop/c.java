package com.bytedance.android.livesdk.commonpop;

import android.text.TextUtils;
import com.bytedance.android.live.core.monitor.f;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.x;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.b.a.c_.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: CommonPopupPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c extends n<d> implements g {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(d dVar) {
        a2((d) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(dVar, j.class, "com.byted.broadcast.lite"), d.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((d) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), d.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(d dVar) {
        super.a((c) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.COMMON_POPUP_MESSAGE.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a_.b bVar) {
        com.ss.ugc.live.b.a.a_.b bVar2 = (com.ss.ugc.live.b.a.a_.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a_.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null || !ZeusTransformUtils.instanceOf(bVar2, x.class)) {
            return;
        }
        x xVar = (x) ZeusTransformUtils.preCheckCast(bVar2, x.class, "com.byted.broadcast.lite");
        boolean z = xVar.b;
        boolean booleanValue = this.c != null ? ((Boolean) ZeusTransformUtils.preCheckCast(this.c.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue() : false;
        if (TextUtils.isEmpty(xVar.a) || getViewInterface() == null) {
            return;
        }
        if (z || !booleanValue) {
            glide.a("ttlive_show_common_dialog", 0, new JSONObject());
            ((d) ZeusTransformUtils.preCheckCast(getViewInterface(), d.class, "com.byted.broadcast.lite")).a(xVar.a);
            try {
                com.bytedance.android.live.core.b_.a.b("COMMON_POPUP_DIALOG_SHOW", xVar.a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
