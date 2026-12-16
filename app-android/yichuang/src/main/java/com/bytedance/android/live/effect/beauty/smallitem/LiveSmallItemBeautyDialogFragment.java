package com.bytedance.android.live.effect.beauty.smallitem;

import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.StickerPanel;
import com.bytedance.android.live.effect.base.AdjustPercentBar;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyFragment;
import com.bytedance.android.live.effect.template.BeautyTemplate;
import com.bytedance.android.livesdk.h;
import com.bytedance.android.livesdk.utils.ak;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.g;
import kotlin.jvm.internal.l;

/* compiled from: LiveSmallItemBeautyDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0012\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0016J\u001a\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u00162\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010!\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyDialogFragment;", "Lcom/bytedance/android/livesdk/LiveDialogFragment;", "()V", "isCardUI", "", "layoutHeight", "", "getLayoutHeight", "()I", "layoutHeight$delegate", "Lkotlin/Lazy;", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "initView", "", "onActivityCreated", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "onCreateDialog", "Landroid/app/Dialog;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onDismiss", "dialog", "Landroid/content/DialogInterface;", "onResume", "onViewCreated", "view", "setOnDismissListener", "Companion", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.c.b.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveSmallItemBeautyDialogFragment extends h {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3905a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private DialogInterface.OnDismissListener f3906b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3907c;
    private final g d;
    private HashMap e;

    private final int a() {
        return ((Number) ZeusTransformUtils.preCheckCast(this.d.a(), Number.class, "com.byted.broadcast.lite")).intValue();
    }

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this.e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new HashMap();
        }
        View view = (View) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(i)), View.class, "com.byted.broadcast.lite");
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(1, ZeusTransformUtils.mapRes(R.style.ttlive_effect_live_sticker_dialog, "style", "ttlive_effect_live_sticker_dialog"));
        setCancelable(true);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        Window window;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        window.setLayout(-1, a());
    }

    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        onCreateDialog.setCanceledOnTouchOutside(true);
        ak.a(onCreateDialog, 1);
        Window window = onCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, a());
            window.setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
            window.setSoftInputMode(3);
        }
        return onCreateDialog;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int mapRes;
        l.d(inflater, "inflater");
        if (this.f3907c) {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_card_beauty_small_item, "layout", "ttlive_effect_dialog_card_beauty_small_item");
        } else {
            mapRes = ZeusTransformUtils.mapRes(R.layout.ttlive_effect_dialog_beauty_small_item, "layout", "ttlive_effect_dialog_beauty_small_item");
        }
        return ZeusTransformUtils.inflate(inflater, mapRes, container, false, "com.byted.broadcast.lite");
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.d(view, "view");
        super.onViewCreated(view, savedInstanceState);
        b();
    }

    public void onResume() {
        View findViewById;
        View findViewById2;
        View findViewById3;
        View findViewById4;
        View findViewById5;
        View findViewById6;
        super.onResume();
        if (LiveEffectContext.f3807a.b().a(StickerPanel.e) > 0) {
            View view = getView();
            if (view != null && (findViewById6 = view.findViewById(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"))) != null) {
                findViewById6.setVisibility(0);
            }
            View view2 = getView();
            if (view2 != null && (findViewById5 = view2.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view"))) != null) {
                findViewById5.setAlpha(0.5f);
            }
            View view3 = getView();
            if (view3 == null || (findViewById4 = view3.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_reset_view, "id", "small_item_beauty_reset_view"))) == null) {
                return;
            }
            findViewById4.setAlpha(0.5f);
            return;
        }
        View view4 = getView();
        if (view4 != null && (findViewById3 = view4.findViewById(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"))) != null) {
            findViewById3.setVisibility(8);
        }
        View view5 = getView();
        if (view5 != null && (findViewById2 = view5.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view"))) != null) {
            findViewById2.setAlpha(1.0f);
        }
        View view6 = getView();
        if (view6 == null || (findViewById = view6.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_reset_view, "id", "small_item_beauty_reset_view"))) == null) {
            return;
        }
        findViewById.setAlpha(1.0f);
    }

    public void onDismiss(DialogInterface dialog) {
        DialogInterface dialogInterface = (DialogInterface) ZeusTransformUtils.wrapperContextForParams(dialog, DialogInterface.class, "com.byted.broadcast.lite");
        DialogInterface.OnDismissListener onDismissListener = this.f3906b;
        if (onDismissListener != null) {
            if (onDismissListener == null) {
                l.a();
            }
            onDismissListener.onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        DialogInterface.OnDismissListener onDismissListener2 = (DialogInterface.OnDismissListener) ZeusTransformUtils.wrapperContextForParams(onDismissListener, DialogInterface.OnDismissListener.class, "com.byted.broadcast.lite");
        l.d(onDismissListener2, "onDismissListener");
        this.f3906b = onDismissListener2;
    }

    private final void b() {
        View findViewById;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.f3907c) {
            LiveSmallItemBeautyFragment a2 = LiveSmallItemBeautyFragment.a.a(LiveSmallItemBeautyFragment.f3910a, null, 1, null);
            getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view"), (Fragment) ZeusTransformUtils.preCheckCast(a2, Fragment.class, "com.byted.broadcast.lite")).commitNowAllowingStateLoss();
            View view = getView();
            if (view != null && (viewGroup2 = (ViewGroup) ZeusTransformUtils.preCheckCast(view.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_reset_view, "id", "small_item_beauty_reset_view")), ViewGroup.class, "com.byted.broadcast.lite")) != null) {
                viewGroup2.addView(a2.c());
            }
            View view2 = getView();
            if (view2 != null && (viewGroup = (ViewGroup) ZeusTransformUtils.preCheckCast(view2.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), ViewGroup.class, "com.byted.broadcast.lite")) != null) {
                viewGroup.addView((View) ZeusTransformUtils.preCheckCast(a2.b(), View.class, "com.byted.broadcast.lite"));
            }
        } else {
            LiveSmallItemBeautyFragment.a aVar = LiveSmallItemBeautyFragment.f3910a;
            View view3 = getView();
            View findViewById2 = view3 != null ? view3.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_reset_view, "id", "small_item_beauty_reset_view")) : null;
            View view4 = getView();
            getChildFragmentManager().beginTransaction().add(ZeusTransformUtils.mapRes(R.id.small_item_beauty_recycle_view, "id", "small_item_beauty_recycle_view"), (Fragment) ZeusTransformUtils.preCheckCast(aVar.a(new BeautyTemplate(findViewById2, view4 != null ? (AdjustPercentBar) ZeusTransformUtils.preCheckCast(view4.findViewById(ZeusTransformUtils.mapRes(R.id.small_item_beauty_seek_bar, "id", "small_item_beauty_seek_bar")), AdjustPercentBar.class, "com.byted.broadcast.lite") : null, 0, 0, 12, null)), Fragment.class, "com.byted.broadcast.lite")).commitNowAllowingStateLoss();
        }
        View view5 = getView();
        if (view5 == null || (findViewById = view5.findViewById(ZeusTransformUtils.mapRes(R.id.toast_view, "id", "toast_view"))) == null) {
            return;
        }
        findViewById.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(b.f3909a, View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveSmallItemBeautyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        public static final b f3909a = new b();

        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            au.a(ZeusTransformUtils.mapRes(R.string.ttlive_effect_sticker_repel_beauty_toast, "string", "ttlive_effect_sticker_repel_beauty_toast"));
        }
    }

    /* compiled from: LiveSmallItemBeautyDialogFragment.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyDialogFragment$Companion;", "", "()V", "TAG", "", "newInstance", "Lcom/bytedance/android/live/effect/beauty/smallitem/LiveSmallItemBeautyDialogFragment;", "isCardUI", "", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.effect.c.b.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
