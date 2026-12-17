package com.bytedance.android.live.liveinteract.videotalk.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.IVideoTalkGuestService;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener;
import com.bytedance.android.live.liveinteract.plantform.core.SimpleGuestLinkListener;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.a;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.utils.c.b;
import com.bytedance.android.livesdk.utils.o;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: VideoTalkBeInvitedDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 92\u00020\u0001:\u00019B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010%\u001a\u0004\u0018\u00010&H\u0002J\b\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010,\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010-\u001a\u00020.2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J&\u0010/\u001a\u0004\u0018\u0001002\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001042\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\b\u00105\u001a\u00020(H\u0016J\b\u00106\u001a\u00020(H\u0016J\u001a\u00107\u001a\u00020(2\u0006\u00108\u001a\u0002002\b\u0010*\u001a\u0004\u0018\u00010+H\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkBeInvitedDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "animation", "Landroid/view/animation/Animation;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "mLinkMicMsg", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "getMLinkMicMsg", "()Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "setMLinkMicMsg", "(Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;)V", "mListener", "Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleGuestLinkListener;", "getMListener", "()Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleGuestLinkListener;", "setMListener", "(Lcom/bytedance/android/live/liveinteract/plantform/core/SimpleGuestLinkListener;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mTimeDown", "", "getMTimeDown", "()I", "setMTimeDown", "(I)V", "mUserAnimation", "mUserAnimationOut", "getGuestLinkManager", "Lcom/bytedance/android/live/liveinteract/plantform/core/GuestLinkManager;", "hideKeyBoard", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onResume", "onViewCreated", "view", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class VideoTalkBeInvitedDialog extends LiveDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private Animation animation;
    private ca mLinkMicMsg;
    private Room mRoom;
    private Animation mUserAnimation;
    private Animation mUserAnimationOut;
    private CompositeDisposable mCompositeDisposable = new CompositeDisposable();
    private int mTimeDown = 9;
    private SimpleGuestLinkListener mListener = (SimpleGuestLinkListener) ZeusTransformUtils.preCheckCast(new SimpleGuestLinkListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$mListener$1
        @Override // com.bytedance.android.live.liveinteract.plantform.core.SimpleGuestLinkListener, com.bytedance.android.live.liveinteract.plantform.core.IGuestLinkListener
        public void onReplySuccess(a aVar, int i) {
            l.d(aVar, "result");
            super.onReplySuccess(aVar, i);
            VideoTalkBeInvitedDialog.this.getMCompositeDisposable().dispose();
            Dialog dialog = VideoTalkBeInvitedDialog.this.getDialog();
            if (dialog != null) {
                dialog.dismiss();
            }
        }
    }, SimpleGuestLinkListener.class, "com.byted.broadcast.lite");

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this._$_findViewCache.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final CompositeDisposable getMCompositeDisposable() {
        return this.mCompositeDisposable;
    }

    public final void setMCompositeDisposable(CompositeDisposable compositeDisposable) {
        l.d(compositeDisposable, "<set-?>");
        this.mCompositeDisposable = compositeDisposable;
    }

    public final Room getMRoom() {
        return this.mRoom;
    }

    public final void setMRoom(Room room) {
        this.mRoom = room;
    }

    public final ca getMLinkMicMsg() {
        return this.mLinkMicMsg;
    }

    public final void setMLinkMicMsg(ca caVar) {
        this.mLinkMicMsg = caVar;
    }

    public final int getMTimeDown() {
        return this.mTimeDown;
    }

    public final void setMTimeDown(int i) {
        this.mTimeDown = i;
    }

    public final SimpleGuestLinkListener getMListener() {
        return this.mListener;
    }

    public final void setMListener(SimpleGuestLinkListener simpleGuestLinkListener) {
        l.d(simpleGuestLinkListener, "<set-?>");
        this.mListener = simpleGuestLinkListener;
    }

    /* compiled from: VideoTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkBeInvitedDialog$Companion;", "", "()V", "newInstance", "Lcom/bytedance/android/live/liveinteract/videotalk/dialog/VideoTalkBeInvitedDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "msg", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final VideoTalkBeInvitedDialog newInstance(Room room, ca caVar) {
            l.d(room, "room");
            l.d(caVar, "msg");
            VideoTalkBeInvitedDialog videoTalkBeInvitedDialog = new VideoTalkBeInvitedDialog();
            videoTalkBeInvitedDialog.setMRoom(room);
            videoTalkBeInvitedDialog.setMLinkMicMsg(caVar);
            return videoTalkBeInvitedDialog;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
        GuestLinkManager guestLinkManager = getGuestLinkManager();
        if (guestLinkManager != null) {
            guestLinkManager.a((IGuestLinkListener) ZeusTransformUtils.preCheckCast(this.mListener, IGuestLinkListener.class, "com.byted.broadcast.lite"));
        }
        this.animation = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited, "anim", "ttlive_video_talk_beinvited"));
        this.mUserAnimation = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user, "anim", "ttlive_video_talk_beinvited_user"));
        this.mUserAnimationOut = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user_out, "anim", "ttlive_video_talk_beinvited_user_out"));
        Animation animation = this.mUserAnimation;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.animation;
        if (animation2 != null) {
            animation2.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
        Animation animation3 = this.mUserAnimation;
        if (animation3 != null) {
            animation3.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new DialogInterface.OnCancelListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$onCreateDialog$1
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                VideoTalkBeInvitedDialog.this.hideKeyBoard();
            }
        }, DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(false);
        return onCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        l.b(dialog, "dialog");
        Window window = dialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setGravity(80);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_video_talk_invited, "layout", "ttlive_dialog_interact_video_talk_invited"), container, false, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        HSImageView hSImageView;
        View _$_findCachedViewById;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ca caVar = this.mLinkMicMsg;
        if (caVar != null) {
            if (!l.a(this.mRoom != null ? r5.getOwnerUserId() : null, caVar.d)) {
                ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.invite_description_tv, "id", "invite_description_tv")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_admin_invite, "string", "ttlive_interact_video_talk_admin_invite"));
            } else {
                ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.invite_description_tv, "id", "invite_description_tv")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_anchor_invite, "string", "ttlive_interact_video_talk_anchor_invite"));
            }
            HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite");
            ca.a aVar = caVar.S;
            com.bytedance.android.livesdk.chatroom.utils.l.b(hSImageView2, aVar != null ? aVar.b : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "name");
            ca.a aVar2 = caVar.S;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar2 != null ? aVar2.a : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        Animation animation = this.animation;
        if (animation != null && (_$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.anim1, "id", "anim1"))) != null) {
            _$_findCachedViewById.startAnimation(animation);
        }
        Animation animation2 = this.mUserAnimation;
        if (animation2 != null && (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) != null) {
            hSImageView.startAnimation(animation2);
        }
        Animation animation3 = this.mUserAnimation;
        if (animation3 != null) {
            animation3.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$onViewCreated$4
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation4) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation4) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation4) {
                    Animation animation5;
                    HSImageView hSImageView3;
                    animation5 = VideoTalkBeInvitedDialog.this.mUserAnimationOut;
                    if (animation5 == null || (hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(VideoTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    hSImageView3.startAnimation(animation5);
                }
            }, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
        Animation animation4 = this.mUserAnimationOut;
        if (animation4 != null) {
            animation4.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new Animation.AnimationListener() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$onViewCreated$5
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation5) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation5) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation5) {
                    Animation animation6;
                    HSImageView hSImageView3;
                    animation6 = VideoTalkBeInvitedDialog.this.mUserAnimation;
                    if (animation6 == null || (hSImageView3 = (HSImageView) ZeusTransformUtils.preCheckCast(VideoTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                        return;
                    }
                    hSImageView3.startAnimation(animation6);
                }
            }, Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new VideoTalkBeInvitedDialog$onViewCreated$6(this), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.accept, "id", "accept")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(o.a(0L, (Function1) ZeusTransformUtils.preCheckCast(new VideoTalkBeInvitedDialog$onViewCreated$7(this), Function1.class, "com.byted.broadcast.lite"), 1, (Object) null), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "refuse");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time"), new Object[]{Integer.valueOf(this.mTimeDown)}), CharSequence.class, "com.byted.broadcast.lite"));
        this.mCompositeDisposable.add(b.a(1L, TimeUnit.SECONDS).take(this.mTimeDown + 1).map((Function) ZeusTransformUtils.preCheckCast(new Function<T, R>() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$onViewCreated$8
            public /* synthetic */ Object apply(Object obj) {
                return Long.valueOf(apply((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
            }

            public final long apply(Long l) {
                l.d(l, "sec");
                return VideoTalkBeInvitedDialog.this.getMTimeDown() - l.longValue();
            }
        }, Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new Consumer<Long>() { // from class: com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkBeInvitedDialog$onViewCreated$9
            public /* synthetic */ void accept(Object obj) {
                accept((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
            }

            public final void accept(Long l) {
                ca mLinkMicMsg;
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(VideoTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView3, "refuse");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time"), new Object[]{Integer.valueOf((int) l.longValue())}), CharSequence.class, "com.byted.broadcast.lite"));
                if (l != null && l.longValue() == 0) {
                    VideoTalkBeInvitedDialog.this.dismiss();
                    Room mRoom = VideoTalkBeInvitedDialog.this.getMRoom();
                    if (mRoom == null || (mLinkMicMsg = VideoTalkBeInvitedDialog.this.getMLinkMicMsg()) == null || !com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.f()) {
                        return;
                    }
                    IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
                    if (a != null) {
                        long id = mRoom.getId();
                        String str = mLinkMicMsg.d;
                        l.b(str, "msg.openId");
                        a.reply(id, str, dq.Reject.ordinal(), 2);
                    }
                    TalkRoomLogUtils.a("overtime", (Boolean) null, 2, (Object) null);
                }
            }
        }, Consumer.class, "com.byted.broadcast.lite")));
    }

    public void onResume() {
        super.onResume();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("live_type", "video_live");
        IService a = e.a(IInteractService.class);
        l.b(a, "ServiceManager.getServic…eractService::class.java)");
        TalkRoomLogUtils.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        TalkRoomLogUtils.a(map);
        c<LinkmicAudienceSetting.LinkmicSettingStatus> cVar = com.bytedance.android.livesdk.ao.b.gp;
        l.b(cVar, "LivePluginProperties.CHATROOM_DISTRIBUTE_RANGE");
        map.put("link_distribute_switch_type", ((LinkmicAudienceSetting.LinkmicSettingStatus) ZeusTransformUtils.preCheckCast(cVar.getValue(), LinkmicAudienceSetting.LinkmicSettingStatus.class, "com.byted.broadcast.lite")).getValue() != LinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue() ? "on" : "off");
        h.a().a("guest_connection_invited", map, new Object[]{Room.class, s.class});
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mCompositeDisposable.dispose();
        GuestLinkManager guestLinkManager = getGuestLinkManager();
        if (guestLinkManager != null) {
            guestLinkManager.b((IGuestLinkListener) ZeusTransformUtils.preCheckCast(this.mListener, IGuestLinkListener.class, "com.byted.broadcast.lite"));
        }
        Animation animation = this.mUserAnimation;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.mUserAnimationOut;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.animation;
        if (animation3 != null) {
            animation3.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    private final GuestLinkManager getGuestLinkManager() {
        IVideoTalkGuestService a = IVideoTalkGuestService.b.a();
        if (a != null) {
            return a.getGuestLinkManager();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        InputMethodManager inputMethodManager;
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        l.b(dialog2, "getDialog()");
        View currentFocus = dialog2.getCurrentFocus();
        if (currentFocus == null || (inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(context.getSystemService("input_method"), InputMethodManager.class, "com.byted.broadcast.lite")) == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
