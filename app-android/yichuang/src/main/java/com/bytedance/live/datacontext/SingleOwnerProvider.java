package com.bytedance.live.datacontext;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B>\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012-\u0010\u0004\u001a)\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u000b¢\u0006\u0002\u0010\fB>\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\r\u0012-\u0010\u0004\u001a)\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u000b¢\u0006\u0002\u0010\u000eJ&\u0010\u0011\u001a\u0002H\u0012\"\b\b\u0000\u0010\u0012*\u00020\u00132\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00120\u0006H\u0096\u0002¢\u0006\u0002\u0010\u0014R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/bytedance/live/datacontext/SingleOwnerProvider;", "Lcom/bytedance/live/datacontext/IDataContextProvider;", "owner", "Landroidx/fragment/app/Fragment;", "factory", "Lkotlin/Function1;", "Ljava/lang/Class;", "Lkotlin/ParameterName;", "name", "cls", "", "Lcom/bytedance/live/datacontext/FactoryFunction;", "(Landroid/support/v4/app/Fragment;Lkotlin/jvm/functions/Function1;)V", "Landroidx/fragment/app/FragmentActivity;", "(Landroid/support/v4/app/FragmentActivity;Lkotlin/jvm/functions/Function1;)V", "provider", "Landroidx/lifecycle/ViewModelProvider;", "get", "T", "Lcom/bytedance/live/datacontext/DataContext;", "(Ljava/lang/Class;)Lcom/bytedance/live/datacontext/DataContext;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.ah, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class SingleOwnerProvider implements IDataContextProvider {
    private final ViewModelProvider a;

    public SingleOwnerProvider(Fragment fragment, Function1<? super Class<?>, ? extends Object> function1) {
        ViewModelProvider of;
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(fragment, "owner");
        if (function12 == null) {
            of = ViewModelProviders.of(fragment);
            l.b(of, "ViewModelProviders.of(owner)");
        } else {
            of = ViewModelProviders.of(fragment, (ViewModelProvider.Factory) ZeusTransformUtils.preCheckCast(new FunctionalFactory(function12), ViewModelProvider.Factory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            l.b(of, "ViewModelProviders.of(\n …ry(factory)\n            )");
        }
        this.a = of;
    }

    @Override // com.bytedance.live.datacontext.IDataContextProvider
    public <T extends DataContext> T a(Class<T> cls) {
        l.d(cls, "cls");
        ViewModel viewModel = this.a.get(cls);
        l.b(viewModel, "provider[cls]");
        return (T) ZeusTransformUtils.preCheckCast(viewModel, DataContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
