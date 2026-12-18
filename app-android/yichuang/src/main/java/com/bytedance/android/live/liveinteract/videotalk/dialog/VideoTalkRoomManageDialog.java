package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAdminService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkAnchorService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.base.h;
import com.bytedance.android.live.liveinteract.plantform.camera.ISwitchCameraManager;
import com.bytedance.android.live.liveinteract.plantform.model.d;
import com.bytedance.android.live.liveinteract.plantform.utils.LinkSlardarMonitor;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomABSettingUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.ui.v;
import com.bytedance.android.livesdk.chatroom.viewmodel.IVideoTalkRoomSubScene;
import com.bytedance.android.livesdk.chatroom.viewmodel.SwitchSceneWithPlayModeEvent;
import com.bytedance.android.livesdk.common.c;
import com.bytedance.android.livesdk.config.link.b;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.live.datacontext.DataContexts;
import com.bytedance.live.datacontext.IConstantNullable;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkRoomManageDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\b\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0006J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u00020\u001e2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u000e\u0010'\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\nJ\u0010\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\u001eH\u0002J\b\u0010,\u001a\u00020\u001eH\u0002J\b\u0010-\u001a\u00020\u001eH\u0002J\b\u0010.\u001a\u00020\u001eH\u0002R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkRoomManageDialog;", "Lcom/bytedance/android/livesdk/common/BaseLiveDialog;", "Landroid/view/View$OnClickListener;", "mContext", "Landroid/content/Context;", "targetUser", "Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "mIsAnchor", "", "userId", "", "(Landroid/content/Context;Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;ZLjava/lang/String;)V", "mCancel", "Landroid/widget/TextView;", "mCancelSilence", "mDisconnect", "mHint", "mSendGift", "mShowProfile", "mSilence", "mSwitchCamera", "mTargetUser", "requestPage", "getTargetUser", "()Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;", "setTargetUser", "(Lcom/bytedance/android/live/liveinteract/plantform/model/LinkPlayerInfo;)V", "getUserId", "()Ljava/lang/String;", "initViews", "", "isSelf", "userInfo", "onClick", v.a, "Landroid/view/View;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "setParams", "showAdminExceptionToast", "operation", "Lcom/bytedance/android/live/liveinteract/plantform/utils/TalkRoomOperate;", "showProfile", "silence", "unSilence", "wannaDisconnect", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkRoomManageDialog extends c implements View.OnClickListener {
    private TextView mCancel;
    private TextView mCancelSilence;
    private TextView mDisconnect;
    private TextView mHint;
    private final boolean mIsAnchor;
    private TextView mSendGift;
    private TextView mShowProfile;
    private TextView mSilence;
    private TextView mSwitchCamera;
    private d mTargetUser;
    private String requestPage;
    private d targetUser;
    private final String userId;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public VideoTalkRoomManageDialog(android.content.Context r3, com.bytedance.android.live.liveinteract.plantform.model.d r4, boolean r5, java.lang.String r6) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            java.lang.String r0 = "mContext"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "userId"
            kotlin.jvm.internal.l.d(r6, r0)
            r0 = 1
            r2.<init>(r3, r0)
            r2.targetUser = r4
            r2.mIsAnchor = r5
            r2.userId = r6
            r2.mTargetUser = r4
            java.lang.String r3 = ""
            r2.requestPage = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog.<init>(android.content.Context, com.bytedance.android.live.liveinteract.plantform.model.d, boolean, java.lang.String):void");
    }

    public final d getTargetUser() {
        return this.targetUser;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final void setTargetUser(d dVar) {
        this.targetUser = dVar;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_video_talkroom_manage, "layout", "ttlive_dialog_video_talkroom_manage"), (ViewGroup) null, "com.byted.broadcast.lite"));
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
        }
        initViews();
    }

    public final VideoTalkRoomManageDialog setParams(String requestPage) {
        l.d(requestPage, "requestPage");
        this.requestPage = requestPage;
        return this;
    }

    private final void initViews() {
        CharSequence charSequence;
        User a;
        User a2;
        String str;
        r<IVideoTalkRoomSubScene> r;
        IVideoTalkRoomSubScene iVideoTalkRoomSubScene;
        SwitchSceneWithPlayModeEvent a3;
        IVideoTalkGuestService a4;
        h<d> linkUserInfoCenter;
        if (this.mTargetUser == null) {
            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.userId, CharSequence.class, "com.byted.broadcast.lite")) && (a4 = IVideoTalkGuestService.b.a()) != null && (linkUserInfoCenter = a4.getLinkUserInfoCenter()) != null) {
                String str2 = this.userId;
                this.mTargetUser = (d) ZeusTransformUtils.preCheckCast(linkUserInfoCenter.a(str2, linkUserInfoCenter.d(str2)), d.class, "com.byted.broadcast.lite");
            }
            if (this.mTargetUser == null) {
                return;
            }
        }
        this.mSilence = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")), TextView.class, "com.byted.broadcast.lite");
        this.mCancelSilence = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")), TextView.class, "com.byted.broadcast.lite");
        this.mDisconnect = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")), TextView.class, "com.byted.broadcast.lite");
        this.mSendGift = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.send_gift, "id", "send_gift")), TextView.class, "com.byted.broadcast.lite");
        this.mSwitchCamera = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.switch_camera, "id", "switch_camera")), TextView.class, "com.byted.broadcast.lite");
        this.mShowProfile = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.show_profile, "id", "show_profile")), TextView.class, "com.byted.broadcast.lite");
        this.mCancel = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")), TextView.class, "com.byted.broadcast.lite");
        this.mHint = (TextView) ZeusTransformUtils.preCheckCast(findViewById(ZeusTransformUtils.mapRes(R.id.hint, "id", "hint")), TextView.class, "com.byted.broadcast.lite");
        TextView textView = this.mSilence;
        if (textView != null) {
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView2 = this.mCancelSilence;
        if (textView2 != null) {
            textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView3 = this.mDisconnect;
        if (textView3 != null) {
            textView3.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView4 = this.mSendGift;
        if (textView4 != null) {
            textView4.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView5 = this.mShowProfile;
        if (textView5 != null) {
            textView5.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        TextView textView6 = this.mCancel;
        if (textView6 != null) {
            textView6.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        if (!this.mIsAnchor && !((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h()) {
            TextView textView7 = this.mHint;
            if (textView7 != null) {
                textView7.setVisibility(8);
            }
            TextView textView8 = this.mSendGift;
            if (textView8 != null) {
                textView8.setVisibility(8);
            }
            TextView textView9 = this.mShowProfile;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
        } else {
            TextView textView10 = this.mHint;
            if (textView10 != null) {
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                d dVar = this.mTargetUser;
                if (!l.a(b, (dVar == null || (a2 = dVar.a()) == null) ? null : a2.getId())) {
                    int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_video_talk_manager_title, "string", "ttlive_live_video_talk_manager_title");
                    Object[] objArr = new Object[1];
                    d dVar2 = this.mTargetUser;
                    objArr[0] = (dVar2 == null || (a = dVar2.a()) == null) ? null : a.getNickName();
                    charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes, objArr), CharSequence.class, "com.byted.broadcast.lite");
                } else {
                    charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_hint_self, "string", "ttlive_live_interact_hint_self")), CharSequence.class, "com.byted.broadcast.lite");
                }
                textView10.setText(charSequence);
            }
        }
        d dVar3 = this.mTargetUser;
        Integer valueOf = dVar3 != null ? Integer.valueOf(dVar3.d) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            TextView textView11 = this.mSilence;
            if (textView11 != null) {
                textView11.setVisibility(0);
            }
            TextView textView12 = this.mCancelSilence;
            if (textView12 != null) {
                textView12.setVisibility(8);
            }
        } else if (valueOf != null && valueOf.intValue() == 1) {
            TextView textView13 = this.mSilence;
            if (textView13 != null) {
                textView13.setVisibility(8);
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mCancelSilence, View.class, "com.byted.broadcast.lite"), 0);
        } else if (valueOf != null && valueOf.intValue() == 3) {
            TextView textView14 = this.mSilence;
            if (textView14 != null) {
                textView14.setVisibility(8);
            }
            UIUtils.setViewVisibility((View) ZeusTransformUtils.preCheckCast(this.mCancelSilence, View.class, "com.byted.broadcast.lite"), 0);
        } else if (valueOf != null && valueOf.intValue() == 2) {
            TextView textView15 = this.mSilence;
            if (textView15 != null) {
                textView15.setVisibility(8);
            }
            TextView textView16 = this.mCancelSilence;
            if (textView16 != null) {
                textView16.setVisibility(0);
            }
        }
        final RoomContext roomContext = (RoomContext) ZeusTransformUtils.preCheckCast(j.a(RoomContext.class), RoomContext.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.d h = com.bytedance.android.live.linkpk.d.h();
        l.b(h, "LinkInRoomDataHolder.inst()");
        if (b.a(true, h.j()) || (roomContext != null && (r = roomContext.r()) != null && (iVideoTalkRoomSubScene = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a3 = iVideoTalkRoomSubScene.a()) != null && a3.getA() == 12)) {
            TextView textView17 = this.mSwitchCamera;
            if (textView17 != null) {
                textView17.setVisibility(0);
            }
            final ISwitchCameraManager a5 = ISwitchCameraManager.a.a();
            if (a5 != null) {
                d dVar4 = this.targetUser;
                if (dVar4 == null || (str = dVar4.d()) == null) {
                    str = "";
                }
                if (a5.a(str)) {
                    TextView textView18 = this.mSwitchCamera;
                    if (textView18 != null) {
                        textView18.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_close_camera, "string", "ttlive_interact_close_camera")), CharSequence.class, "com.byted.broadcast.lite"));
                    }
                } else {
                    TextView textView19 = this.mSwitchCamera;
                    if (textView19 != null) {
                        textView19.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_open_camera, "string", "ttlive_interact_open_camera")), CharSequence.class, "com.byted.broadcast.lite"));
                    }
                }
                TextView textView20 = this.mSwitchCamera;
                if (textView20 != null) {
                    textView20.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new View.OnClickListener(a5, this, roomContext) { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog$initViews$$inlined$let$lambda$1
                        final /* synthetic */ ISwitchCameraManager $manager;
                        final /* synthetic */ RoomContext $roomContext$inlined;
                        final /* synthetic */ VideoTalkRoomManageDialog this$0;

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.$manager = (ISwitchCameraManager) ZeusTransformUtils.wrapperContextForParams(a5, ISwitchCameraManager.class, "com.byted.broadcast.lite");
                            this.this$0 = this;
                            this.$roomContext$inlined = roomContext;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            String str3;
                            String str4;
                            String str5;
                            String d;
                            User a6;
                            User a7;
                            r<IVideoTalkRoomSubScene> r2;
                            IVideoTalkRoomSubScene iVideoTalkRoomSubScene2;
                            SwitchSceneWithPlayModeEvent a8;
                            List<Integer> b2;
                            r<IVideoTalkRoomSubScene> r3;
                            IVideoTalkRoomSubScene iVideoTalkRoomSubScene3;
                            SwitchSceneWithPlayModeEvent a9;
                            HashMap hashMap = new HashMap();
                            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("live_type", "video_live");
                            RoomContext roomContext2 = this.$roomContext$inlined;
                            if (roomContext2 != null && (r3 = roomContext2.r()) != null && (iVideoTalkRoomSubScene3 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r3.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a9 = iVideoTalkRoomSubScene3.a()) != null) {
                                TalkRoomLogUtils.a((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), Integer.valueOf(a9.getA()), (Integer) null, 4, (Object) null);
                            }
                            RoomContext roomContext3 = this.$roomContext$inlined;
                            if (roomContext3 != null && (r2 = roomContext3.r()) != null && (iVideoTalkRoomSubScene2 = (IVideoTalkRoomSubScene) ZeusTransformUtils.preCheckCast(r2.c(), IVideoTalkRoomSubScene.class, "com.byted.broadcast.lite")) != null && (a8 = iVideoTalkRoomSubScene2.a()) != null && (b2 = a8.b()) != null) {
                                if ((b2.contains(1) ? b2 : null) != null) {
                                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("play_type", "video_friend");
                                }
                            }
                            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                            d targetUser = this.this$0.getTargetUser();
                            String str6 = "";
                            if (targetUser == null || (a7 = targetUser.a()) == null || (str3 = a7.getIdStr()) == null) {
                                str3 = "";
                            }
                            map.put("to_user_id", str3);
                            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
                            ISwitchCameraManager iSwitchCameraManager = this.$manager;
                            d targetUser2 = this.this$0.getTargetUser();
                            if (targetUser2 == null || (str4 = targetUser2.d()) == null) {
                                str4 = "";
                            }
                            map2.put("button_type", iSwitchCameraManager.a(str4) ? "on" : "off");
                            com.bytedance.android.livesdk.log.h.a().a("livesdk_anchor_audience_connection_user_camera_open_click", (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"), new Object[]{Room.class});
                            this.this$0.dismiss();
                            ISwitchCameraManager iSwitchCameraManager2 = this.$manager;
                            d targetUser3 = this.this$0.getTargetUser();
                            if (targetUser3 == null || (a6 = targetUser3.a()) == null || (str5 = a6.getId()) == null) {
                                str5 = "";
                            }
                            ISwitchCameraManager iSwitchCameraManager3 = this.$manager;
                            d targetUser4 = this.this$0.getTargetUser();
                            if (targetUser4 != null && (d = targetUser4.d()) != null) {
                                str6 = d;
                            }
                            iSwitchCameraManager2.a(str5, !iSwitchCameraManager3.a(str6));
                        }
                    }, View.OnClickListener.class, "com.byted.broadcast.lite"));
                    return;
                }
                return;
            }
            return;
        }
        TextView textView21 = this.mSwitchCamera;
        if (textView21 != null) {
            textView21.setVisibility(8);
        }
    }

    public final boolean isSelf(d dVar) {
        User a;
        return l.a((dVar == null || (a = dVar.a()) == null) ? null : a.getId(), ((IUserService) ZeusTransformUtils.preCheckCast(e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        l.d(v, v.a);
        int id = v.getId();
        if (id == ZeusTransformUtils.mapRes(R.id.silence, "id", "silence")) {
            silence();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.cancel_silence, "id", "cancel_silence")) {
            unSilence();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.disconnect, "id", "disconnect")) {
            if (TalkRoomABSettingUtils.a(this.mIsAnchor) && isSelf(this.mTargetUser)) {
                dismiss();
                com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog a = e.a.a(com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.b, 8, this.mIsAnchor, this.requestPage, (String) null, (a) null, 24, (Object) null);
                FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
                if (fragmentActivity == null) {
                    l.a();
                }
                l.b(fragmentActivity, "ContextUtil.contextToFragmentActivity(context)!!");
                a.show(fragmentActivity.getSupportFragmentManager(), com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog.a);
                return;
            }
            wannaDisconnect();
            return;
        }
        if (id == ZeusTransformUtils.mapRes(R.id.show_profile, "id", "show_profile")) {
            showProfile();
        } else if (id == ZeusTransformUtils.mapRes(R.id.cancel, "id", "cancel")) {
            dismiss();
        }
    }

    private final void unSilence() {
        User a;
        String id;
        IVideoTalkAdminService a2;
        User a3;
        String id2;
        IVideoTalkAnchorService a4;
        dismiss();
        if (this.mIsAnchor) {
            d dVar = this.mTargetUser;
            if (dVar != null && (a3 = dVar.a()) != null && (id2 = a3.getId()) != null && (a4 = IVideoTalkAnchorService.a.a()) != null) {
                a4.unsilence(id2, false);
            }
            TalkRoomLogUtils.a(this.requestPage, (Boolean) null, (List) null, 6, (Object) null);
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() && !isSelf(this.mTargetUser)) {
            d dVar2 = this.mTargetUser;
            if (dVar2 != null && (a = dVar2.a()) != null && (id = a.getId()) != null && (a2 = IVideoTalkAdminService.a.a()) != null) {
                a2.unsilence(id);
            }
            TalkRoomLogUtils.a(this.requestPage, (Boolean) null, (List) null, 6, (Object) null);
            return;
        }
        if (isSelf(this.mTargetUser)) {
            IVideoTalkGuestService a5 = IVideoTalkGuestService.b.a();
            if (a5 != null) {
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                a5.unsilence(b);
            }
            TalkRoomLogUtils.a(this.requestPage, (Boolean) null, (List) null, 6, (Object) null);
            return;
        }
        showAdminExceptionToast(TalkRoomOperate.UNSILENCE);
    }

    private final void silence() {
        User a;
        String id;
        IVideoTalkAdminService a2;
        User a3;
        String id2;
        IVideoTalkAnchorService a4;
        dismiss();
        if (this.mIsAnchor) {
            d dVar = this.mTargetUser;
            if (dVar != null && (a3 = dVar.a()) != null && (id2 = a3.getId()) != null && (a4 = IVideoTalkAnchorService.a.a()) != null) {
                a4.silence(id2, false);
            }
            TalkRoomLogUtils.a(this.requestPage, (Integer) null, (List) null, 6, (Object) null);
            return;
        }
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() && !isSelf(this.mTargetUser)) {
            d dVar2 = this.mTargetUser;
            if (dVar2 != null && (a = dVar2.a()) != null && (id = a.getId()) != null && (a2 = IVideoTalkAdminService.a.a()) != null) {
                a2.silence(id);
            }
            TalkRoomLogUtils.a(this.requestPage, (Integer) null, (List) null, 6, (Object) null);
            return;
        }
        if (isSelf(this.mTargetUser)) {
            IVideoTalkGuestService a5 = IVideoTalkGuestService.b.a();
            if (a5 != null) {
                String b = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().b();
                l.b(b, "ServiceManager.getServic…ava).user().currentUserId");
                a5.silence(b);
            }
            TalkRoomLogUtils.a(this.requestPage, (Integer) null, (List) null, 6, (Object) null);
            return;
        }
        showAdminExceptionToast(TalkRoomOperate.SILENCE);
    }

    private final void showProfile() {
        dismiss();
        com.bytedance.android.livesdk.ak.a a = com.bytedance.android.livesdk.ak.a.a();
        d dVar = this.mTargetUser;
        a.a(new UserProfileEvent(dVar != null ? dVar.a() : null).setClickUserPosition(UserProfileEvent.POSITION_LINKED_AUDIENCE).setReportSource("audience_audio").setReportType(UserProfileEvent.DATA_TYPE_CARD_LINKED_AUDIENCE).setShowSendGift(true));
    }

    private final void wannaDisconnect() {
        String a;
        DialogInterface.OnClickListener onClickListener;
        User a2;
        User a3;
        dismiss();
        String a4 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_confirm_kick_out, "string", "ttlive_live_interact_confirm_kick_out"));
        String a5 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        String str = null;
        if (this.mIsAnchor) {
            int mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_anchor_disconnect_confirm_with_info, "string", "ttlive_live_radio_interact_anchor_disconnect_confirm_with_info");
            Object[] objArr = new Object[1];
            d dVar = this.mTargetUser;
            if (dVar != null && (a3 = dVar.a()) != null) {
                str = a3.getNickName();
            }
            objArr[0] = d.b(str);
            a = an.a(mapRes, objArr);
            l.b(a, "ResUtil.getString(\n     …getUser?.user?.nickName))");
            onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog$wannaDisconnect$1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d dVar2;
                    User a6;
                    String secUid;
                    IVideoTalkAnchorService a7;
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    l.d(dialogInterface2, "dialog");
                    dialogInterface2.dismiss();
                    dVar2 = VideoTalkRoomManageDialog.this.mTargetUser;
                    if (dVar2 == null || (a6 = dVar2.a()) == null || (secUid = a6.getSecUid()) == null || (a7 = IVideoTalkAnchorService.a.a()) == null) {
                        return;
                    }
                    String id = a6.getId();
                    l.b(id, "user.id");
                    a7.kickout(id, secUid);
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        } else if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().h() && !isSelf(this.mTargetUser)) {
            int mapRes2 = ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_anchor_disconnect_confirm_with_info, "string", "ttlive_live_radio_interact_anchor_disconnect_confirm_with_info");
            Object[] objArr2 = new Object[1];
            d dVar2 = this.mTargetUser;
            if (dVar2 != null && (a2 = dVar2.a()) != null) {
                str = a2.getNickName();
            }
            objArr2[0] = d.b(str);
            a = an.a(mapRes2, objArr2);
            l.b(a, "ResUtil.getString(\n     …getUser?.user?.nickName))");
            onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog$wannaDisconnect$2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    d dVar3;
                    User a6;
                    String secUid;
                    IVideoTalkAdminService a7;
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    l.d(dialogInterface2, "dialog");
                    dialogInterface2.dismiss();
                    dVar3 = VideoTalkRoomManageDialog.this.mTargetUser;
                    if (dVar3 == null || (a6 = dVar3.a()) == null || (secUid = a6.getSecUid()) == null || (a7 = IVideoTalkAdminService.a.a()) == null) {
                        return;
                    }
                    String id = a6.getId();
                    l.b(id, "user.id");
                    a7.kickOut(id, secUid);
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        } else if (isSelf(this.mTargetUser)) {
            a = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_live_radio_interact_audience_disconnect_confirm, "string", "ttlive_live_radio_interact_audience_disconnect_confirm"));
            l.b(a, "ResUtil.getString(R.stri…ience_disconnect_confirm)");
            onClickListener = (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog$wannaDisconnect$3
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    String str2;
                    String str3;
                    int i2;
                    DialogInterface dialogInterface2 = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite");
                    l.d(dialogInterface2, "dialog");
                    dialogInterface2.dismiss();
                    IVideoTalkGuestService a6 = IVideoTalkGuestService.b.a();
                    if (a6 != null) {
                        str3 = VideoTalkRoomManageDialog.this.requestPage;
                        int hashCode = str3.hashCode();
                        if (hashCode != -1383228885) {
                            if (hashCode == 3526149 && str3.equals("seat")) {
                                i2 = com.bytedance.android.live.liveinteract.plantform.c.a.i;
                                a6.disconnect(i2, true);
                            }
                            i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
                            a6.disconnect(i2, true);
                        } else {
                            if (str3.equals("bottom")) {
                                i2 = com.bytedance.android.live.liveinteract.plantform.c.a.j;
                                a6.disconnect(i2, true);
                            }
                            i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
                            a6.disconnect(i2, true);
                        }
                    }
                    str2 = VideoTalkRoomManageDialog.this.requestPage;
                    TalkRoomLogUtils.b(str2, null, null, 6, null);
                }
            }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite");
        } else {
            showAdminExceptionToast(TalkRoomOperate.DISCONNECT);
            return;
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context, "context");
        glide.a d = new glide.a(context).d(a);
        l.b(a4, "rBtText");
        glide.a b = d.b(a4, onClickListener);
        l.b(a5, "lBtText");
        b.a(a5, (DialogInterface.OnClickListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnClickListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkRoomManageDialog$wannaDisconnect$4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialogInterface, DialogInterface.class, "com.byted.broadcast.lite")).dismiss();
            }
        }, DialogInterface.OnClickListener.class, "com.byted.broadcast.lite")).f();
    }

    private final void showAdminExceptionToast(TalkRoomOperate talkRoomOperate) {
        if (((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().g()) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_admin_not_allow_operate_for_talk_room, "string", "ttlive_admin_not_allow_operate_for_talk_room"));
        } else {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_guest_not_allow_operate_for_talk_room, "string", "ttlive_guest_not_allow_operate_for_talk_room"));
        }
        LinkSlardarMonitor.a(talkRoomOperate);
    }
}
