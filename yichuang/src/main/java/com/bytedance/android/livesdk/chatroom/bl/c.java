package com.bytedance.android.livesdk.chatroom.bl;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Observer;
import com.bytedance.android.livesdk.message.model.ap;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.BaseMessage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* compiled from: PlatformMessageHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public enum c {
    INSTANCE;

    private Queue<BaseMessage> b;
    private com.bytedance.android.livesdk.chatroom.event.d f;
    private Handler g;
    private Runnable h;
    private List<b> c = new ArrayList();
    private boolean d = false;
    private boolean e = false;
    private Map<String, a> i = new HashMap();

    /* compiled from: PlatformMessageHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface a {
        boolean pass();
    }

    /* compiled from: PlatformMessageHelper.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(BaseMessage baseMessage);
    }

    c() {
    }

    public static c valueOf(String str) {
        return (c) ZeusTransformUtils.preCheckCast(Enum.valueOf(c.class, str), c.class, "com.byted.broadcast.lite");
    }

    public void a(b bVar) {
        this.c.add((b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite"));
        this.b = new ArrayDeque();
        this.e = true;
        this.d = false;
        com.bytedance.android.livesdk.c_.a().a.observeForever(new Observer<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.bl.c.1
            public /* synthetic */ void onChanged(Object obj) {
                a((Boolean) ZeusTransformUtils.preCheckCast(obj, Boolean.class, "com.byted.broadcast.lite"));
            }

            public void a(Boolean bool) {
                if (bool.booleanValue()) {
                    return;
                }
                c.this.e();
            }
        });
    }

    public void a(boolean z, boolean z2, com.bytedance.android.livesdk.gift.effect.b.a aVar) {
        if (this.f == null) {
            this.f = new com.bytedance.android.livesdk.chatroom.event.d(z, z2, aVar);
        }
        this.f.a = z;
        this.f.b = z2;
        this.f.c = aVar;
        a("BigGiftPlay", new a() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$c$YbLZMGkveUbZq9HnkvG-DLdP5Dk
            @Override // com.bytedance.android.livesdk.chatroom.bl.c.a
            public final boolean pass() {
                boolean g;
                g = c.this.g();
                return g;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean g() {
        com.bytedance.android.livesdk.chatroom.event.d dVar = this.f;
        return dVar == null || dVar.b;
    }

    public void a(String str, a aVar) {
        this.i.put(str, (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(final Room room, final BaseMessage baseMessage) {
        if (ZeusTransformUtils.instanceOf(baseMessage, ap.class)) {
            if (a(room)) {
                Handler handler = this.g;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                this.h = null;
                a();
                return;
            }
            final ap apVar = (ap) ZeusTransformUtils.preCheckCast(baseMessage, ap.class, "com.byted.broadcast.lite");
            if (!this.e || this.b == null) {
                return;
            }
            if (this.g == null) {
                this.g = new Handler(Looper.getMainLooper());
            }
            if (this.h == null) {
                this.h = new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$c$cQeQRJwoL7e2n6fuiHPCVV9bwi8
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.a(room, apVar);
                    }
                };
            }
            if (!d()) {
                this.g.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.bl.-$$Lambda$c$aptn6H5_Fx-P9nWA3KPByWr10lM
                    @Override // java.lang.Runnable
                    public final void run() {
                        c.this.b(room, baseMessage);
                    }
                }, 2000);
            } else {
                this.g.postDelayed(this.h, 500);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Room room, ap apVar) {
        if (!a(room)) {
            a(apVar);
        }
        this.h = null;
    }

    public void a(BaseMessage baseMessage) {
        Queue<BaseMessage> queue;
        if (!this.e || baseMessage == null || (queue = this.b) == null) {
            return;
        }
        queue.offer(baseMessage);
        c();
    }

    private void c() {
        Queue<BaseMessage> queue = this.b;
        if (queue == null || queue.size() < 1 || this.c.size() == 0 || !this.e || this.d || !f()) {
            return;
        }
        this.d = true;
        BaseMessage baseMessage = (BaseMessage) ZeusTransformUtils.preCheckCast(this.b.poll(), BaseMessage.class, "com.byted.broadcast.lite");
        Iterator<b> it = this.c.iterator();
        while (it.hasNext()) {
            b bVar = (b) ZeusTransformUtils.preCheckCast(it.next(), b.class, "com.byted.broadcast.lite");
            if (bVar != null) {
                bVar.a(baseMessage);
            }
        }
    }

    private boolean d() {
        Iterator<a> it = this.i.values().iterator();
        while (it.hasNext()) {
            a aVar = (a) ZeusTransformUtils.preCheckCast(it.next(), a.class, "com.byted.broadcast.lite");
            if (aVar != null && !aVar.pass()) {
                return false;
            }
        }
        return true;
    }

    private boolean a(Room room) {
        if (room == null) {
            return false;
        }
        long followStatus = room.getOwner().getFollowInfo().getFollowStatus();
        return followStatus == 1 || followStatus == 2;
    }

    public void a() {
        this.d = false;
        c();
    }

    public void b() {
        this.c.clear();
        this.b = null;
        this.e = false;
        this.d = false;
        Handler handler = this.g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.g = null;
        this.h = null;
    }

    public void b(b bVar) {
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2 == null || this.c.contains(bVar2)) {
            return;
        }
        this.c.add(bVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        a();
    }

    private boolean f() {
        return !com.bytedance.android.livesdk.b_.a().d();
    }
}
