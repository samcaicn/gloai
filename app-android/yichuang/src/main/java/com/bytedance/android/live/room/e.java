package com.bytedance.android.live.room;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdk.message.model.dp;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;

/* compiled from: IInteractionFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface e {

    /* compiled from: IInteractionFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static abstract class a {
        public void a(int i) {
        }

        public void a(dp dpVar) {
        }
    }

    /* compiled from: IInteractionFragment.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public interface b {
        void a(long j, long j2);
    }

    void a(int i);

    void a(i iVar);

    void a(RoomContext roomContext);

    void a(LiveMode liveMode);

    void a(com.bytedance.ies.sdk.widgets.a aVar, boolean z, a aVar2, EnterRoomExtra enterRoomExtra);

    void a(Runnable runnable);

    void a(String str);

    boolean a(Runnable runnable, boolean z);

    void b();

    void c();

    Fragment d();

    boolean e();

    View f();

    View g();

    boolean h();

    void onActivityResult(int i, int i2, Intent intent);

    void setArguments(Bundle bundle);
}
