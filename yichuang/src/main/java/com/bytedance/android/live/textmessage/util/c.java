package com.bytedance.android.live.textmessage.util;

import com.bytedance.android.live.textmessage.g.a_.a;
import com.bytedance.android.livesdk.chatroom.textmessage.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayDeque;

/* compiled from: TextMessageCollection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class c<T extends b> {
    private ArrayDeque<T> a;
    private a<T> b;
    private final boolean c;
    private final int d;

    public c(boolean z, int i) {
        this.c = z;
        this.d = i;
        if (z) {
            this.b = new a<>(i, new e(), false);
        } else {
            this.a = new ArrayDeque<>(i);
        }
    }

    public void a(T t) {
        if (this.c) {
            this.b.add(t);
        } else if (this.a.size() < this.d) {
            this.a.add(t);
        }
    }

    public int a() {
        return this.c ? this.b.size() : this.a.size();
    }

    public boolean b() {
        return this.c ? this.b.isEmpty() : this.a.isEmpty();
    }

    public T c() {
        return (T) ZeusTransformUtils.preCheckCast(this.c ? this.b.pollFirst() : this.a.poll(), b.class, "com.byted.broadcast.lite");
    }
}
