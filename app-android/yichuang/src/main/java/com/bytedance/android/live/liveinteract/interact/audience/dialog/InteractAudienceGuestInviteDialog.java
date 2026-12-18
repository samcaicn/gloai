package com.bytedance.android.live.liveinteract.interact.audience.dialog;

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
import androidx.core.app.NotificationCompat;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.interact.audience.log.InteractAudienceGuestLog;
import com.bytedance.android.livesdk.message.model.ca;
import com.bytedance.android.livesdk.message.model.dq;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.facebook.drawee.view.SimpleDraweeView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: InteractAudienceGuestInviteDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 12\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0012\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010%\u001a\u00020&2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J&\u0010'\u001a\u0004\u0018\u00010(2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010-\u001a\u00020 H\u0016J\u001a\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020(2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u00100\u001a\u00020 H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "animation", "Landroid/view/animation/Animation;", "mCompositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getMCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;", "setMCompositeDisposable", "(Lio/reactivex/disposables/CompositeDisposable;)V", "mLinkMicMessage", "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "getMLinkMicMessage", "()Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "setMLinkMicMessage", "(Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;)V", "mRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getMRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setMRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "mTimeDown", "", "getMTimeDown", "()I", "setMTimeDown", "(I)V", "mUserAnimation", "mUserAnimationOut", "hideKeyBoard", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onViewCreated", "view", "setAnimation", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class InteractAudienceGuestInviteDialog extends com.bytedance.android.livesdk.LiveDialogFragment {

    /* renamed from: a, reason: collision with root package name */
    public static final a f5440a = new a(null);
    private static final String i = InteractAudienceGuestInviteDialog.class.getSimpleName();

    /* renamed from: b, reason: collision with root package name */
    private Animation f5441b;

    /* renamed from: c, reason: collision with root package name */
    private Animation f5442c;
    private Animation d;
    private Room f;
    private ca g;
    private HashMap j;
    private CompositeDisposable e = new CompositeDisposable();
    private int h = 9;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.j;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i2) {
        if (this.j == null) {
            this.j = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.j.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.j.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", "", "sec", "apply", "(Ljava/lang/Long;)J"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<T, R> implements Function<T, R> {
        e() {
        }

        public /* synthetic */ Object apply(Object obj) {
            return Long.valueOf(a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite")));
        }

        public final long a(Long l) {
            l.d(l, "sec");
            return InteractAudienceGuestInviteDialog.this.getH() - l.longValue();
        }
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<Long> {
        f() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, "com.byted.broadcast.lite"));
        }

        public final void a(Long l) {
            ca g;
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestInviteDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "refuse");
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time"), Integer.valueOf((int) l.longValue())), CharSequence.class, "com.byted.broadcast.lite"));
            if (l != null && l.longValue() == 0) {
                InteractAudienceGuestInviteDialog.this.dismiss();
                Room f = InteractAudienceGuestInviteDialog.this.getF();
                if (f == null || (g = InteractAudienceGuestInviteDialog.this.getG()) == null || !com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
                    return;
                }
                com.bytedance.android.live.liveinteract.plantform.a.e a2 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a();
                if (a2 != null) {
                    long id = glide.getId();
                    String str = g.d;
                    l.b(str, "msg.openId");
                    a2.a(id, str, dq.c.ordinal(), 2);
                }
                InteractAudienceGuestLog.f5494a.b("overtime");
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

    public final void a(ca caVar) {
        this.g = caVar;
    }

    /* renamed from: b, reason: from getter */
    public final ca getG() {
        return this.g;
    }

    /* renamed from: c, reason: from getter */
    public final int getH() {
        return this.h;
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog$Companion;", "", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "newInstance", "Lcom/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog;", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", NotificationCompat.CATEGORY_MESSAGE, "Lcom/bytedance/android/livesdk/message/model/LinkMicMessage;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final InteractAudienceGuestInviteDialog a(Room room, ca caVar) {
            l.d(room, "room");
            l.d(caVar, NotificationCompat.CATEGORY_MESSAGE);
            InteractAudienceGuestInviteDialog interactAudienceGuestInviteDialog = new InteractAudienceGuestInviteDialog();
            interactAudienceGuestInviteDialog.a(room);
            interactAudienceGuestInviteDialog.a(caVar);
            return interactAudienceGuestInviteDialog;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
        this.f5441b = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited, "anim", "ttlive_video_talk_beinvited"));
        this.f5442c = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user, "anim", "ttlive_video_talk_beinvited_user"));
        this.d = AnimationUtils.loadAnimation((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), ZeusTransformUtils.mapRes(R.anim.ttlive_video_talk_beinvited_user_out, "anim", "ttlive_video_talk_beinvited_user_out"));
        Animation animation = this.f5442c;
        if (animation != null) {
            animation.setRepeatCount(-1);
        }
        Animation animation2 = this.f5441b;
        if (animation2 != null) {
            animation2.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
        Animation animation3 = this.f5442c;
        if (animation3 != null) {
            animation3.setInterpolator((Interpolator) ZeusTransformUtils.preCheckCast(new LinearInterpolator(), Interpolator.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            InteractAudienceGuestInviteDialog.this.e();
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
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_interact_audience_invited, "layout", "ttlive_dialog_interact_audience_invited"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ca caVar = this.g;
        if (caVar != null) {
            if (!l.a(this.f != null ? r3.getOwnerUserId() : null, caVar.d)) {
                ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.invite_description_tv, "id", "invite_description_tv")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_admin_invite, "string", "ttlive_interact_video_talk_admin_invite"));
            } else {
                ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.invite_description_tv, "id", "invite_description_tv")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_interact_video_talk_anchor_invite, "string", "ttlive_interact_video_talk_anchor_invite"));
            }
            SimpleDraweeView simpleDraweeView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite");
            ca.a aVar = caVar.S;
            com.bytedance.android.livesdk.chatroom.utils.l.b(simpleDraweeView, aVar != null ? aVar.b : null, ZeusTransformUtils.mapRes(R.drawable.ttlive_img_avatar_empty, "drawable", "ttlive_img_avatar_empty"));
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.name, "id", "name")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView, "name");
            ca.a aVar2 = caVar.S;
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(aVar2 != null ? aVar2.a : null, CharSequence.class, "com.byted.broadcast.lite"));
        }
        d();
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.accept, "id", "accept")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.refuse, "id", "refuse")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView2, "refuse");
        textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_interact_refuse_time, "string", "ttlive_interact_refuse_time"), Integer.valueOf(this.h)), CharSequence.class, "com.byted.broadcast.lite"));
        this.e.add(com.bytedance.android.livesdk.utils.c.b.a(1L, TimeUnit.SECONDS).take(this.h + 1).map((Function) ZeusTransformUtils.preCheckCast(new e(), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(), Consumer.class, "com.byted.broadcast.lite")));
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ca g;
            com.bytedance.android.live.liveinteract.plantform.a.e a2;
            if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
                InteractAudienceGuestInviteDialog.this.dismiss();
                return;
            }
            Room f = InteractAudienceGuestInviteDialog.this.getF();
            if (f != null && (g = InteractAudienceGuestInviteDialog.this.getG()) != null && (a2 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a()) != null) {
                long id = glide.getId();
                String str = g.d;
                l.b(str, "msg.openId");
                a2.a(id, str, dq.c.ordinal(), 2);
            }
            InteractAudienceGuestLog.f5494a.b("oneself");
            InteractAudienceGuestInviteDialog.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ca g;
            com.bytedance.android.live.liveinteract.plantform.a.e a2;
            if (!com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.a.e()) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_function_not_supported, "string", "ttlive_function_not_supported"));
                InteractAudienceGuestInviteDialog.this.dismiss();
                return;
            }
            Room f = InteractAudienceGuestInviteDialog.this.getF();
            if (f != null && (g = InteractAudienceGuestInviteDialog.this.getG()) != null && (a2 = com.bytedance.android.live.liveinteract.plantform.a.e.b.a()) != null) {
                long id = glide.getId();
                String str = g.d;
                l.b(str, "msg.openId");
                a2.a(id, str, dq.b.ordinal(), 2);
            }
            InteractAudienceGuestInviteDialog.this.dismiss();
        }
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog$setAnimation$1", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        g() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HSImageView hSImageView;
            Animation animation2 = InteractAudienceGuestInviteDialog.this.d;
            if (animation2 == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestInviteDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            hSImageView.startAnimation(animation2);
        }
    }

    private final void d() {
        HSImageView hSImageView;
        View _$_findCachedViewById;
        Animation animation = this.f5442c;
        if (animation != null) {
            animation.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new g(), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
        Animation animation2 = this.d;
        if (animation2 != null) {
            animation2.setAnimationListener((Animation.AnimationListener) ZeusTransformUtils.preCheckCast(new h(), Animation.AnimationListener.class, "com.byted.broadcast.lite"));
        }
        Animation animation3 = this.f5441b;
        if (animation3 != null && (_$_findCachedViewById = _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.anim1, "id", "anim1"))) != null) {
            _$_findCachedViewById.startAnimation(animation3);
        }
        Animation animation4 = this.f5442c;
        if (animation4 == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        hSImageView.startAnimation(animation4);
    }

    /* compiled from: InteractAudienceGuestInviteDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/liveinteract/interact/audience/dialog/InteractAudienceGuestInviteDialog$setAnimation$2", "Landroid/view/animation/Animation$AnimationListener;", "onAnimationEnd", "", "animation", "Landroid/view/animation/Animation;", "onAnimationRepeat", "onAnimationStart", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceAnchorLog.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        h() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HSImageView hSImageView;
            Animation animation2 = InteractAudienceGuestInviteDialog.this.f5442c;
            if (animation2 == null || (hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(InteractAudienceGuestInviteDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.head, "id", "head")), HSImageView.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            hSImageView.startAnimation(animation2);
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.e.dispose();
        Animation animation = this.f5442c;
        if (animation != null) {
            animation.cancel();
        }
        Animation animation2 = this.d;
        if (animation2 != null) {
            animation2.cancel();
        }
        Animation animation3 = this.f5441b;
        if (animation3 != null) {
            animation3.cancel();
        }
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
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
