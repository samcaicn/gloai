package com.bytedance.live.datacontext;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a.\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u00020\n0\u0005\"\u0004\b\u0000\u0010\u00122\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u0002H\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0005\u001a#\u0010\u0015\u001a\u0002H\u0016\"\b\b\u0000\u0010\u0016*\u00020\u0017*\u0002H\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014¢\u0006\u0002\u0010\u0019\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\"<\u0010\u0004\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00058BX\u0082\u0084\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e*H\u0010\u001a\"!\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u001b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00140\u00052!\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u001b¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\u00140\u0005¨\u0006\u001d"}, d2 = {"GLOBAL_STORE", "Landroidx/lifecycle/ViewModelStore;", "SHARED_STORE", "Lcom/bytedance/live/datacontext/SharedDataContextStore;", "clearViewModel", "Lkotlin/Function1;", "Landroidx/lifecycle/ViewModel;", "Lkotlin/ParameterName;", "name", "vm", "", "clearViewModel$annotations", "()V", "getClearViewModel", "()Lkotlin/jvm/functions/Function1;", "clearViewModel$delegate", "Lkotlin/Lazy;", "makeDefaultFinalizer", "M", "valueGetter", "", "share", "T", "Lcom/bytedance/live/datacontext/DataContext;", Api.KEY_ENCRYPT_RESP_KEY, "(Lcom/bytedance/live/datacontext/DataContext;Ljava/lang/Object;)Lcom/bytedance/live/datacontext/DataContext;", "FactoryFunction", "Ljava/lang/Class;", "cls", "datacontext_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class h {
    private static final ViewModelStore a = new ViewModelStore();
    private static final SharedDataContextStore b = new SharedDataContextStore();
    private static final g c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.a, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));

    public static final /* synthetic */ Function1 a() {
        return c();
    }

    private static final Function1<ViewModel, ab> c() {
        return (Function1) ZeusTransformUtils.preCheckCast(c.a(), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static final <T extends DataContext> T a(T t, Object obj) {
        l.d(t, "$this$share");
        b.a(obj, t);
        return t;
    }

    /* compiled from: DataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlin/Function1;", "Landroidx/lifecycle/ViewModel;", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a extends m implements Function0<Function1<? super ViewModel, ? extends ab>> {
        public static final a a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Function1<ViewModel, ab> invoke() {
            Method declaredMethod = ViewModel.class.getDeclaredMethod("onCleared", new Class[0]);
            l.b(declaredMethod, "ViewModel::class.java.ge…claredMethod(\"onCleared\")");
            declaredMethod.setAccessible(true);
            return (Function1) ZeusTransformUtils.preCheckCast(new AnonymousClass1(declaredMethod), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DataContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "vm", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.c.a.h$a$1, reason: invalid class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public static final class AnonymousClass1 extends m implements Function1<ViewModel, ab> {
            final /* synthetic */ Method a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Method method) {
                super(1);
                this.a = method;
            }

            public /* synthetic */ Object invoke(Object obj) {
                a((ViewModel) ZeusTransformUtils.preCheckCast(obj, ViewModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return ab.a;
            }

            public final void a(ViewModel viewModel) {
                l.d(viewModel, "vm");
                this.a.invoke(viewModel, new Object[0]);
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [M] */
    /* compiled from: DataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "M", "it", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b<M> extends m implements Function1<M, ab> {
        final /* synthetic */ Function1 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Function1 function1) {
            super(1);
            this.a = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return ab.a;
        }

        public final void a(M m) {
            Object invoke = this.a.invoke(m);
            if (ZeusTransformUtils.instanceOf(invoke, ViewModel.class)) {
                h.a().invoke(invoke);
            }
        }
    }

    public static final <M> Function1<M, ab> a(Function1<? super M, ? extends Object> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function12, "valueGetter");
        return (Function1) ZeusTransformUtils.preCheckCast(new b(function12), Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }
}
