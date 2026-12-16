package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.common.d;
import com.bytedance.android.livesdk.common.e;

/* compiled from: LinkWindowContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n {

    /* compiled from: LinkWindowContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends d<b> {
        public abstract User a();

        public abstract void a(int i);

        public abstract void a(long j);

        public abstract void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar);

        public abstract String b();

        public abstract String c();

        public abstract boolean d();

        public abstract com.bytedance.android.live.liveinteract.plantform.model.d e();
    }

    /* compiled from: LinkWindowContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b extends e {
        void a(long j);

        void a(com.bytedance.android.live.liveinteract.plantform.model.d dVar);

        void a(boolean z);

        void setVisibility(boolean z);
    }
}
