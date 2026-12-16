package com.bytedance.android.livesdk.official.taskpacket;

import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.message.model.de;
import com.bytedance.android.livesdk.message.model.df;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.android.common.util.UrlBuilder;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONObject;

/* compiled from: DouyinOfficialTaskPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a extends n<b> implements g {
    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(b bVar) {
        a2((b) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(bVar, j.class, "com.byted.broadcast.lite"), b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((b) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), b.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(b bVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
        if (this.d != null) {
            this.d.a(MessageType.DOUYIN_OFFICIAL_TASK_INFO.getIntType(), this);
            this.d.a(MessageType.D_H5_MESSAGE.getIntType(), this);
        }
    }

    public void onMessage(com.ss.ugc.live.b.a.a.b bVar) {
        com.ss.ugc.live.b.a.a.b bVar2 = (com.ss.ugc.live.b.a.a.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.ss.ugc.live.b.a.a.b.class, "com.byted.broadcast.lite");
        if (getViewInterface() == null || bVar2 == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(bVar2, df.class)) {
            df dfVar = (df) ZeusTransformUtils.preCheckCast(bVar2, df.class, "com.byted.broadcast.lite");
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a(dfVar.c);
            if (!TextUtils.isEmpty(dfVar.b) && dfVar.h != 1) {
                UrlBuilder urlBuilder = new UrlBuilder(dfVar.b);
                urlBuilder.addParam("award_type", dfVar.g);
                urlBuilder.addParam("count", dfVar.a);
                urlBuilder.addParam("fallback_context", dfVar.d);
                urlBuilder.addParam("task_id", dfVar.h);
                ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).a(urlBuilder.build());
            }
            try {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.android.live.core.c.a.a(jSONObject, "dtask_info", new JSONObject(GsonHelper.get().toJson(dfVar)));
                f.a("ttlive_dtask_info_receive", 1, jSONObject);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        if (ZeusTransformUtils.instanceOf(bVar2, de.class)) {
            ((b) ZeusTransformUtils.preCheckCast(getViewInterface(), b.class, "com.byted.broadcast.lite")).b(((de) ZeusTransformUtils.preCheckCast(bVar2, de.class, "com.byted.broadcast.lite")).a);
        }
    }
}
