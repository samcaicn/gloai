package com.bytedance.android.livesdk.chatroom.textmessage;

import android.content.Context;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.model.i;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AbsActionMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public abstract class a<T extends i> extends b<T> {
    public void a(Context context, Room room) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public boolean b() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public User c() {
        return null;
    }

    public abstract ImageModel k();

    public abstract int l();

    @Override // com.bytedance.android.livesdk.chatroom.textmessage.b
    public String m() {
        return "#ff4e33";
    }

    public abstract boolean n();

    public ImageModel o() {
        return null;
    }

    public ImageModel p() {
        return null;
    }

    public a(T t) {
        super(t, 1);
    }

    public int q() {
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_promotion, "drawable", "ttlive_ic_promotion");
    }
}
