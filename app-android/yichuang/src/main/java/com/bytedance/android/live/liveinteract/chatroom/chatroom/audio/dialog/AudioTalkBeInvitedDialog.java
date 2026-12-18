package com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog;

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
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.AudioTalkAppLogger;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.IAudioTalkService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: AudioTalkBeInvitedDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0012\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010\u001f\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010'\u001a\u00020\u001aH\u0016J\u0006\u0010(\u001a\u00020\u001aJ\b\u0010)\u001a\u00020\u001aH\u0016J\u001a\u0010*\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/AudioTalkBeInvitedDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "animation", "Landroid/view/animation/Animation;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "countDown", "", "hasAgreed", "", "linkMicMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "userAnimation", "userAnimationOut", "hideKeyBoard", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onReplySuccess", "onResume", "onViewCreated", "view", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AudioTalkBeInvitedDialog extends com.bytedance.android.livesdk.LiveDialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4542a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Animation f4543b;

    /* renamed from: c, reason: collision with root package name */
    private Animation f4544c;
    private Animation d;
    private Room f;
    private ca g;
    private boolean i;
    private HashMap j;
    private CompositeDisposable e = new CompositeDisposable();
    private int h = 9;

    @JvmStatic
    public static final AudioTalkBeInvitedDialog a(Room room, ca caVar) {
        return f4542a.a(room, caVar);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.j.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e extends m implements Function1<View, ab> {
        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            ca caVar;
            String str;
            l.d(view, "it");
            Room f = AudioTalkBeInvitedDialog.this.getF();
            if (f == null || (caVar = AudioTalkBeInvitedDialog.this.g) == null || (str = caVar.d) == null) {
                return;
            }
            IAudioTalkService a2 = IAudioTalkService.f4577a.a();
            if (a2 != null) {
                a2.a(glide.getId(), str, dq.c.ordinal());
            }
            j.a("oneself", (Boolean) null, 2, (Object) null);
        }
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f extends m implements Function1<View, ab> {
        f() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((View) ZeusTransformUtils.preCheckCast(obj, View.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(View view) {
            ca caVar;
            String str;
            l.d(view, "it");
            Room f = AudioTalkBeInvitedDialog.this.getF();
            if (f == null || (caVar = AudioTalkBeInvitedDialog.this.g) == null || (str = caVar.d) == null) {
                return;
            }
            AudioTalkBeInvitedDialog.this.i = true;
            IAudioTalkService a2 = IAudioTalkService.f4577a.a();
            if (a2 != null) {
                a2.a(glide.getId(), str, dq.b.ordinal());
            }
            AudioTalkBeInvitedDialog.this.dismiss();
        }
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "sec", "apply", "(Ljava/lang/Long;)J"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T, R> implements Function<T, R> {
        g() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            l.d(l, "sec");
            return AudioTalkBeInvitedDialog.this.h - l.longValue();
        }
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h<T> implements Consumer<Long> {
        h() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            Room f;
            ca caVar;
            String str;
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(AudioTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "refuse");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time"), Integer.valueOf((int) l.longValue())), CharSequence.class, "com.byted.broadcast.lite"));
            if (l != null && l.longValue() == 0) {
                AudioTalkBeInvitedDialog.this.dismiss();
                if (AudioTalkBeInvitedDialog.this.i || (f = AudioTalkBeInvitedDialog.this.getF()) == null || (caVar = AudioTalkBeInvitedDialog.this.g) == null || (str = caVar.d) == null) {
                    return;
                }
                IAudioTalkService a2 = IAudioTalkService.f4577a.a();
                if (a2 != null) {
                    a2.a(glide.getId(), str, dq.c.ordinal());
                }
                j.a("overtime", (Boolean) null, 2, (Object) null);
            }
        }
    }

    /* renamed from: a, reason: from getter */
    public final Room getF() {
        return this.f;
    }

    public final void a(Room room) {
        this.f = room;
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/AudioTalkBeInvitedDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/AudioTalkBeInvitedDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "linkMicMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final AudioTalkBeInvitedDialog a(Room room, ca caVar) {
            l.d(room, "room");
            l.d(caVar, "linkMicMessage");
            AudioTalkBeInvitedDialog audioTalkBeInvitedDialog = new AudioTalkBeInvitedDialog();
            audioTalkBeInvitedDialog.a(room);
            audioTalkBeInvitedDialog.g = caVar;
            return audioTalkBeInvitedDialog;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
        this.f4543b = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited, "anim", "ttlive_video_talk_beinvited"));
        this.f4544c = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user, "anim", "ttlive_video_talk_beinvited_user"));
        this.d = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user_out, "anim", "ttlive_video_talk_beinvited_user_out"));
        Animation animation = this.f4544c;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.f4543b;
        if (animation2 != null) {
            animation2.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
        Animation animation3 = this.f4544c;
        if (animation3 != null) {
            animation3.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
    }

    public final void b() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
        this.e.dispose();
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            AudioTalkBeInvitedDialog.this.c();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(false);
        return onCreateDialog;
    }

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
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audio_talk_invited, "layout", "ttlive_dialog_interact_audio_talk_invited"), container, false, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.audio.dialog.AudioTalkBeInvitedDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/AudioTalkBeInvitedDialog$onViewCreated$4", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HSImageView hSImageView;
            Animation animation2 = AudioTalkBeInvitedDialog.this.d;
            if (animation2 == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(AudioTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_iv, "id", "avatar_iv")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            hSImageView.startAnimation(animation2);
        }
    }

    /* compiled from: AudioTalkBeInvitedDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/audio/dialog/AudioTalkBeInvitedDialog$onViewCreated$5", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.a.c.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        d() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HSImageView hSImageView;
            Animation animation2 = AudioTalkBeInvitedDialog.this.f4544c;
            if (animation2 == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(AudioTalkBeInvitedDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.avatar_iv, "id", "avatar_iv")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            hSImageView.startAnimation(animation2);
        }
    }

    public void onResume() {
        super.onResume();
        AudioTalkAppLogger.f4522a.a();
    }

    public void onDestroyView() {
        super.onDestroyView();
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
        Animation animation = this.f4544c;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.d;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.f4543b;
        if (animation3 != null) {
            animation3.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        Dialog dialog = getDialog();
        View currentFocus = dialog != null ? dialog.getCurrentFocus() : null;
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (currentFocus == null || context == null) {
            return;
        }
        Object systemService = context.getSystemService("input_method");
        InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.instanceOf(systemService, InputMethodManager.class) ? systemService : null, InputMethodManager.class, "com.byted.broadcast.lite");
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }
}
