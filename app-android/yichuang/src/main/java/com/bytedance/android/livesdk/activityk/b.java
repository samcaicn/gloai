package com.bytedance.android.livesdk.activityk;

import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.response.d;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskCompleteResult;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskResult;
import com.bytedance.android.livesdk.activityk.model.ActivityKTaskStateResult;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.j;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.c.v;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: ActivityKTaskPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends n<InterfaceC0038b> {
    private a a;
    private Room b;
    private String e = "";
    private String f;
    private boolean g;

    /* compiled from: ActivityKTaskPresenter.java */
    /* renamed from: com.bytedance.android.livesdk.activityk.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface InterfaceC0038b extends j {
        void b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(ActivityKTaskCompleteResult activityKTaskCompleteResult) throws Exception {
        return activityKTaskCompleteResult != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(ActivityKTaskStateResult activityKTaskStateResult) throws Exception {
        return activityKTaskStateResult != null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public String b() {
        return "ActivitykLuckyBoxPresenter";
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void a(InterfaceC0038b interfaceC0038b) {
        a2((InterfaceC0038b) ZeusTransformUtils.preCheckCast((j) ZeusTransformUtils.wrapperContextForParams(interfaceC0038b, j.class, "com.byted.broadcast.lite"), InterfaceC0038b.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a2((InterfaceC0038b) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), InterfaceC0038b.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: ActivityKTaskPresenter.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static class a {
        private ActivityKTaskResult a;
        private Observable<Integer> b;

        public Observable<Integer> a() {
            return this.b;
        }

        public boolean b() {
            if (c.a(System.currentTimeMillis(), ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.er.getValue(), Long.class, "com.byted.broadcast.lite")).longValue())) {
                return true;
            }
            com.bytedance.android.livesdk.ao.b.er.setValue(0L);
            return false;
        }

        public void c() {
            com.bytedance.android.livesdk.ao.b.er.setValue(Long.valueOf(System.currentTimeMillis()));
        }

        public ActivityKTaskResult d() {
            return this.a;
        }
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public void a2(InterfaceC0038b interfaceC0038b) {
        f user;
        super.a((b) ZeusTransformUtils.wrapperContextForParams(interfaceC0038b, InterfaceC0038b.class, "com.byted.broadcast.lite"));
        if (this.c != null) {
            this.b = (Room) ZeusTransformUtils.preCheckCast(this.c.e("data_room"), Room.class, "com.byted.broadcast.lite");
            this.g = ((Boolean) ZeusTransformUtils.preCheckCast(this.c.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        i a2 = h.a().a(s.class);
        if (a2 != null) {
            this.f = a2.a().containsKey("enter_from_merge") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite") : "";
            this.e = this.f + "-" + (a2.a().containsKey("enter_method") ? (String) ZeusTransformUtils.preCheckCast(a2.a().get("enter_method"), String.class, "com.byted.broadcast.lite") : "");
        }
        if ((e.a(IUserService.class) == null || (user = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user()) == null || user.d()) && !this.g) {
            f();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.n
    public void detachView() {
        this.a = null;
        super.detachView();
    }

    private void b(ActivityKTaskResult activityKTaskResult) {
        if (getViewInterface() == null) {
            return;
        }
        if (this.a == null) {
            this.a = new a();
        }
        if (activityKTaskResult.e()) {
            com.bytedance.android.livesdk.ao.b.eq.setValue(Long.valueOf(System.currentTimeMillis()));
        }
        this.a.a = activityKTaskResult;
        if (!activityKTaskResult.g()) {
            this.a.b = null;
        } else {
            final long a2 = a(activityKTaskResult);
            this.a.b = ((com.bytedance.android.livesdk.utils.c.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.utils.c.b.a(0L, 1L, TimeUnit.SECONDS).take(1 + a2).map(new Function() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$lahN82CyRjg-5y7sd-DxWPJRhC0
                public final Object apply(Object obj) {
                    Integer a3;
                    a3 = b.a(a2, (Long) obj);
                    return a3;
                }
            }).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.livesdk.utils.c.c.a()), com.bytedance.android.livesdk.utils.c.b.class, "com.byted.broadcast.lite")).a();
        }
        ((InterfaceC0038b) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0038b.class, "com.byted.broadcast.lite")).b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer a(long j, Long l) throws Exception {
        return Integer.valueOf((int) (j - l.longValue()));
    }

    private void f() {
        if ("live_merge_activity".equals(this.f) || !c.a(System.currentTimeMillis(), ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.eq.getValue(), Long.class, "com.byted.broadcast.lite")).longValue())) {
            com.bytedance.android.livesdk.ao.b.eq.setValue(0L);
            ((y) ZeusTransformUtils.preCheckCast(((ActivityKTaskService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(ActivityKTaskService.class), ActivityKTaskService.class, "com.byted.broadcast.lite")).fetchTaskInfo(this.e).filter(new Predicate() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$_8TjVbHt_aLODR4MvCyfCUDC2TY
                public final boolean test(Object obj) {
                    boolean b;
                    b = b.b((d) obj);
                    return b;
                }
            }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$88FuPsdvJfrW2ZoUEgWdi9PLPRw
                public final void accept(Object obj) {
                    b.this.a((d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$EOas2TxiQ4MYuToKISFl0C0rGV4
                public final void accept(Object obj) {
                    b.b((Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean b(d dVar) throws Exception {
        return (dVar == null || dVar.data == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(final d dVar) throws Exception {
        if (((ActivityKTaskResult) ZeusTransformUtils.preCheckCast(dVar.data, ActivityKTaskResult.class, "com.byted.broadcast.lite")).f()) {
            return;
        }
        ((y) ZeusTransformUtils.preCheckCast(((ActivityKTaskService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(ActivityKTaskService.class), ActivityKTaskService.class, "com.byted.broadcast.lite")).fetchTaskState("https://luckycat-ameboon.snssdk.com/luckycat/ameboon/v1/task/live/detail").filter(new Predicate() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$dkoIFTgxVmM9Llrluz3-QRhHCGU
            public final boolean test(Object obj) {
                boolean a2;
                a2 = b.a((ActivityKTaskStateResult) obj);
                return a2;
            }
        }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$-F8HFYtEqWuUs95OvGQ_Nqn7vWY
            public final void accept(Object obj) {
                b.this.a(dVar, (ActivityKTaskStateResult) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$0vPXpOS5ynS4UCLu-y--dvDKLwU
            public final void accept(Object obj) {
                b.c((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(d dVar, ActivityKTaskStateResult activityKTaskStateResult) throws Exception {
        if (activityKTaskStateResult.getC() != null) {
            if (activityKTaskStateResult.getC().getB()) {
                ((ActivityKTaskResult) ZeusTransformUtils.preCheckCast(dVar.data, ActivityKTaskResult.class, "com.byted.broadcast.lite")).a(2);
            }
            ((ActivityKTaskResult) ZeusTransformUtils.preCheckCast(dVar.data, ActivityKTaskResult.class, "com.byted.broadcast.lite")).a(activityKTaskStateResult.getC().getA());
            b((ActivityKTaskResult) ZeusTransformUtils.preCheckCast(dVar.data, ActivityKTaskResult.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        com.bytedance.android.live.core.c.f.a("ttlive_activityk_detail", 1, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        com.bytedance.android.live.core.c.f.a("ttlive_activityk_timing", 1, jSONObject);
    }

    public void a(Runnable runnable) {
        final Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        a aVar = this.a;
        if (aVar == null || aVar.a == null) {
            return;
        }
        if (!this.a.a.d()) {
            ((y) ZeusTransformUtils.preCheckCast(((ActivityKTaskService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b.a().a(ActivityKTaskService.class), ActivityKTaskService.class, "com.byted.broadcast.lite")).fetchTaskComplete("https://luckycat-ameboon.snssdk.com/luckycat/ameboon/v1/task/done/live").filter(new Predicate() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$MBTZSXs9JG-2ptAdEIiudApGWIs
                public final boolean test(Object obj) {
                    boolean a2;
                    a2 = b.a((ActivityKTaskCompleteResult) obj);
                    return a2;
                }
            }).compose(com.bytedance.android.live.core.rxutils.j.a()).as(q()), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$Aj7-yybYVzaLKsqJbh-BtZAEQWU
                public final void accept(Object obj) {
                    b.this.a(runnable2, (ActivityKTaskCompleteResult) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.livesdk.activityk.-$$Lambda$b$0W38Bb4nZWllkEpPfc9AYVJQr8Y
                public final void accept(Object obj) {
                    b.this.a(runnable2, (Throwable) obj);
                }
            });
        } else if (runnable2 != null) {
            runnable2.run();
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, ActivityKTaskCompleteResult activityKTaskCompleteResult) throws Exception {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        a aVar = this.a;
        if (aVar != null && aVar.a != null) {
            this.a.a.b(activityKTaskCompleteResult.getA());
            this.a.a.a(activityKTaskCompleteResult.c());
        }
        if (runnable2 != null) {
            if (activityKTaskCompleteResult.c()) {
                runnable2.run();
            } else {
                if (activityKTaskCompleteResult.getA() != 10007) {
                    g();
                }
                if (!TextUtils.isEmpty(activityKTaskCompleteResult.getB())) {
                    au.a(activityKTaskCompleteResult.getB());
                }
            }
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Runnable runnable, Throwable th) throws Exception {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_code", 1);
        com.bytedance.android.live.core.c.a.a(jSONObject, "error_msg", th.toString());
        com.bytedance.android.live.core.c.f.a("ttlive_activityk_upload", 1, jSONObject);
        if (this.a == null || runnable2 == null) {
            return;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_load_status_network_error, "string", "ttlive_core_load_status_network_error"));
    }

    public a a() {
        return this.a;
    }

    private void g() {
        this.a = null;
        if (((InterfaceC0038b) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0038b.class, "com.byted.broadcast.lite")) != null) {
            ((InterfaceC0038b) ZeusTransformUtils.preCheckCast(getViewInterface(), InterfaceC0038b.class, "com.byted.broadcast.lite")).b();
        }
    }

    public void c() {
        h.a().a("livesdk_countdown_show", new HashMap(), new Object[]{new s(), new v(), Room.class});
    }

    public void d() {
        HashMap hashMap = new HashMap();
        a aVar = this.a;
        if (aVar != null && aVar.a != null) {
            hashMap.put("received_type", String.valueOf(this.a.d().getH()));
        }
        h.a().a("livesdk_received_money_click", hashMap, new Object[]{new s(), new v(), Room.class});
    }

    public void e() {
        h.a().a("livesdk_received_money_show", new HashMap(), new Object[]{new s(), new v(), Room.class});
    }

    public long a(ActivityKTaskResult activityKTaskResult) {
        return Math.max(0L, activityKTaskResult.getC() - activityKTaskResult.getB());
    }
}
