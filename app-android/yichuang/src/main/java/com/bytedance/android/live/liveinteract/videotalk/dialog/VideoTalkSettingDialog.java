package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.multianchor.g.g;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.videotalk.utils.InteractFrequencyUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdk.widget.j;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkSettingDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010.\u001a\u00020/H\u0002J\u0017\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0002\u00102J\b\u00103\u001a\u00020\nH\u0016J\b\u00104\u001a\u00020/H\u0002J\b\u00105\u001a\u00020/H\u0002J\u001a\u00106\u001a\u00020/2\b\u00107\u001a\u0004\u0018\u0001082\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020/H\u0016J\u0012\u0010<\u001a\u00020/2\b\u0010=\u001a\u0004\u0018\u00010>H\u0014J\b\u0010?\u001a\u00020/H\u0016J\u0010\u0010@\u001a\u00020/2\u0006\u0010A\u001a\u00020\nH\u0002J\b\u0010B\u001a\u00020/H\u0002R\u0019\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0019\u0010\u0013\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0019\u0010\u0015\u001a\n \u000e*\u0004\u0018\u00010\r0\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u001a\u0010\b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0017\"\u0004\b!\u0010\u0019R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u0011\u0010*\u001a\u00020+¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006C"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkSettingDialog;", "Lcom/bytedance/android/livesdk/widget/CommonBottomDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "context", "Landroid/content/Context;", "mIsAnchor", "", "isVertical", "position", "", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Landroid/content/Context;ZZI)V", "animationBgIn", "Landroid/view/animation/Animation;", "kotlin.jvm.PlatformType", "getAnimationBgIn", "()Landroid/view/animation/Animation;", "animationBgOut", "getAnimationBgOut", "animationIn", "getAnimationIn", "animationOut", "getAnimationOut", "()Z", "setVertical", "(Z)V", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "getMIsAnchor", "setMIsAnchor", "getPosition", "()I", "setPosition", "(I)V", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "switchSceneFrequencyUtil", "Lcom/bytedance/android/live/liveinteract/videotalk/utils/InteractFrequencyUtils;", "getSwitchSceneFrequencyUtil", "()Lcom/bytedance/android/live/liveinteract/videotalk/utils/InteractFrequencyUtils;", "disableEqualSetting", "", "enableEqualSetting", "scene", "(Ljava/lang/Integer;)V", "getLayoutId", "goIn", "goOut", "logLayoutChangeClick", "roomContext", "Lcom/bytedance/android/livesdk/chatroom/RoomContext;", "selection", "", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDetachedFromWindow", "switchScene", "toScene", "updateLayoutSettingByScene", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkSettingDialog extends c {
    private final Animation animationBgIn;
    private final Animation animationBgOut;
    private final Animation animationIn;
    private final Animation animationOut;
    private boolean isVertical;
    private CompositeDisposable mCompositeDisposable;
    private boolean mIsAnchor;
    private int position;
    private Room room;
    private final InteractFrequencyUtils switchSceneFrequencyUtil;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoTalkSettingDialog(com.bytedance.android.livesdkapi.depend.model.live.Room r3, android.content.Context r4, boolean r5, boolean r6, int r7) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "room"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r4)
            r2.room = r3
            r2.mIsAnchor = r5
            r2.isVertical = r6
            r2.position = r7
            io.reactivex.disposables.CompositeDisposable r3 = new io.reactivex.disposables.CompositeDisposable
            r3.<init>()
            r2.mCompositeDisposable = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_video_talk_setting_bg_in
            java.lang.String r5 = "anim"
            java.lang.String r6 = "ttlive_video_talk_setting_bg_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r5, r6)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.animationBgIn = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_video_talk_setting_bg_out
            java.lang.String r6 = "ttlive_video_talk_setting_bg_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r5, r6)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.animationBgOut = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_video_talk_setting_in
            java.lang.String r6 = "ttlive_video_talk_setting_in"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r5, r6)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.animationIn = r3
            int r3 = com.byted.broadcast.lite.R.anim.ttlive_video_talk_setting_out
            java.lang.String r6 = "ttlive_video_talk_setting_out"
            int r3 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r3, r5, r6)
            android.view.animation.Animation r3 = android.view.animation.AnimationUtils.loadAnimation(r4, r3)
            r2.animationOut = r3
            com.bytedance.android.live.liveinteract.videotalk.utils.InteractFrequencyUtils r3 = new com.bytedance.android.live.liveinteract.videotalk.utils.InteractFrequencyUtils
            com.bytedance.android.live.core.setting.SettingKey<com.bytedance.android.livesdk.config.link.InteractFrequencyConfig> r4 = com.bytedance.android.livesdk.config.LiveConfigSettingKeys.VIDEO_EQUAL_SWITCH_FREQUENCY_CONFIG
            java.lang.String r5 = "LiveConfigSettingKeys.VI…L_SWITCH_FREQUENCY_CONFIG"
            kotlin.jvm.internal.l.b(r4, r5)
            java.lang.Object r4 = r4.getValue()
            java.lang.Class<com.bytedance.android.livesdk.config.link.InteractFrequencyConfig> r5 = com.bytedance.android.livesdk.config.link.InteractFrequencyConfig.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            com.bytedance.android.livesdk.config.link.InteractFrequencyConfig r4 = (com.bytedance.android.livesdk.config.link.InteractFrequencyConfig) r4
            r3.<init>(r4)
            r2.switchSceneFrequencyUtil = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog.<init>(com.bytedance.android.livesdkapi.depend.model.live.Room, android.content.Context, boolean, boolean, int):void");
    }

    public final boolean getMIsAnchor() {
        return this.mIsAnchor;
    }

    public final int getPosition() {
        return this.position;
    }

    public final Room getRoom() {
        return this.room;
    }

    /* renamed from: isVertical, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public final void setMIsAnchor(boolean z) {
        this.mIsAnchor = z;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final void setRoom(Room room) {
        l.d(room, "<set-?>");
        this.room = room;
    }

    public final void setVertical(boolean z) {
        this.isVertical = z;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final Animation getAnimationBgIn() {
        return this.animationBgIn;
    }

    public final Animation getAnimationBgOut() {
        return this.animationBgOut;
    }

    public final Animation getAnimationIn() {
        return this.animationIn;
    }

    public final Animation getAnimationOut() {
        return this.animationOut;
    }

    public final InteractFrequencyUtils getSwitchSceneFrequencyUtil() {
        return this.switchSceneFrequencyUtil;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x041a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog.onCreate(android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateLayoutSettingByScene() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog.updateLayoutSettingByScene():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enableEqualSetting(Integer scene) {
        h<d> linkUserInfoCenter;
        h<d> linkUserInfoCenter2;
        boolean z = false;
        if (scene != null && scene.intValue() == 8) {
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_video_camera_layout, "id", "iv_video_camera_layout")), ImageView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talk_switch_scene_selected_bg, "drawable", "ttlive_video_talk_switch_scene_selected_bg"));
            ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_equal_talkroom_layout, "id", "iv_equal_talkroom_layout")), ImageView.class, "com.byted.broadcast.lite")).setBackgroundColor(0);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_window_setting, "id", "tv_window_setting")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "tv_window_setting");
            textView.setVisibility(8);
            FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_lock, "id", "fl_lock")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout, "fl_lock");
            frameLayout.setVisibility(8);
            return;
        }
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_equal_talkroom_layout, "id", "iv_equal_talkroom_layout")), ImageView.class, "com.byted.broadcast.lite")).setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_video_talk_switch_scene_selected_bg, "drawable", "ttlive_video_talk_switch_scene_selected_bg"));
        ((ImageView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.iv_video_camera_layout, "id", "iv_video_camera_layout")), ImageView.class, "com.byted.broadcast.lite")).setBackgroundColor(0);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_window_setting, "id", "tv_window_setting")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_window_setting");
        textView2.setVisibility(0);
        FrameLayout frameLayout2 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_lock, "id", "fl_lock")), FrameLayout.class, "com.byted.broadcast.lite");
        l.b(frameLayout2, "fl_lock");
        frameLayout2.setVisibility(0);
        if (this.position != -1) {
            TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_lock_tips, "id", "tv_lock_tips")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView3, "tv_lock_tips");
            textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_lock_window_text, "string", "ttlive_interact_lock_window_text"), new Object[]{Integer.valueOf(this.position + 1)}), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_window_setting, "id", "tv_window_setting")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView4, "tv_window_setting");
            textView4.setVisibility(8);
            FrameLayout frameLayout3 = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_lock, "id", "fl_lock")), FrameLayout.class, "com.byted.broadcast.lite");
            l.b(frameLayout3, "fl_lock");
            frameLayout3.setVisibility(8);
        }
        Integer num = null;
        if (this.mIsAnchor) {
            IVideoTalkAnchorService a = IVideoTalkAnchorService.a.a();
            if (a != null && (linkUserInfoCenter2 = a.getLinkUserInfoCenter()) != null) {
                num = Integer.valueOf(linkUserInfoCenter2.a(this.position));
            }
            Switch r11 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_lock, "id", "switch_lock")), Switch.class, "com.byted.broadcast.lite");
            l.b(r11, "switch_lock");
            int ordinal = g.a.b.ordinal();
            if (num != null && num.intValue() == ordinal) {
                z = true;
            }
            r11.setChecked(z);
            return;
        }
        IVideoTalkGuestService a2 = IVideoTalkGuestService.b.a();
        if (a2 != null && (linkUserInfoCenter = a2.getLinkUserInfoCenter()) != null) {
            num = Integer.valueOf(linkUserInfoCenter.a(this.position));
        }
        Switch r112 = (Switch) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_lock, "id", "switch_lock")), Switch.class, "com.byted.broadcast.lite");
        l.b(r112, "switch_lock");
        int ordinal2 = g.a.b.ordinal();
        if (num != null && num.intValue() == ordinal2) {
            z = true;
        }
        r112.setChecked(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void disableEqualSetting() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_layout_setting, "id", "tv_layout_setting")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_layout_setting");
        textView.setVisibility(8);
        ConstraintLayout constraintLayout = (ConstraintLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cl_layout_switch, "id", "cl_layout_switch")), ConstraintLayout.class, "com.byted.broadcast.lite");
        l.b(constraintLayout, "cl_layout_switch");
        constraintLayout.setVisibility(8);
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.tv_window_setting, "id", "tv_window_setting")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "tv_window_setting");
        textView2.setVisibility(8);
        FrameLayout frameLayout = (FrameLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.fl_lock, "id", "fl_lock")), FrameLayout.class, "com.byted.broadcast.lite");
        l.b(frameLayout, "fl_lock");
        frameLayout.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchScene(final int toScene) {
        int i;
        String str;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        r<IVideoTalkRoomSubScene> r2;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
        SwitchSceneWithPlayModeEvent a2;
        r<IVideoTalkRoomSubScene> r3;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene3;
        SwitchSceneWithPlayModeEvent a3;
        final RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        if (roomContext != null && (r3 = roomContext.r()) != null && (iVideoTalkRoomSubScene3 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r3.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a3 = iVideoTalkRoomSubScene3.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a3.getA()), (Integer) null, 4, (Object) null);
        }
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("selection", toScene == 12 ? "party" : "radio");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_layout_change", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
        if (roomContext != null && (r2 = roomContext.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a2 = iVideoTalkRoomSubScene2.a()) != null) {
            Integer valueOf = Integer.valueOf(a2.getA());
            if (!(((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue() == toScene)) {
                valueOf = null;
            }
            if (valueOf != null) {
                ((Number) ZeusTransformUtils.preCheckCast(valueOf, Number.class, "com.byted.broadcast.lite")).intValue();
                return;
            }
        }
        j.a a4 = new j.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).a(4);
        if (toScene == 12) {
            i = R.string.ttlive_video_talk_switch_to_equal_tips;
            str = "ttlive_video_talk_switch_to_equal_tips";
        } else {
            i = R.string.ttlive_video_talk_switch_to_camera_tips;
            str = "ttlive_video_talk_switch_to_camera_tips";
        }
        a4.c(ZeusTransformUtils.mapRes(i, "string", str)).a(2.0f).b(0, ZeusTransformUtils.mapRes(R.string.ttlive_video_talk_switch_scene_confirm, "string", "ttlive_video_talk_switch_scene_confirm"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog$switchScene$liveDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                VideoTalkSettingDialog.this.dismiss();
                if (VideoTalkSettingDialog.this.getSwitchSceneFrequencyUtil().canOperate()) {
                    IVideoTalkAnchorService a5 = IVideoTalkAnchorService.a.a();
                    if (a5 != null) {
                        a5.switchScene(toScene);
                    }
                } else {
                    au.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_camera_toofast, "string", "ttlive_interact_camera_toofast"));
                }
                VideoTalkSettingDialog.this.logLayoutChangeClick(roomContext, "confirm");
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).b(1, ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"), (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog$switchScene$liveDialog$2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
                VideoTalkSettingDialog.this.logLayoutChangeClick(roomContext, "cancel");
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).d(false).c();
        HashMap hashMap2 = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a.getA()), (Integer) null, 4, (Object) null);
        }
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"));
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_layout_change_popup_show", (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logLayoutChangeClick(RoomContext roomContext, String str) {
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a;
        HashMap hashMap = new HashMap();
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
        if (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a = iVideoTalkRoomSubScene.a()) != null) {
            TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a.getA()), (Integer) null, 4, (Object) null);
        }
        TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("selection", str);
        com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_layout_change_popup_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void goOut() {
        Animation animation = this.animationOut;
        l.b(animation, "animationOut");
        animation.setDuration(250L);
        Animation animation2 = this.animationOut;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.setting_content, "id", "setting_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        this.animationOut.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkSettingDialog$goOut$2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation3) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation3) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation3) {
                VideoTalkSettingDialog.this.dismiss();
            }
        }, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        Animation animation3 = this.animationBgOut;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void goIn() {
        Animation animation = this.animationIn;
        l.b(animation, "animationIn");
        animation.setDuration(250L);
        Animation animation2 = this.animationIn;
        if (animation2 != null) {
            ((LinearLayout) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.setting_content, "id", "setting_content")), LinearLayout.class, "com.byted.broadcast.lite")).startAnimation(animation2);
        }
        Animation animation3 = this.animationBgIn;
        if (animation3 != null) {
            findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside")).startAnimation(animation3);
        }
        Animation animation4 = this.animationBgIn;
        l.b(animation4, "animationBgIn");
        animation4.setFillAfter(true);
    }

    public void onBackPressed() {
        goOut();
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_video_talk_setting, "layout", "ttlive_dialog_interact_video_talk_setting");
    }
}
