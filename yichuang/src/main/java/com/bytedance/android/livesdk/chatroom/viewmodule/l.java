package com.bytedance.android.livesdk.chatroom.viewmodule;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.x;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomManager;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.l;
import com.bytedance.android.livesdk.widget.CircleProgressView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.JumpToOtherRoomEvent;
import com.bytedance.android.livesdkapi.model.LiveBackToPreRoomSettingV2;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;

/* compiled from: LiveBackRoomViewControllerV2.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class l {
    private final int a;
    private ViewGroup b;
    private HSImageView c;
    private TextView d;
    private CircleProgressView e;
    private Lifecycle f;
    private ObjectAnimator g;
    private Context h;
    private Long i;
    private Bundle j;
    private long k;

    public l(Context context, Lifecycle lifecycle, ViewGroup viewGroup) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f = lifecycle;
        this.b = viewGroup;
        this.h = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
        a(context2);
        this.a = (int) UIUtils.dip2Px(context2, 20.0f);
    }

    public void a(int i) {
        this.d.setText(i);
    }

    private void c() {
        this.e.setBorderColor(-54187);
        this.e.setBorderWidth(an.a(1.5f));
        this.e.setCounterClockWise(false);
    }

    public void a() {
        TextView textView = this.d;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(textView, "width", textView.getWidth(), 0);
        ofInt.setDuration(150L);
        ofInt.start();
    }

    private void a(long j) {
        b(j, ((LiveBackToPreRoomSettingV2) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.BACK_TO_PRE_ROOM_SETTING_V2.getValue(), LiveBackToPreRoomSettingV2.class, "com.byted.broadcast.lite")).totalTime * 1000);
    }

    private void b(long j, long j2) {
        float f = 360.0f;
        if (j > 0) {
            f = 360.0f - ((((float) j) * 360.0f) / ((float) j2));
            j2 -= j;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.e, "progress", f, 0.0f);
        this.g = ofFloat;
        ofFloat.setDuration(j2);
        this.g.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.l.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                l.this.b.setVisibility(8);
            }
        });
        this.g.start();
    }

    private void a(Context context) {
        if (((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        this.c = (HSImageView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.user_avatar, "id", "user_avatar")), HSImageView.class, "com.byted.broadcast.lite");
        this.d = (TextView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.back_pre_desc_tv, "id", "back_pre_desc_tv")), TextView.class, "com.byted.broadcast.lite");
        this.e = (CircleProgressView) ZeusTransformUtils.preCheckCast(this.b.findViewById(ZeusTransformUtils.mapRes(R.id.circle_progress_view, "id", "circle_progress_view")), CircleProgressView.class, "com.byted.broadcast.lite");
        UIUtils.updateLayout(this.b, -3, an.a(26.0f));
    }

    private void a(Parcelable parcelable) {
        Parcelable parcelable2 = (Parcelable) ZeusTransformUtils.wrapperContextForParams(parcelable, Parcelable.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(parcelable2, ImageModel.class)) {
            HSImageView hSImageView = this.c;
            ImageModel imageModel = (ImageModel) ZeusTransformUtils.preCheckCast(parcelable2, ImageModel.class, "com.byted.broadcast.lite");
            int i = this.a;
            x.a(hSImageView, imageModel, i, i);
        }
    }

    public void a(long j, long j2) {
        this.k = j2;
        if (LiveBackRoomManager.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.h), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).peekRoomInfo() == null) {
            UIUtils.setViewVisibility(this.b, 8);
            return;
        }
        while (LiveBackRoomManager.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.h), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).peekRoomInfo() != null && j != 0 && j == LiveBackRoomManager.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.h), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).peekRoomInfo().getLong("live.intent.extra.ROOM_ID", 0L)) {
            LiveBackRoomManager.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.h), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).popRoomInfo();
        }
        Bundle peekRoomInfo = LiveBackRoomManager.a.a((Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.h), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")).peekRoomInfo();
        this.j = peekRoomInfo;
        if (peekRoomInfo == null) {
            UIUtils.setViewVisibility(this.b, 8);
            return;
        }
        a(peekRoomInfo.getParcelable("pre_room_user_avatar"));
        UIUtils.setViewVisibility(this.b, 0);
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.l.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                l.this.a("click");
            }
        });
        c();
        a(ZeusTransformUtils.mapRes(R.string.ttlive_back_to_pre_room, "string", "ttlive_back_to_pre_room"));
        a(0L);
        ((y) ZeusTransformUtils.preCheckCast(Observable.just(this).delay(((LiveBackToPreRoomSettingV2) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.BACK_TO_PRE_ROOM_SETTING_V2.getValue(), LiveBackToPreRoomSettingV2.class, "com.byted.broadcast.lite")).delayTime * 1000, TimeUnit.MILLISECONDS).compose(com.bytedance.android.live.core.rxutils.j.a()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(com.bytedance.android.live.core.rxutils.autodispose.a_.a(this.f, Lifecycle.Event.ON_DESTROY))), y.class, "com.byted.broadcast.lite")).a(new Consumer() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.-$$Lambda$TMQ-JGkcTUx-AQQUeNNRCvTB4bU
            public final void accept(Object obj) {
                ((l) obj).a();
            }
        }, com.bytedance.android.live.core.rxutils.j.b());
        c(j, j2);
        this.i = Long.valueOf(j);
    }

    public void a(boolean z) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            return;
        }
        if (z) {
            viewGroup.setVisibility(8);
            return;
        }
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            return;
        }
        this.b.setVisibility(0);
    }

    public boolean a(String str) {
        Bundle bundle = this.j;
        if (bundle == null) {
            return false;
        }
        long j = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        l.a a3 = l.a.a().a("return_type", str);
        ObjectAnimator objectAnimator = this.g;
        l.a a4 = a3.a("process_duration", String.valueOf(objectAnimator == null ? 0L : objectAnimator.getCurrentPlayTime())).a(a, new String[]{DefaultLivePlayerActivity.ROOM_ID, "anchor_id"}).a("to_room_id", String.valueOf(j)).a("to_anchor_id", String.valueOf(this.j.getLong("anchor_id"))).a("layer_level", String.valueOf(this.j.getInt("live.intent.extra.LAYER_LEVEL"))).a("orientation", String.valueOf(this.j.getInt("orientation", 0)));
        a4.a(a2, new String[]{"enter_from_merge", "enter_method", "action_type"});
        long j2 = this.k;
        if (j2 > 0) {
            a4.a("portal_id", String.valueOf(j2));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_return_last_click", a4.b(), new Object[]{new com.bytedance.android.livesdk.u.c.k().a(this.i.longValue())});
        com.bytedance.android.livesdk.ak.a.a().a(new JumpToOtherRoomEvent(j, com.bytedance.android.livesdk.chatroom.helper.a.b(this.j), true, true));
        return true;
    }

    public void b() {
        ObjectAnimator objectAnimator = this.g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
            this.g.removeAllListeners();
        }
    }

    private void c(long j, long j2) {
        Bundle bundle = this.j;
        if (bundle == null) {
            return;
        }
        long j3 = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        com.bytedance.android.livesdk.log.filter.i a = com.bytedance.android.livesdk.log.h.a().a(Room.class);
        com.bytedance.android.livesdk.log.filter.i a2 = com.bytedance.android.livesdk.log.h.a().a(s.class);
        l.a a3 = l.a.a().a(a, new String[]{DefaultLivePlayerActivity.ROOM_ID, "anchor_id"}).a("to_room_id", String.valueOf(j3)).a("to_anchor_id", String.valueOf(this.j.getString("anchor_id"))).a("layer_level", String.valueOf(this.j.getInt("live.intent.extra.LAYER_LEVEL"))).a("orientation", String.valueOf(this.j.getInt("orientation", 0)));
        a3.a(a2, new String[]{"enter_from_merge", "enter_method", "action_type"});
        if (j2 > 0) {
            a3.a("portal_id", String.valueOf(j2));
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_return_show", a3.b(), new Object[]{new com.bytedance.android.livesdk.u.c.k().a(j)});
    }
}
