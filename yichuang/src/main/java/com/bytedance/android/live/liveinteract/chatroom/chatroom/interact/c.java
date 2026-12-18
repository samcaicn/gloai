package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact;

import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;

/* compiled from: LinkMonitorUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    public static void a(int i, int i2, Object obj, String str, String str2, String str3) {
        com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
        String str4 = h.o + "";
        String str5 = h.f4368c + "";
        String str6 = h.e + "";
        if (i == 0) {
            com.bytedance.android.live.liveinteract.api.c_.c.a(str, str2, str3, str4, str5, str6);
        } else {
            com.bytedance.android.live.liveinteract.api.c_.c.a(i2, obj.toString(), str, str2, str3, str4, str5, str6);
        }
    }

    public static void a(String str, int i, int i2) {
        ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).reportStartLinkStatus(str.toLowerCase(), i, i2).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$c$9QAUFVGMKsLz0DBSVUdbkq19i3M
            public final void accept(Object obj) {
                c.a((com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.-$$Lambda$c$nchhSVZaHLSYG22a6M44htohqC0
            public final void accept(Object obj) {
                c.a((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.e("link", th.toString());
    }
}
