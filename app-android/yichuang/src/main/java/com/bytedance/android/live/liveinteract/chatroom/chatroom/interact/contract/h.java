package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.viewholder.d;
import com.bytedance.android.livesdk.chatroom.g_.a_.j;
import com.bytedance.android.livesdk.chatroom.g_.a_.u;
import com.bytedance.android.livesdk.chatroom.g_.a_.w;
import com.bytedance.android.livesdk.chatroom.g_.a_.z;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: InteractDialogPKUserListContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class h {

    /* compiled from: InteractDialogPKUserListContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(Room room, int i, u uVar, int i2, j jVar, d.a aVar);
    }

    /* compiled from: InteractDialogPKUserListContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class c extends b.AbstractC0119b<b> {
        public abstract void a(long j);

        public abstract void a(w wVar, boolean z, boolean z2, int i);

        public abstract void a(Room room);

        public abstract void a(Room room, Throwable th);

        public abstract void a(Throwable th);
    }

    /* compiled from: InteractDialogPKUserListContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class b extends b.a<c> {
        public abstract void a(int i, boolean z, boolean z2, int i2);

        public abstract void a(long j, long j2, Room room);

        public abstract void a(z zVar);

        public abstract void a(Room room, long j, String str, int i, int i2, u uVar, int i3, d.a aVar);

        public b(c cVar) {
            super(cVar);
        }
    }
}
