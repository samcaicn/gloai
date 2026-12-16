package com.bytedance.live.datacontext;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B0\u0012)\u0010\u0002\u001a%\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t¢\u0006\u0002\u0010\nJ%\u0010\r\u001a\u0002H\u000e\"\b\b\u0000\u0010\u000e*\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0004H\u0016¢\u0006\u0002\u0010\u0011R4\u0010\u0002\u001a%\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0003j\u0002`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/bytedance/live/datacontext/FunctionalFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "func", "Lkotlin/Function1;", "Ljava/lang/Class;", "Lkotlin/ParameterName;", "name", "cls", "", "Lcom/bytedance/live/datacontext/FactoryFunction;", "(Lkotlin/jvm/functions/Function1;)V", "getFunc", "()Lkotlin/jvm/functions/Function1;", "create", "T", "Landroidx/lifecycle/ViewModel;", "modelClass", "(Ljava/lang/Class;)Landroid/arch/lifecycle/ViewModel;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.c.a.o, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
final class FunctionalFactory implements ViewModelProvider.Factory {
    private final Function1<Class<?>, Object> a;

    public FunctionalFactory(Function1<? super Class<?>, ? extends Object> function1) {
        Function1<Class<?>, Object> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function12, "func");
        this.a = function12;
    }

    public <T extends ViewModel> T create(Class<T> cls) {
        l.d(cls, "modelClass");
        Object invoke = this.a.invoke(cls);
        if (invoke != null) {
            return (T) ZeusTransformUtils.preCheckCast(invoke, ViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        throw new u("null cannot be cast to non-null type T");
    }
}
