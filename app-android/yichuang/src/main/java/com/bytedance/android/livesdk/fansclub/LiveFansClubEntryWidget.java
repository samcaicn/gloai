package com.bytedance.android.livesdk.fansclub;

import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.fansclub.b;
import com.bytedance.android.livesdk.message.model.FansclubStatisticMessage;
import com.bytedance.android.livesdk.message.model.RankListAwardMessage;
import com.bytedance.android.livesdk.message.model.am;
import com.bytedance.android.livesdk.message.model.an;
import com.bytedance.android.livesdk.message.model.ao;
import com.bytedance.android.livesdk.u.b.i;
import com.bytedance.android.livesdk.u.b.t;
import com.bytedance.android.livesdk.u.c.s;
import com.bytedance.android.livesdk.u.k;
import com.bytedance.android.livesdk.utils.bs;
import com.bytedance.android.livesdkapi.base.Observer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveFansClubEntryWidget extends LiveRecyclableWidget implements b.a, Observer<com.bytedance.ies.sdk.widgets.d> {
    private TextView a;
    private ImageView b;
    private LiveDialogFragment c;
    private Disposable d;
    private Room e;
    private User f;
    private b g;
    private String h = "";
    private long i = 0;
    private int j = 0;
    private boolean k;
    private Disposable l;
    private boolean m;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Throwable th) throws Exception {
    }

    private void c() {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(RankListAwardMessage rankListAwardMessage) {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(am amVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ void a(Throwable th) {
        com.bytedance.android.live.core.b.a.a(6, j_(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void b(an anVar) {
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void c(an anVar) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.j
    public /* synthetic */ String j_() {
        String name;
        name = getClass().getName();
        return name;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_fans_club_entry_layout, "layout", "ttlive_fans_club_entry_layout");
    }

    public void a(Object[] objArr) {
        this.a = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fans_team_external_entry, "id", "tv_fans_team_external_entry")), TextView.class, "com.byted.broadcast.lite");
        this.b = (ImageView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.tv_fans_team_external_icon, "id", "tv_fans_team_external_icon")), ImageView.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.ae.a aVar = (com.bytedance.android.livesdk.ae.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().h().a(com.bytedance.android.livesdk.ae.a.class), com.bytedance.android.livesdk.ae.a.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            this.b.setImageResource(aVar.a());
        }
        this.g = new b();
    }

    public void b(Object[] objArr) {
        Room room = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.e = room;
        if (room == null || room.getOwner() == null) {
            return;
        }
        if (this.e.isMediaRoom()) {
            UIUtils.setViewVisibility(this.containerView, 8);
            return;
        }
        this.m = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_anchor", false), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        c();
        this.l = com.bytedance.android.livesdk.ak.a.a().a(com.bytedance.android.live.browser.jsbridge.event.d.class).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.fansclub.-$$Lambda$LiveFansClubEntryWidget$-0zuyrqFoPKDe9OfQ-BWmUGTdtU
            public final void accept(Object obj) {
                LiveFansClubEntryWidget.this.a((com.bytedance.android.live.browser.jsbridge.event.d) obj);
            }
        });
        final String str = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.dataCenter.b("data_user_in_room", new $$Lambda$sa32geXoZGQcwwP8LXKAfc09XY(this));
        com.bytedance.android.livesdk.ae.a aVar = (com.bytedance.android.livesdk.ae.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().h().a(com.bytedance.android.livesdk.ae.a.class), com.bytedance.android.livesdk.ae.a.class, "com.byted.broadcast.lite");
        if (aVar == null) {
            return;
        }
        this.d = ((LiveFansClubApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().b().a(LiveFansClubApi.class), LiveFansClubApi.class, "com.byted.broadcast.lite")).queryFansClubInfo(aVar.b(), this.e.getOwner().getId()).compose(j.a()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.fansclub.-$$Lambda$LiveFansClubEntryWidget$QtRckiCwNj2kWmHu6zDrGu5SVMA
            public final void accept(Object obj) {
                LiveFansClubEntryWidget.this.a((f) obj);
            }
        }, new Consumer() { // from class: com.bytedance.android.livesdk.fansclub.-$$Lambda$LiveFansClubEntryWidget$yUMWl0oPMc-v6XvJIwm6FbKur6I
            public final void accept(Object obj) {
                LiveFansClubEntryWidget.b((Throwable) obj);
            }
        });
        this.g.a2((b.a) this);
        this.containerView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.fansclub.-$$Lambda$LiveFansClubEntryWidget$7xPljvr49bDU9q2fpkSPk4V0BlM
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LiveFansClubEntryWidget.this.a(str, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.bytedance.android.live.browser.jsbridge.event.d dVar) throws Exception {
        if (dVar != null) {
            this.j = dVar.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, View view) {
        if (TTLiveSDKContext.getHostService().a().isNeedProtectUnderage()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_protect_underage, "string", "ttlive_live_protect_underage"));
            return;
        }
        User user = this.f;
        String str2 = (user == null || user.getFansClub() == null) ? IHostAction.IBeautyValueChangeService.GENDER_MALE : IHostAction.IBeautyValueChangeService.GENDER_FEMALE;
        i a = com.bytedance.android.livesdk.u.h.a().a(s.class);
        if (ZeusTransformUtils.instanceOf(a, t.class)) {
            t tVar = (t) ZeusTransformUtils.preCheckCast(a, t.class, "com.byted.broadcast.lite");
            String str3 = "";
            String str4 = tVar.a().containsKey("enter_from") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from"), String.class, "com.byted.broadcast.lite") : "";
            String str5 = tVar.a().containsKey("source") ? (String) ZeusTransformUtils.preCheckCast(tVar.a().get("source"), String.class, "com.byted.broadcast.lite") : "";
            HashMap hashMap = new HashMap();
            k.a(str4, str5, hashMap);
            String str6 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_from_merge"), String.class, "com.byted.broadcast.lite");
            String str7 = (String) ZeusTransformUtils.preCheckCast(hashMap.get("enter_method"), String.class, "com.byted.broadcast.lite");
            if (TextUtils.isEmpty(str6) && tVar.a().containsKey("enter_from_merge") && (str6 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_from_merge"), String.class, "com.byted.broadcast.lite")) == null) {
                str6 = "";
            }
            if (TextUtils.isEmpty(str7) && tVar.a().containsKey("enter_method") && (str7 = (String) ZeusTransformUtils.preCheckCast(tVar.a().get("enter_method"), String.class, "com.byted.broadcast.lite")) == null) {
                str7 = "";
            }
            if (this.dataCenter != null) {
                if (this.m) {
                    str3 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_anchor_url", LiveSettingKeys.LIVE_FANS_GROUP_ANCHOR_URL.getValue()), String.class, "com.byted.broadcast.lite");
                } else {
                    str3 = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_fans_club_audience_url", LiveSettingKeys.LIVE_FANS_GROUP_URL.getValue()), String.class, "com.byted.broadcast.lite");
                }
            }
            String str8 = String.format(Locale.US, str3, Long.valueOf(this.e.getId()), this.e.getOwner().getId(), TTLiveSDKContext.getHostService().g().b(), str, str6, "top", str2) + "&enter_method=" + str7 + "&request_page=fans_club_entrance";
            boolean booleanValue = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.b("data_is_portrait", true), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
            DisplayMetrics displayMetrics = ZeusTransformUtils.getResources(this.context, "com.byted.broadcast.lite").getDisplayMetrics();
            int i = (int) (displayMetrics.widthPixels / displayMetrics.density);
            int i2 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            if (booleanValue) {
                i2 = 440;
            } else {
                i = UIUtils.px2dip((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), bs.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
            }
            LiveDialogFragment liveDialogFragment = this.c;
            if (liveDialogFragment != null) {
                liveDialogFragment.dismissAllowingStateLoss();
                this.c = null;
            }
            this.c = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).buildWebDialog(str8).c(i).d(i2).a("live_fans_club").a(8, 8, booleanValue ? 0 : 8, booleanValue ? 0 : 8).b(!booleanValue).e(booleanValue ? 0 : 8).g(booleanValue ? 80 : 8388613).e(false).a();
            com.bytedance.android.livesdk.c.a().b();
            LiveDialogFragment.show((FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite"), (DialogFragment) this.c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f fVar) {
        if (fVar == null || fVar.b != 0) {
            UIUtils.setViewVisibility(this.contentView, 8);
            return;
        }
        g gVar = fVar.a;
        if (gVar == null) {
            return;
        }
        if (!TextUtils.isEmpty(gVar.a)) {
            this.h = gVar.a;
        }
        if (gVar.b >= 0) {
            this.i = gVar.b;
        }
        this.j = gVar.c;
        UIUtils.setViewVisibility(this.contentView, 0);
        if (!TextUtils.isEmpty(gVar.a) && gVar.b >= 0) {
            this.a.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_team_entry_text, "string", "ttlive_fans_team_entry_text"), this.h, com.bytedance.android.live.uikit.c.a.a(this.i, "w")));
        } else if (this.m) {
            this.a.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_club_not_created_anchor, "string", "ttlive_fans_club_not_created_anchor")));
        } else {
            this.a.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_club_not_created, "string", "ttlive_fans_club_not_created")));
        }
        this.k = gVar.d;
    }

    public void a_() {
        this.g.detachView();
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            this.d.dispose();
        }
        Disposable disposable2 = this.l;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.l.dispose();
        }
        this.f = null;
        this.dataCenter.a(new $$Lambda$sa32geXoZGQcwwP8LXKAfc09XY(this));
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null) {
            return;
        }
        String a = dVar.a();
        a.hashCode();
        if (a.equals("data_user_in_room")) {
            Object b = dVar.b();
            if (ZeusTransformUtils.instanceOf(b, User.class)) {
                this.f = (User) ZeusTransformUtils.preCheckCast(b, User.class, "com.byted.broadcast.lite");
            }
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(FansclubStatisticMessage fansclubStatisticMessage) {
        if (fansclubStatisticMessage == null) {
            return;
        }
        if (!TextUtils.isEmpty(fansclubStatisticMessage.name)) {
            this.h = fansclubStatisticMessage.name;
        }
        if (fansclubStatisticMessage.fansCount >= 0) {
            this.i = fansclubStatisticMessage.fansCount;
        }
        if (TextUtils.isEmpty(this.h) || this.i < 0) {
            return;
        }
        UIUtils.setViewVisibility(this.contentView, 0);
        this.a.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_team_entry_text, "string", "ttlive_fans_team_entry_text"), this.h, com.bytedance.android.live.uikit.c.a.a(this.i, "w")));
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(an anVar) {
        User user = anVar.c;
        if (TTLiveSDKContext.getHostService().g().d()) {
            com.bytedance.android.live.base.model.user.h a = TTLiveSDKContext.getHostService().g().a();
            if (user == null || a == null || !TextUtils.equals(a.getId(), user.getId())) {
                return;
            }
            LiveDialogFragment liveDialogFragment = this.c;
            if (liveDialogFragment != null) {
                liveDialogFragment.dismissAllowingStateLoss();
                this.c = null;
            }
            this.k = true;
        }
    }

    @Override // com.bytedance.android.livesdk.fansclub.b.a
    public void a(ao aoVar) {
        if (aoVar.a == 1) {
            this.h = aoVar.b;
            this.a.setText(ZeusTransformUtils.getResources((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getString(ZeusTransformUtils.mapRes(R.string.ttlive_fans_team_entry_text, "string", "ttlive_fans_team_entry_text"), this.h, com.bytedance.android.live.uikit.c.a.a(this.i, "w")));
            this.j = 3;
        }
    }
}
