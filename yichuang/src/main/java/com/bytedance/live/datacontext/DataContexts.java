package com.bytedance.live.datacontext;

import androidx.fragment.app.Fragment;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;

/* compiled from: DataContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0005\u0012\u0004\u0012\u00020\u00060\u0004\"\b\b\u0000\u0010\u0005*\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tH\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J3\u0010\n\u001a\u00020\u000b2)\u0010\b\u001a%\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00010\u000ej\u0002`\u0013H\u0007JA\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00162/\b\u0002\u0010\b\u001a)\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0013H\u0007JA\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00172/\b\u0002\u0010\b\u001a)\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000ej\u0004\u0018\u0001`\u0013H\u0007J)\u0010\u0018\u001a\u0002H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00072\u0006\u0010\u0019\u001a\u0002H\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0002\u0010\u001bJ\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0007J(\u0010\u001c\u001a\u0004\u0018\u0001H\u0005\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001eJ1\u0010\u001c\u001a\u0004\u0018\u0001H\u0005\"\b\b\u0000\u0010\u0005*\u00020\u00072\b\u0010\u001a\u001a\u0004\u0018\u00010\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00050\u000fH\u0007¢\u0006\u0002\u0010\u001f¨\u0006 "}, d2 = {"Lcom/bytedance/live/datacontext/DataContexts;", "", "()V", "create", "Lkotlin/Pair;", "T", "Lio/reactivex/disposables/Disposable;", "Lcom/bytedance/live/datacontext/DataContext;", "factory", "Lkotlin/Function0;", "global", "Lcom/bytedance/live/datacontext/IDataContextProvider;", "application", "Landroid/app/Application;", "Lkotlin/Function1;", "Ljava/lang/Class;", "Lkotlin/ParameterName;", "name", "cls", "Lcom/bytedance/live/datacontext/FactoryFunction;", "ownedBy", "owner", "Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/FragmentActivity;", "share", "self", Api.KEY_ENCRYPT_RESP_KEY, "(Lcom/bytedance/live/datacontext/DataContext;Ljava/lang/Object;)Lcom/bytedance/live/datacontext/DataContext;", "sharedBy", "sharedByTyped", "(Ljava/lang/Object;)Lcom/bytedance/live/datacontext/DataContext;", "(Ljava/lang/Object;Ljava/lang/Class;)Lcom/bytedance/live/datacontext/DataContext;", "datacontext_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.live.datacontext.DataContexts, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DataContexts {
    public static final DataContexts a = new DataContexts();

    @JvmStatic
    public static final IDataContextProvider a(Fragment fragment) {
        return a(fragment, null, 2, null);
    }

    private DataContexts() {
    }

    @JvmStatic
    @CheckReturnValue
    public static final <T extends DataContext> n<T, Disposable> a(Function0<? extends T> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(function02, "factory");
        DataContext dataContext = (DataContext) ZeusTransformUtils.preCheckCast(function02.invoke(), DataContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return t.a(dataContext, Disposables.fromAction((Action) ZeusTransformUtils.preCheckCast(new a(dataContext), Action.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
    }

    /* compiled from: DataContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "T", "Lcom/bytedance/live/datacontext/DataContext;", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.c.a.j$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class a implements Action {
        final /* synthetic */ DataContext a;

        a(DataContext dataContext) {
            this.a = dataContext;
        }

        public final void run() {
            h.a().invoke(this.a);
        }
    }

    public static /* synthetic */ IDataContextProvider a(Fragment fragment, Function1 function1, int i, Object obj) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            function12 = (Function1) ZeusTransformUtils.preCheckCast((Object) null, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return a(fragment, (Function1<? super Class<?>, ? extends Object>) function12);
    }

    @JvmStatic
    public static final IDataContextProvider a(Fragment fragment, Function1<? super Class<?>, ? extends Object> function1) {
        Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(fragment, "owner");
        return (IDataContextProvider) ZeusTransformUtils.preCheckCast(new SingleOwnerProvider(fragment, function12), IDataContextProvider.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @JvmStatic
    public static final DataContext a(Object obj) {
        SharedDataContextStore sharedDataContextStore;
        sharedDataContextStore = h.b;
        return sharedDataContextStore.a(obj);
    }

    @JvmStatic
    public static final <T extends DataContext> T a(Object obj, Class<T> cls) {
        l.d(cls, "cls");
        DataContext a2 = a(obj);
        if (a2 == null || !cls.isAssignableFrom(a2.getClass())) {
            a2 = null;
        }
        if (ZeusTransformUtils.instanceOf(a2, DataContext.class)) {
            return (T) a2;
        }
        return null;
    }

    @JvmStatic
    public static final <T extends DataContext> T a(T t, Object obj) {
        l.d(t, "self");
        return (T) h.a(t, obj);
    }
}
