package com.bytedance.android.live.liveinteract.chatroom.chatroom.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.livesdk.chatroom.event.v;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LinkInRoomGuestCancleApplyDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends com.bytedance.android.livesdk.common.c implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    private TextView f5254a;

    /* renamed from: b, reason: collision with root package name */
    private TextView f5255b;

    /* renamed from: c, reason: collision with root package name */
    private com.bytedance.ies.sdk.widgets.a f5256c;
    private Room d;

    public b(Context context, com.bytedance.ies.sdk.widgets.a aVar, Room room) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), true);
        this.f5256c = aVar;
        this.d = room;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_guest_cancle_apply, "layout", "ttlive_dialog_interact_guest_cancle_apply"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        a();
    }

    private void a() {
        this.f5254a = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel_apply, "id", "cancel_apply")), TextView.class, "com.byted.broadcast.lite");
        this.f5255b = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite");
        this.f5254a.setOnClickListener(this);
        this.f5255b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.cancel_apply, "id", "cancel_apply")) {
            b();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            dismiss();
        }
    }

    private void b() {
        com.bytedance.ies.sdk.widgets.a aVar = this.f5256c;
        if (aVar != null) {
            aVar.a("cmd_interact_state_change", new v(9));
        }
        dismiss();
    }
}
