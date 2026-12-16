package com.bytedance.android.livesdk.message;

import android.os.Message;
import android.util.Log;
import com.bytedance.android.livesdk.message.model.QueueFinishMessage;
import com.bytedance.android.livesdk.message.model.ba;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: MessagePriorityManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class i implements WeakHandler.IHandler {
    private static i c;
    private List<Long> e;
    private boolean i;
    private final List<LinkedList<d>> d = new ArrayList();
    private int f = -1;
    private final LinkedList<d> g = new LinkedList<>();
    private final List<e> h = new ArrayList();
    public boolean a = false;
    public boolean b = false;
    private boolean k = false;
    private WeakHandler j = new WeakHandler(this);

    private i() {
    }

    public static i a() {
        if (c == null) {
            synchronized (i.class) {
                if (c == null) {
                    c = new i();
                }
            }
        }
        return c;
    }

    public void a(boolean z) {
        this.k = z;
    }

    public void a(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        if (dVar2 == null) {
            return;
        }
        ba a = dVar2.a();
        if (dVar2.b()) {
            int i = this.f;
            if (i >= 0 && i < this.d.size()) {
                ((LinkedList) ZeusTransformUtils.preCheckCast(this.d.get(this.f), LinkedList.class, "com.byted.broadcast.lite")).add(dVar2);
            } else {
                this.g.add(dVar2);
            }
        } else if (a != null) {
            a(a.a);
            int i2 = a.c;
            this.f = (int) a.b;
            if (i2 < this.d.size() && i2 >= 0) {
                LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(this.d.get(i2), LinkedList.class, "com.byted.broadcast.lite");
                linkedList.add(dVar2);
                List<Long> list = this.e;
                if (list != null) {
                    long longValue = ((Long) ZeusTransformUtils.preCheckCast(list.get(i2), Long.class, "com.byted.broadcast.lite")).longValue();
                    if ((linkedList.size() > longValue && longValue >= 0) || (longValue < -1 && linkedList.size() > 200)) {
                        linkedList.remove();
                    }
                }
            } else {
                this.g.add(dVar2);
            }
        } else {
            this.g.add(dVar2);
        }
        Log.d("MessagePriorityManager", "receive msg: " + dVar2.c());
        if (this.i) {
            return;
        }
        b();
    }

    public void b() {
        if (this.a) {
            this.b = true;
            return;
        }
        this.i = false;
        this.b = false;
        this.j.removeMessages(0);
        d dVar = null;
        if (!this.g.isEmpty()) {
            dVar = (d) ZeusTransformUtils.preCheckCast(this.g.poll(), d.class, "com.byted.broadcast.lite");
        } else {
            Iterator<LinkedList<d>> it = this.d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(it.next(), LinkedList.class, "com.byted.broadcast.lite");
                if (!linkedList.isEmpty()) {
                    dVar = (d) ZeusTransformUtils.preCheckCast(linkedList.poll(), d.class, "com.byted.broadcast.lite");
                    break;
                }
            }
        }
        if (dVar == null) {
            QueueFinishMessage queueFinishMessage = new QueueFinishMessage();
            if (this.k) {
                Iterator<e> it2 = this.h.iterator();
                while (it2.hasNext() && !((e) ZeusTransformUtils.preCheckCast(it2.next(), e.class, "com.byted.broadcast.lite")).a(queueFinishMessage)) {
                }
            }
            Log.d("MessagePriorityManager", "consume msg: finish");
            return;
        }
        Log.d("MessagePriorityManager", "consume msg: " + dVar.c());
        Iterator<e> it3 = this.h.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            if (((e) ZeusTransformUtils.preCheckCast(it3.next(), e.class, "com.byted.broadcast.lite")).a(dVar)) {
                this.i = true;
                this.j.sendEmptyMessageDelayed(0, 30000L);
                break;
            }
        }
        if (this.i) {
            return;
        }
        b();
    }

    public void a(e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (this.h.contains(eVar2)) {
            return;
        }
        this.h.add(eVar2);
    }

    public void a(int i, e eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        if (this.h.contains(eVar2)) {
            return;
        }
        this.h.add(i, eVar2);
    }

    public void b(e eVar) {
        this.h.remove((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"));
        if (this.h.isEmpty()) {
            this.e = null;
            this.d.clear();
            this.f = -1;
            this.g.clear();
            this.i = false;
            this.a = false;
            this.b = false;
        }
    }

    public void c() {
        Iterator<LinkedList<d>> it = this.d.iterator();
        while (it.hasNext()) {
            LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(it.next(), LinkedList.class, "com.byted.broadcast.lite");
            if (!Lists.isEmpty(linkedList)) {
                linkedList.clear();
            }
        }
        this.i = false;
        this.a = false;
        this.b = false;
    }

    private void a(List<Long> list) {
        List<Long> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (!Lists.isEmpty(this.d) || Lists.isEmpty(list2)) {
            return;
        }
        this.e = list2;
        for (int i = 0; i < this.e.size(); i++) {
            if (i >= this.d.size()) {
                this.d.add(new LinkedList<>());
            } else {
                LinkedList linkedList = (LinkedList) ZeusTransformUtils.preCheckCast(this.d.get(i), LinkedList.class, "com.byted.broadcast.lite");
                int longValue = (int) ((Long) ZeusTransformUtils.preCheckCast(this.e.get(i), Long.class, "com.byted.broadcast.lite")).longValue();
                if (longValue != -1) {
                    if (longValue < -1) {
                        longValue = 200;
                    }
                    if (linkedList.size() >= longValue) {
                        for (int size = (linkedList.size() - longValue) + 1; size > 0; size--) {
                            linkedList.remove();
                        }
                    }
                }
            }
        }
    }

    public void d() {
        this.a = false;
    }

    public void handleMsg(Message message) {
        if (message.what != 0) {
            return;
        }
        b();
    }
}
