package com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.contract.b;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: LinkDialogContract.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class m {

    /* compiled from: LinkDialogContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void a();
    }

    /* compiled from: LinkDialogContract.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface b {
        void a();

        void a(b.AbstractC0119b abstractC0119b);

        void a(boolean z);

        View b();

        View c();

        Room d();

        void dismiss();

        LifecycleOwner e();
    }
}
