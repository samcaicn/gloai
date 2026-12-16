package com.bytedance.android.annie;

import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.ICommonLifecycle;
import com.bytedance.android.annie.c.dialog.AnnieDialog;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.param.AnnieContext;
import com.bytedance.android.annie.param.AnnieSchemeHelper;
import com.bytedance.android.annie.scheme.vo.CardParamVo;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.expand.IExpandService;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: AnnieInner.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0007J\"\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000eH\u0007J\"\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007¨\u0006\u0014"}, d2 = {"Lcom/bytedance/android/annie/AnnieInner;", "", "()V", "contextToFragmentActivity", "Landroidx/fragment/app/FragmentActivity;", "context", "Landroid/content/Context;", "createAnnieFragment", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "innerGetHybridCard", "Lcom/bytedance/android/annie/api/card/HybridCard;", "uri", "Landroid/net/Uri;", "extra", "Lcom/bytedance/android/annie/param/AnnieContext;", "innerGetHybridFragment", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "annieContext", "innerShowHybridDialog", "Lcom/bytedance/android/annie/api/container/HybridDialog;", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieInner {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieInner f1428a = new AnnieInner();

    private AnnieInner() {
    }

    @JvmStatic
    public static final AnnieFragment a() {
        AnnieFragment a2 = ((IExpandService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IExpandService.class), IExpandService.class, "com.byted.broadcast.lite")).a();
        return a2 != null ? a2 : new AnnieFragment();
    }

    @JvmStatic
    public static final HybridFragment a(Uri uri, AnnieContext annieContext) {
        l.d(uri, "uri");
        l.d(annieContext, "annieContext");
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_common_vo", AnnieSchemeHelper.a(uri, annieContext.getF1455c()));
        ICommonLifecycle f1453a = annieContext.getF1453a();
        if (f1453a != null) {
            f1453a.d();
        }
        ICommonLifecycle f1453a2 = annieContext.getF1453a();
        if (f1453a2 != null) {
            f1453a2.b();
        }
        AnnieFragment a2 = a();
        a2.a(annieContext.getF1453a());
        a2.a(annieContext.getF1454b());
        a2.a(annieContext);
        a2.setArguments(bundle);
        return (HybridFragment) ZeusTransformUtils.preCheckCast(a2, HybridFragment.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final HybridDialog a(Context context, Uri uri, AnnieContext annieContext) {
        FragmentManager supportFragmentManager;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(uri, "uri");
        l.d(annieContext, "extra");
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_pop_vo", (Parcelable) ZeusTransformUtils.preCheckCast(AnnieSchemeHelper.a(uri), Parcelable.class, "com.byted.broadcast.lite"));
        ICommonLifecycle f1453a = annieContext.getF1453a();
        if (f1453a != null) {
            f1453a.d();
        }
        ICommonLifecycle f1453a2 = annieContext.getF1453a();
        if (f1453a2 != null) {
            f1453a2.b();
        }
        AnnieDialog annieDialog = new AnnieDialog();
        annieDialog.a(annieContext.getF1453a());
        annieDialog.a(annieContext.getF1454b());
        annieDialog.setArguments(bundle);
        FragmentActivity fragmentActivity = (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(f1428a.a(context2), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
        if (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) {
            annieDialog = null;
        } else {
            annieDialog.show(supportFragmentManager, "Annie Dialog");
        }
        return (HybridDialog) ZeusTransformUtils.preCheckCast(annieDialog, HybridDialog.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final HybridCard b(Context context, Uri uri, AnnieContext annieContext) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(uri, "uri");
        l.d(annieContext, "extra");
        CardParamVo b2 = AnnieSchemeHelper.b(uri, annieContext.getF1455c());
        ICommonLifecycle f1453a = annieContext.getF1453a();
        if (f1453a != null) {
            f1453a.d();
        }
        ICommonLifecycle f1453a2 = annieContext.getF1453a();
        if (f1453a2 != null) {
            f1453a2.b();
        }
        return (HybridCard) ZeusTransformUtils.preCheckCast(new AnnieCard(context2, b2, annieContext), HybridCard.class, "com.byted.broadcast.lite");
    }

    private final FragmentActivity a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(context2, FragmentActivity.class)) {
            return (FragmentActivity) ZeusTransformUtils.preCheckCast(context2, FragmentActivity.class, "com.byted.broadcast.lite");
        }
        if (!ZeusTransformUtils.instanceOf(context2, ContextWrapper.class)) {
            return null;
        }
        Context context3 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, "com.byted.broadcast.lite")).getBaseContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        l.b(context3, "wrapper.baseContext");
        return (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a(context3), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite");
    }
}
