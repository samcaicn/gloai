package com.bytedance.android.live.textmessage.i;

import com.bytedance.android.live.textmessage.api.IModelLifeCircle;
import com.bytedance.android.live.textmessage.api.ITextMessageView;
import com.bytedance.android.livesdk.chatroom.presenter.n;
import com.bytedance.android.livesdkapi.depend.model.live.Room;

/* compiled from: ITextMessageInnerPresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class b<T extends ITextMessageView> extends n<T> implements com.bytedance.android.a_.a, IModelLifeCircle {
    public abstract boolean a(com.bytedance.android.livesdk.chatroom.textmessage.b bVar);

    public abstract boolean c();

    public abstract Room z_();
}
