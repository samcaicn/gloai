package com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.linkpk.c;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.api.PkFeedbackApi;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PkFeedbackView;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdkapi.depend.model.live.BattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableConverter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.w;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: PkFeedbackDialog.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 K2\u00020\u0001:\u0001KB\u0005¢\u0006\u0002\u0010\u0002J\b\u00104\u001a\u000205H\u0002J\b\u00106\u001a\u00020\u001fH\u0002J\b\u00107\u001a\u00020\u001fH\u0002J\u0012\u00108\u001a\u0002052\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u0002052\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010<\u001a\u00020=2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J&\u0010>\u001a\u0004\u0018\u00010?2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010C2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010D\u001a\u0002052\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010G\u001a\u0002052\u0006\u0010H\u001a\u00020?2\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0006\u0010I\u001a\u000205J\u0006\u0010J\u001a\u000205R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"R\u001a\u0010#\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001c\u0010%\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0006\"\u0004\b'\u0010\bR\u001c\u0010(\u001a\u0004\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020/X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006L"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "anotherBo3GameListener", "Landroid/view/View$OnClickListener;", "getAnotherBo3GameListener", "()Landroid/view/View$OnClickListener;", "setAnotherBo3GameListener", "(Landroid/view/View$OnClickListener;)V", "anotherGameListener", "getAnotherGameListener", "setAnotherGameListener", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "getBattleRecord", "()Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "setBattleRecord", "(Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;)V", "channelId", "", "getChannelId", "()J", "setChannelId", "(J)V", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "getDataCenter", "()Lcom/bytedance/ies/sdk/widgets/DataCenter;", "setDataCenter", "(Lcom/bytedance/ies/sdk/widgets/DataCenter;)V", "isAnchor", "", "()Z", "setAnchor", "(Z)V", "isFinishPk", "setFinishPk", "pkEndListener", "getPkEndListener", "setPkEndListener", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "getRoom", "()Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setRoom", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "scene", "", "getScene", "()Ljava/lang/String;", "setScene", "(Ljava/lang/String;)V", "hideKeyBoard", "", "isPrecisionMatchPk", "isRandomPk", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", "view", "submit", "submitInfo", "Companion", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PkFeedbackDialog extends com.bytedance.android.livesdk.LiveDialogFragment {
    private View.OnClickListener e;
    private View.OnClickListener f;
    private View.OnClickListener g;
    private boolean h;
    private Room i;
    private boolean j;
    private String k = f4617b;
    private com.bytedance.ies.sdk.widgets.a l;
    private BattleRecord m;
    private long n;
    private HashMap o;
    public static final a d = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public static String f4616a = "PkFeedbackDialog";

    /* renamed from: b, reason: collision with root package name */
    public static final String f4617b = f4617b;

    /* renamed from: b, reason: collision with root package name */
    public static final String f4617b = f4617b;

    /* renamed from: c, reason: collision with root package name */
    public static final String f4618c = f4618c;

    /* renamed from: c, reason: collision with root package name */
    public static final String f4618c = f4618c;

    @JvmStatic
    public static final PkFeedbackDialog a(boolean z, Room room, String str, com.bytedance.ies.sdk.widgets.a aVar, BattleRecord battleRecord) {
        return d.a(z, room, str, aVar, battleRecord);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.o;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i2) {
        if (this.o == null) {
            this.o = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.o.get(Integer.valueOf(i2)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i2);
        this.o.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdk/rank/model/PkFeedbackIssues;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog$onViewCreated$5$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.PkFeedbackIssues>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4621b;

        c(View view) {
            this.f4621b = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<com.bytedance.android.livesdk.rank.model.PkFeedbackIssues> dVar) {
            com.bytedance.android.livesdk.rank.model.PkFeedbackIssues fVar;
            if (dVar == null || (fVar = (com.bytedance.android.livesdk.rank.model.PkFeedbackIssues) ZeusTransformUtils.preCheckCast(dVar.data, com.bytedance.android.livesdk.rank.model.PkFeedbackIssues.class, "com.byted.broadcast.lite")) == null) {
                return;
            }
            View view = this.f4621b;
            (view != null ? (PkFeedbackView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite") : null).a(fVar, PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getH());
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog$onViewCreated$5$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4623b;

        d(View view) {
            this.f4623b = view;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            View view = this.f4623b;
            TextView textView = view != null ? (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.net_error, "id", "net_error")), TextView.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(textView, "view?.net_error");
            textView.setVisibility(0);
            View view2 = this.f4623b;
            PkFeedbackView pkFeedbackView = view2 != null ? (PkFeedbackView) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(pkFeedbackView, "view?.pk_feedback");
            pkFeedbackView.setVisibility(8);
            View view3 = this.f4623b;
            Button button = view3 != null ? (Button) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(button, "view?.ttlive_submit");
            button.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class q<T> implements Consumer<com.bytedance.android.live.network.response.d<Void>> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w.a f4641b;

        q(w.a aVar) {
            this.f4641b = aVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.live.network.response.d<Void> dVar) {
            if (PkFeedbackDialog.this.isShowing()) {
                PkFeedbackDialog.this.dismiss();
            }
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_from", PkFeedbackDialog.this.getH() ? "page" : PkFeedbackDialog.this.getJ() ? "record" : "press");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_anchor", PkFeedbackDialog.this.getJ() ? "1" : "0");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("toast_content", this.f4641b.a ? "1" : "2");
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            iVar.a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000));
            BattleRecord m = PkFeedbackDialog.this.getM();
            if (m != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(m.channelId));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_id", "");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_type", m.matchType == 0 ? "manual_pk" : m.matchType == 1 ? "random_pk" : "");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("pk_time", "300");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("right_user_id", m.battleUserInfo.userInfo.userId.toString());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("connection_time", "");
                if (m.matchType == 0) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("invitee_list", "");
                }
            }
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h, "LinkCrossRoomDataHolder.inst()");
            a2.a("livesdk_pk_start_feedback_submit_success", map, new Object[]{Room.class, new s(), iVar, h.l()});
            if (this.f4641b.a) {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_report_success, "string", "ttlive_pk_feedback_report_success"));
            } else {
                au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_success, "string", "ttlive_pk_feedback_success"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class r<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final r f4642a = new r();

        r() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    /* renamed from: a, reason: from getter */
    public final View.OnClickListener getE() {
        return this.e;
    }

    public final void a(View.OnClickListener onClickListener) {
        this.e = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    /* renamed from: b, reason: from getter */
    public final View.OnClickListener getF() {
        return this.f;
    }

    public final void b(View.OnClickListener onClickListener) {
        this.f = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    /* renamed from: c, reason: from getter */
    public final View.OnClickListener getG() {
        return this.g;
    }

    public final void c(View.OnClickListener onClickListener) {
        this.g = (View.OnClickListener) ZeusTransformUtils.wrapperContextForParams(onClickListener, View.OnClickListener.class, "com.byted.broadcast.lite");
    }

    public final void a(boolean z) {
        this.h = z;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getH() {
        return this.h;
    }

    public final void a(Room room) {
        this.i = room;
    }

    /* renamed from: e, reason: from getter */
    public final Room getI() {
        return this.i;
    }

    public final void b(boolean z) {
        this.j = z;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getJ() {
        return this.j;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.k = str;
    }

    public final void a(com.bytedance.ies.sdk.widgets.a aVar) {
        this.l = aVar;
    }

    public final void a(BattleRecord battleRecord) {
        this.m = battleRecord;
    }

    /* renamed from: g, reason: from getter */
    public final BattleRecord getM() {
        return this.m;
    }

    public final void a(long j2) {
        this.n = j2;
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog$Companion;", "", "()V", "ANCHOR", "", "PK", "TAG", "newInstance", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog;", "finishPk", "", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "scene", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "battleRecord", "Lcom/bytedance/android/livesdkapi/depend/model/live/BattleRecord;", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final PkFeedbackDialog a(boolean z, Room room, String str, com.bytedance.ies.sdk.widgets.a aVar, BattleRecord battleRecord) {
            kotlin.jvm.internal.l.d(str, "scene");
            PkFeedbackDialog pkFeedbackDialog = new PkFeedbackDialog();
            pkFeedbackDialog.a(z);
            pkFeedbackDialog.a(room);
            pkFeedbackDialog.b(kotlin.jvm.internal.l.a(room != null ? room.getOwnerUserId() : null, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, "com.byted.broadcast.lite")).user().b()));
            pkFeedbackDialog.a(str);
            pkFeedbackDialog.a(aVar);
            pkFeedbackDialog.a(battleRecord);
            if (battleRecord != null) {
                pkFeedbackDialog.a(battleRecord.channelId);
            } else {
                pkFeedbackDialog.a(com.bytedance.android.live.linkpk.c.h().f4368c);
            }
            com.bytedance.android.live.linkpk.c.h().aL = false;
            return pkFeedbackDialog;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_live_interact_dialog, "style", "ttlive_live_interact_dialog"));
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "onCancel"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements DialogInterface.OnCancelListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public final void onCancel(DialogInterface dialogInterface) {
            PkFeedbackDialog.this.j();
        }
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setOnCancelListener((DialogInterface.OnCancelListener) ZeusTransformUtils.preCheckCast(new b(), DialogInterface.OnCancelListener.class, "com.byted.broadcast.lite"));
        onCreateDialog.setCanceledOnTouchOutside(true);
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_dialog_pk_feedback, "layout", "ttlive_dialog_pk_feedback"), container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        int i2;
        Object obj;
        Object obj2;
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        if (this.h) {
            com.bytedance.android.livesdk.log.model.i iVar = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                obj = "1";
                obj2 = "0";
                iVar.a(com.bytedance.android.live.linkpk.c.h().g);
            } else {
                obj = "1";
                obj2 = "0";
            }
            iVar.a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000));
            HashMap hashMap = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("anchor_type", com.bytedance.android.live.linkpk.c.h().i ? "inviter" : "invitee");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("action_from", "page");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("is_anchor", this.j ? obj : obj2);
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h2, "LinkCrossRoomDataHolder.inst()");
            a2.a("livesdk_pk_start_feedback_page_show", map, new Object[]{Room.class, new s(), iVar, h2.l()});
            ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_title_any_problem, "string", "ttlive_pk_feedback_dialog_title_any_problem"));
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new e(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new k(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            LinearLayout linearLayout = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.finish, "id", "finish")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout, "view?.finish");
            linearLayout.setVisibility(0);
            Button button = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite");
            if (button != null) {
                button.setVisibility(0);
            }
            Button button2 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite");
            if (button2 != null) {
                button2.setVisibility(0);
            }
            Button button3 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button3, "view?.ttlive_submit");
            button3.setVisibility(8);
        } else {
            com.bytedance.android.livesdk.log.model.i iVar2 = new com.bytedance.android.livesdk.log.model.i();
            if (com.bytedance.android.live.linkpk.c.h().N == 0) {
                iVar2.a(com.bytedance.android.live.linkpk.c.h().g);
            }
            iVar2.a(String.valueOf((System.currentTimeMillis() - com.bytedance.android.live.linkpk.c.h().U) / 1000));
            HashMap hashMap2 = new HashMap();
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("action_from", this.j ? "record" : "press");
            ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("is_anchor", this.j ? "1" : "0");
            BattleRecord battleRecord = this.m;
            if (battleRecord != null) {
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("channel_id", String.valueOf(battleRecord.channelId));
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("pk_id", "");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("connection_type", battleRecord.matchType == 0 ? "manual_pk" : battleRecord.matchType == 1 ? "random_pk" : "");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("pk_time", "300");
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("right_user_id", battleRecord.battleUserInfo.userInfo.userId.toString());
                ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("connection_time", "");
                if (battleRecord.matchType == 0) {
                    ((Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite")).put("invitee_list", "");
                }
            }
            com.bytedance.android.livesdk.log.h a3 = com.bytedance.android.livesdk.log.h.a();
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap2, Map.class, "com.byted.broadcast.lite");
            com.bytedance.android.live.linkpk.c h3 = com.bytedance.android.live.linkpk.c.h();
            kotlin.jvm.internal.l.b(h3, "LinkCrossRoomDataHolder.inst()");
            a3.a("livesdk_pk_start_feedback_page_show", map2, new Object[]{Room.class, new s(), iVar2, h3.l()});
            ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_title_any_problem, "string", "ttlive_pk_feedback_dialog_title_any_problem"));
            LinearLayout linearLayout2 = (LinearLayout) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.finish, "id", "finish")), LinearLayout.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(linearLayout2, "view?.finish");
            linearLayout2.setVisibility(8);
            Button button4 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button4, "view?.ttlive_submit");
            button4.setVisibility(0);
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new l(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
        Room room = this.i;
        if (room != null) {
            PkFeedbackApi pkFeedbackApi = (PkFeedbackApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PkFeedbackApi.class), PkFeedbackApi.class, "com.byted.broadcast.lite");
            String str = this.k;
            long id = room.getId();
            long j2 = this.n;
            User owner = room.getOwner();
            kotlin.jvm.internal.l.b(owner, "it.owner");
            pkFeedbackApi.getFeedbackIssues(str, id, j2, owner.getId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(view), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(view), Consumer.class, "com.byted.broadcast.lite"));
        }
        c.f fVar = (c.f) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.linkpk.c.h().e("data_pk_state"), c.f.class, "com.byted.broadcast.lite");
        if (fVar == c.f.PENAL || fVar == c.f.FINISHED) {
            ((TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.title, "id", "title")), TextView.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_penalty_title, "string", "ttlive_pk_feedback_dialog_penalty_title"));
            TextView textView = (TextView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.sub_title, "id", "sub_title")), TextView.class, "com.byted.broadcast.lite");
            if (textView != null) {
                textView.setVisibility(8);
            }
            PkFeedbackView pkFeedbackView = (PkFeedbackView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite");
            if (pkFeedbackView != null) {
                pkFeedbackView.setVisibility(8);
            }
            Button button5 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite");
            if (button5 != null) {
                button5.setVisibility(0);
            }
            Button button6 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite");
            if (button6 != null) {
                button6.setVisibility(0);
            }
            Button button7 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite");
            if (button7 != null) {
                button7.setText(ZeusTransformUtils.mapRes(R.string.ttlive_new_pk_cancel_dialog_end, "string", "ttlive_new_pk_cancel_dialog_end"));
            }
            if (k()) {
                Button button8 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite");
                if (button8 != null) {
                    button8.setText(ZeusTransformUtils.mapRes(R.string.ttlive_live_interact_pk_restart_match, "string", "ttlive_live_interact_pk_restart_match"));
                }
                ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new m(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            } else {
                Button button9 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite");
                if (button9 != null) {
                    button9.setText(ZeusTransformUtils.mapRes(R.string.ttlive_new_pk_cancel_dialog_cancel, "string", "ttlive_new_pk_cancel_dialog_cancel"));
                }
                ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new n(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            }
        }
        if (k()) {
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_random_rematch, "string", "ttlive_pk_feedback_dialog_random_rematch"));
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new o(), View.OnClickListener.class, "com.byted.broadcast.lite"));
            Button button10 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button10, "view?.btn_pk_end_middle");
            button10.setVisibility(8);
        } else if (l()) {
            Button button11 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button11, "view?.btn_pk_end_left");
            button11.setVisibility(8);
            Button button12 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(button12, "view?.btn_pk_end_middle");
            button12.setVisibility(8);
        } else {
            if (fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER) {
                SettingKey settingKey = LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE;
                kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    Button button13 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(button13, "view?.btn_pk_end_left");
                    button13.setVisibility(8);
                    Button button14 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite");
                    kotlin.jvm.internal.l.b(button14, "view?.btn_pk_end_middle");
                    button14.setVisibility(8);
                }
            }
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_another_game, "string", "ttlive_pk_feedback_dialog_another_game"));
            ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_left, "id", "btn_pk_end_left")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new p(fVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
            SettingKey settingKey2 = LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE;
            kotlin.jvm.internal.l.b(settingKey2, "LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE");
            Object value = settingKey2.getValue();
            kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                Button button15 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(button15, "view?.btn_pk_end_middle");
                button15.setVisibility(0);
                w.d dVar = new w.d();
                dVar.a = new com.bytedance.android.live.liveinteract.pk.b.c(this.j, this.i, com.bytedance.android.live.linkpk.c.h());
                if (fVar == c.f.OPERATIONAL_PLAY || fVar == c.f.OPERATIONAL_PLAY_OVER || com.bytedance.android.live.linkpk.c.h().z) {
                    ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_another_bo1, "string", "ttlive_pk_feedback_dialog_another_bo1"));
                    ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new f(dVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
                } else {
                    ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_another_bo3, "string", "ttlive_pk_feedback_dialog_another_bo3"));
                    ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new g(dVar), View.OnClickListener.class, "com.byted.broadcast.lite"));
                }
            } else {
                Button button16 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_middle, "id", "btn_pk_end_middle")), Button.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.b(button16, "view?.btn_pk_end_middle");
                button16.setVisibility(8);
            }
        }
        ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite")).setText(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_dialog_finish_pk, "string", "ttlive_pk_feedback_dialog_finish_pk"));
        Button button17 = (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(button17, "view?.btn_pk_end_right");
        button17.setClickable(true);
        ((Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        PkFeedbackView pkFeedbackView2 = (PkFeedbackView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite");
        if (pkFeedbackView2 != null) {
            pkFeedbackView2.setListener((PkFeedbackView.a) ZeusTransformUtils.preCheckCast(new i(view), PkFeedbackView.a.class, "com.byted.broadcast.lite"));
        }
        if (fVar == c.f.PENAL || fVar == c.f.FINISHED) {
            ImageView imageView = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_penalty, "id", "iv_penalty")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView, "view?.iv_penalty");
            i2 = 0;
            imageView.setVisibility(0);
        } else {
            ImageView imageView2 = (ImageView) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.iv_penalty, "id", "iv_penalty")), ImageView.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(imageView2, "view?.iv_penalty");
            imageView2.setVisibility(8);
            i2 = 0;
        }
        View findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside"));
        if (findViewById != null) {
            findViewById.setVisibility(i2);
        }
        view.setBackgroundColor(Color.parseColor(this.m != null ? "#57000000" : "#00000000"));
        View findViewById2 = view.findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside"));
        if (findViewById2 != null) {
            findViewById2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new j(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "end");
            com.bytedance.android.live.linkpk.c.h().ag = false;
            View.OnClickListener e = PkFeedbackDialog.this.getE();
            if (e != null) {
                e.onClick(view);
            }
            PkFeedbackDialog.this.h();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "reinvite");
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
                com.bytedance.android.live.linkpk.c.h().ag = true;
            }
            View.OnClickListener e = PkFeedbackDialog.this.getE();
            if (e != null) {
                e.onClick(view);
            }
            PkFeedbackDialog.this.h();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class l implements View.OnClickListener {
        l() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PkFeedbackDialog.this.i();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class m implements View.OnClickListener {
        m() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "reinvite");
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
                com.bytedance.android.live.linkpk.c.h().ag = true;
            }
            View.OnClickListener e = PkFeedbackDialog.this.getE();
            if (e != null) {
                e.onClick(view);
            }
            PkFeedbackDialog.this.h();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PkFeedbackDialog.this.isShowing()) {
                PkFeedbackDialog.this.dismiss();
            }
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class o implements View.OnClickListener {
        o() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "reinvite");
            if (com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.b.a(2, -1, "", 1)) {
                com.bytedance.android.live.linkpk.c.h().ag = true;
            }
            View.OnClickListener e = PkFeedbackDialog.this.getE();
            if (e != null) {
                e.onClick(view);
            }
            PkFeedbackDialog.this.h();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class p implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ c.f f4639b;

        p(c.f fVar) {
            this.f4639b = fVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "once_more");
            if (this.f4639b == c.f.OPERATIONAL_PLAY || this.f4639b == c.f.OPERATIONAL_PLAY_OVER || com.bytedance.android.live.linkpk.c.h().z) {
                SettingKey settingKey = LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE;
                kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE");
                Object value = settingKey.getValue();
                kotlin.jvm.internal.l.b(value, "LiveSettingKeys.LIVE_PK_BO3_ONCEMORE_ENABLE.value");
                if (((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                    View.OnClickListener g = PkFeedbackDialog.this.getG();
                    if (g != null) {
                        g.onClick(view);
                        return;
                    }
                    return;
                }
            }
            View.OnClickListener f = PkFeedbackDialog.this.getF();
            if (f != null) {
                glide.onClick(view);
            }
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w.d f4626b;

        f(w.d dVar) {
            this.f4626b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.bytedance.android.live.liveinteract.pk.b.c) ZeusTransformUtils.preCheckCast(this.f4626b.a, com.bytedance.android.live.liveinteract.pk.b.c.class, "com.byted.broadcast.lite")).a("window", "1in1_oncemore");
            View.OnClickListener f = PkFeedbackDialog.this.getF();
            if (f != null) {
                glide.onClick(view);
            }
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements View.OnClickListener {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w.d f4628b;

        g(w.d dVar) {
            this.f4628b = dVar;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ((com.bytedance.android.live.liveinteract.pk.b.c) ZeusTransformUtils.preCheckCast(this.f4628b.a, com.bytedance.android.live.liveinteract.pk.b.c.class, "com.byted.broadcast.lite")).a("window", "2in3_oncemore");
            View.OnClickListener g = PkFeedbackDialog.this.getG();
            if (g != null) {
                g.onClick(view);
            }
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new com.bytedance.android.live.liveinteract.pk.b.c(PkFeedbackDialog.this.getJ(), PkFeedbackDialog.this.getI(), com.bytedance.android.live.linkpk.c.h()).a("window", "end");
            View.OnClickListener e = PkFeedbackDialog.this.getE();
            if (e != null) {
                e.onClick(view);
            }
            PkFeedbackDialog.this.h();
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/liveinteract/chatroom/chatroom/dialog/PkFeedbackDialog$onViewCreated$13", "Lcom/bytedance/android/live/liveinteract/chatroom/chatroom/widget/PkFeedbackView$Listener;", "onEditTextChanged", "", "s", "", "onTagSelectChanged", "selected", "", "liveinteract-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements PkFeedbackView.a {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f4631b;

        i(View view) {
            this.f4631b = view;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0148  */
        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PkFeedbackView.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void a(boolean r10) {
            /*
                Method dump skipped, instructions count: 450
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.PkFeedbackDialog.i.a(boolean):void");
        }

        @Override // com.bytedance.android.live.liveinteract.chatroom.chatroom.widget.PkFeedbackView.a
        public void a(CharSequence charSequence) {
            Button button;
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.wrapperContextForParams(charSequence, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || charSequence2.length() == 0) || !((PkFeedbackView) ZeusTransformUtils.preCheckCast(PkFeedbackDialog.this._$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getN()) {
                View view = this.f4631b;
                Button button2 = view != null ? (Button) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite") : null;
                kotlin.jvm.internal.l.b(button2, "view?.btn_pk_end_right");
                button2.setClickable(true);
                View view2 = this.f4631b;
                Button button3 = view2 != null ? (Button) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite") : null;
                kotlin.jvm.internal.l.b(button3, "view?.btn_pk_end_right");
                button3.setAlpha(1.0f);
                View view3 = this.f4631b;
                Button button4 = view3 != null ? (Button) ZeusTransformUtils.preCheckCast(view3.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite") : null;
                kotlin.jvm.internal.l.b(button4, "view?.ttlive_submit");
                button4.setClickable(true);
                View view4 = this.f4631b;
                button = view4 != null ? (Button) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite") : null;
                kotlin.jvm.internal.l.b(button, "view?.ttlive_submit");
                button.setAlpha(1.0f);
                return;
            }
            View view5 = this.f4631b;
            Button button5 = view5 != null ? (Button) ZeusTransformUtils.preCheckCast(view5.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(button5, "view?.btn_pk_end_right");
            button5.setClickable(false);
            View view6 = this.f4631b;
            Button button6 = view6 != null ? (Button) ZeusTransformUtils.preCheckCast(view6.findViewById(ZeusTransformUtils.mapRes(R.id.btn_pk_end_right, "id", "btn_pk_end_right")), Button.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(button6, "view?.btn_pk_end_right");
            button6.setAlpha(0.5f);
            View view7 = this.f4631b;
            Button button7 = view7 != null ? (Button) ZeusTransformUtils.preCheckCast(view7.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(button7, "view?.ttlive_submit");
            button7.setClickable(false);
            View view8 = this.f4631b;
            button = view8 != null ? (Button) ZeusTransformUtils.preCheckCast(view8.findViewById(ZeusTransformUtils.mapRes(R.id.ttlive_submit, "id", "ttlive_submit")), Button.class, "com.byted.broadcast.lite") : null;
            kotlin.jvm.internal.l.b(button, "view?.ttlive_submit");
            button.setAlpha(0.5f);
        }
    }

    /* compiled from: PkFeedbackDialog.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.liveinteract.chatroom.chatroom.c.d$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PkFeedbackDialog.this.isShowing()) {
                PkFeedbackDialog.this.dismiss();
            }
        }
    }

    public void onDismiss(DialogInterface dialog) {
        View findViewById;
        super.onDismiss((DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite"));
        View view = getView();
        if (view != null && (findViewById = view.findViewById(ZeusTransformUtils.mapRes(R.id.outside, "id", "outside"))) != null) {
            findViewById.setVisibility(4);
        }
        com.bytedance.android.live.linkpk.c.h().aL = false;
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

    public final void h() {
        com.bytedance.android.live.linkpk.c.h().al = (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getPkSelectTag(), CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getSelectSubTag(), CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getF5316a(), CharSequence.class, "com.byted.broadcast.lite"))) ? false : true;
        com.bytedance.android.live.linkpk.c.h().ak.clear();
        com.bytedance.android.live.linkpk.c.h().ak.addAll((Collection) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getSelectRandomTags(), Collection.class, "com.byted.broadcast.lite"));
        i();
    }

    public final void i() {
        LiveMode liveMode;
        User owner;
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getPkSelectTag(), CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getSelectSubTag(), CharSequence.class, "com.byted.broadcast.lite")) && TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getF5316a(), CharSequence.class, "com.byted.broadcast.lite"))) {
            if (this.h) {
                return;
            }
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_failed, "string", "ttlive_pk_feedback_failed"));
            return;
        }
        if (com.bytedance.android.live.linkpk.c.h().aL) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_pk_feedback_failed_select_specific_reason, "string", "ttlive_pk_feedback_failed_select_specific_reason"));
            return;
        }
        j();
        HashMap hashMap = new HashMap();
        com.bytedance.android.live.linkpk.c h2 = com.bytedance.android.live.linkpk.c.h();
        String str = null;
        if (this.m == null) {
            Map map = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            Room room = this.i;
            map.put("room_id", room != null ? Long.valueOf(room.getId()) : null);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("channel_id", Long.valueOf(h2.f4368c));
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("match_type", Integer.valueOf(h2.N));
            Map map2 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            User user = h2.av;
            map2.put("sec_to_user_id", user != null ? user.getSecUid() : null);
        } else {
            Map map3 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            BattleRecord battleRecord = this.m;
            map3.put("room_id", battleRecord != null ? Long.valueOf(battleRecord.ownHistoricRoomId) : null);
            Map map4 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            BattleRecord battleRecord2 = this.m;
            map4.put("channel_id", battleRecord2 != null ? Long.valueOf(battleRecord2.channelId) : null);
            Map map5 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            BattleRecord battleRecord3 = this.m;
            map5.put("match_type", battleRecord3 != null ? Integer.valueOf(battleRecord3.matchType) : null);
            Map map6 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
            BattleRecord battleRecord4 = this.m;
            map6.put("sec_to_user_id", battleRecord4 != null ? battleRecord4.rivalOpenId : null);
        }
        if (k()) {
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("no_auto_match", false);
            ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("dislike_pk_user_reason", ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getPkSelectTag());
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("scene", this.k);
        Map map7 = (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite");
        Room room2 = this.i;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            str = owner.getSecUid();
        }
        map7.put("sec_anchor_id", str);
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("issue_category", ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getF5316a());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("issue_content", ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getM() ? ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getE() : ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getSelectSubTag());
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("report_serial_id", Integer.valueOf(((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getF()));
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("feedback_type", ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getSelectTagType());
        JSONObject jSONObject = new JSONObject();
        if (this.h) {
            jSONObject.put("vendor", com.bytedance.android.live.liveinteract.api.c_.c.a());
            jSONObject.put("is_client_mixstream", h2.K == 1);
            Room room3 = this.i;
            if (room3 == null || (liveMode = room3.getStreamType()) == null) {
                liveMode = LiveMode.UNDEFINED;
            }
            jSONObject.put("room_scene", liveMode.ordinal());
            jSONObject.put("link_mic_str", h2.o);
        }
        ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put("extra_str", jSONObject.toString());
        w.a aVar = new w.a();
        aVar.a = ((PkFeedbackView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.pk_feedback, "id", "pk_feedback")), PkFeedbackView.class, "com.byted.broadcast.lite")).getM();
        ((y) ZeusTransformUtils.preCheckCast(((PkFeedbackApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(PkFeedbackApi.class), PkFeedbackApi.class, "com.byted.broadcast.lite")).feedback((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new q(aVar), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(r.f4642a, Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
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
            if (inputMethodManager == null || !inputMethodManager.isActive()) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    private final boolean k() {
        return this.j && com.bytedance.android.live.linkpk.c.h().N == 1 && this.h;
    }

    private final boolean l() {
        return this.j && com.bytedance.android.live.linkpk.c.h().N == 3 && this.h;
    }
}
