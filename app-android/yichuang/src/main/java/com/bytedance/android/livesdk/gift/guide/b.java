package com.bytedance.android.livesdk.gift.guide;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.o;
import com.bytedance.android.live.gift.b_.c;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.event.av;
import com.bytedance.android.livesdk.gift.model.j;
import com.bytedance.android.livesdk.message.model.bf;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.filter.i;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.model.u;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.ugc.live.b.a.c_.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: GiftGuidePresenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b extends com.bytedance.android.live.gift.b_.a {
    private com.bytedance.ies.sdk.widgets.a a;
    private final Room b;
    private final boolean c;
    private com.bytedance.android.live.gift.b_.b d;
    private d e;

    public /* synthetic */ void attachView(com.bytedance.ies.a.a aVar) {
        a((c) ZeusTransformUtils.preCheckCast((com.bytedance.ies.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.ies.a.a.class, "com.byted.broadcast.lite"), c.class, "com.byted.broadcast.lite"));
    }

    public b(com.bytedance.ies.sdk.widgets.a aVar) {
        this.a = aVar;
        this.b = (Room) ZeusTransformUtils.preCheckCast(aVar.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.c = ((Boolean) ZeusTransformUtils.preCheckCast(aVar.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
    }

    public void a(c cVar) {
        super.attachView((c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite"));
        this.e = (d) ZeusTransformUtils.preCheckCast(this.a.e("data_message_manager"), d.class, "com.byted.broadcast.lite");
        this.d = new com.bytedance.android.live.gift.b_.b() { // from class: com.bytedance.android.livesdk.gift.guide.b.1
            public void a() {
                av avVar = new av(0, "live_detail", "gift_guide");
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_send_failed_insufficient_balance, "string", "ttlive_send_failed_insufficient_balance"));
                b.this.a.a("cmd_show_recharge_dialog", avVar);
            }

            public void a(Exception exc) {
                FragmentActivity fragmentActivity;
                if (b.this.getViewInterface() != null) {
                    if (ZeusTransformUtils.instanceOf(b.this.getViewInterface(), Fragment.class)) {
                        fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((Fragment) ZeusTransformUtils.preCheckCast(b.this.getViewInterface(), Fragment.class, "com.byted.broadcast.lite")).getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                    } else if (ZeusTransformUtils.instanceOf(b.this.getViewInterface(), Activity.class)) {
                        fragmentActivity = (Context) ZeusTransformUtils.preCheckCast(b.this.getViewInterface(), Context.class, "com.byted.broadcast.lite");
                    } else {
                        fragmentActivity = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
                    }
                    o.b(fragmentActivity, exc);
                }
            }

            public void a(j jVar) {
                if (b.this.getViewInterface() != null) {
                    ((c) ZeusTransformUtils.preCheckCast(b.this.getViewInterface(), c.class, "com.byted.broadcast.lite")).a();
                }
                User user = (User) ZeusTransformUtils.preCheckCast(b.this.a.e("data_user_in_room"), User.class, "com.byted.broadcast.lite");
                if (b.this.e != null) {
                    b.this.e.a(com.bytedance.android.livesdk.gift.platform.core.utils.d.a(b.this.b.getId(), jVar, user));
                }
                String str = (String) ZeusTransformUtils.preCheckCast(b.this.a.e("log_action_type"), String.class, "com.byted.broadcast.lite");
                i a = h.a().a(s.class);
                String str2 = a.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
                String str3 = a.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(a.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
                HashMap hashMap = new HashMap();
                hashMap.put("event_type", "core");
                hashMap.put("event_belong", "live_interact");
                hashMap.put("event_page", "live_detail");
                hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(b.this.b.getId()));
                hashMap.put("enter_from", str3);
                hashMap.put("anchor_id", b.this.b.getOwner().getId());
                hashMap.put("gift_id", String.valueOf(jVar.d()));
                hashMap.put("live_type", "video_live");
                hashMap.put("gift_type", "convenient_gift");
                hashMap.put("source", str2);
                hashMap.put("request_page", "shortcut");
                hashMap.put("event_type", "other");
                hashMap.put("event_module", "bottom_tab");
                String str4 = IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
                hashMap.put("money", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                hashMap.put("gift_cnt", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
                hashMap.put("action_type", str);
                HashMap hashMap2 = new HashMap();
                hashMap2.put(Long.valueOf(jVar.d()), 1);
                hashMap.put("gift_info", com.bytedance.android.livesdk.gift.d.a_.a(hashMap2));
                hashMap.put("is_first_consume", String.valueOf(com.bytedance.android.livesdk.at.a.a.a(((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().a())));
                hashMap.put("growth_deepevent", String.valueOf(1));
                hashMap.put("room_orientation", String.valueOf(!((Boolean) ZeusTransformUtils.preCheckCast(b.this.a.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 1 : 0));
                if (!((IBroadcastService) ZeusTransformUtils.preCheckCast(e.a(IBroadcastService.class), IBroadcastService.class, "com.byted.broadcast.lite")).isPlayingGame()) {
                    str4 = IHostAction.IBeautyValueChangeService.GENDER_MALE;
                }
                hashMap.put("is_gaming", str4);
                hashMap.putAll(ar.a.a(b.this.b));
                if (b.this.b.getAutoCover() != 0) {
                    hashMap.put("cover_type", b.this.b.getAutoCover() == 1 ? "autocover" : "other");
                }
                hashMap.put("to_user_id", b.this.b.getOwner().getId());
                hashMap.put("to_user_type", "anchor");
                if (b.this.a != null) {
                    hashMap.put("send_gift_scene", ((IInteractService) ZeusTransformUtils.preCheckCast(e.a(IInteractService.class), IInteractService.class, "com.byted.broadcast.lite")).changeMode2String(((Integer) ZeusTransformUtils.preCheckCast(b.this.a.b("data_link_state", 0), Integer.class, "com.byted.broadcast.lite")).intValue()));
                }
                LiveAccessibilityHelper.a(hashMap, (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
                h.a().a("livesdk_send_gift", hashMap, new Object[]{p.class, new s(), u.class, com.bytedance.android.livesdk.log.model.j.a()});
            }

            public void b() {
                if (b.this.getViewInterface() != null) {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_fast_gift_send_failed, "string", "ttlive_live_fast_gift_send_failed"));
                }
            }
        };
    }

    public void detachView() {
        if (getViewInterface() != null) {
            ((c) ZeusTransformUtils.preCheckCast(getViewInterface(), c.class, "com.byted.broadcast.lite")).a();
        }
        this.d = null;
        super.detachView();
    }

    public boolean a(bf bfVar) {
        Fragment parentFragment;
        FragmentActivity fragmentActivity;
        if (getViewInterface() != null && ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()) {
            String str = (String) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.at.getValue(), String.class, "com.byted.broadcast.lite");
            if (getViewInterface() == null || this.c || String.valueOf(this.b.getId()).equals(str) || (parentFragment = ((Fragment) ZeusTransformUtils.preCheckCast(getViewInterface(), Fragment.class, "com.byted.broadcast.lite")).getParentFragment()) == null || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(parentFragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
                return false;
            }
            Fragment findFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag("login_dialog");
            if (findFragmentByTag != null && findFragmentByTag.isVisible()) {
                return false;
            }
            if (!((c) ZeusTransformUtils.preCheckCast(getViewInterface(), c.class, "com.byted.broadcast.lite")).a(this.d, bfVar.b(), bfVar.c(), bfVar.a())) {
                com.bytedance.android.livesdk.chatroom.bl.c.INSTANCE.a();
            }
            HashMap hashMap = new HashMap();
            hashMap.put(DefaultLivePlayerActivity.ROOM_ID, String.valueOf(this.b.getId()));
            hashMap.put("anchor_id", this.b.getOwnerUserId());
            hashMap.put("guide_style", bfVar.a() == 3 ? "charge" : "convenient_gift");
            h.a().a("gift_guide_popup_show", hashMap, new Object[]{new s().b("live_function").f("show").a("live_detail"), Room.class});
            com.bytedance.android.livesdk.ao.b.at.setValue(String.valueOf(this.b.getId()));
            return true;
        }
        return false;
    }
}
