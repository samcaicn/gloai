package com.bytedance.android.live.browser.debug;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.browser.HybridDebugFragment;
import com.bytedance.android.live.core.utils.i;
import com.bytedance.android.livesdk.utils.k;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: HybridDebugTool.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004H\u0007J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u001b\u001a\u00020\bJ\u0018\u0010\u001c\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001d\u001a\u00020\u0004J\u0018\u0010\u001e\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0017\u001a\u00020\u0004J\u0016\u0010 \u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010!\u001a\u00020\bJ\u000e\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\bJ\u0006\u0010#\u001a\u00020\u0012J\u0006\u0010$\u001a\u00020\u0012R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006%"}, d2 = {"Lcom/bytedance/android/live/browser/debug/HybridDebugTool;", "", "()V", "TTLIVE_LYNX_FALLBACK_SWITCH", "", "TTLIVE_LYNX_FORCE_FALLBACK", "TTLIVE_SDK_HYBRID_TEST", "enableLynxForceFallback", "", "enableLynxOffline", "enableWebOffline", "lastOfflineInfoIndex", "", "getLastOfflineInfoIndex", "()I", "setLastOfflineInfoIndex", "(I)V", "addHybridDebugBadge", "", "context", "Landroid/content/Context;", "viewGroup", "Landroid/view/ViewGroup;", "url", "isLynx", "originSchema", "isLocalTestFallbackOpen", "isLynxFallbackForce", "needForceFallback", "lynxUrl", "processLocalTestFallbackUrl", "Landroid/app/Activity;", "switchLocalFallback", "isOpen", "switchLynxFallbackForce", "switchLynxOffline", "switchWebOffline", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class HybridDebugTool {

    /* renamed from: a, reason: collision with root package name */
    public static final HybridDebugTool f2434a = new HybridDebugTool();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2435b = true;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2436c = true;
    private static boolean d;
    private static int e;

    public final boolean a(Context context, String str) {
        l.d(str, "lynxUrl");
        return false;
    }

    private HybridDebugTool() {
    }

    public final int a() {
        return e;
    }

    public final void a(int i) {
        e = i;
    }

    public final boolean b() {
        if (k.a()) {
            return f2435b;
        }
        return true;
    }

    public final boolean c() {
        if (k.a()) {
            return f2436c;
        }
        return true;
    }

    public final void d() {
        f2435b = !f2435b;
    }

    public final void e() {
        f2436c = !f2436c;
    }

    public final void a(Context context, boolean z) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a(context2, "ttlive_sdk_hybrid_test");
        l.b(a2, "helper");
        a2.b().edit().putBoolean("lynx_fallback_switch", z).apply();
    }

    public final boolean a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        com.bytedance.ies.e.a a2 = com.bytedance.ies.e.a.a(context2, "ttlive_sdk_hybrid_test");
        l.b(a2, "helper");
        return a2.b().getBoolean("lynx_fallback_switch", true);
    }

    public final void a(boolean z) {
        d = z;
    }

    public final boolean f() {
        return d;
    }

    public static /* synthetic */ void a(HybridDebugTool hybridDebugTool, Context context, ViewGroup viewGroup, String str, boolean z, String str2, int i, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if ((i & 16) != 0) {
            str2 = "";
        }
        hybridDebugTool.a(context2, viewGroup, str, z, str2);
    }

    public final void a(Context context, ViewGroup viewGroup, String str, boolean z, String str2) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(viewGroup, "viewGroup");
        l.d(str, "url");
        if (k.a()) {
            TextView textView = new TextView(context2);
            textView.setText((CharSequence) ZeusTransformUtils.preCheckCast("Debug Tool-Live", CharSequence.class, "com.byted.broadcast.lite"));
            textView.setBackgroundColor(Color.parseColor("#88008800"));
            textView.setTextColor(Color.parseColor("#FFFFFF"));
            textView.setTextSize(1, 15.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = 300;
            layoutParams.gravity = 8388659;
            viewGroup.addView((View) ZeusTransformUtils.preCheckCast(textView, View.class, "com.byted.broadcast.lite"), (ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
            textView.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new a(str, z, str2), View.OnClickListener.class, "com.byted.broadcast.lite"));
            textView.setOnLongClickListener((View.OnLongClickListener) ZeusTransformUtils.preCheckCast(new b(viewGroup), View.OnLongClickListener.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements View.OnClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2437a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2438b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f2439c;

        a(String str, boolean z, String str2) {
            this.f2437a = str;
            this.f2438b = z;
            this.f2439c = str2;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            l.b(view, "v");
            FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(i.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
            if (fragmentActivity != null) {
                HybridDebugFragment.a aVar = HybridDebugFragment.f3118b;
                l.b(fragmentActivity, "it");
                aVar.a(fragmentActivity, this.f2437a, this.f2438b, this.f2439c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HybridDebugTool.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "v", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onLongClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.b.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements View.OnLongClickListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ViewGroup f2440a;

        b(ViewGroup viewGroup) {
            this.f2440a = viewGroup;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            this.f2440a.removeView(view);
            return true;
        }
    }
}
