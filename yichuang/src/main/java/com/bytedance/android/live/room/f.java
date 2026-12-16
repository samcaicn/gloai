package com.bytedance.android.live.room;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdkapi.depend.chat.OnBackPressedListener;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: ILiveAudienceEndFragment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface f {
    View a();

    void a(Room room, OnBackPressedListener onBackPressedListener, String str, Bundle bundle);

    void a(com.bytedance.ies.sdk.widgets.a aVar);

    void a(boolean z);

    boolean b();

    Room c();

    View getView();

    void setUserVisibleHint(boolean z);
}
