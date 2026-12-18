package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_;

import android.app.Activity;
import android.text.TextUtils;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.data.LinkAutoMatchModel;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.LinkBannedUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.LinkPKApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.b;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: AutoMatchManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a implements b {

    /* renamed from: a, reason: collision with root package name */
    private static a f5011a;
    private Disposable d;
    private int g;
    private boolean e = false;
    private boolean f = false;

    /* renamed from: c, reason: collision with root package name */
    private int f5013c = 60;

    /* renamed from: b, reason: collision with root package name */
    private final List<b.a> f5012b = new LinkedList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(com.bytedance.android.live.network.response.d dVar) throws Exception {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f5011a == null) {
                f5011a = new a();
            }
            aVar = f5011a;
        }
        return aVar;
    }

    private a() {
    }

    public void a(long j) {
        a(j, false);
    }

    public void a(final long j, final boolean z) {
        this.e = true;
        this.f = z;
        this.g = com.bytedance.android.live.linkpk.c.h().N;
        Iterator<b.a> it = this.f5012b.iterator();
        while (it.hasNext() && !((b.a) ZeusTransformUtils.preCheckCast(it.next(), b.a.class, "com.byted.broadcast.lite")).a()) {
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
            this.d = null;
        }
        int i = 3;
        if (this.g == 2) {
            this.f5013c = (((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PK_AUTO_MATCH_TIME.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() / 3) + 1;
        } else {
            this.f5013c = 60;
        }
        if (z) {
            this.f5013c = ((Integer) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_PK_SPEED_MATCH_WAIT_TIME.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue();
            i = 1;
        }
        this.d = com.bytedance.android.livesdk.utils.c.b.a(0L, i, TimeUnit.SECONDS).take(this.f5013c + 1).map(new Function() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$uzjpbd189hBTBdqL-VTgppfYJA4
            public final Object apply(Object obj) {
                Long a2;
                a2 = a.this.a((Long) obj);
                return a2;
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$BQKuKo1t9SA3lhPePinMvCJQiLs
            public final void accept(Object obj) {
                a.this.a(j, z, (Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Long a(Long l) throws Exception {
        return Long.valueOf(this.f5013c - l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, boolean z, Long l) throws Exception {
        a(j, l.longValue(), z);
    }

    public void b() {
        a(false);
    }

    public void a(boolean z) {
        if (this.e) {
            com.bytedance.android.live.linkpk.c.h().bd = false;
            this.e = false;
            this.f = false;
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
                this.d = null;
            }
            ((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).cancleMatch().subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$wwkfOPGztQnEfwL6jzeGa7mBy2U
                public final void accept(Object obj) {
                    a.b((com.bytedance.android.live.network.response.d) obj);
                }
            }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$2PhDNvJb7m-IG0Fzuq6ShXxCOrE
                public final void accept(Object obj) {
                    a.b((Throwable) obj);
                }
            });
            Iterator<b.a> it = this.f5012b.iterator();
            while (it.hasNext() && !((b.a) ZeusTransformUtils.preCheckCast(it.next(), b.a.class, "com.byted.broadcast.lite")).a(z)) {
            }
        }
    }

    public void a(b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        a(aVar2, this.f5012b.size());
    }

    public void a(b.a aVar, int i) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (aVar2 == null) {
            return;
        }
        if (this.f5012b.size() < i) {
            i = this.f5012b.size();
        }
        this.f5012b.add(i, aVar2);
    }

    public void b(b.a aVar) {
        b.a aVar2 = (b.a) ZeusTransformUtils.wrapperContextForParams(aVar, b.a.class, "com.byted.broadcast.lite");
        if (aVar2 != null && this.f5012b.contains(aVar2)) {
            this.f5012b.remove(aVar2);
        }
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    private void a(long j, final long j2, final boolean z) {
        int i = j2 == ((long) this.f5013c) ? 1 : 0;
        final long currentTimeMillis = System.currentTimeMillis();
        final int i2 = i;
        ((LinkPKApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkPKApi.class), LinkPKApi.class, "com.byted.broadcast.lite")).autoMatch(j, i, com.bytedance.android.live.linkpk.c.h().N, (com.bytedance.android.live.linkpk.c.h().N == 2 && com.bytedance.android.live.linkpk.c.h().Q == 1) ? 1 : 0, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$87Ap3Lw6loCxfl1aYPYs4E5JZ1o
            public final void accept(Object obj) {
                a.this.a(i2, j2, z, (com.bytedance.android.live.network.response.b) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$mYmAEmnFsb-NI3fb7G8Ml42bHO8
            public final void accept(Object obj) {
                a.this.a(currentTimeMillis, z, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i, long j, boolean z, com.bytedance.android.live.network.response.b bVar) throws Exception {
        if (bVar.statusCode == 0) {
            LinkAutoMatchModel linkAutoMatchModel = (LinkAutoMatchModel) ZeusTransformUtils.preCheckCast(bVar.data, LinkAutoMatchModel.class, "com.byted.broadcast.lite");
            if (i == 1) {
                com.bytedance.android.live.linkpk.c.h().bd = linkAutoMatchModel.isCanHighWay();
                if (bVar.extra != null && ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c.class, "com.byted.broadcast.lite")).f5038a != null) {
                    com.bytedance.android.live.linkpk.c.h().d(((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c.class, "com.byted.broadcast.lite")).f5038a.f5036a);
                }
            }
            if (linkAutoMatchModel.getRivalRoom() == null) {
                if (j == 0) {
                    com.bytedance.android.live.linkpk.c.h().bd = false;
                    this.e = false;
                    this.f = false;
                    Iterator<b.a> it = this.f5012b.iterator();
                    while (it.hasNext() && !((b.a) ZeusTransformUtils.preCheckCast(it.next(), b.a.class, "com.byted.broadcast.lite")).a(z, true)) {
                    }
                    return;
                }
                Iterator<b.a> it2 = this.f5012b.iterator();
                while (it2.hasNext()) {
                    if (((b.a) ZeusTransformUtils.preCheckCast(it2.next(), b.a.class, "com.byted.broadcast.lite")).a(linkAutoMatchModel, i == 1, z)) {
                        return;
                    }
                }
                return;
            }
            com.bytedance.android.live.linkpk.c.h().bd = false;
            this.e = false;
            this.f = false;
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
                this.d = null;
            }
            if (bVar.extra != null && ((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c.class, "com.byted.broadcast.lite")).f5038a != null) {
                com.bytedance.android.live.linkpk.c.h().d(((com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c) ZeusTransformUtils.preCheckCast(bVar.extra, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f_.c.class, "com.byted.broadcast.lite")).f5038a.f5036a);
            }
            Iterator<b.a> it3 = this.f5012b.iterator();
            while (it3.hasNext() && !((b.a) ZeusTransformUtils.preCheckCast(it3.next(), b.a.class, "com.byted.broadcast.lite")).a(linkAutoMatchModel)) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th, long j, boolean z) {
        com.bytedance.android.live.linkpk.c.h().Q = 0L;
        boolean z2 = false;
        com.bytedance.android.live.linkpk.c.h().bd = false;
        this.e = false;
        this.f = false;
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
            this.d = null;
        }
        if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c_.b.class)) {
            com.bytedance.android.live.base.c_.b bVar = (com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite");
            if (bVar.b() == 31012) {
                ((LinkApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LinkApi.class), LinkApi.class, "com.byted.broadcast.lite")).getLatestBanRecord(14L).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$3zP2VipRH0ZZbqb5cZ_ofH_EA4U
                    public final void accept(Object obj) {
                        a.a((com.bytedance.android.live.network.response.d) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.d_.-$$Lambda$a$N8PYejKBacTzRqAY-uJiS69rnJM
                    public final void accept(Object obj) {
                        a.a((Throwable) obj);
                    }
                });
            } else if (TextUtils.isEmpty(bVar.c())) {
                z2 = true;
            } else {
                au.a(bVar.c());
            }
            Iterator<b.a> it = this.f5012b.iterator();
            while (it.hasNext()) {
                b.a aVar = (b.a) ZeusTransformUtils.preCheckCast(it.next(), b.a.class, "com.byted.broadcast.lite");
                if (aVar.a((com.bytedance.android.live.base.c_.b) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c_.b.class, "com.byted.broadcast.lite"), z) || aVar.a(z, z2)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.bytedance.android.live.network.response.d dVar) throws Exception {
        LinkBannedUtil.f4580a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostApp) ZeusTransformUtils.preCheckCast(e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite")).getCurrentActivity(), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), dVar, ZeusTransformUtils.mapRes(R.string.ttlive_pk_interact_ban_title, "string", "ttlive_pk_interact_ban_title"), ZeusTransformUtils.mapRes(R.string.ttlive_pk_ban_time_left_content, "string", "ttlive_pk_ban_time_left_content"), PkFeedbackDialog.f4617b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        com.bytedance.android.live.core.b_.a.e("link", th.toString());
    }
}
