package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.ao.b;
import com.bytedance.android.livesdk.chatroom.ui.LiveProfileManageDialogV2;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.NewToolbarModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.l;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.a;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.android.common.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ToolbarManageBehavior.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class w implements Observer<d>, n.b {
    private Room a;
    private boolean b = true;
    private boolean c = false;
    private View d;
    private a e;
    private boolean f;
    private View g;
    private View h;
    private TextView i;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void a(NewToolbarModel newToolbarModel) {
        n.b.CC.$default$a(this, newToolbarModel);
    }

    public void a(d dVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public /* synthetic */ void b(boolean z) {
        n.b.CC.$default$b(this, z);
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public w(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(View view, a aVar) {
        this.e = aVar;
        this.a = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.b = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.d = view;
        this.g = view.findViewById(ZeusTransformUtils.mapRes(R.id.red_dot, "id", "red_dot"));
        this.h = view.findViewById(ZeusTransformUtils.mapRes(R.id.icon, "id", "icon"));
        this.i = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (!this.f) {
            this.d.setVisibility(8);
            boolean z = ((Boolean) ZeusTransformUtils.preCheckCast(b.db.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || ((Boolean) ZeusTransformUtils.preCheckCast(b.da.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() || com.bytedance.android.livesdk.utils.b.f();
            View view2 = this.g;
            if (view2 != null) {
                view2.setVisibility(z ? 0 : 8);
            }
            this.e.a("data_user_in_room", this);
        } else if (!booleanValue) {
            boolean booleanValue2 = ((Boolean) ZeusTransformUtils.preCheckCast(b.dc.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            View view3 = this.g;
            if (view3 != null) {
                view3.setVisibility(booleanValue2 ? 0 : 8);
            }
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_audience_toolbar_room_manager, "string", "ttlive_audience_toolbar_room_manager"));
            }
        }
        View view4 = this.h;
        if (view4 == null || !this.f) {
            return;
        }
        if (!this.b) {
            view4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_landscape, "drawable", "ttlive_ic_room_manage_landscape"));
        } else if (booleanValue) {
            view4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_broadcast, "drawable", "ttlive_ic_room_manage_broadcast"));
        } else {
            view4.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_room_manage_audience, "drawable", "ttlive_ic_room_manage_audience"));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!NetworkUtils.isNetworkAvailable((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"))) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_network_unavailable, "string", "ttlive_core_network_unavailable"));
            return;
        }
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.e.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        if (this.a != null) {
            if (booleanValue) {
                com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.a(true);
                if (((Integer) ZeusTransformUtils.preCheckCast(LiveSettingKeys.LIVE_PROFILE_MANAGE_DIALOG_STYLE.getValue(), Integer.class, "com.byted.broadcast.lite")).intValue() == 0) {
                    Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    Room room = this.a;
                    new com.bytedance.android.livesdk.chatroom.ui.w(context, room, room.getOwner(), true, this.b).show();
                } else {
                    Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    Room room2 = this.a;
                    new LiveProfileManageDialogV2(context2, room2, room2.getOwner(), true, this.b).show();
                    com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.b(true);
                }
            } else {
                com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.a(false);
                h hVar = (h) ZeusTransformUtils.preCheckCast(this.e.e("data_user_in_room"), h.class, "com.byted.broadcast.lite");
                if (ZeusTransformUtils.instanceOf(hVar, User.class)) {
                    if (hVar.getUserAttr() != null && hVar.getUserAttr().b()) {
                        new LiveProfileManageDialogV2((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this.a, (User) ZeusTransformUtils.preCheckCast(hVar, User.class, "com.byted.broadcast.lite"), true, this.b).show();
                        com.bytedance.android.livesdk.roommanage.LiveRoomManageAppLogger.b(false);
                    } else {
                        au.a("你现在不是管理员");
                    }
                }
            }
        }
        if (!this.f) {
            b.db.setValue(false);
            b.da.setValue(false);
            View view2 = this.g;
            if (view2 != null) {
                view2.setVisibility(8);
                return;
            }
            return;
        }
        if (booleanValue) {
            return;
        }
        b.dc.setValue(false);
        View view3 = this.g;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void a(com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a aVar) {
        View view;
        if (this.f || !ZeusTransformUtils.instanceOf(aVar, l.class) || (view = this.d) == null) {
            return;
        }
        view.setVisibility(((l) ZeusTransformUtils.preCheckCast(aVar, l.class, "com.byted.broadcast.lite")).a());
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.n.b
    public void b(View view, a aVar) {
        this.e.a(this);
    }
}
