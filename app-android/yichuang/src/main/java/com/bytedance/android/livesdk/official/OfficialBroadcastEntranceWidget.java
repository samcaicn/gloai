package com.bytedance.android.livesdk.official;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.message.model.cz;
import com.bytedance.android.livesdk.message.model.dm;
import com.bytedance.android.livesdk.official.feed.c;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.h;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.ss.ugc.live.b.a.a.b;
import com.ss.ugc.live.b.a.c.g;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class OfficialBroadcastEntranceWidget extends LiveRecyclableWidget implements View.OnClickListener, Observer<d>, WeakHandler.IHandler, g {
    private final WeakHandler a = new WeakHandler(Looper.getMainLooper(), this);
    private Activity b;
    private LiveDialogFragment c;
    private LiveDialogFragment d;
    private dm e;
    private com.ss.ugc.live.b.a.c.d f;
    private boolean g;

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_widget_activity_entrance, "layout", "ttlive_widget_activity_entrance");
    }

    public void a(Object[] objArr) {
        this.b = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.preCheckCast((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        findViewById(ZeusTransformUtils.mapRes(R.id.live_activity_entrance, "id", "live_activity_entrance")).setOnClickListener(this);
    }

    public void b(Object[] objArr) {
        if (this.dataCenter == null) {
            return;
        }
        this.dataCenter.a("data_d_live_message", this);
        this.dataCenter.b("data_keyboard_status_douyin", this);
        this.f = (com.ss.ugc.live.b.a.c.d) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_message_manager", (Object) null), com.ss.ugc.live.b.a.c.d.class, "com.byted.broadcast.lite");
    }

    public void a_() {
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        this.a.removeCallbacksAndMessages((Object) null);
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || dVar.a() == null || dVar.b() == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (!a.equals("data_keyboard_status_douyin")) {
            if (a.equals("data_d_live_message") && ZeusTransformUtils.instanceOf(dVar.b(), dm.class)) {
                a((dm) ZeusTransformUtils.preCheckCast(dVar.b(), dm.class, "com.byted.broadcast.lite"));
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.b == null) {
            return;
        }
        LiveDialogFragment liveDialogFragment = this.c;
        if (liveDialogFragment == null || !liveDialogFragment.isShowing()) {
            c a = c.a(this.b.getRequestedOrientation() == 1);
            this.c = a;
            a.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.b, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "activity_feed");
            HashMap hashMap = new HashMap();
            hashMap.put("user_id", ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
            h.a().a("more_anchor_drawer_click", hashMap, new Object[]{s.class, Room.class});
        }
    }

    private void a(dm dmVar) {
        if (this.g || dmVar == null) {
            return;
        }
        this.e = dmVar;
        int i = (int) dmVar.f;
        if (i < 0) {
            i = 20;
        }
        this.a.sendEmptyMessageDelayed(1000, TimeUnit.SECONDS.toMillis(new Random().nextInt(i)));
    }

    private void b() {
        dm dmVar = this.e;
        if (dmVar == null || Lists.isEmpty(dmVar.b) || this.b == null) {
            return;
        }
        LiveDialogFragment liveDialogFragment = this.d;
        if (liveDialogFragment == null || !liveDialogFragment.isShowing()) {
            if (this.dataCenter != null) {
                this.dataCenter.a("cmd_official_hide", true);
            }
            this.d = c.a(this.b.getRequestedOrientation() == 1, this.e, this.dataCenter);
            if (this.dataCenter != null) {
                this.dataCenter.a("cmd_official_hide", true);
            }
            this.d.show(((FragmentActivity) ZeusTransformUtils.preCheckCast(this.b, FragmentActivity.class, "com.byted.broadcast.lite")).getSupportFragmentManager(), "recommend_live");
        }
    }

    public void handleMsg(Message message) {
        if (message != null && 1000 == message.what) {
            b();
        }
    }

    public void onMessage(b bVar) {
        OfficialRoomInfo a;
        b bVar2 = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
        if (bVar2.getIntType() == MessageType.OFFICIAL_ROOM_MESSAGE.getIntType() && ZeusTransformUtils.instanceOf(bVar2, cz.class) && (a = ((cz) ZeusTransformUtils.preCheckCast(bVar2, cz.class, "com.byted.broadcast.lite")).a()) != null) {
            if (a.isShowMoreAnchor) {
                this.contentView.setVisibility(0);
            } else {
                this.contentView.setVisibility(4);
            }
        }
    }
}
