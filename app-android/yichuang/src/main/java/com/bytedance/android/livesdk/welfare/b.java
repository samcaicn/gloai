package com.bytedance.android.livesdk.welfare;

import com.bytedance.android.live.core.c.f;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.livesdk.chatroom.e;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.v;
import com.bytedance.android.livesdk.welfare.model.WelfareLuckyBoxResult;
import com.bytedance.android.livesdk.welfare.model.WelfareLuckyBoxStateResult;
import com.bytedance.android.livesdk.welfare.model.WelfareLuckyBoxUploadResult;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: WelfareLuckyBoxPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends n<a> {
    private C0018b a;
    private Room b;
    private String e;
    private String f;

    /* compiled from: WelfareLuckyBoxPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a extends j {
        void c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(WelfareLuckyBoxStateResult welfareLuckyBoxStateResult) throws Exception {
        return welfareLuckyBoxStateResult != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(WelfareLuckyBoxUploadResult welfareLuckyBoxUploadResult) throws Exception {
        return welfareLuckyBoxUploadResult != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    public String b() {
        return "WelfareLuckyBoxPresenter";
    }

    public /* synthetic */ void a(j jVar) {
        a((a) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(jVar, j.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((a) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: WelfareLuckyBoxPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.welfare.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0018b {
        private static int b = 0;
        private static boolean c = false;
        private WelfareLuckyBoxResult a;
        private Observable<Integer> d;

        public Observable<Integer> a() {
            return this.d;
        }

        public boolean b() {
            int b2 = e.a().b();
            if (b != b2) {
                b = b2;
                c = false;
            }
            return c;
        }

        public void c() {
            c = true;
        }

        public WelfareLuckyBoxResult d() {
            return this.a;
        }
    }

    public void a(a aVar) {
        super.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.b = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        i a2 = h.a().a(s.class);
        this.f = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
        this.e = this.f + Constants.KEY_SEPARATOR + (a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "");
        f();
    }

    public void detachView() {
        this.a = null;
        super.detachView();
    }

    private void b(WelfareLuckyBoxResult welfareLuckyBoxResult) {
        if (getViewInterface() == null) {
            return;
        }
        if (this.a == null) {
            this.a = new C0018b();
        }
        if (welfareLuckyBoxResult.e()) {
            com.bytedance.android.livesdk.ao.b.cw.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        this.a.a = welfareLuckyBoxResult;
        if (!welfareLuckyBoxResult.g()) {
            this.a.d = null;
        } else {
            final long a2 = a(welfareLuckyBoxResult);
            this.a.d = ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(1 + a2).map(new Function() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$oyPv-9FrwI6KinJu5uUUzcfvYCE
                public final Object apply(Object obj) {
                    Integer a3;
                    a3 = b.a(a2, (Long) obj);
                    return a3;
                }
            }).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        ((a) ZeusTransformUtils.preCheckCast(getViewInterface(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(long j, Long l) throws Exception {
        return Integer.valueOf((int) (j - l.longValue()));
    }

    private void f() {
        if ("event_welfare".equals(this.f) || !a(System.currentTimeMillis(), ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cw.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue())) {
            com.bytedance.android.livesdk.ao.b.cw.setValue(0L);
            ((y) ZeusTransformUtils.preCheckCast(((WelfareRedPacketService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(WelfareRedPacketService.class), WelfareRedPacketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fetchLuckyState(this.e).filter(new Predicate() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$qZbYoQLwu2bZKzpbtiWf7zS8_DY
                public final boolean test(Object obj) {
                    boolean c;
                    c = b.c((d) obj);
                    return c;
                }
            }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$0an0P9uzX_Q6nnIXPIFljcgCfR8
                public final void accept(Object obj) {
                    b.this.b((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$x5PIHOBbQv6_78wqlyxYdKW05RI
                public final void accept(Object obj) {
                    b.c((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(d dVar) throws Exception {
        return (dVar == null || dVar.data == null) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(final d dVar) throws Exception {
        if (((WelfareLuckyBoxResult) ZeusTransformUtils.preCheckCast(dVar.data, WelfareLuckyBoxResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f()) {
            return;
        }
        ((y) ZeusTransformUtils.preCheckCast(((WelfareRedPacketService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(WelfareRedPacketService.class), WelfareRedPacketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fetchRedPacketState("https://luckycat-ameboon.snssdk.com/luckycat/ameboon/v1/task/live/detail").filter(new Predicate() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$GhxD9QixiNMEw3haSYfttTIsmhA
            public final boolean test(Object obj) {
                boolean a2;
                a2 = b.a((WelfareLuckyBoxStateResult) obj);
                return a2;
            }
        }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$V8WY5TcBmxDZ7hWG2t8Kastg7vQ
            public final void accept(Object obj) {
                b.this.a(dVar, (WelfareLuckyBoxStateResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$ZC_yhPVMoKbYvLFg0VgfSEQBhCA
            public final void accept(Object obj) {
                b.d((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, WelfareLuckyBoxStateResult welfareLuckyBoxStateResult) throws Exception {
        if (welfareLuckyBoxStateResult.getC().getB()) {
            ((WelfareLuckyBoxResult) ZeusTransformUtils.preCheckCast(dVar.data, WelfareLuckyBoxResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(2);
        }
        ((WelfareLuckyBoxResult) ZeusTransformUtils.preCheckCast(dVar.data, WelfareLuckyBoxResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(welfareLuckyBoxStateResult.getC().getA());
        b((WelfareLuckyBoxResult) ZeusTransformUtils.preCheckCast(dVar.data, WelfareLuckyBoxResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        f.a("ttlive_welfare_red_packet_detail", 1, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        f.a("ttlive_welfare_red_packet_timing", 1, jSONObject);
    }

    public void a(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        C0018b c0018b = this.a;
        if (c0018b == null || c0018b.a == null) {
            return;
        }
        if (!this.a.a.d()) {
            ((y) ZeusTransformUtils.preCheckCast(((WelfareRedPacketService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(WelfareRedPacketService.class), WelfareRedPacketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).fetchRedPacketComplete("https://luckycat-ameboon.snssdk.com/luckycat/ameboon/v1/task/done/live").filter(new Predicate() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$f3uWmiV0PgNCfTWL4obHzyJJGvg
                public final boolean test(Object obj) {
                    boolean a2;
                    a2 = b.a((WelfareLuckyBoxUploadResult) obj);
                    return a2;
                }
            }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$GRXgB5QrK1EmgFNcXpakSWRKPe8
                public final void accept(Object obj) {
                    b.this.a(runnable2, (WelfareLuckyBoxUploadResult) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$s4G3YpoAMwrKWsjzLh5cLxs6vvc
                public final void accept(Object obj) {
                    b.this.a(runnable2, (Throwable) obj);
                }
            });
        } else if (runnable2 != null) {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, WelfareLuckyBoxUploadResult welfareLuckyBoxUploadResult) throws Exception {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        C0018b c0018b = this.a;
        if (c0018b == null || c0018b.a == null) {
            return;
        }
        this.a.a.a(welfareLuckyBoxUploadResult.a());
        if (runnable2 != null) {
            runnable2.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, Throwable th) throws Exception {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        f.a("ttlive_welfare_red_packet_upload", 1, jSONObject);
        if (this.a == null || runnable2 == null) {
            return;
        }
        runnable2.run();
    }

    public C0018b a() {
        return this.a;
    }

    public void c() {
        if (this.b == null) {
            return;
        }
        ((y) ZeusTransformUtils.preCheckCast(((WelfareRedPacketService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(WelfareRedPacketService.class), WelfareRedPacketService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).postShark(this.b.getOwnerUserId()).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$nkg8iLjT9Hcechp5t05rOjSZh8U
            public final void accept(Object obj) {
                b.a((d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.welfare.-$$Lambda$b$vsEnTHJu3wj3MwAmVNeAiQxJGGE
            public final void accept(Object obj) {
                b.b((Throwable) obj);
            }
        });
    }

    public void d() {
        h.a().a("livesdk_eventwelfarepacket_show", new HashMap(), new s(), new v(), Room.class);
    }

    public void e() {
        h.a().a("livesdk_eventwelfarepacket_click", new HashMap(), new s(), new v(), Room.class);
    }

    public long a(WelfareLuckyBoxResult welfareLuckyBoxResult) {
        return Math.max(0L, welfareLuckyBoxResult.getC() - welfareLuckyBoxResult.getB());
    }

    public static boolean a(long j, long j2) {
        long j3 = j - j2;
        return j3 < DateDef.DAY && j3 > -86400000 && a(j) == a(j2);
    }

    private static long a(long j) {
        return j / DateDef.DAY;
    }
}
