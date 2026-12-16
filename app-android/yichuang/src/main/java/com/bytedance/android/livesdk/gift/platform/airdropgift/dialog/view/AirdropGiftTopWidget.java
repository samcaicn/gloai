package com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.core.utils.ay;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.view.honor.LiveAirdropGiftHonorLevelWidget;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.bytedance.ies.sdk.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AirdropGiftTopWidget.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0006\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0002\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\u0012\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u0016J\u001f\u0010\u001e\u001a\u00020\u001a2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 H\u0016¢\u0006\u0002\u0010\"J\u001f\u0010#\u001a\u00020\u001a2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010!\u0018\u00010 H\u0016¢\u0006\u0002\u0010\"J\b\u0010$\u001a\u00020\u001aH\u0016J\u0012\u0010%\u001a\u00020\u001a2\b\u0010&\u001a\u0004\u0018\u00010\bH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006'"}, d2 = {"Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/view/AirdropGiftTopWidget;", "Lcom/bytedance/ies/sdk/widgets/LiveRecyclableWidget;", "Landroidx/lifecycle/Observer;", "Lcom/bytedance/ies/sdk/widgets/KVData;", "viewModel", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "(Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;)V", "closeBtn", "Landroid/view/View;", "defaultView", "Landroid/widget/TextView;", "descriptionTv", "giftHonorLevelContainer", "mShowingView", "getViewModel", "()Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftViewModelManager;", "bindDefaultText", "", "isLogin", "(Ljava/lang/Boolean;)Z", "bindDescriptionView", "state", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "getLayoutId", "", "handleStateChange", "", "loadHonorLevelWidget", "onChanged", "kvData", "onInit", "args", "", "", "([Ljava/lang/Object;)V", "onLoad", "onUnload", "updateShowingView", "showingView", "livegift-impl_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class AirdropGiftTopWidget extends LiveRecyclableWidget implements Observer<com.bytedance.ies.sdk.widgets.d> {
    private TextView a;
    private View b;
    private View c;
    private View d;
    private TextView e;
    private final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i f;

    /* compiled from: AirdropGiftTopWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "state", "Lcom/bytedance/android/livesdk/gift/platform/airdropgift/dialog/viewmodel/AirdropGiftDialogState;", "onChanged"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class a<T> implements Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c> {
        a() {
        }

        public /* synthetic */ void onChanged(Object obj) {
            a((com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c.class, "com.byted.broadcast.lite"));
        }

        public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
            AirdropGiftTopWidget.this.a(cVar);
        }
    }

    public AirdropGiftTopWidget(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i iVar) {
        l.d(iVar, "viewModel");
        this.f = iVar;
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.i getF() {
        return this.f;
    }

    public /* synthetic */ void onChanged(Object obj) {
        a((com.bytedance.ies.sdk.widgets.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.ies.sdk.widgets.d.class, "com.byted.broadcast.lite"));
    }

    public void a(Object[] objArr) {
        View findViewById = findViewById(ZeusTransformUtils.mapRes(R.id.default_text, "id", "default_text"));
        l.b(findViewById, "findViewById(R.id.default_text)");
        this.a = (TextView) ZeusTransformUtils.preCheckCast(findViewById, TextView.class, "com.byted.broadcast.lite");
        View findViewById2 = findViewById(ZeusTransformUtils.mapRes(R.id.gift_honor_level_container, "id", "gift_honor_level_container"));
        l.b(findViewById2, "findViewById(R.id.gift_honor_level_container)");
        this.b = findViewById2;
        View findViewById3 = findViewById(ZeusTransformUtils.mapRes(R.id.close_btn_view, "id", "close_btn_view"));
        l.b(findViewById3, "findViewById(R.id.close_btn_view)");
        this.c = findViewById3;
        View findViewById4 = findViewById(ZeusTransformUtils.mapRes(R.id.description_tv, "id", "description_tv"));
        l.b(findViewById4, "findViewById(R.id.description_tv)");
        this.e = (TextView) ZeusTransformUtils.preCheckCast(findViewById4, TextView.class, "com.byted.broadcast.lite");
    }

    public void b(Object[] objArr) {
        c();
        if (a(Boolean.valueOf(((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d()))) {
            TextView textView = this.a;
            if (textView == null) {
                l.c("defaultView");
            }
            a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
        } else {
            View view = this.b;
            if (view == null) {
                l.c("giftHonorLevelContainer");
            }
            a(view);
        }
        this.dataCenter.a("data_first_charge_in_room", (Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
        this.f.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"), (Observer<com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c>) ZeusTransformUtils.preCheckCast(new a(), Observer.class, "com.byted.broadcast.lite"));
        View view2 = this.c;
        if (view2 == null) {
            l.c("closeBtn");
        }
        view2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new b(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        TextView textView2 = this.a;
        if (textView2 == null) {
            l.c("defaultView");
        }
        textView2.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new c(), View.OnClickListener.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AirdropGiftTopWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AirdropGiftTopWidget.this.getF().a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(1, null));
        }
    }

    /* compiled from: AirdropGiftTopWidget.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AirdropGiftTopWidget.this.getF().a(new com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.b(11, null));
        }
    }

    private final void c() {
        enableSubWidgetManager();
        this.subWidgetManager.a(ZeusTransformUtils.mapRes(R.id.gift_honor_level_container, "id", "gift_honor_level_container"), (Widget) ZeusTransformUtils.preCheckCast(new LiveAirdropGiftHonorLevelWidget(this.f), Widget.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        if (cVar != null) {
            boolean d = ((IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IUserService.class), IUserService.class, "com.byted.broadcast.lite")).user().d();
            int a2 = cVar.a();
            if (a2 == 1) {
                if (a(Boolean.valueOf(d))) {
                    TextView textView = this.a;
                    if (textView == null) {
                        l.c("defaultView");
                    }
                    a((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                View view = this.b;
                if (view == null) {
                    l.c("giftHonorLevelContainer");
                }
                a(view);
                return;
            }
            if (a2 == 2 || a2 == 3) {
                if (b(cVar)) {
                    TextView textView2 = this.e;
                    if (textView2 == null) {
                        l.c("descriptionTv");
                    }
                    a((View) ZeusTransformUtils.preCheckCast(textView2, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                if (a(Boolean.valueOf(d))) {
                    TextView textView3 = this.a;
                    if (textView3 == null) {
                        l.c("defaultView");
                    }
                    a((View) ZeusTransformUtils.preCheckCast(textView3, View.class, "com.byted.broadcast.lite"));
                    return;
                }
                View view2 = this.b;
                if (view2 == null) {
                    l.c("giftHonorLevelContainer");
                }
                a(view2);
            }
        }
    }

    private final void a(View view) {
        if (view != null) {
            View view2 = this.d;
            if (view2 != null) {
                ay.a(view2);
            }
            ay.c(view);
            this.d = view;
        }
    }

    private final boolean b(com.bytedance.android.livesdk.gift.platform.airdropgift.dialog.a.c cVar) {
        String o;
        com.bytedance.android.livesdk.gift.platform.business.dialog.ui.a.b b2 = cVar.b();
        if (b2 == null || (o = b2.o()) == null || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(o, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        TextView textView = this.e;
        if (textView == null) {
            l.c("descriptionTv");
        }
        textView.setText((CharSequence) ZeusTransformUtils.preCheckCast(o, CharSequence.class, "com.byted.broadcast.lite"));
        return true;
    }

    private final boolean a(Boolean bool) {
        if (bool == null) {
            return false;
        }
        bool.booleanValue();
        if (bool.booleanValue()) {
            return false;
        }
        TextView textView = this.a;
        if (textView == null) {
            l.c("defaultView");
        }
        textView.setText(ZeusTransformUtils.mapRes(R.string.ttlive_gift_top_bar_not_login, "string", "ttlive_gift_top_bar_not_login"));
        return true;
    }

    public void a_() {
        this.f.a((LifecycleOwner) ZeusTransformUtils.preCheckCast(this, LifecycleOwner.class, "com.byted.broadcast.lite"));
        this.dataCenter.a((Observer) ZeusTransformUtils.preCheckCast(this, Observer.class, "com.byted.broadcast.lite"));
    }

    public int getLayoutId() {
        return ZeusTransformUtils.mapRes(R.layout.ttlive_airdrop_gift_top_widget, "layout", "ttlive_airdrop_gift_top_widget");
    }

    public void a(com.bytedance.ies.sdk.widgets.d dVar) {
        if (dVar == null) {
            return;
        }
        String a2 = dVar.a();
        if (a2.hashCode() != -1688481778) {
            return;
        }
        a2.equals("data_first_charge_in_room");
    }
}
