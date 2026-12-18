package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.liveinteract.api.FeedbackApi;
import com.bytedance.android.live.liveinteract.api.FeedbackDialogListener;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.b.b.a_.a;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.TalkRoomFeedbackView;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.rank.model.TalkRoomFeedbackIssues;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: TalkRoomFeedbackDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\nH\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\nH\u0002J\b\u0010\u0015\u001a\u00020\nH\u0002J\b\u0010\u0016\u001a\u00020\fH\u0002J\b\u0010\u0017\u001a\u00020\u0004H\u0002J\b\u0010\u0018\u001a\u00020\u0013H\u0002J\b\u0010\u0019\u001a\u00020\u0013H\u0002J\b\u0010\u001a\u001a\u00020\u0013H\u0002J\b\u0010\u001b\u001a\u00020\nH\u0002J\b\u0010\u001c\u001a\u00020\nH\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\nH\u0002J\b\u0010\u001f\u001a\u00020\u0013H\u0002J\u001a\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\f2\u0006\u0010\"\u001a\u00020\fH\u0002J\u0012\u0010#\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010&\u001a\u00020\u00132\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u0012\u0010'\u001a\u00020(2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J&\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010/\u001a\u00020\u0013H\u0016J\u0012\u00100\u001a\u00020\u00132\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001a\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020*2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u00105\u001a\u00020\u0013H\u0002J\b\u00106\u001a\u00020\u0013H\u0002J\b\u00107\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "FEEDBACK_MAX_SIZE", "", "dialogListener", "Lcom/bytedance/android/live/liveinteract/api/FeedbackDialogListener;", "feedbackIssues", "Lcom/bytedance/android/livesdk/rank/model/TalkRoomFeedbackIssues;", "isAnchor", "", "requestPage", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "scene", "thirdPartyScene", "checkSubmitInfo", "finishTalkRoom", "", "containFeedback", "fromScenePanel", "getFunctionType", "getOnlineGuestCount", "hideKeyBoard", "initData", "initView", "isEqualOn", "isShortVideo", "logFinishClick", "hasFeedback", "logShowFeedbackDialog", "logSubmitFeedbackSuccess", "issues", "content", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", "view", "showNetError", "submitFeedback", "updateTagUI", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TalkRoomFeedbackDialog extends com.bytedance.android.livesdk.LiveDialogFragment {
    private Room d;
    private boolean e;
    private int f;
    private l h;
    private FeedbackDialogListener j;
    private HashMap k;

    /* renamed from: b, reason: collision with root package name */
    public static final a f4644b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static String f4643a = "TalkRoomFeedbackDialog";

    /* renamed from: c, reason: collision with root package name */
    private final int f4645c = 1000;
    private String g = "";
    private String i = "";

    @JvmStatic
    public static final TalkRoomFeedbackDialog a(int i2, boolean z, String str, String str2, FeedbackDialogListener feedbackDialogListener) {
        return f4644b.a(i2, z, str, str2, (FeedbackDialogListener) ZeusTransformUtils.wrapperContextForParams(feedbackDialogListener, FeedbackDialogListener.class, "com.byted.broadcast.lite"));
    }

    private final boolean j() {
        return false;
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i2) {
        if (this.k == null) {
            this.k = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.k.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.k.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/rank/model/TalkRoomFeedbackIssues;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog$initData$1$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<com.bytedance.android.live.network.response.d<l>> {
        b() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<l> dVar) {
            l lVar;
            if (dVar == null || (lVar = (l) ZeusTransformUtils.preCheckCast(dVar.data, l.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            TalkRoomFeedbackDialog.this.h = lVar;
            TalkRoomFeedbackDialog.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog$initData$1$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            TalkRoomFeedbackDialog.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0004*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j<T> implements Consumer<com.bytedance.android.live.network.response.d<ab>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f4655b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f4656c;

        j(String str, String str2) {
            this.f4655b = str;
            this.f4656c = str2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<ab> dVar) {
            TalkRoomFeedbackDialog.this.a(this.f4655b, this.f4656c);
            au.a(TalkRoomFeedbackDialog.this.e ? ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_submit_success_toast, "string", "ttlive_talk_room_feedback_submit_success_toast") : ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_submit_success_audience_toast, "string", "ttlive_talk_room_feedback_submit_success_audience_toast"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final k f4657a = new k();

        k() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            th.printStackTrace();
        }
    }

    public static final /* synthetic */ void a(TalkRoomFeedbackDialog talkRoomFeedbackDialog, FeedbackDialogListener feedbackDialogListener) {
        talkRoomFeedbackDialog.j = (FeedbackDialogListener) ZeusTransformUtils.wrapperContextForParams(feedbackDialogListener, FeedbackDialogListener.class, "com.byted.broadcast.lite");
    }

    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog;", "scene", "", "isAnchor", "", "requestPage", "thirdPartyScene", "listener", "Lcom/bytedance/android/live/liveinteract/api/FeedbackDialogListener;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public static /* synthetic */ TalkRoomFeedbackDialog a(a aVar, int i, boolean z, String str, String str2, FeedbackDialogListener feedbackDialogListener, int i2, Object obj) {
            FeedbackDialogListener feedbackDialogListener2 = (FeedbackDialogListener) ZeusTransformUtils.wrapperContextForParams(feedbackDialogListener, FeedbackDialogListener.class, "com.byted.broadcast.lite");
            if ((i2 & 8) != 0) {
                str2 = (String) ZeusTransformUtils.preCheckCast((Object) null, String.class, "com.byted.broadcast.lite");
            }
            String str3 = str2;
            if ((i2 & 16) != 0) {
                feedbackDialogListener2 = (FeedbackDialogListener) ZeusTransformUtils.preCheckCast((Object) null, FeedbackDialogListener.class, "com.byted.broadcast.lite");
            }
            return aVar.a(i, z, str, str3, feedbackDialogListener2);
        }

        @JvmStatic
        public final TalkRoomFeedbackDialog a(int i, boolean z, String str, String str2, FeedbackDialogListener feedbackDialogListener) {
            FeedbackDialogListener feedbackDialogListener2 = (FeedbackDialogListener) ZeusTransformUtils.wrapperContextForParams(feedbackDialogListener, FeedbackDialogListener.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "requestPage");
            TalkRoomFeedbackDialog talkRoomFeedbackDialog = new TalkRoomFeedbackDialog();
            IService a2 = com.bytedance.android.live.m.e.a(m.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
            talkRoomFeedbackDialog.d = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, "com.byted.broadcast.lite")).getCurrentRoom();
            talkRoomFeedbackDialog.e = z;
            talkRoomFeedbackDialog.f = i;
            talkRoomFeedbackDialog.i = str;
            talkRoomFeedbackDialog.setCancelable(false);
            if (str2 != null) {
                talkRoomFeedbackDialog.g = str2;
            }
            if (feedbackDialogListener2 != null) {
                TalkRoomFeedbackDialog.a(talkRoomFeedbackDialog, feedbackDialogListener2);
            }
            return talkRoomFeedbackDialog;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class i implements DialogInterface.OnCancelListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            TalkRoomFeedbackDialog.this.g();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new i(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(true);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(32);
        }
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_talk_room_feedback, "layout", "ttlive_dialog_talk_room_feedback"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        a();
        b();
        k();
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.b(dialog, "dialog");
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

    private final void a() {
        if (this.e) {
            if (this.f == 10) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView, "title");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_talk_room_short_video_turn_off_confirm_title, "string", "ttlive_audio_talk_room_short_video_turn_off_confirm_title")), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView2, "sub_title");
                textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_audio_talk_room_short_video_turn_off_tips, "string", "ttlive_audio_talk_room_short_video_turn_off_tips")), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView3, "title");
                textView3.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(h() ? ZeusTransformUtils.mapRes(R.string.ttlive_live_voice_chat_switch_to_radio_hint, "string", "ttlive_live_voice_chat_switch_to_radio_hint") : ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_title, "string", "ttlive_talk_room_feedback_title")), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView4, "sub_title");
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_sub_title, "string", "ttlive_talk_room_feedback_sub_title")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            Button button = (Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_finish, "id", "ttlive_finish")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button, "ttlive_finish");
            button.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_submit, "string", "ttlive_talk_room_feedback_submit")), CharSequence.class, "com.byted.broadcast.lite"));
        } else {
            if (this.f == 10) {
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView5, "title");
                textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_short_video_room_feedback_title_for_guest, "string", "ttlive_short_video_room_feedback_title_for_guest")), CharSequence.class, "com.byted.broadcast.lite"));
                TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView6, "sub_title");
                textView6.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_short_video_room_feedback_sub_title, "string", "ttlive_short_video_room_feedback_sub_title")), CharSequence.class, "com.byted.broadcast.lite"));
            } else {
                TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(textView7, "title");
                textView7.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_title, "string", "ttlive_talk_room_feedback_title")), CharSequence.class, "com.byted.broadcast.lite"));
            }
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_finish, "id", "ttlive_finish")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button2, "ttlive_finish");
            button2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_submit_for_guest, "string", "ttlive_talk_room_feedback_submit_for_guest")), CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.f == 10) {
            TalkRoomFeedbackView talkRoomFeedbackView = (TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite");
            String a2 = an.a(ZeusTransformUtils.mapRes(R.string.ttlive_short_video_room_feedback_tag_title, "string", "ttlive_short_video_room_feedback_tag_title"));
            kotlin.jvm.internal.l.b(a2, "ResUtil.getString(R.stri…_room_feedback_tag_title)");
            talkRoomFeedbackView.setTagTitleText(a2);
        }
        _$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_mask_view, "id", "ttlive_mask_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_finish, "id", "ttlive_finish")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((Button) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.ttlive_cancel, "id", "ttlive_cancel")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.net_error, "id", "net_error")), TextView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).setListener((TalkRoomFeedbackView.a) ZeusTransformUtils.preCheckCast(new h(), TalkRoomFeedbackView.a.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeedbackDialogListener feedbackDialogListener = TalkRoomFeedbackDialog.this.j;
            if (feedbackDialogListener != null) {
                feedbackDialogListener.a();
            }
            TalkRoomFeedbackDialog.this.g();
            TalkRoomFeedbackDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (TalkRoomFeedbackDialog.this.e()) {
                boolean z = !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(TalkRoomFeedbackDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).getF5328b(), CharSequence.class, "com.byted.broadcast.lite"));
                TalkRoomFeedbackDialog.this.b(z);
                TalkRoomFeedbackDialog.this.g();
                FeedbackDialogListener feedbackDialogListener = TalkRoomFeedbackDialog.this.j;
                if (feedbackDialogListener != null) {
                    feedbackDialogListener.a((com.bytedance.android.livesdk.LiveDialogFragment) ZeusTransformUtils.preCheckCast(TalkRoomFeedbackDialog.this, com.bytedance.android.livesdk.LiveDialogFragment.class, "com.byted.broadcast.lite"));
                }
                if (z) {
                    TalkRoomFeedbackDialog.this.f();
                    TalkRoomFeedbackDialog.this.a(true);
                } else {
                    TalkRoomFeedbackDialog.this.a(false);
                }
                TalkRoomFeedbackDialog.this.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            FeedbackDialogListener feedbackDialogListener = TalkRoomFeedbackDialog.this.j;
            if (feedbackDialogListener != null) {
                feedbackDialogListener.a();
            }
            TalkRoomFeedbackDialog.this.g();
            TalkRoomFeedbackDialog.this.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TalkRoomFeedbackDialog.this.b();
        }
    }

    /* compiled from: TalkRoomFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/TalkRoomFeedbackDialog$initView$5", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/TalkRoomFeedbackView$Listener;", "onTagSelectChanged", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.e$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements TalkRoomFeedbackView.a {
        h() {
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.TalkRoomFeedbackView.a
        public void a() {
            TalkRoomFeedbackDialog.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b() {
        Room room = this.d;
        if (room != null) {
            ((FeedbackApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedbackApi.class), FeedbackApi.class, "com.byted.broadcast.lite")).getFeedbackType(room.getId(), room.getId(), this.f, this.g).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c() {
        l lVar;
        if (isViewValid() && (lVar = this.h) != null) {
            TalkRoomFeedbackView talkRoomFeedbackView = (TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(talkRoomFeedbackView, "feedback_view");
            talkRoomFeedbackView.setVisibility(0);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.net_error, "id", "net_error")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "net_error");
            textView.setVisibility(8);
            ((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).a(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        if (isViewValid()) {
            TalkRoomFeedbackView talkRoomFeedbackView = (TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(talkRoomFeedbackView, "feedback_view");
            talkRoomFeedbackView.setVisibility(8);
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.net_error, "id", "net_error")), TextView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(textView, "net_error");
            textView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e() {
        String selectedSubTag = ((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).getSelectedSubTag();
        Objects.requireNonNull(selectedSubTag, "null cannot be cast to non-null type kotlin.CharSequence");
        if (n.b((CharSequence) ZeusTransformUtils.preCheckCast(selectedSubTag, CharSequence.class, "com.byted.broadcast.lite")).toString().length() <= this.f4645c) {
            return true;
        }
        au.a(ZeusTransformUtils.mapRes(R.string.ttlive_talk_room_feedback_content_size_limit, "string", "ttlive_talk_room_feedback_content_size_limit"));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z) {
        int i2;
        String str = this.i;
        int hashCode = str.hashCode();
        if (hashCode == -1383228885) {
            if (str.equals("bottom")) {
                i2 = com.bytedance.android.live.liveinteract.plantform.c.a.j;
            }
            i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
        } else {
            if (hashCode == 3526149 && str.equals("seat")) {
                i2 = com.bytedance.android.live.liveinteract.plantform.c.a.i;
            }
            i2 = com.bytedance.android.live.liveinteract.plantform.c.a.h;
        }
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        if (com.bytedance.android.live.liveinteract.api.l.b(linkMode, 32)) {
            if (this.e) {
                com.bytedance.android.live.liveinteract.plantform.a.m a3 = com.bytedance.android.live.liveinteract.plantform.a.m.a.a();
                if (a3 != null) {
                    a3.finishVideoTalk();
                    return;
                }
                return;
            }
            com.bytedance.android.live.liveinteract.plantform.a.n a4 = com.bytedance.android.live.liveinteract.plantform.a.n.b.a();
            if (a4 != null) {
                a4.disconnect(i2, !z);
                return;
            }
            return;
        }
        com.bytedance.android.live.liveinteract.api.l.b(linkMode, 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", this.e ? "anchor" : "guest");
        map.put("function_type", l());
        map.put("has_feedback", z ? "1" : "0");
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_chat_feedback_confirm_click", map, new Object[]{s.class, Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Object ownerUserId;
        Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        com.bytedance.android.live.linkpk.d h2 = com.bytedance.android.live.linkpk.d.h();
        String f5328b = ((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).getF5328b();
        String selectedSubTag = ((TalkRoomFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.feedback_view, "id", "feedback_view")), TalkRoomFeedbackView.class, "com.byted.broadcast.lite")).getSelectedSubTag();
        Room room = this.d;
        Object obj = 0;
        map.put("room_id", room != null ? Long.valueOf(room.getId()) : obj);
        Room room2 = this.d;
        map.put("channel_id", room2 != null ? Long.valueOf(room2.getId()) : obj);
        map.put("issue_category", f5328b != null ? f5328b : "");
        map.put("issue_content", selectedSubTag);
        map.put("scene", Integer.valueOf(this.f));
        a.i a2 = a.CC.a();
        kotlin.jvm.internal.l.b(a2, "InteractConstant.getVendor()");
        map.put("vendor", Integer.valueOf(a2.a()));
        Room room3 = this.d;
        if (room3 != null && (ownerUserId = room3.getOwnerUserId()) != null) {
            obj = ownerUserId;
        }
        map.put("anchor_id", obj);
        String b2 = ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b();
        kotlin.jvm.internal.l.b(b2, "ServiceManager.getServic…ava).user().currentUserId");
        map.put("self_id", b2);
        if (((CharSequence) ZeusTransformUtils.preCheckCast(this.g, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            map.put("third_party_scene", this.g);
        }
        JSONObject jSONObject = new JSONObject();
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        int linkMode = ((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode();
        jSONObject.put("link_mode", linkMode);
        jSONObject.put("link_type", linkMode != 0 ? linkMode != 2 ? linkMode != 8 ? linkMode != 32 ? "other" : "video_talk" : "audio_talk" : "video_audience" : "none");
        if (this.e) {
            jSONObject.put("is_client_mixstream", h2.o == 1);
        }
        jSONObject.put("link_mic_str", h2.d);
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.b(jSONObject2, "extra.toString()");
        map.put("extra_str", jSONObject2);
        ((y) ZeusTransformUtils.preCheckCast(((FeedbackApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(FeedbackApi.class), FeedbackApi.class, "com.byted.broadcast.lite")).feedback(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new j(f5328b, selectedSubTag), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(k.f4657a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Dialog dialog = getDialog();
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        if (dialog == null || context == null) {
            return;
        }
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.b(dialog2, "getDialog()");
        View currentFocus = dialog2.getCurrentFocus();
        if (currentFocus != null) {
            Object systemService = context.getSystemService("input_method");
            if (systemService == null) {
                throw new u("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            }
            InputMethodManager inputMethodManager = (InputMethodManager) ZeusTransformUtils.preCheckCast(systemService, InputMethodManager.class, "com.byted.broadcast.lite");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    public void onDismiss(DialogInterface dialog) {
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        g();
    }

    public void onDestroy() {
        super.onDestroy();
        this.j = (FeedbackDialogListener) ZeusTransformUtils.preCheckCast((Object) null, FeedbackDialogListener.class, "com.byted.broadcast.lite");
    }

    private final boolean h() {
        return kotlin.jvm.internal.l.a(this.i, "scene_panel");
    }

    private final boolean i() {
        return this.f == 10;
    }

    private final void k() {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", this.e ? "anchor" : "guest");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map);
        map.put("is_ksong", "0");
        if (this.e) {
            map.put("request_page", m() > 0 ? "end_ahead" : "normal");
        }
        if (j()) {
            map.put("function_type", "party");
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_chat_feedback_show", map, new Object[]{s.class, Room.class});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, String str2) {
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        map.put("user_type", this.e ? "anchor" : "guest");
        IService a2 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…eractService::class.java)");
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map, Integer.valueOf(((IInteractService) ZeusTransformUtils.preCheckCast(a2, IInteractService.class, "com.byted.broadcast.lite")).getCurrentScene()), (Integer) null, 4, (Object) null);
        com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils.a(map);
        map.put("is_ksong", "0");
        if (str == null) {
            str = "";
        }
        map.put("first_feedback", str);
        map.put("second_feedback", str2);
        if (this.e) {
            map.put("request_page", m() > 0 ? "end_ahead" : "normal");
        }
        if (j()) {
            map.put("function_type", "party");
        }
        com.bytedance.android.livesdk.log.h.a().a("livesdk_live_chat_feedback_success", map, new Object[]{s.class, Room.class});
    }

    private final String l() {
        return i() ? "watch" : j() ? "party" : "radio";
    }

    private final int m() {
        com.bytedance.android.live.liveinteract.plantform.a.m a2;
        com.bytedance.android.live.liveinteract.plantform.a.h linkUserInfoCenter;
        if (!this.e) {
            return 0;
        }
        IService a3 = com.bytedance.android.live.m.e.a(IInteractService.class);
        kotlin.jvm.internal.l.b(a3, "ServiceManager.getServic…eractService::class.java)");
        if (!com.bytedance.android.live.liveinteract.api.l.b(((IInteractService) ZeusTransformUtils.preCheckCast(a3, IInteractService.class, "com.byted.broadcast.lite")).getLinkMode(), 32) || (a2 = com.bytedance.android.live.liveinteract.plantform.a.m.a.a()) == null || (linkUserInfoCenter = a2.getLinkUserInfoCenter()) == null) {
            return 0;
        }
        return linkUserInfoCenter.i();
    }
}
