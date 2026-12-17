package com.bytedance.android.livesdk.chatroom.ui;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: LiveProfileManageDialog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class w extends Dialog implements View.OnClickListener, com.bytedance.android.livesdk.admin.e.a, com.bytedance.android.livesdk.LiveDialogFragment.b {
    private Room a;
    private User b;
    private boolean c;
    private com.bytedance.android.livesdk.LiveDialogFragment.a d;
    private com.bytedance.android.livesdk.admin.c.a e;
    private TextView f;
    private TextView g;
    private boolean h;
    private boolean i;

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(com.bytedance.android.livesdk.admin.b.c cVar, Exception exc) {
    }

    public w(Context context, Room room, User user, boolean z, boolean z2) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.style.ttlive_LiveProfileDialog, "style", "ttlive_LiveProfileDialog"));
        this.a = room;
        this.b = user;
        this.h = z;
        this.i = z2;
        com.bytedance.android.livesdk.LiveDialogFragment.a aVar = new com.bytedance.android.livesdk.LiveDialogFragment.a();
        this.d = aVar;
        aVar.a(this);
        this.e = new com.bytedance.android.livesdk.admin.c.a(this);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        int i;
        String str;
        int i2;
        String str2;
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
        }
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_live_profile_manage, "layout", "ttlive_dialog_live_profile_manage"), (ViewGroup) null, "com.byted.broadcast.lite"));
        if (window != null) {
            window.setLayout(-1, -2);
        }
        ViewGroup viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.container, "id", "container")), ViewGroup.class, "com.byted.broadcast.lite");
        findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")).setOnClickListener(this);
        if (this.h || this.b == null || TextUtils.equals(this.a.getOwner().getId(), this.b.getId())) {
            viewGroup.removeViews(5, 5);
            viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.manager_list, "id", "manager_list")).setOnClickListener(this);
            viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.mute_list, "id", "mute_list")).setOnClickListener(this);
            viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.kick_out_list, "id", "kick_out_list")).setOnClickListener(this);
            return;
        }
        viewGroup.removeViews(0, 5);
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.manager, "id", "manager")), TextView.class, "com.byted.broadcast.lite");
        this.f = textView;
        textView.setOnClickListener(this);
        viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.kick_out, "id", "kick_out")).setOnClickListener(this);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(viewGroup.findViewById(ZeusTransformUtils.mapRes(R.id.mute, "id", "mute")), TextView.class, "com.byted.broadcast.lite");
        this.g = textView2;
        textView2.setOnClickListener(this);
        com.bytedance.android.live.base.model.user.k userAttr = this.b.getUserAttr();
        if (userAttr != null) {
            TextView textView3 = this.f;
            if (userAttr.b()) {
                i = R.string.ttlive_live_profile_manage_cancel_manager;
                str = "ttlive_live_profile_manage_cancel_manager";
            } else {
                i = R.string.ttlive_live_profile_manage_set_manager;
                str = "ttlive_live_profile_manage_set_manager";
            }
            textView3.setText(ZeusTransformUtils.mapRes(i, "string", str));
            TextView textView4 = this.g;
            if (userAttr.a()) {
                i2 = R.string.ttlive_live_profile_manage_cancel_mute;
                str2 = "ttlive_live_profile_manage_cancel_mute";
            } else {
                i2 = R.string.ttlive_live_profile_manage_mute;
                str2 = "ttlive_live_profile_manage_mute";
            }
            textView4.setText(ZeusTransformUtils.mapRes(i2, "string", str2));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.manager, "id", "manager")) {
            boolean z = this.b.getUserAttr() == null || !this.b.getUserAttr().b();
            com.bytedance.android.livesdk.admin.c.a aVar = this.e;
            String id2 = this.b.getId();
            String unionId = this.b.getUnionId();
            Room room = this.a;
            String id3 = (room == null || room.getOwner() == null) ? "" : this.a.getOwner().getId();
            Room room2 = this.a;
            aVar.a(z, id2, unionId, id3, room2 != null ? room2.getId() : 0L);
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.kick_out, "id", "kick_out")) {
            dismiss();
            new com.bytedance.android.livesdk.ag.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a.getId(), this.a.getOwnerUserId(), this.b.getId(), this.b.getUnionId()).show();
            com.bytedance.android.livesdk.log.h.a().a("blacklist_click", new Object[]{new com.bytedance.android.livesdk.log.model.s().b("relation").f("click").a("live_detail")});
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.mute, "id", "mute")) {
            this.d.a(this.b.getUserAttr() == null || !this.b.getUserAttr().a(), this.a.getId(), this.b.getId());
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.manager_list, "id", "manager_list")) {
            new com.bytedance.android.livesdk.roommanage.e((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 1, this.a.getId(), this.a.getOwner().getId(), this.i).show();
            dismiss();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.mute_list, "id", "mute_list")) {
            new com.bytedance.android.livesdk.roommanage.e((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 2, this.a.getId(), this.a.getOwner().getId(), this.i).show();
            dismiss();
        } else if (id == ZeusTransformUtils.mapRes(R.id.kick_out_list, "id", "kick_out_list")) {
            new com.bytedance.android.livesdk.roommanage.e((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 3, this.a.getId(), this.a.getOwner().getId(), this.i).show();
            dismiss();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void a(boolean z) {
        int i;
        String str;
        if (this.c) {
            if (this.b.getUserAttr() == null) {
                this.b.setUserAttr(new com.bytedance.android.live.base.model.user.k());
            }
            this.b.getUserAttr().a(z);
            TextView textView = this.g;
            if (z) {
                i = R.string.ttlive_live_profile_manage_cancel_mute;
                str = "ttlive_live_profile_manage_cancel_mute";
            } else {
                i = R.string.ttlive_live_profile_manage_mute;
                str = "ttlive_live_profile_manage_mute";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment.b
    public void b(boolean z, Exception exc) {
        if (this.c) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc, ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, User user) {
        int i;
        String str;
        if (this.c) {
            if (this.b.getUserAttr() == null) {
                this.b.setUserAttr(new com.bytedance.android.live.base.model.user.k());
            }
            this.b.getUserAttr().b(z);
            TextView textView = this.f;
            if (z) {
                i = R.string.ttlive_live_profile_manage_cancel_manager;
                str = "ttlive_live_profile_manage_cancel_manager";
            } else {
                i = R.string.ttlive_live_profile_manage_set_manager;
                str = "ttlive_live_profile_manage_set_manager";
            }
            textView.setText(ZeusTransformUtils.mapRes(i, "string", str));
        }
    }

    @Override // com.bytedance.android.livesdk.admin.e.a
    public void a(boolean z, Exception exc) {
        if (this.c) {
            com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), exc, ZeusTransformUtils.mapRes(R.string.ttlive_live_profile_action_error, "string", "ttlive_live_profile_action_error"));
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c = true;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.c = false;
        this.d.a((com.bytedance.android.livesdk.LiveDialogFragment.b) null);
        super.onDetachedFromWindow();
    }
}
