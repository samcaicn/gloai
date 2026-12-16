package com.bytedance.android.annie.c.fragment;

import androidx.fragment.app.FragmentActivity;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.k;

/* compiled from: AnnieFragmentManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007J\u0018\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0007J\u0010\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u0007H\u0007J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u0007RC\u0010\u0003\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006`\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/annie/container/fragment/AnnieFragmentManager;", "", "()V", "mFragmentMap", "Ljava/util/LinkedHashMap;", "", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "Lkotlin/collections/LinkedHashMap;", "getMFragmentMap", "()Ljava/util/LinkedHashMap;", "mFragmentMap$delegate", "Lkotlin/Lazy;", "closeContainerById", "", "containerId", "getContainerById", "isTopFragment", "fragment", "registerContainer", "", "removeContainer", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.c.b.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieFragmentManager {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieFragmentManager f1336a = new AnnieFragmentManager();

    /* renamed from: b, reason: collision with root package name */
    private static final g f1337b = h.a(k.c, (Function0) ZeusTransformUtils.preCheckCast(a.f1338a, Function0.class, "com.byted.broadcast.lite"));

    private final LinkedHashMap<String, WeakReference<AnnieFragment>> a() {
        return (LinkedHashMap) ZeusTransformUtils.preCheckCast(f1337b.a(), LinkedHashMap.class, "com.byted.broadcast.lite");
    }

    private AnnieFragmentManager() {
    }

    /* compiled from: AnnieFragmentManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a*\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001j\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003`\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "Ljava/util/LinkedHashMap;", "", "Ljava/lang/ref/WeakReference;", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "Lkotlin/collections/LinkedHashMap;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.c.b.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<LinkedHashMap<String, WeakReference<AnnieFragment>>> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1338a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinkedHashMap<String, WeakReference<AnnieFragment>> invoke() {
            return new LinkedHashMap<>();
        }
    }

    @JvmStatic
    public static final boolean a(String str) {
        WeakReference weakReference;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if ((charSequence == null || n.a(charSequence)) || (weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(f1336a.a().get(str), WeakReference.class, "com.byted.broadcast.lite")) == null || weakReference.get() == null) {
            return false;
        }
        AnnieFragment annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(weakReference.get(), AnnieFragment.class, "com.byted.broadcast.lite");
        if (annieFragment != null) {
            annieFragment.d();
        }
        return true;
    }

    @JvmStatic
    public static final WeakReference<AnnieFragment> b(String str) {
        l.d(str, "containerId");
        return (WeakReference) ZeusTransformUtils.preCheckCast(f1336a.a().get(str), WeakReference.class, "com.byted.broadcast.lite");
    }

    @JvmStatic
    public static final void a(String str, AnnieFragment annieFragment) {
        l.d(annieFragment, "fragment");
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            return;
        }
        AnnieFragmentManager annieFragmentManager = f1336a;
        if (((Map) ZeusTransformUtils.preCheckCast(annieFragmentManager.a(), Map.class, "com.byted.broadcast.lite")).containsKey(str)) {
            return;
        }
        if (!annieFragment.p()) {
            Set<Map.Entry<String, WeakReference<AnnieFragment>>> entrySet = annieFragmentManager.a().entrySet();
            l.b(entrySet, "mFragmentMap.entries");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                AnnieFragment annieFragment2 = (AnnieFragment) ZeusTransformUtils.preCheckCast(((WeakReference) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getValue(), WeakReference.class, "com.byted.broadcast.lite")).get(), AnnieFragment.class, "com.byted.broadcast.lite");
                if (annieFragment2 != null) {
                    l.b(annieFragment2, "this");
                    if (l.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(annieFragment2.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(annieFragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
                        annieFragment2.b(false);
                    }
                }
            }
        }
        ((Map) ZeusTransformUtils.preCheckCast(f1336a.a(), Map.class, "com.byted.broadcast.lite")).put(str, new WeakReference(annieFragment));
    }

    @JvmStatic
    public static final void c(String str) {
        Map.Entry entry;
        WeakReference weakReference;
        AnnieFragment annieFragment;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            return;
        }
        AnnieFragmentManager annieFragmentManager = f1336a;
        WeakReference weakReference2 = (WeakReference) ZeusTransformUtils.preCheckCast(annieFragmentManager.a().remove(str), WeakReference.class, "com.byted.broadcast.lite");
        AnnieFragment annieFragment2 = weakReference2 != null ? (AnnieFragment) ZeusTransformUtils.preCheckCast(weakReference2.get(), AnnieFragment.class, "com.byted.broadcast.lite") : null;
        if (annieFragment2 == null || annieFragment2.p()) {
            return;
        }
        Set<Map.Entry<String, WeakReference<AnnieFragment>>> entrySet = annieFragmentManager.a().entrySet();
        l.b(entrySet, "it");
        Set<Map.Entry<String, WeakReference<AnnieFragment>>> set = ((Collection) ZeusTransformUtils.preCheckCast(entrySet, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? entrySet : null;
        if (set == null || (entry = (Map.Entry) ZeusTransformUtils.preCheckCast(s.e((Iterable) ZeusTransformUtils.preCheckCast(set, Iterable.class, "com.byted.broadcast.lite")), Map.Entry.class, "com.byted.broadcast.lite")) == null || (weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(entry.getValue(), WeakReference.class, "com.byted.broadcast.lite")) == null || (annieFragment = (AnnieFragment) ZeusTransformUtils.preCheckCast(weakReference.get(), AnnieFragment.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        l.b(annieFragment, "this");
        if (l.a((FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(annieFragment.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"), (FragmentActivity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(annieFragment2.getActivity(), "com.byted.broadcast.lite"), FragmentActivity.class, "com.byted.broadcast.lite"))) {
            annieFragment.b(true);
        }
    }

    @JvmStatic
    public static final boolean a(AnnieFragment annieFragment) {
        WeakReference weakReference;
        l.d(annieFragment, "fragment");
        AnnieFragmentManager annieFragmentManager = f1336a;
        if (annieFragmentManager.a().isEmpty()) {
            return true;
        }
        Set<Map.Entry<String, WeakReference<AnnieFragment>>> entrySet = annieFragmentManager.a().entrySet();
        l.b(entrySet, "mFragmentMap.entries");
        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(s.e((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")), Map.Entry.class, "com.byted.broadcast.lite");
        return l.a((entry == null || (weakReference = (WeakReference) ZeusTransformUtils.preCheckCast(entry.getValue(), WeakReference.class, "com.byted.broadcast.lite")) == null) ? null : (AnnieFragment) ZeusTransformUtils.preCheckCast(weakReference.get(), AnnieFragment.class, "com.byted.broadcast.lite"), annieFragment);
    }
}
