package com.bytedance.android.livesdk.chatroom.presenter;

import com.bytedance.android.livesdk.chatroom.api.GuardApi;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Consumer;

/* compiled from: GuardPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g extends n<a> {

    /* compiled from: GuardPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a extends com.bytedance.android.livesdk.chatroom.viewmodule.j {
        void a(com.bytedance.android.livesdk.chatroom.model.a aVar);

        void a(com.bytedance.android.livesdk.chatroom.model.e eVar);

        void d_(Throwable th);
    }

    public void a(String str) {
        ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(((GuardApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(GuardApi.class), GuardApi.class, "com.byted.broadcast.lite")).getAnchorGuardInfo(str, 0L, 1L).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(3L).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$g$chRSR_7Zc1MO4CJ5hSm1NvzQDzE
            public final void accept(Object obj) {
                g.this.b((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$g$WtrDCtc-VS_QZLuDuCfZEqateKo
            public final void accept(Object obj) {
                g.this.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (getViewInterface() == null || dVar == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.chatroom.model.a) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(Throwable th) throws Exception {
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d_(th);
        }
    }

    public void b(String str) {
        ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(((GuardApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(GuardApi.class), GuardApi.class, "com.byted.broadcast.lite")).getAudienceGuardInfo(str).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a(3L).compose(com.bytedance.android.live.core.rxutils.j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$g$hwHSAUcRg3pI306p4gg6UpWsMy4
            public final void accept(Object obj) {
                g.this.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.presenter.-$$Lambda$g$e_FMEBeq8_soQ4st9OZYJp1BKcA
            public final void accept(Object obj) {
                g.this.b((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        if (getViewInterface() == null || dVar == null) {
            return;
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).a((com.bytedance.android.livesdk.chatroom.model.e) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.chatroom.model.e.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Throwable th) throws Exception {
        if (getViewInterface() != null) {
            ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, "com.byted.broadcast.lite")).d_(th);
        }
    }
}
