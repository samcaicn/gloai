package com.bytedance.android.livesdk;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.android.livesdk.widget.g;
import com.bytedance.android.livesdkapi.util.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* compiled from: LiveDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 72\u00020\u0001:\u00017B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0012\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0011H\u0014J\u0012\u0010!\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u0012\u0010$\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\u0012\u0010&\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u0010\u0010*\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u001aJ\u0010\u0010,\u001a\u00020\u00112\b\u0010-\u001a\u0004\u0018\u00010.J\u001c\u0010,\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001c\u0010,\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00101\u001a\u0004\u0018\u000102H\u0016J\u001c\u00106\u001a\u00020\u001c2\b\u0010/\u001a\u0004\u0018\u0001002\b\u00101\u001a\u0004\u0018\u000102H\u0016R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\n@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011@DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0015R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00068"}, d2 = {"Lcom/bytedance/android/livesdk/LiveDialogFragment;", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialogFragment;", "()V", "value", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetPullUpProcessor;", "bottomSheetPullUpProcessor", "getBottomSheetPullUpProcessor", "()Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetPullUpProcessor;", "setBottomSheetPullUpProcessor", "(Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetPullUpProcessor;)V", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetSlideProcessor;", "bottomSheetSlideProcessor", "getBottomSheetSlideProcessor", "()Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetSlideProcessor;", "setBottomSheetSlideProcessor", "(Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetSlideProcessor;)V", "isShowing", "", "()Z", "isVertical", "setVertical", "(Z)V", "<set-?>", "isViewValid", "setViewValid", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "dismiss", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onCancel", "dialog", "Landroid/content/DialogInterface;", "onCreate", "onDestroyView", "onDismiss", "onViewCreated", "view", "Landroid/view/View;", "setOnDismissListener", "listener", "show", "context", "Landroid/content/Context;", "manager", "Landroidx/fragment/app/FragmentManager;", "tag", "", "", "transaction", "Landroidx/fragment/app/FragmentTransaction;", "showNow", "Companion", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.LiveDialogFragment, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveDialogFragment extends com.bytedance.android.livesdk.widget.LiveDialogFragment {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private HashMap _$_findViewCache;
    private boolean isViewValid;
    private DialogInterface.OnDismissListener onDismissListener;
    private boolean isVertical = true;
    private g.c bottomSheetSlideProcessor = (g.c) ZeusTransformUtils.preCheckCast(new d(), g.c.class, "com.byted.broadcast.lite");
    private g.b bottomSheetPullUpProcessor = (g.b) ZeusTransformUtils.preCheckCast(b.a, g.b.class, "com.byted.broadcast.lite");

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "enablePullUp"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements g.b {
        public static final b a = new b();

        b() {
        }

        public /* synthetic */ boolean a() {
            return g.b.-CC.$default$a(this);
        }

        public /* synthetic */ boolean b() {
            return g.b.-CC.$default$b(this);
        }

        public /* synthetic */ boolean c() {
            return g.b.-CC.$default$c(this);
        }

        public final boolean enablePullUp() {
            return false;
        }
    }

    @JvmStatic
    public static final void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
        INSTANCE.a((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite"), dialogFragment);
    }

    @JvmStatic
    public static final void show(FragmentActivity fragmentActivity, DialogFragment dialogFragment, String str) {
        INSTANCE.a((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite"), dialogFragment, str);
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, DialogFragment dialogFragment) {
        Companion.a(INSTANCE, fragmentManager, dialogFragment, null, 4, null);
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
        INSTANCE.a(fragmentManager, dialogFragment, str);
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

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

    public boolean onBackPressed() {
        return false;
    }

    /* renamed from: isViewValid, reason: from getter */
    public final boolean getIsViewValid() {
        return this.isViewValid;
    }

    public final void setViewValid(boolean z) {
        this.isViewValid = z;
    }

    public final boolean isShowing() {
        Dialog dialog = getDialog();
        return dialog != null && dialog.isShowing();
    }

    /* renamed from: isVertical, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public final void setVertical(boolean z) {
        this.isVertical = z;
    }

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "disableDragDown"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class d implements g.c {
        d() {
        }

        public /* synthetic */ boolean a(int i) {
            return g.c.-CC.$default$a(this, i);
        }

        public final boolean disableDragDown() {
            return !LiveDialogFragment.this.getIsVertical();
        }
    }

    public final g.c getBottomSheetSlideProcessor() {
        return this.bottomSheetSlideProcessor;
    }

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/LiveDialogFragment$bottomSheetSlideProcessor$2", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetSlideProcessor;", "disableDragDown", "", "shouldInterceptSlide", "touchY", "", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class e implements g.c {
        final /* synthetic */ LiveDialogFragment a;
        final /* synthetic */ g.c b;

        e(LiveDialogFragment liveDialogFragment, g.c cVar) {
            g.c cVar2 = (g.c) ZeusTransformUtils.wrapperContextForParams(cVar, g.c.class, "com.byted.broadcast.lite");
            this.a = liveDialogFragment;
            this.b = cVar2;
        }

        public boolean disableDragDown() {
            return this.b.disableDragDown() || !this.a.getIsVertical();
        }

        public boolean a(int i) {
            return this.b.a(i);
        }
    }

    public final void setBottomSheetSlideProcessor(g.c cVar) {
        g.c cVar2 = (g.c) ZeusTransformUtils.wrapperContextForParams(cVar, g.c.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(cVar2, "value");
        this.bottomSheetSlideProcessor = (g.c) ZeusTransformUtils.preCheckCast(new e(this, cVar2), g.c.class, "com.byted.broadcast.lite");
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.widget.g.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.widget.g gVar = (com.bytedance.android.livesdk.widget.g) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.widget.g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            gVar.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
        }
    }

    public final g.b getBottomSheetPullUpProcessor() {
        return this.bottomSheetPullUpProcessor;
    }

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0003H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/livesdk/LiveDialogFragment$bottomSheetPullUpProcessor$2", "Lcom/bytedance/android/livesdk/widget/LiveBottomSheetDialog$LiveBottomSheetPullUpProcessor;", "enablePullUp", "", "enableToFull", "enableToHalf", "isWebViewReachTop", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c implements g.b {
        final /* synthetic */ LiveDialogFragment a;
        final /* synthetic */ g.b b;

        c(LiveDialogFragment liveDialogFragment, g.b bVar) {
            g.b bVar2 = (g.b) ZeusTransformUtils.wrapperContextForParams(bVar, g.b.class, "com.byted.broadcast.lite");
            this.a = liveDialogFragment;
            this.b = bVar2;
        }

        public boolean enablePullUp() {
            return this.b.enablePullUp() && this.a.getIsVertical();
        }

        public boolean b() {
            return this.b.b();
        }

        public boolean a() {
            return this.b.a();
        }

        public boolean c() {
            return this.b.c();
        }
    }

    public final void setBottomSheetPullUpProcessor(g.b bVar) {
        g.b bVar2 = (g.b) ZeusTransformUtils.wrapperContextForParams(bVar, g.b.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(bVar2, "value");
        this.bottomSheetPullUpProcessor = (g.b) ZeusTransformUtils.preCheckCast(new c(this, bVar2), g.b.class, "com.byted.broadcast.lite");
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.widget.g.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.widget.g gVar = (com.bytedance.android.livesdk.widget.g) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.widget.g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            gVar.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.isViewValid = false;
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (this.isVertical) {
            return;
        }
        Dialog dialog = getDialog();
        kotlin.jvm.internal.l.b(dialog, "dialog");
        LiveUIUtils.a(dialog);
        Dialog dialog2 = getDialog();
        kotlin.jvm.internal.l.b(dialog2, "dialog");
        Window window = dialog2.getWindow();
        if (window != null) {
            window.addFlags(1024);
        }
        com.bytedance.android.livesdk.widget.g gVar = (com.bytedance.android.livesdk.widget.g) ZeusTransformUtils.preCheckCast(getDialog(), com.bytedance.android.livesdk.widget.g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            gVar.setFitsSystemWindows(false);
        }
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.isViewValid = true;
        Dialog dialog = getDialog();
        if (!ZeusTransformUtils.instanceOf(dialog, com.bytedance.android.livesdk.widget.g.class)) {
            dialog = null;
        }
        com.bytedance.android.livesdk.widget.g gVar = (com.bytedance.android.livesdk.widget.g) ZeusTransformUtils.preCheckCast(dialog, com.bytedance.android.livesdk.widget.g.class, "com.byted.broadcast.lite");
        if (gVar != null) {
            gVar.setOnKeyListener((DialogInterface.OnKeyListener) ZeusTransformUtils.preCheckCast(new f(), DialogInterface.OnKeyListener.class, "com.byted.broadcast.lite"));
            gVar.setCancelable(true);
            gVar.setBottomSheetSlideProcessor(this.bottomSheetSlideProcessor);
            gVar.setBottomSheetPullUpProcessor(this.bottomSheetPullUpProcessor);
        }
    }

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", "", "dialog", "Landroid/content/DialogInterface;", "keyCode", "", "event", "Landroid/view/KeyEvent;", "onKey", "com/bytedance/android/livesdk/LiveDialogFragment$onViewCreated$1$1"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class f implements DialogInterface.OnKeyListener {
        f() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            kotlin.jvm.internal.l.d(keyEvent, "event");
            if (4 == i && 1 == keyEvent.getAction()) {
                return LiveDialogFragment.this.onBackPressed();
            }
            return false;
        }
    }

    public void onDestroyView() {
        this.isViewValid = false;
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void onCancel(DialogInterface dialog) {
        if (this.isViewValid) {
            try {
                dismiss();
            } catch (IllegalStateException unused) {
                dismissAllowingStateLoss();
            }
        }
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener listener) {
        this.onDismissListener = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(listener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        com.bytedance.android.livesdk.c.a().c();
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.onDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public int show(FragmentTransaction transaction, String tag) {
        if (isAdded()) {
            return 0;
        }
        com.bytedance.android.livesdk.c.a().b();
        JavaCalls.setField(this, "mDismissed", false);
        JavaCalls.setField(this, "mShownByMe", true);
        if (transaction != null) {
            transaction.add((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), tag);
        }
        JavaCalls.setField(this, "mViewDestroyed", false);
        if (transaction == null) {
            return 0;
        }
        int commitAllowingStateLoss = transaction.commitAllowingStateLoss();
        JavaCalls.setField(this, "mBackStackId", Integer.valueOf(commitAllowingStateLoss));
        return commitAllowingStateLoss;
    }

    public void show(FragmentManager manager, String tag) {
        FragmentTransaction beginTransaction;
        if (isAdded()) {
            return;
        }
        com.bytedance.android.livesdk.c.a().b();
        JavaCalls.setField(this, "mDismissed", false);
        JavaCalls.setField(this, "mShownByMe", true);
        if (manager == null || (beginTransaction = manager.beginTransaction()) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(beginTransaction, "manager?.beginTransaction() ?: return");
        beginTransaction.add((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), tag);
        beginTransaction.commitAllowingStateLoss();
    }

    public void showNow(FragmentManager manager, String tag) {
        FragmentTransaction beginTransaction;
        if (isAdded()) {
            return;
        }
        com.bytedance.android.livesdk.c.a().b();
        JavaCalls.setField(this, "mDismissed", false);
        JavaCalls.setField(this, "mShownByMe", true);
        if (manager == null || (beginTransaction = manager.beginTransaction()) == null) {
            return;
        }
        kotlin.jvm.internal.l.b(beginTransaction, "manager?.beginTransaction() ?: return");
        beginTransaction.add((Fragment) ZeusTransformUtils.preCheckCast(this, Fragment.class, "com.byted.broadcast.lite"), tag);
        beginTransaction.commitNowAllowingStateLoss();
    }

    public void dismiss() {
        dismissAllowingStateLoss();
    }

    public final boolean show(Context context) {
        FragmentActivity fragmentActivity;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 == null || (fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.b(context2), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite")) == null) {
            return false;
        }
        INSTANCE.a(fragmentActivity, (DialogFragment) ZeusTransformUtils.preCheckCast(this, DialogFragment.class, "com.byted.broadcast.lite"));
        return true;
    }

    /* compiled from: LiveDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0007J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J(\u0010\u0003\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¨\u0006\r"}, d2 = {"Lcom/bytedance/android/livesdk/LiveDialogFragment$Companion;", "", "()V", "show", "", "fragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "fragment", "Landroidx/fragment/app/DialogFragment;", "tag", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "liveui_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.LiveDialogFragment$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final void a(FragmentActivity fragmentActivity, DialogFragment dialogFragment) {
            Class<?> cls;
            ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).a((FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite"), dialogFragment, (dialogFragment == null || (cls = dialogFragment.getClass()) == null) ? null : cls.getCanonicalName());
        }

        @JvmStatic
        public final void a(FragmentActivity fragmentActivity, DialogFragment dialogFragment, String str) {
            FragmentActivity fragmentActivity2 = (FragmentActivity) ZeusTransformUtils.wrapperContextForParams(fragmentActivity, FragmentActivity.class, "com.byted.broadcast.lite");
            ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, "com.byted.broadcast.lite")).a(fragmentActivity2 != null ? fragmentActivity2.getSupportFragmentManager() : null, dialogFragment, str);
        }

        public static /* synthetic */ void a(Companion companion, FragmentManager fragmentManager, DialogFragment dialogFragment, String str, int i, Object obj) {
            Class<?> cls;
            if ((i & 4) != 0) {
                str = (dialogFragment == null || (cls = dialogFragment.getClass()) == null) ? null : cls.getCanonicalName();
            }
            companion.a(fragmentManager, dialogFragment, str);
        }

        @JvmStatic
        public final void a(FragmentManager fragmentManager, DialogFragment dialogFragment, String str) {
            if (fragmentManager == null || dialogFragment == null) {
                return;
            }
            if (str == null) {
                str = dialogFragment.getClass().getCanonicalName();
            }
            dialogFragment.show(fragmentManager, str);
        }
    }
}
