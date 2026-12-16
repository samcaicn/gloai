package com.bytedance.android.live.effect.sticker.ui.gestureV2;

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
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.effect.api.ILiveComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.api.i;
import com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicListAdapter;
import com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicTabAdapter;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.utils.ak;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: LiveGestureMagicDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001GB\u0005¢\u0006\u0002\u0010\u0003J\u001e\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0005H\u0002J\u0012\u0010)\u001a\u0004\u0018\u00010\u001b2\u0006\u0010*\u001a\u00020\u0006H\u0002J\b\u0010+\u001a\u00020\u0013H\u0016J\b\u0010,\u001a\u00020\u0013H\u0002J\u0012\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0012\u00101\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J&\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00108\u001a\u00020.H\u0016J\u0012\u00109\u001a\u00020.2\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020.H\u0016J\u001a\u0010=\u001a\u00020.2\u0006\u0010>\u001a\u0002032\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0018\u0010?\u001a\u00020.2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010@\u001a\u00020!H\u0002J\b\u0010A\u001a\u00020.H\u0002J\u0018\u0010A\u001a\u00020.2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010@\u001a\u00020!H\u0002J\b\u0010B\u001a\u00020.H\u0002J\u0010\u0010C\u001a\u00020.2\u0006\u0010@\u001a\u00020!H\u0002J\u0010\u0010D\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010E\u001a\u00020.H\u0002J\b\u0010F\u001a\u00020.H\u0002R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R6\u0010\u001f\u001a*\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\"0 j\u0014\u0012\u0004\u0012\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\"`#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment;", "Lcom/bytedance/android/live/BaseDialogFragmentV2;", "Lcom/bytedance/android/live/effect/sticker/ui/ILiveGestureMagicDialog;", "()V", "categoryResponseList", "", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectCategoryResponse;", "gestureMagicListAdapter", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter;", "getGestureMagicListAdapter", "()Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter;", "gestureMagicListAdapter$delegate", "Lkotlin/Lazy;", "gestureMagicTabAdapter", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter;", "getGestureMagicTabAdapter", "()Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter;", "gestureMagicTabAdapter$delegate", "isFirst", "", "liveComposerManager", "Lcom/bytedance/android/live/effect/api/ILiveComposerManager;", "getLiveComposerManager", "()Lcom/bytedance/android/live/effect/api/ILiveComposerManager;", "liveComposerManager$delegate", "oldSelectGestureMap", "", "", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "positionScrollMap", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "selectTabPosition", "contains", "sticker", "list", "Lcom/ss/android/ugc/effectmanager/effect/model/Effect;", "getTabTip", "response", "isShowing", "isViewValid", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDestroyView", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onStart", "onViewCreated", "view", "restoredOldSelected", "position", "restoredSelected", "saveOldSelectSticker", "savePositionAndOffset", "setOnDismissListener", "showTabGuideTipIfNeed", "syncGestureMagicList", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveGestureMagicDialogFragment extends com.bytedance.android.live.a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4124a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Map<String, Sticker> f4125b;

    /* renamed from: c, reason: collision with root package name */
    private DialogInterface.OnDismissListener f4126c;
    private final kotlin.g d;
    private final kotlin.g e;
    private List<EffectCategoryResponse> f;
    private final HashMap<Integer, Integer[]> g;
    private final kotlin.g h;
    private int i;
    private boolean j;
    private HashMap k;

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final b f4127a = new b();

        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final e f4130a = new e();

        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveGestureMagicTabAdapter b() {
        return (LiveGestureMagicTabAdapter) ZeusTransformUtils.preCheckCast(this.d.a(), LiveGestureMagicTabAdapter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LiveGestureMagicListAdapter c() {
        return (LiveGestureMagicListAdapter) ZeusTransformUtils.preCheckCast(this.e.a(), LiveGestureMagicListAdapter.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ILiveComposerManager d() {
        return (ILiveComposerManager) ZeusTransformUtils.preCheckCast(this.h.a(), ILiveComposerManager.class, "com.byted.broadcast.lite");
    }

    public View a(int i2) {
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

    public void a() {
        HashMap hashMap = this.k;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public static final /* synthetic */ void a(LiveGestureMagicDialogFragment liveGestureMagicDialogFragment, List list) {
        liveGestureMagicDialogFragment.f = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ boolean a(LiveGestureMagicDialogFragment liveGestureMagicDialogFragment, Sticker sticker, List list) {
        return liveGestureMagicDialogFragment.a(sticker, (List<? extends Effect>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_effect_live_sticker_dialog, "style", "ttlive_effect_live_sticker_dialog"));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        Window window2;
        Window window3;
        ak.a(getDialog(), 1);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
        super.onActivityCreated(savedInstanceState);
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            window3.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
            window2.setGravity(80);
        }
        Dialog dialog4 = getDialog();
        if (dialog4 == null || (window = dialog4.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, an.a(228.0f));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        l.d(inflater, "inflater");
        return ZeusTransformUtils.inflate(inflater, ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_live_gesture_magic, "layout", "ttlive_effect_dialog_live_gesture_magic"), container, false, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        int mapRes;
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(b.f4127a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        final int i2 = 0;
        View inflate = ZeusTransformUtils.inflate(LayoutInflater.from((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), ZeusTransformUtils.mapRes(R.layout.ttlive_effect_view_panel_loading_error_view, "layout", "ttlive_effect_view_panel_loading_error_view"), (ViewGroup) null, false, "com.byted.broadcast.lite");
        inflate.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).setBuilder(LoadingStatusView.a.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).b((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), 56.0f)).c(inflate));
        a(ZeusTransformUtils.mapRes(R.id.dismiss_view, "id", "dismiss_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new d(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        a(ZeusTransformUtils.mapRes(R.id.dialog_view, "id", "dialog_view")).setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(e.f4130a, View.OnClickListener.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_tab, "id", "gesture_magic_tab")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "gesture_magic_tab");
        final Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        final Object[] objArr = 0 == true ? 1 : 0;
        recyclerView.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager(this, context, i2, objArr) { // from class: com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicDialogFragment$onViewCreated$5

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ LiveGestureMagicDialogFragment f4122a;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.f4122a = r3
                    r2.<init>(r4, r5, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicDialogFragment$onViewCreated$5.<init>(com.bytedance.android.live.effect.sticker.ui.gestureV2.a, android.content.Context, int, boolean):void");
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(this.f4122a.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
                l.b(switchCompat, "gesture_magic_switch");
                return switchCompat.isChecked();
            }
        }, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView2 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_tab, "id", "gesture_magic_tab")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView2, "gesture_magic_tab");
        recyclerView2.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(b(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView3 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_list, "id", "gesture_magic_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView3, "gesture_magic_list");
        final Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        recyclerView3.setLayoutManager((RecyclerView.LayoutManager) ZeusTransformUtils.preCheckCast(new LinearLayoutManager(this, context2, objArr2, objArr3) { // from class: com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicDialogFragment$onViewCreated$6

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ LiveGestureMagicDialogFragment f4123a;

            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<android.content.Context> r0 = android.content.Context.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    android.content.Context r4 = (android.content.Context) r4
                    r2.f4123a = r3
                    r2.<init>(r4, r5, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicDialogFragment$onViewCreated$6.<init>(com.bytedance.android.live.effect.sticker.ui.gestureV2.a, android.content.Context, int, boolean):void");
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(this.f4123a.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
                l.b(switchCompat, "gesture_magic_switch");
                return switchCompat.isChecked();
            }
        }, RecyclerView.LayoutManager.class, "com.byted.broadcast.lite"));
        RecyclerView recyclerView4 = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_list, "id", "gesture_magic_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView4, "gesture_magic_list");
        recyclerView4.setAdapter((RecyclerView.Adapter) ZeusTransformUtils.preCheckCast(c(), RecyclerView.Adapter.class, "com.byted.broadcast.lite"));
        b().a((LiveGestureMagicTabAdapter.c) ZeusTransformUtils.preCheckCast(new f(), LiveGestureMagicTabAdapter.c.class, "com.byted.broadcast.lite"));
        c().a((LiveGestureMagicListAdapter.c) ZeusTransformUtils.preCheckCast(new g(), LiveGestureMagicListAdapter.c.class, "com.byted.broadcast.lite"));
        ((SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite")).setThumbResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_switch_gesture_thumb, "drawable", "ttlive_effect_switch_gesture_thumb"));
        ((SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite")).setTrackResource(ZeusTransformUtils.mapRes(R.drawable.ttlive_effect_switch_gesture_track_selector, "drawable", "ttlive_effect_switch_gesture_track_selector"));
        ((SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite")).setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) ZeusTransformUtils.preCheckCast(new h(), CompoundButton.OnCheckedChangeListener.class, "com.byted.broadcast.lite"));
        SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
        l.b(switchCompat, "gesture_magic_switch");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.f;
        l.b(cVar, "LivePluginProperties.GESTURE_MAGIC_SWITCH");
        Object value = cVar.getValue();
        l.b(value, "LivePluginProperties.GESTURE_MAGIC_SWITCH.value");
        switchCompat.setChecked(((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue());
        com.bytedance.android.livesdk.ao.c<Boolean> cVar2 = com.bytedance.android.live.effect.base.a.a.f;
        l.b(cVar2, "LivePluginProperties.GESTURE_MAGIC_SWITCH");
        Object value2 = cVar2.getValue();
        l.b(value2, "LivePluginProperties.GESTURE_MAGIC_SWITCH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            this.j = false;
        }
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.tv_gesture_magic_tip, "id", "tv_gesture_magic_tip")), TextView.class, "com.byted.broadcast.lite");
        l.b(textView, "tv_gesture_magic_tip");
        com.bytedance.android.livesdk.ao.c<Boolean> cVar3 = com.bytedance.android.live.effect.base.a.a.f;
        l.b(cVar3, "LivePluginProperties.GESTURE_MAGIC_SWITCH");
        Object value3 = cVar3.getValue();
        l.b(value3, "LivePluginProperties.GESTURE_MAGIC_SWITCH.value");
        if (((Boolean) ZeusTransformUtils.preCheckCast(value3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_gesture_magic_open_description, "string", "ttlive_effect_live_gesture_magic_open_description");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_gesture_magic_close_description, "string", "ttlive_effect_live_gesture_magic_close_description");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(mapRes), CharSequence.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGestureMagicDialogFragment.this.e();
        }
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LiveGestureMagicDialogFragment.this.dismissAllowingStateLoss();
        }
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment$onViewCreated$7", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicTabAdapter$GestureTabChangeListener;", "onChange", "", "position", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements LiveGestureMagicTabAdapter.c {
        f() {
        }

        @Override // com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicTabAdapter.c
        public void a(int i) {
            List list;
            EffectCategoryResponse effectCategoryResponse;
            if (LiveGestureMagicDialogFragment.this.i()) {
                List list2 = LiveGestureMagicDialogFragment.this.f;
                if ((list2 != null ? list2.size() : -1) < i || (list = LiveGestureMagicDialogFragment.this.f) == null || (effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(i), EffectCategoryResponse.class, "com.byted.broadcast.lite")) == null) {
                    return;
                }
                LiveGestureMagicDialogFragment liveGestureMagicDialogFragment = LiveGestureMagicDialogFragment.this;
                liveGestureMagicDialogFragment.b(liveGestureMagicDialogFragment.i);
                LiveGestureMagicDialogFragment.this.i = i;
                LiveGestureMagicDialogFragment.this.c().a(effectCategoryResponse);
                SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
                l.b(switchCompat, "gesture_magic_switch");
                if (switchCompat.isChecked()) {
                    LiveGestureMagicDialogFragment.this.b(effectCategoryResponse, i);
                } else {
                    LiveGestureMagicDialogFragment.this.a(effectCategoryResponse, i);
                }
                Integer[] numArr = (Integer[]) LiveGestureMagicDialogFragment.this.g.get(Integer.valueOf(LiveGestureMagicDialogFragment.this.i));
                if (numArr != null && numArr.length == 2) {
                    com.bytedance.android.live.core.b.a.e("LiveGestureMagicDialogFragment", "x:" + numArr + "[0]+y:" + numArr + "[1]");
                    RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_list, "id", "gesture_magic_list")), RecyclerView.class, "com.byted.broadcast.lite");
                    l.b(recyclerView, "gesture_magic_list");
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
                        layoutManager = null;
                    }
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
                    if (linearLayoutManager != null) {
                        linearLayoutManager.scrollToPositionWithOffset(numArr[0].intValue(), numArr[1].intValue());
                    }
                }
                LiveGestureMagicDialogFragment.this.h();
            }
        }
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment$onViewCreated$8", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicListAdapter$GestureSelectChangeListener;", "onSelectChange", "", "isSelect", "", "sticker", "Lcom/bytedance/android/livesdkapi/depend/model/Sticker;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements LiveGestureMagicListAdapter.c {
        g() {
        }

        @Override // com.bytedance.android.live.effect.sticker.ui.gestureV2.LiveGestureMagicListAdapter.c
        public void a(boolean z, Sticker sticker) {
            SwitchCompat switchCompat;
            if (sticker == null || !LiveGestureMagicDialogFragment.this.i() || ((SwitchCompat) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite")) == null || StringUtils.isEmpty(sticker.getUnzipPath())) {
                return;
            }
            LiveGestureMagicDialogFragment.this.b().a(z, LiveGestureMagicDialogFragment.this.i);
            if (!z) {
                LiveGestureMagicDialogFragment.this.d().b(StickerPanel.f3815b, sticker);
            } else if (LiveEffectContext.f3807a.c().a().a(sticker) && (switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite")) != null && switchCompat.isChecked()) {
                LiveGestureMagicDialogFragment.this.d().a(StickerPanel.f3815b, sticker);
            }
            LiveGestureMagicDialogFragment.this.h();
        }
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Landroid/widget/CompoundButton;", "kotlin.jvm.PlatformType", "isChecked", "", "onCheckedChanged"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class h implements CompoundButton.OnCheckedChangeListener {
        h() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (LiveGestureMagicDialogFragment.this.j) {
                LiveGestureMagicDialogFragment.this.j = false;
            } else {
                HashMap<String, String> hashMap = new HashMap<>();
                ((Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite")).put(NotificationCompat.CATEGORY_STATUS, z ? "on" : "off");
                LiveEffectContext.f3807a.a().b().a("live_take_gesture_switch_click", hashMap);
            }
            com.bytedance.android.livesdk.ao.c<Boolean> cVar = com.bytedance.android.live.effect.base.a.a.f;
            l.b(cVar, "LivePluginProperties.GESTURE_MAGIC_SWITCH");
            cVar.setValue(Boolean.valueOf(z));
            LiveGestureMagicDialogFragment.this.b().a(z);
            LiveGestureMagicDialogFragment.this.c().a(z);
            if (z) {
                View a2 = LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.mongolian_view, "id", "mongolian_view"));
                l.b(a2, "mongolian_view");
                a2.setVisibility(8);
                TextView textView = (TextView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.tv_gesture_magic_tip, "id", "tv_gesture_magic_tip")), TextView.class, "com.byted.broadcast.lite");
                l.b(textView, "tv_gesture_magic_tip");
                textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_gesture_magic_open_description, "string", "ttlive_effect_live_gesture_magic_open_description")), CharSequence.class, "com.byted.broadcast.lite"));
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.f4125b.values(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    LiveGestureMagicDialogFragment.this.d().a(StickerPanel.f3815b, (Sticker) ZeusTransformUtils.preCheckCast(it.next(), Sticker.class, "com.byted.broadcast.lite"));
                }
                LiveGestureMagicDialogFragment.this.h();
                return;
            }
            com.bytedance.android.livesdk.ao.c<Map<String, Boolean>> cVar2 = com.bytedance.android.live.effect.base.a.a.d;
            l.b(cVar2, "LivePluginProperties.SHOW_GUIDE_GESTURE_MAGIC_V2");
            cVar2.setValue(new HashMap());
            TextView textView2 = (TextView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.tv_gesture_magic_tip, "id", "tv_gesture_magic_tip")), TextView.class, "com.byted.broadcast.lite");
            l.b(textView2, "tv_gesture_magic_tip");
            textView2.setText((CharSequence) ZeusTransformUtils.preCheckCast(an.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_live_gesture_magic_close_description, "string", "ttlive_effect_live_gesture_magic_close_description")), CharSequence.class, "com.byted.broadcast.lite"));
            View a3 = LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.mongolian_view, "id", "mongolian_view"));
            l.b(a3, "mongolian_view");
            a3.setVisibility(0);
            LiveGestureMagicDialogFragment.this.f4125b.clear();
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.d().b(StickerPanel.f3815b), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it2.hasNext()) {
                Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(it2.next(), Sticker.class, "com.byted.broadcast.lite");
                List list = LiveGestureMagicDialogFragment.this.f;
                if (list != null) {
                    Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, "com.byted.broadcast.lite")).iterator();
                    while (it3.hasNext()) {
                        EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(it3.next(), EffectCategoryResponse.class, "com.byted.broadcast.lite");
                        if (LiveGestureMagicDialogFragment.a(LiveGestureMagicDialogFragment.this, sticker, effectCategoryResponse.getTotalEffects())) {
                            LiveGestureMagicDialogFragment.this.f4125b.put(effectCategoryResponse.getId(), sticker);
                        }
                    }
                }
            }
            LiveGestureMagicDialogFragment.this.d().c(StickerPanel.f3815b);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        e();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        b(this.i);
        g();
        this.j = true;
        super.onDestroyView();
        a();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        DialogInterface.OnDismissListener onDismissListener = this.f4126c;
        if (onDismissListener != null) {
            if (onDismissListener == null) {
                l.a();
            }
            onDismissListener.onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e() {
        ((LoadingStatusView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).c();
        LiveEffectContext.f3807a.c().a().a(StickerPanel.f3815b, (i.c) ZeusTransformUtils.preCheckCast(new i(), i.c.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0012\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"com/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment$syncGestureMagicList$1", "Lcom/bytedance/android/live/effect/api/ILiveStickerPresenter$SyncStickerListener;", "onSyncStickersFailed", "", "onSyncStickersSuccess", "effectCategoryResponseList", "Lcom/ss/android/ugc/effectmanager/effect/model/EffectChannelResponse;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i implements i.c {
        i() {
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a(EffectChannelResponse effectChannelResponse) {
            List categoryResponseList;
            if (LiveGestureMagicDialogFragment.this.i()) {
                if (effectChannelResponse == null || (categoryResponseList = effectChannelResponse.getCategoryResponseList()) == null || categoryResponseList.isEmpty()) {
                    ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).d();
                    return;
                }
                LiveGestureMagicDialogFragment.a(LiveGestureMagicDialogFragment.this, effectChannelResponse.getCategoryResponseList());
                ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).a();
                LoadingStatusView loadingStatusView = (LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite");
                l.b(loadingStatusView, "status_view");
                loadingStatusView.setVisibility(8);
                LiveGestureMagicDialogFragment.this.b().a(effectChannelResponse.getCategoryResponseList());
                LiveGestureMagicDialogFragment.this.f();
            }
        }

        @Override // com.bytedance.android.live.effect.b.i.c
        public void a() {
            if (LiveGestureMagicDialogFragment.this.i()) {
                ((LoadingStatusView) ZeusTransformUtils.preCheckCast(LiveGestureMagicDialogFragment.this.a(ZeusTransformUtils.mapRes(R.id.status_view, "id", "status_view")), LoadingStatusView.class, "com.byted.broadcast.lite")).e();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        List<EffectCategoryResponse> list = this.f;
        if (list != null) {
            int size = ((Collection) ZeusTransformUtils.preCheckCast(list, Collection.class, "com.byted.broadcast.lite")).size();
            for (int i2 = 0; i2 < size; i2++) {
                SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
                l.b(switchCompat, "gesture_magic_switch");
                if (switchCompat.isChecked()) {
                    b((EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(i2), EffectCategoryResponse.class, "com.byted.broadcast.lite"), i2);
                } else {
                    a((EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(i2), EffectCategoryResponse.class, "com.byted.broadcast.lite"), i2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(EffectCategoryResponse effectCategoryResponse, int i2) {
        Object obj;
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar = com.bytedance.android.live.effect.base.a.a.e;
        l.b(cVar, "LivePluginProperties.GESTURE_MAGIC_OLD_SELECT_PATH");
        String str = (String) ZeusTransformUtils.preCheckCast(((Map) ZeusTransformUtils.preCheckCast(cVar.getValue(), Map.class, "com.byted.broadcast.lite")).get(effectCategoryResponse.getId()), String.class, "com.byted.broadcast.lite");
        if (str != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(effectCategoryResponse.getTotalEffects(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    if (StringUtils.equal(((Effect) ZeusTransformUtils.preCheckCast(obj, Effect.class, "com.byted.broadcast.lite")).getUnzipPath(), str)) {
                        break;
                    }
                }
            }
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(obj, Effect.class, "com.byted.broadcast.lite");
            if (effect != null) {
                Sticker a2 = com.bytedance.android.live.effect.sticker.e.a(effect);
                Map<String, Sticker> map = this.f4125b;
                String id = effectCategoryResponse.getId();
                l.b(a2, "sticker");
                map.put(id, a2);
                b().a(true, i2);
                if (i2 == this.i) {
                    c().a(a2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(EffectCategoryResponse effectCategoryResponse, int i2) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d().b(StickerPanel.f3815b), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (a((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite"), effectCategoryResponse.getTotalEffects())) {
                    break;
                }
            }
        }
        Sticker sticker = (Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite");
        b().a(sticker != null, i2);
        if (i2 != this.i || sticker == null) {
            return;
        }
        c().a(sticker);
    }

    private final boolean a(Sticker sticker, List<? extends Effect> list) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Effect effect = (Effect) ZeusTransformUtils.preCheckCast(obj, Effect.class, "com.byted.broadcast.lite");
            long id = sticker.getId();
            Long valueOf = Long.valueOf(effect.getEffectId());
            if (valueOf != null && id == valueOf.longValue()) {
                break;
            }
        }
        return obj != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i2) {
        View childAt;
        RecyclerView recyclerView = (RecyclerView) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_list, "id", "gesture_magic_list")), RecyclerView.class, "com.byted.broadcast.lite");
        l.b(recyclerView, "gesture_magic_list");
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (!ZeusTransformUtils.instanceOf(layoutManager, LinearLayoutManager.class)) {
            layoutManager = null;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) ZeusTransformUtils.preCheckCast(layoutManager, LinearLayoutManager.class, "com.byted.broadcast.lite");
        if (linearLayoutManager == null || (childAt = linearLayoutManager.getChildAt(0)) == null) {
            return;
        }
        l.b(childAt, "layoutManager.getChildAt(0) ?: return");
        ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, "com.byted.broadcast.lite")).put(Integer.valueOf(i2), new Integer[]{Integer.valueOf(linearLayoutManager.getPosition(childAt)), Integer.valueOf(childAt.getLeft())});
    }

    private final void g() {
        SwitchCompat switchCompat = (SwitchCompat) ZeusTransformUtils.preCheckCast(a(ZeusTransformUtils.mapRes(R.id.gesture_magic_switch, "id", "gesture_magic_switch")), SwitchCompat.class, "com.byted.broadcast.lite");
        l.b(switchCompat, "gesture_magic_switch");
        if (switchCompat.isChecked()) {
            com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar = com.bytedance.android.live.effect.base.a.a.e;
            l.b(cVar, "LivePluginProperties.GESTURE_MAGIC_OLD_SELECT_PATH");
            cVar.setValue(new HashMap());
            return;
        }
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar2 = com.bytedance.android.live.effect.base.a.a.e;
        l.b(cVar2, "LivePluginProperties.GESTURE_MAGIC_OLD_SELECT_PATH");
        Map map = (Map) ZeusTransformUtils.preCheckCast(cVar2.getValue(), Map.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<String, Sticker>> it = this.f4125b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            l.b(map, "saveMap");
            map.put(entry.getKey(), ((Sticker) ZeusTransformUtils.preCheckCast(entry.getValue(), Sticker.class, "com.byted.broadcast.lite")).getUnzipPath());
        }
        com.bytedance.android.livesdk.ao.c<Map<String, String>> cVar3 = com.bytedance.android.live.effect.base.a.a.e;
        l.b(cVar3, "LivePluginProperties.GESTURE_MAGIC_OLD_SELECT_PATH");
        cVar3.setValue(map);
    }

    private final String a(EffectCategoryResponse effectCategoryResponse) {
        Object obj;
        Object obj2;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(effectCategoryResponse.getTags(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (n.b((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), "tip", false, 2, (Object) null)) {
                break;
            }
        }
        String str = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
        if (str != null) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{":"}, false, 0, 6, (Object) null), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (!StringUtils.equal("tip", (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite"))) {
                    break;
                }
            }
            String str2 = (String) ZeusTransformUtils.preCheckCast(obj2, String.class, "com.byted.broadcast.lite");
            if (str2 != null) {
                return str2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        EffectCategoryResponse effectCategoryResponse;
        Object obj;
        List<EffectCategoryResponse> list = this.f;
        if (list == null || (effectCategoryResponse = (EffectCategoryResponse) ZeusTransformUtils.preCheckCast(list.get(this.i), EffectCategoryResponse.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(d().b(StickerPanel.f3815b), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (a((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite"), effectCategoryResponse.getTotalEffects())) {
                    break;
                }
            }
        }
        if (((Sticker) ZeusTransformUtils.preCheckCast(obj, Sticker.class, "com.byted.broadcast.lite")) != null) {
            com.bytedance.android.livesdk.ao.c<Map<String, Boolean>> cVar = com.bytedance.android.live.effect.base.a.a.d;
            l.b(cVar, "LivePluginProperties.SHOW_GUIDE_GESTURE_MAGIC_V2");
            Map map = (Map) ZeusTransformUtils.preCheckCast(cVar.getValue(), Map.class, "com.byted.broadcast.lite");
            if (!map.containsKey(effectCategoryResponse.getId()) || (!l.a((Boolean) ZeusTransformUtils.preCheckCast(map.get(effectCategoryResponse.getId()), Boolean.class, "com.byted.broadcast.lite"), true))) {
                l.b(map, "gestureGuideMap");
                map.put(effectCategoryResponse.getId(), true);
                String a2 = a(effectCategoryResponse);
                if (a2 != null) {
                    LiveEffectContext.f3807a.a().b().a(a2);
                    com.bytedance.android.livesdk.ao.c<Map<String, Boolean>> cVar2 = com.bytedance.android.live.effect.base.a.a.d;
                    l.b(cVar2, "LivePluginProperties.SHOW_GUIDE_GESTURE_MAGIC_V2");
                    cVar2.setValue(map);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i() {
        return (!isAdded() || isHidden() || getView() == null) ? false : true;
    }

    /* compiled from: LiveGestureMagicDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u00020\u000bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment$Companion;", "", "()V", "DIALOG_HEIGHT_DP", "", "DIALOG_HEIGHT_DP_XT", "LOADING_VIEW_SIZE_DP", "TAB_TIP_START_WITH", "", "TAG", "newInstance", "Lcom/bytedance/android/live/effect/sticker/ui/gestureV2/LiveGestureMagicDialogFragment;", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.sticker.ui.gestureV2.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
