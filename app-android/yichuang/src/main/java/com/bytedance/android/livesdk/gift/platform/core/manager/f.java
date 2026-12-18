package com.bytedance.android.livesdk.gift.platform.core.manager;

import android.os.SystemClock;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.livesdk.gift.model.Prop;
import com.bytedance.android.livesdk.gift.platform.core.api.PropApi;
import com.bytedance.android.livesdk.gift.platform.core.h;
import com.bytedance.android.livesdk.gift.platform.core.model.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PropManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class f {
    private static f a;
    private final List<Prop> b = new ArrayList();
    private final List<a> c = new ArrayList();
    private boolean d = false;

    /* compiled from: PropManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        void a();

        void a(List<Prop> list);
    }

    private f() {
    }

    public static synchronized f a() {
        f fVar;
        synchronized (glide.class) {
            if (a == null) {
                a = new f();
            }
            fVar = a;
        }
        return fVar;
    }

    public void a(List<Prop> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            Prop a2 = a(prop.id);
            if (a2 != null) {
                List<Prop> list3 = this.b;
                list3.set(list3.indexOf(a2), prop);
            }
        }
        Iterator<a> it2 = this.c.iterator();
        while (it2.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, "com.byted.broadcast.lite")).a(this.b);
        }
    }

    public Prop a(long j) {
        Iterator<Prop> it = this.b.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.id == j) {
                return prop;
            }
        }
        return null;
    }

    public void b(long j) {
        if (this.d) {
            return;
        }
        this.d = true;
        final long uptimeMillis = SystemClock.uptimeMillis();
        ((PropApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PropApi.class), PropApi.class, "com.byted.broadcast.lite")).getPropList(j).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$f$rWTD7eX7j4H65OOOAwLTnVwgCfc
            public final void accept(Object obj) {
                glide.this.a(uptimeMillis, (com.bytedance.android.live.network.response.d) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$f$-ZebnpHxJPWH30vAOTKprgcj_gs
            public final void accept(Object obj) {
                glide.this.a((Throwable) obj);
            }
        }, new Action() { // from class: com.bytedance.android.livesdk.gift.platform.core.manager.-$$Lambda$f$3UMDCigEC-vAG1OeJLNILQEdfdE
            public final void run() {
                glide.this.e();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(long j, com.bytedance.android.live.network.response.d dVar) throws Exception {
        this.b.clear();
        this.b.addAll(((g) ZeusTransformUtils.preCheckCast(dVar.data, g.class, "com.byted.broadcast.lite")).a());
        long currentTimeMillis = System.currentTimeMillis();
        long j2 = ((Extra) dVar.extra).now;
        Iterator<Prop> it = this.b.iterator();
        while (it.hasNext()) {
            ((Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite")).setNowTimeDiff((j2 - currentTimeMillis) / 1000);
        }
        Iterator<a> it2 = this.c.iterator();
        while (it2.hasNext()) {
            ((a) ZeusTransformUtils.preCheckCast(it2.next(), a.class, "com.byted.broadcast.lite")).a(this.b);
        }
        h.b(SystemClock.uptimeMillis() - j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Throwable th) throws Exception {
        if (ZeusTransformUtils.instanceOf(th, Exception.class)) {
            Iterator<a> it = this.c.iterator();
            while (it.hasNext()) {
                ((a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite")).a();
            }
        }
        this.d = false;
        h.b(th.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() throws Exception {
        this.d = false;
    }

    public void a(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (aVar2 == null || this.c.contains(aVar2)) {
            return;
        }
        this.c.add(aVar2);
    }

    public void b(a aVar) {
        a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
        if (aVar2 == null || !this.c.contains(aVar2)) {
            return;
        }
        this.c.remove(aVar2);
    }

    public boolean b() {
        if ((System.currentTimeMillis() / 86400000) - (((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.q.getValue(), Long.class, "com.byted.broadcast.lite")).longValue() / 86400000) < 1) {
            return false;
        }
        Iterator<Prop> it = this.b.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.nextExpire > 0 && prop.nextExpire - ((System.currentTimeMillis() / 1000) + prop.getNowTimeDiff()) < 86400) {
                com.bytedance.android.livesdk.ao.b.q.setValue(Long.valueOf(System.currentTimeMillis()));
                return true;
            }
        }
        return false;
    }

    public boolean c() {
        Set set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ah.getValue(), Set.class, "com.byted.broadcast.lite");
        Iterator<Prop> it = this.b.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.reddotTip && !set.contains(Long.valueOf(prop.id))) {
                return true;
            }
        }
        return ((Boolean) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.cI.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void d() {
        Set<Long> set = (Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.ah.getValue(), Set.class, "com.byted.broadcast.lite");
        Iterator<Prop> it = this.b.iterator();
        while (it.hasNext()) {
            Prop prop = (Prop) ZeusTransformUtils.preCheckCast(it.next(), Prop.class, "com.byted.broadcast.lite");
            if (prop.reddotTip && !set.contains(Long.valueOf(prop.id))) {
                set.add(Long.valueOf(prop.id));
            }
        }
        com.bytedance.android.livesdk.ao.b.ah.setValue(set);
        com.bytedance.android.livesdk.ao.b.cI.setValue(false);
    }
}
