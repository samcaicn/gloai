package com.bytedance.android.livesdk.wgamex.gameinvite;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.core.utils.n;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.ae;
import com.bytedance.android.livesdk.message.model.au;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.common.utility.Logger;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.z;

/* compiled from: AudienceInviteDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u00012\u00020\u0002:\u0001>B\u0005¢\u0006\u0002\u0010\u0003J4\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0002J\u0010\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u0018H\u0002J\u0010\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020'H\u0002J\u0012\u0010(\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\u0012\u0010+\u001a\u00020\"2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u0012\u0010.\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J&\u0010/\u001a\u0004\u0018\u00010-2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u00104\u001a\u00020\"H\u0016J\u0012\u00105\u001a\u00020\"2\b\u00106\u001a\u0004\u0018\u000107H\u0016J\u001a\u00108\u001a\u00020\"2\u0006\u00109\u001a\u00020-2\b\u0010)\u001a\u0004\u0018\u00010*H\u0016J\b\u0010:\u001a\u00020\"H\u0002J\u0010\u0010;\u001a\u00020\"2\u0006\u0010<\u001a\u00020\u0018H\u0002J\f\u0010=\u001a\u00020\u0013*\u00020\u000bH\u0002R\u0014\u0010\u0004\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0007R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Landroid/view/View$OnClickListener;", "()V", "cancelBtn", "Landroid/widget/TextView;", "getCancelBtn", "()Landroid/widget/TextView;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "countDownDisposable", "Lio/reactivex/disposables/Disposable;", "createTime", "", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "isNeedShowStatusBar", "", "isPortrait", "okBtn", "getOkBtn", "oldState", "", "roomId", "viewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "createCountDownDisposable", "updateView", "maxCount", "resId", "completeAction", "Lkotlin/Function0;", "", "loadTopBg", "kind", "logShowTime", "result", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onClick", "v", "Landroid/view/View;", "onCreate", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroy", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", "view", "startLoadAnim", "updateState", "state", "bindState", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudienceInviteDialogFragment extends com.bytedance.android.livesdk.h implements View.OnClickListener {
    public static final a a = new a(null);
    private com.bytedance.ies.sdk.widgets.a b;
    private AudienceInviteViewModel c;
    private long d;
    private DialogInterface.OnDismissListener e;
    private int f;
    private final CompositeDisposable g = new CompositeDisposable();
    private Disposable h;
    private boolean i;
    private boolean j;
    private long k;
    private HashMap l;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.l.get(Integer.valueOf(i)), View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept", "(Ljava/lang/Long;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Consumer<Long> {
        final /* synthetic */ TextView b;
        final /* synthetic */ int c;
        final /* synthetic */ w.b d;

        b(TextView textView, int i, w.b bVar) {
            this.b = textView;
            this.c = i;
            this.d = bVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Long) ZeusTransformUtils.preCheckCast(obj, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Long l) {
            this.b.setText((CharSequence) ZeusTransformUtils.preCheckCast(AudienceInviteDialogFragment.this.getString(this.c, new Object[]{Integer.valueOf(this.d.a)}), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.d.a--;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<Throwable> {
        public static final c a = new c();

        c() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class e<T> implements Observer<Integer> {
        e() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Integer num) {
            AudienceInviteDialogFragment audienceInviteDialogFragment = AudienceInviteDialogFragment.this;
            if (num == null) {
                num = 0;
            }
            audienceInviteDialogFragment.a(num.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", "", "invoke", "com/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment$updateState$2$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class f extends kotlin.jvm.internal.m implements Function0<ab> {
        f() {
            super(0);
        }

        public /* synthetic */ Object invoke() {
            a();
            return ab.a;
        }

        public final void a() {
            AudienceInviteDialogFragment.this.a("outtime");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<no name provided>", "", "kind", "", "invoke", "(Ljava/lang/Integer;)Ljava/lang/String;"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class g extends kotlin.jvm.internal.m implements Function1<Integer, String> {
        final /* synthetic */ k b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(k kVar) {
            super(1);
            this.b = kVar;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((Integer) ZeusTransformUtils.preCheckCast(obj, Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final String a(Integer num) {
            if (num != null && num.intValue() == 3) {
                z zVar = z.a;
                String string = AudienceInviteDialogFragment.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_audience_lottery_invite_title, "string", "ttlive_wgame_audience_lottery_invite_title"));
                kotlin.jvm.internal.l.b(string, "getString(R.string.ttliv…nce_lottery_invite_title)");
                String format = String.format(string, Arrays.copyOf(new Object[]{this.b.e}, 1));
                kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
                return format;
            }
            String string2 = AudienceInviteDialogFragment.this.getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_invite_title, "string", "ttlive_wgame_invite_title"));
            kotlin.jvm.internal.l.b(string2, "getString(R.string.ttlive_wgame_invite_title)");
            return string2;
        }
    }

    public static final /* synthetic */ void a(AudienceInviteDialogFragment audienceInviteDialogFragment, DialogInterface.OnDismissListener onDismissListener) {
        audienceInviteDialogFragment.e = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final TextView a() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView, "btn_right");
        return textView;
    }

    private final TextView b() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(textView, "btn_left");
        return textView;
    }

    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteDialogFragment;", "context", "Landroid/content/Context;", "dataCenter", "Lcom/bytedance/ies/sdk/widgets/DataCenter;", "viewModel", "Lcom/bytedance/android/livesdk/wgamex/gameinvite/AudienceInviteViewModel;", "roomId", "", "gameId", "isPortrait", "", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final AudienceInviteDialogFragment a(Context context, com.bytedance.ies.sdk.widgets.a aVar, AudienceInviteViewModel audienceInviteViewModel, long j, long j2, boolean z, DialogInterface.OnDismissListener onDismissListener) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(aVar, "dataCenter");
            kotlin.jvm.internal.l.d(audienceInviteViewModel, "viewModel");
            kotlin.jvm.internal.l.d(onDismissListener2, "dismissListener");
            AudienceInviteDialogFragment audienceInviteDialogFragment = new AudienceInviteDialogFragment();
            audienceInviteDialogFragment.b = aVar;
            audienceInviteDialogFragment.c = audienceInviteViewModel;
            audienceInviteDialogFragment.d = j;
            AudienceInviteDialogFragment.a(audienceInviteDialogFragment, onDismissListener2);
            audienceInviteDialogFragment.i = z;
            audienceInviteDialogFragment.j = z && n.a(context2);
            return audienceInviteDialogFragment;
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        int i;
        String str;
        super.onCreate(savedInstanceState);
        if (this.i) {
            if (this.j) {
                i = R.style.ttlive_gift_dialog_with_status_bar;
                str = "ttlive_gift_dialog_with_status_bar";
            } else {
                i = R.style.ttlive_gift_dialog;
                str = "ttlive_gift_dialog";
            }
            setStyle(1, ZeusTransformUtils.mapRes(i, "style", str));
        } else {
            setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_gift_dialog_landscape, "style", "ttlive_gift_dialog_landscape"));
        }
        AudienceInviteViewModel audienceInviteViewModel = this.c;
        if (audienceInviteViewModel == null) {
            kotlin.jvm.internal.l.c("viewModel");
        }
        audienceInviteViewModel.d().observe((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Observer) ZeusTransformUtils.preCheckCast(new e(), Observer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_wgame_invite_audience_dialog, "layout", "ttlive_wgame_invite_audience_dialog"), container, false, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Dialog dialog = getDialog();
        ak.a(dialog, 1);
        dialog.setCanceledOnTouchOutside(true);
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.b(dialog2, "getDialog()");
        Window window = dialog2.getWindow();
        if (window != null) {
            if (!this.i || !n.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                window.addFlags(BytePatchException.ErrorCode.modifySameFile);
            } else {
                window.clearFlags(BytePatchException.ErrorCode.modifySameFile);
            }
            window.setGravity(this.i ? 80 : 8388613);
            window.setSoftInputMode(48);
            if (this.j) {
                window.setLayout(-1, -2);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = an.b();
                attributes.height = an.a() - an.c();
                window.setAttributes(attributes);
                return;
            }
            window.setLayout(-1, -1);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        this.k = SystemClock.uptimeMillis();
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        ((FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(this, View.OnClickListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        TextView b2 = b();
        b2.setText(ZeusTransformUtils.mapRes(R.string.ttlive_cancel, "string", "ttlive_cancel"));
        b2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_wgame_nagative_btn_bg, "drawable", "ttlive_wgame_nagative_btn_bg"));
        TextView a2 = a();
        a2.setText(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_audience_invite_accept, "string", "ttlive_wgame_audience_invite_accept"));
        a2.setBackgroundResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_vcd_auth_notify_btn_bg, "drawable", "ttlive_vcd_auth_notify_btn_bg"));
        AudienceInviteViewModel audienceInviteViewModel = this.c;
        if (audienceInviteViewModel == null) {
            kotlin.jvm.internal.l.c("viewModel");
        }
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(audienceInviteViewModel.d().getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num == null) {
            num = 0;
        }
        a(num.intValue());
    }

    public void onDestroy() {
        AudienceInviteViewModel audienceInviteViewModel = this.c;
        if (audienceInviteViewModel == null) {
            kotlin.jvm.internal.l.c("viewModel");
        }
        audienceInviteViewModel.d().removeObservers((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.g.dispose();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        super.onDestroy();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (kotlin.jvm.internal.l.a(v, a())) {
            AudienceInviteViewModel audienceInviteViewModel = this.c;
            if (audienceInviteViewModel == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(audienceInviteViewModel.d().getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num != null && num.intValue() == 1) {
                AudienceInviteViewModel audienceInviteViewModel2 = this.c;
                if (audienceInviteViewModel2 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                audienceInviteViewModel2.e();
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("illigel state:");
            AudienceInviteViewModel audienceInviteViewModel3 = this.c;
            if (audienceInviteViewModel3 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            sb.append((Integer) ZeusTransformUtils.preCheckCast(audienceInviteViewModel3.d().getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            sb.append(", click single btn");
            Logger.d(sb.toString());
            return;
        }
        if (kotlin.jvm.internal.l.a(v, b())) {
            AudienceInviteViewModel audienceInviteViewModel4 = this.c;
            if (audienceInviteViewModel4 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            audienceInviteViewModel4.f();
            a("refuse");
            dismissAllowingStateLoss();
            return;
        }
        if (kotlin.jvm.internal.l.a(v, (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            AudienceInviteViewModel audienceInviteViewModel5 = this.c;
            if (audienceInviteViewModel5 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            Integer num2 = (Integer) ZeusTransformUtils.preCheckCast(audienceInviteViewModel5.d().getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num2 != null && num2.intValue() == 2) {
                AudienceInviteViewModel audienceInviteViewModel6 = this.c;
                if (audienceInviteViewModel6 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                audienceInviteViewModel6.a(false);
                return;
            }
            if ((num2 != null && num2.intValue() == 3) || (num2 != null && num2.intValue() == 4)) {
                dismissAllowingStateLoss();
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("illigel state:");
            AudienceInviteViewModel audienceInviteViewModel7 = this.c;
            if (audienceInviteViewModel7 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            sb2.append((Integer) ZeusTransformUtils.preCheckCast(audienceInviteViewModel7.d().getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            sb2.append(", click single btn");
            Logger.d(sb2.toString());
            return;
        }
        if (kotlin.jvm.internal.l.a(v, (FrameLayout) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.top_view_container, "id", "top_view_container")), FrameLayout.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            dismissAllowingStateLoss();
        }
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onDismiss(dialogInterface);
        a("refuse");
        DialogInterface.OnDismissListener onDismissListener = this.e;
        if (onDismissListener == null) {
            kotlin.jvm.internal.l.c("dismissListener");
        }
        onDismissListener.onDismiss(dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        String str2;
        if (this.k == 0) {
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis() - this.k;
        this.k = 0L;
        com.bytedance.ies.sdk.widgets.a aVar = this.b;
        if (aVar == null) {
            kotlin.jvm.internal.l.c("dataCenter");
        }
        Room room = (Room) ZeusTransformUtils.preCheckCast(aVar.b("data_room", (String) null), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (room != null) {
            com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
            Map<String, String> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            User owner = room.getOwner();
            String str3 = "";
            if (owner == null || (str2 = owner.getIdStr()) == null) {
                str2 = "";
            }
            map.put("anchor_id", str2);
            String idStr = room.getIdStr();
            kotlin.jvm.internal.l.b(idStr, "room.idStr");
            map.put(IPerformanceManager.Params.room_id, idStr);
            AudienceInviteViewModel audienceInviteViewModel = this.c;
            if (audienceInviteViewModel == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            au.b g2 = audienceInviteViewModel.getG();
            map.put("switch_id", String.valueOf(g2 != null ? Long.valueOf(g2.a) : null));
            AudienceInviteViewModel audienceInviteViewModel2 = this.c;
            if (audienceInviteViewModel2 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            au.a d2 = audienceInviteViewModel2.getD();
            map.put("invite_id", String.valueOf(d2 != null ? d2.a : null));
            String b2 = ((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b();
            kotlin.jvm.internal.l.b(b2, "ServiceManager.getServic…ava).user().currentUserId");
            map.put(Api.KEY_USER_ID, b2);
            map.put("result", str);
            map.put(Api.KEY_DURATION, String.valueOf(uptimeMillis));
            AudienceInviteViewModel audienceInviteViewModel3 = this.c;
            if (audienceInviteViewModel3 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            au.a d3 = audienceInviteViewModel3.getD();
            Integer valueOf = d3 != null ? Integer.valueOf(d3.c) : null;
            if (valueOf != null && valueOf.intValue() == 1) {
                str3 = "1";
            } else if (valueOf != null && valueOf.intValue() == 3) {
                str3 = Room.USER_FROM_FOLLOW;
            } else if (valueOf != null && valueOf.intValue() == 2) {
                str3 = Room.USER_FROM_PROFILE;
            }
            map.put("process_type", str3);
            a2.a("livesdk_wgame_invitation_page_duration", map, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        int i2;
        String str;
        String str2;
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        AudienceInviteViewModel audienceInviteViewModel = this.c;
        if (audienceInviteViewModel == null) {
            kotlin.jvm.internal.l.c("viewModel");
        }
        k c2 = audienceInviteViewModel.getC();
        if (c2 == null) {
            Logger.d("WGameAudienceDialogFragment", "updateState,gameConfig is null");
            return;
        }
        Function1 function1 = (Function1) ZeusTransformUtils.preCheckCast(new g(c2), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i == 0) {
            a("autoclose");
            dismissAllowingStateLoss();
        } else if (i != 1) {
            if (i == 2) {
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView, "btn_single");
                textView.setVisibility(0);
                TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView2, "btn_left");
                textView2.setVisibility(8);
                TextView textView3 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView3, "btn_right");
                textView3.setVisibility(8);
                TextView textView4 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView4, "tv_title");
                AudienceInviteViewModel audienceInviteViewModel2 = this.c;
                if (audienceInviteViewModel2 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.a d2 = audienceInviteViewModel2.getD();
                textView4.setText((CharSequence) ZeusTransformUtils.preCheckCast(function1.invoke(d2 != null ? Integer.valueOf(d2.c) : null), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                TextView textView5 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip, "id", "tv_bottom_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView5, "tv_bottom_tip");
                textView5.setText((CharSequence) ZeusTransformUtils.preCheckCast(getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_audience_invite_joining_tip, "string", "ttlive_wgame_audience_invite_joining_tip")), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                TextView textView6 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip_2, "id", "tv_bottom_tip_2")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView6, "tv_bottom_tip_2");
                textView6.setVisibility(8);
                TextView textView7 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView7, "btn_single");
                this.h = a(this, textView7, 15, ZeusTransformUtils.mapRes(R.string.ttlive_wgame_reopen_countdown, "string", "ttlive_wgame_reopen_countdown"), null, 8, null);
                c();
                a("accept");
            } else if (i == 3) {
                TextView textView8 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView8, "btn_single");
                textView8.setVisibility(0);
                TextView textView9 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView9, "btn_left");
                textView9.setVisibility(8);
                TextView textView10 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView10, "btn_right");
                textView10.setVisibility(8);
                com.bytedance.android.livesdk.chatroom.n.l.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ImageModel.genBy(c2.b));
                TextView textView11 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView11, "tv_title");
                AudienceInviteViewModel audienceInviteViewModel3 = this.c;
                if (audienceInviteViewModel3 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.a d3 = audienceInviteViewModel3.getD();
                textView11.setText((CharSequence) ZeusTransformUtils.preCheckCast(function1.invoke(d3 != null ? Integer.valueOf(d3.c) : null), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                TextView textView12 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip, "id", "tv_bottom_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView12, "tv_bottom_tip");
                AudienceInviteViewModel audienceInviteViewModel4 = this.c;
                if (audienceInviteViewModel4 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.b g2 = audienceInviteViewModel4.getG();
                textView12.setText((CharSequence) ((g2 == null || (str = g2.f) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                TextView textView13 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip_2, "id", "tv_bottom_tip_2")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView13, "tv_bottom_tip_2");
                textView13.setVisibility(8);
                TextView textView14 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView14, "btn_single");
                this.h = a(this, textView14, 5, ZeusTransformUtils.mapRes(R.string.ttlive_wgame_known_countdown, "string", "ttlive_wgame_known_countdown"), null, 8, null);
                a("autoclose");
            } else if (i == 4) {
                AudienceInviteViewModel audienceInviteViewModel5 = this.c;
                if (audienceInviteViewModel5 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.a d4 = audienceInviteViewModel5.getD();
                if (d4 != null) {
                    b(d4.c);
                }
                TextView textView15 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView15, "btn_single");
                textView15.setVisibility(0);
                TextView textView16 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView16, "btn_left");
                textView16.setVisibility(8);
                TextView textView17 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView17, "btn_right");
                textView17.setVisibility(8);
                TextView textView18 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip, "id", "tv_bottom_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView18, "tv_bottom_tip");
                AudienceInviteViewModel audienceInviteViewModel6 = this.c;
                if (audienceInviteViewModel6 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.b g3 = audienceInviteViewModel6.getG();
                textView18.setText((CharSequence) ((g3 == null || (str2 = g3.f) == null) ? ZeusTransformUtils.preCheckCast("", CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                TextView textView19 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip_2, "id", "tv_bottom_tip_2")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView19, "tv_bottom_tip_2");
                textView19.setVisibility(8);
                com.bytedance.android.livesdk.chatroom.n.l.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), ImageModel.genBy(c2.b));
                TextView textView20 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView20, "tv_title");
                AudienceInviteViewModel audienceInviteViewModel7 = this.c;
                if (audienceInviteViewModel7 == null) {
                    kotlin.jvm.internal.l.c("viewModel");
                }
                au.a d5 = audienceInviteViewModel7.getD();
                textView20.setText((CharSequence) ZeusTransformUtils.preCheckCast(function1.invoke(d5 != null ? Integer.valueOf(d5.c) : null), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                TextView textView21 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                kotlin.jvm.internal.l.b(textView21, "btn_single");
                this.h = a(this, textView21, 5, ZeusTransformUtils.mapRes(R.string.ttlive_wgame_known_countdown, "string", "ttlive_wgame_known_countdown"), null, 8, null);
                a("autoclose");
            } else {
                i2 = i;
                this.f = i2;
            }
        } else if (this.f == 1) {
            dismissAllowingStateLoss();
        } else {
            TextView textView22 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_single, "id", "btn_single")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView22, "btn_single");
            textView22.setVisibility(8);
            TextView textView23 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_left, "id", "btn_left")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView23, "btn_left");
            textView23.setVisibility(0);
            TextView textView24 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.btn_right, "id", "btn_right")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView24, "btn_right");
            textView24.setVisibility(0);
            c();
            TextView textView25 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_title, "id", "tv_title")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView25, "tv_title");
            AudienceInviteViewModel audienceInviteViewModel8 = this.c;
            if (audienceInviteViewModel8 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            au.a d6 = audienceInviteViewModel8.getD();
            textView25.setText((CharSequence) ZeusTransformUtils.preCheckCast(function1.invoke(d6 != null ? Integer.valueOf(d6.c) : null), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TextView textView26 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip, "id", "tv_bottom_tip")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView26, "tv_bottom_tip");
            z zVar = z.a;
            String string = getString(ZeusTransformUtils.mapRes(R.string.ttlive_wgame_audience_inviting_tip, "string", "ttlive_wgame_audience_inviting_tip"));
            kotlin.jvm.internal.l.b(string, "getString(R.string.ttliv…me_audience_inviting_tip)");
            String format = String.format(string, Arrays.copyOf(new Object[]{c2.e}, 1));
            kotlin.jvm.internal.l.c(format, "java.lang.String.format(format, *args)");
            textView26.setText((CharSequence) ZeusTransformUtils.preCheckCast(format, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            TextView textView27 = (TextView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.tv_bottom_tip_2, "id", "tv_bottom_tip_2")), TextView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(textView27, "tv_bottom_tip_2");
            textView27.setVisibility(0);
            AudienceInviteViewModel audienceInviteViewModel9 = this.c;
            if (audienceInviteViewModel9 == null) {
                kotlin.jvm.internal.l.c("viewModel");
            }
            au.a d7 = audienceInviteViewModel9.getD();
            if (d7 != null) {
                b(d7.c);
                long j = d7.f - d7.e;
                b().setTextColor(Color.parseColor("#E6FFFFFF"));
                this.h = a(b(), (int) j, ZeusTransformUtils.mapRes(R.string.ttlive_wgame_cancel_countdown, "string", "ttlive_wgame_cancel_countdown"), (Function0) ZeusTransformUtils.preCheckCast(new f(), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        i2 = i;
        this.f = i2;
    }

    private final void b(int i) {
        String a2;
        if (i == 3) {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
            a2 = ((ae) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b();
        } else {
            SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
            kotlin.jvm.internal.l.b(settingKey2, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
            a2 = ((ae) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a();
        }
        com.bytedance.android.livesdk.chatroom.n.l.a((HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_bg, "id", "iv_bg")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2, 0);
    }

    private final void c() {
        SettingKey settingKey = LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG;
        kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.LIVE_INTERACT_GAME_CONFIG");
        String c2 = ((ae) ZeusTransformUtils.preCheckCast(settingKey.getValue(), ae.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return;
        }
        HSImageView hSImageView = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(hSImageView, "iv_center_img");
        hSImageView.setBackground((Drawable) ZeusTransformUtils.preCheckCast((Object) null, Drawable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.facebook.drawee.b.a j = ((com.facebook.drawee.backends.pipeline.e) ZeusTransformUtils.preCheckCast(com.facebook.drawee.backends.pipeline.c.a().a(c2).c(true), com.facebook.drawee.backends.pipeline.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).o();
        HSImageView hSImageView2 = (HSImageView) ZeusTransformUtils.preCheckCast(_$_findCachedViewById(ZeusTransformUtils.mapRes(R.id.iv_center_img, "id", "iv_center_img")), HSImageView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        kotlin.jvm.internal.l.b(hSImageView2, "iv_center_img");
        hSImageView2.setController((com.facebook.drawee.g.a) ZeusTransformUtils.preCheckCast(j, com.facebook.drawee.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    static /* synthetic */ Disposable a(AudienceInviteDialogFragment audienceInviteDialogFragment, TextView textView, int i, int i2, Function0 function0, int i3, Object obj) {
        Function0<ab> function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i3 & 8) != 0) {
            function02 = (Function0) ZeusTransformUtils.preCheckCast((Object) null, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return audienceInviteDialogFragment.a(textView, i, i2, function02);
    }

    private final Disposable a(TextView textView, int i, int i2, Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (i >= 0) {
            w.b bVar = new w.b();
            bVar.a = i;
            return com.bytedance.android.livesdk.utils.c.b.a(0L, i + 1, 0L, 1L, TimeUnit.SECONDS, AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(textView, i2, bVar), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(c.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Action) ZeusTransformUtils.preCheckCast(new d(this, function02), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (function02 == null) {
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AudienceInviteDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.wgamex.gameinvite.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d implements Action {
        final /* synthetic */ AudienceInviteDialogFragment a;
        final /* synthetic */ Function0 b;

        d(AudienceInviteDialogFragment audienceInviteDialogFragment, Function0 function0) {
            Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = audienceInviteDialogFragment;
            this.b = function02;
        }

        public final void run() {
            this.a.dismissAllowingStateLoss();
            Function0 function0 = this.b;
            if (function0 != null) {
            }
        }
    }
}
