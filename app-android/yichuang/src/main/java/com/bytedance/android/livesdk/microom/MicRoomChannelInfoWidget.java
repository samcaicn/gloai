package com.bytedance.android.livesdk.microom;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.c.a;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.utils.l;
import com.bytedance.android.livesdk.floatwindow.g;
import com.bytedance.android.livesdk.user.f;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class MicRoomChannelInfoWidget extends LiveRecyclableWidget implements Observer<d>, WeakHandler.IHandler {
    private static final String a = "com.bytedance.android.livesdk.microom.MicRoomChannelInfoWidget";
    private static final Interpolator b = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
    private static final Interpolator c = PathInterpolatorCompat.create(0.09f, 0.0f, 0.22f, 1.0f);
    private static final Interpolator d = PathInterpolatorCompat.create(0.09f, 0.0f, 0.0f, 1.0f);
    private f g;
    private Room h;
    private boolean i;
    private String j;
    private View k;
    private View l;
    private View m;
    private VHeadView n;
    private TextView o;
    private TextView p;
    private FragmentActivity q;
    private WeakHandler r;
    private final CompositeDisposable e = new CompositeDisposable();
    private final String f = "res://com.ss.android.ies.live.sdk/" + ZeusTransformUtils.mapRes(R.drawable.ttlive_media_follow_success_left, "drawable", "ttlive_media_follow_success_left");
    private boolean s = false;

    public void handleMsg(Message message) {
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
    }

    public void a(d dVar) {
        if (!isViewValid() || dVar == null || TextUtils.isEmpty(dVar.a())) {
            return;
        }
        String a2 = dVar.a();
        a2.hashCode();
        if (a2.equals("data_keyboard_status_douyin")) {
            UIUtils.setViewVisibility(this.containerView, ((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
        } else if (a2.equals("data_keyboard_status")) {
            this.k.setVisibility(((Boolean) ZeusTransformUtils.preCheckCast(dVar.b(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? 8 : 0);
        }
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_mic_room_channel_info, "layout", "ttlive_mic_room_channel_info");
    }

    public void a(Object... objArr) {
        this.k = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.l = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.anchor_info_container, "id", "anchor_info_container"));
        this.m = this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.name_layout, "id", "name_layout"));
        this.n = (VHeadView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), VHeadView.class, "com.byted.broadcast.lite");
        this.o = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.user_name, "id", "user_name")), TextView.class, "com.byted.broadcast.lite");
        this.p = (TextView) ZeusTransformUtils.preCheckCast(this.contentView.findViewById(ZeusTransformUtils.mapRes(R.id.channel_description, "id", "channel_description")), TextView.class, "com.byted.broadcast.lite");
        if (UIUtils.getScreenWidth(this.context) < 500) {
            this.o.setMaxWidth(100);
        }
        this.l.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomChannelInfoWidget$3zJobK-Oa2GIQ66FVymxpButyBQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MicRoomChannelInfoWidget.this.a(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        b();
    }

    public void b(Object... objArr) {
        OfficialChannelInfo officialChannelInfo;
        this.h = (Room) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_room"), Room.class, "com.byted.broadcast.lite");
        this.i = ((Boolean) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_is_anchor"), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        this.j = (String) ZeusTransformUtils.preCheckCast(this.dataCenter.e("log_enter_live_source"), String.class, "com.byted.broadcast.lite");
        this.g = (f) ZeusTransformUtils.preCheckCast(this.dataCenter.e("data_user_center"), f.class, "com.byted.broadcast.lite");
        this.q = (FragmentActivity) ZeusTransformUtils.preCheckCast(this.context, FragmentActivity.class, "com.byted.broadcast.lite");
        if (this.i) {
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 6.0f));
            a((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 12.0f));
        }
        if (this.i || !((officialChannelInfo = this.h.officialChannelInfo) == null || officialChannelInfo.channelUser == null)) {
            c();
            this.r = new WeakHandler(this.context.getMainLooper(), this);
            this.dataCenter.b("data_anchor_ticket_count", this).b("data_current_room_ticket_count", this).b("data_login_event", this).b("data_keyboard_status", this).b("data_keyboard_status_douyin", this).a("data_user_in_room", this).a("cmd_dismiss_dialog_end", this).a("data_xt_followed_change", this).a("cmd_wanna_follow_anchor", this);
        }
    }

    private void a(int i) {
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, LinearLayout.LayoutParams.class)) {
            ((LinearLayout.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, LinearLayout.LayoutParams.class, "com.byted.broadcast.lite")).rightMargin = i;
            this.m.setLayoutParams(layoutParams);
        }
    }

    public void a_() {
        this.e.clear();
        if (this.dataCenter != null) {
            this.dataCenter.a(this);
        }
        WeakHandler weakHandler = this.r;
        if (weakHandler != null) {
            weakHandler.removeCallbacksAndMessages((Object) null);
        }
        ((a) ZeusTransformUtils.preCheckCast(e.a(a.class), a.class, "com.byted.broadcast.lite")).setLiveContext((Context) null);
        try {
            VHeadView vHeadView = this.n;
            if (vHeadView != null) {
                vHeadView.setImageDrawable((Drawable) null);
                this.n.setBackgroundDrawable((Drawable) null);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b() {
        OfficialChannelInfo officialChannelInfo = this.h.officialChannelInfo;
        if (officialChannelInfo == null || officialChannelInfo.channelUser == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(officialChannelInfo.channelUser.getId());
        userProfileEvent.mSource = UserProfileEvent.SOURCE_ANCHOR_AVATAR;
        userProfileEvent.setClickUserPosition(UserProfileEvent.POSITION_OPEN_TOP_LEFT_ANCHOR);
        userProfileEvent.setReportType(UserProfileEvent.DATA_TYPE_CARD_ANCHOR);
        com.bytedance.android.livesdk.ak.a.a().a(userProfileEvent);
    }

    private void c() {
        OfficialChannelInfo officialChannelInfo;
        if (!isViewValid() || (officialChannelInfo = this.h.officialChannelInfo) == null || officialChannelInfo.channelUser == null) {
            return;
        }
        User user = officialChannelInfo.channelUser;
        a(user);
        if (user != null) {
            this.n.setVAble(false);
            l.b(this.n, user.getAvatarThumb(), ZeusTransformUtils.mapRes(R.drawable.ttlive_ic_default_head_small, "drawable", "ttlive_ic_default_head_small"));
            this.o.setText(officialChannelInfo.channelName);
            if (officialChannelInfo.channelIntroduction != null) {
                UIUtils.setViewVisibility(this.p, 0);
                this.p.setText(officialChannelInfo.channelIntroduction);
            }
            if (user.mAuthenticationInfo != null) {
                this.e.add(l.a(user.mAuthenticationInfo.authenticationBadge).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomChannelInfoWidget$j3GW0OyDcoOCwqZu4A_maRtdO7E
                    public final void accept(Object obj) {
                        MicRoomChannelInfoWidget.this.a((Bitmap) obj);
                    }
                }, new Consumer() { // from class: com.bytedance.android.livesdk.microom.-$$Lambda$MicRoomChannelInfoWidget$pmwNeX9etM9DUvZ7mkJSNpjt1ds
                    public final void accept(Object obj) {
                        MicRoomChannelInfoWidget.a((Throwable) obj);
                    }
                }));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Bitmap bitmap) throws Exception {
        this.o.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new BitmapDrawable(an.getResources(), bitmap), (Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Throwable th) throws Exception {
        Logger.e(th.toString());
    }

    private void a(User user) {
        String str;
        if (user != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("{\"uri\":");
            sb.append("\"");
            sb.append(user.getAvatarThumb() != null ? user.getAvatarThumb().toString() : "");
            sb.append("\"");
            sb.append(",");
            sb.append("\"anchor_id\":");
            sb.append("\"");
            sb.append(user.getId());
            sb.append("\"");
            sb.append(",");
            sb.append("\"name\":");
            sb.append("\"");
            sb.append(user.getNickName());
            sb.append("\"}");
            str = sb.toString();
        } else {
            str = "null";
        }
        com.bytedance.android.live.core.b.a.e("updateUserInfo", str);
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
        if (g.b("msg_view") != null) {
        }
    }
}
