package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.event.am;
import com.bytedance.android.livesdk.chatroom.model.a;
import com.bytedance.android.livesdk.chatroom.presenter.g;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class GuardWidget extends LiveRecyclableWidget implements View.OnClickListener, g.a {
    private TextView a;
    private Room b;
    private boolean c;
    private com.bytedance.android.livesdk.chatroom.presenter.g d;
    private boolean e = false;

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b_.a.a(6, j_(), th.getStackTrace());
    }

    public void a_() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_view_include_guard, "layout", "ttlive_view_include_guard");
    }

    public void a(Object[] objArr) {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.guard_view, "id", "guard_view")), TextView.class, "com.byted.broadcast.lite");
        this.a = textView;
        textView.setOnClickListener(this);
    }

    public void b(Object[] objArr) {
        a(false);
        if (this.dataCenter != null && this.e && ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            this.b = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_room", (Object) null), Room.class, "com.byted.broadcast.lite");
            this.c = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            com.bytedance.android.livesdk.chatroom.presenter.g gVar = new com.bytedance.android.livesdk.chatroom.presenter.g();
            this.d = gVar;
            gVar.a((com.bytedance.android.livesdk.chatroom.presenter.g) this);
            c();
        }
    }

    private void c() {
        Room room = this.b;
        if (room == null) {
            return;
        }
        if (this.c) {
            this.d.a(room.getOwnerUserId());
        } else {
            this.d.b(room.getOwnerUserId());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == ZeusTransformUtils.mapRes(R.id.guard_view, "id", "guard_view")) {
            a(this.c ? "https://hotsoon.snssdk.com/falcon/live_inroom/page/guard_list/index.html?room_id=%s&anchor_id=%s&user_id=%s&source=%s&is_first_consume=%s" : "https://hotsoon.snssdk.com/falcon/live_inroom/page/guard/index.html?room_id=%s&anchor_id=%s&user_id=%s&source=%s&is_first_consume=%s");
        }
    }

    private void a(String str) {
        if (TTLiveSDKContext.getHostService().g().a(com.bytedance.android.livesdk.user.h.i)) {
            return;
        }
        String format = String.format(Locale.US, str, Long.valueOf(this.b.getId()), this.b.getOwner().getId(), TTLiveSDKContext.getHostService().g().b(), "", String.valueOf(com.bytedance.android.livesdk.at.a.a.a(TTLiveSDKContext.getHostService().g().a())));
        float f = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDisplayMetrics().density;
        boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_portrait"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        Context context = this.context;
        int i = (int) ((booleanValue ? ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDisplayMetrics().widthPixels : ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDisplayMetrics().heightPixels) / f);
        com.bytedance.android.livesdk.ak.a.a().a(new am(format, "guard", booleanValue ? 80 : 5, i, i, 0, 0));
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.g.a
    public void a(com.bytedance.android.livesdk.chatroom.model.a aVar) {
        boolean z = true;
        if (aVar != null && aVar.a() != null && !aVar.a().isEmpty()) {
            Iterator<a.C0063a> it = aVar.a().iterator();
            while (it.hasNext()) {
                a.C0063a c0063a = (a.C0063a) ZeusTransformUtils.preCheckCast(it.next(), a.C0063a.class, "com.byted.broadcast.lite");
                if (c0063a != null && c0063a.a() != null && c0063a.a().a() == 1) {
                    break;
                }
            }
        }
        z = false;
        a(z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.g.a
    public void a(com.bytedance.android.livesdk.chatroom.model.e eVar) {
        if (eVar != null && eVar.a() != null && eVar.a().a() == 1) {
            a(true);
        } else {
            a(false);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.g.a
    public void d_(Throwable th) {
        a(false);
    }

    private void a(boolean z) {
        UIUtils.setViewVisibility(this.a, z ? 0 : 8);
        UIUtils.setViewVisibility(this.containerView, z ? 0 : 8);
    }
}
