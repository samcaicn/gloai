package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: InteractDialogPKMatchContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {

    /* compiled from: InteractDialogPKMatchContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class b extends b.AbstractC0119b<a> {
        public abstract void a(Room room, int i);

        public abstract void a(String str);

        public abstract void a(Throwable th);
    }

    /* compiled from: InteractDialogPKMatchContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends b.a<b> {
        public abstract void a();

        public abstract void a(long j);

        public abstract void a(Room room, long j, String str, int i, int i2);

        public abstract void b();

        public abstract boolean c();

        public a(b bVar) {
            super(bVar);
        }
    }
}
