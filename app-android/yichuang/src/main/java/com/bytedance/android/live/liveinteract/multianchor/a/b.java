package com.bytedance.android.live.liveinteract.multianchor.a;

import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.livesdk.chatroom.g.a.u;
import com.bytedance.android.livesdk.chatroom.g.a.x;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: AnchorLinkUserListContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b {

    /* compiled from: AnchorLinkUserListContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a(Room room, int i);

        void a(Room room, int i, u uVar, int i2);

        void b(Room room, int i, u uVar, int i2);
    }

    /* compiled from: AnchorLinkUserListContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class c extends b.AbstractC0119b<AbstractC0125b> {
        public abstract void a(x xVar, com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.f.c cVar);

        public abstract void a(Throwable th);
    }

    /* compiled from: AnchorLinkUserListContract.java */
    /* renamed from: com.bytedance.android.live.liveinteract.multianchor.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class AbstractC0125b extends b.a<c> {
        public abstract void a(int i, boolean z);

        public AbstractC0125b(c cVar) {
            super(cVar);
        }
    }
}
