package com.bytedance.android.livesdk.provider;

import com.bytedance.android.live.base.api.callback_.CallbackWrapper;
import com.bytedance.android.livesdk.provider.outer.LiveOpenApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: OpenRoomHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u001c\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00072\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000RB\u0010\u0005\u001a6\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t0\b0\u0006j\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\t0\b`\nX\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\f`\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/provider/OpenRoomHelper;", "", "()V", "CACHE_MAX_SIZE", "", "cacheCallback", "Ljava/util/LinkedHashMap;", "", "Ljava/util/concurrent/CopyOnWriteArraySet;", "Lcom/bytedance/android/live/base/api/callback/CallbackWrapper;", "Lkotlin/collections/LinkedHashMap;", "cacheRoom", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "asyncGet", "", "openRoomId", "fetch", "callback", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provider.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class OpenRoomHelper {
    public static final OpenRoomHelper a = new OpenRoomHelper();
    private static final LinkedHashMap<String, Room> b = (LinkedHashMap) ZeusTransformUtils.preCheckCast(new c(8), LinkedHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    private static final LinkedHashMap<String, CopyOnWriteArraySet<CallbackWrapper<Object>>> c = new LinkedHashMap<>();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenRoomHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/network/response/Response;", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<T> implements Consumer<com.bytedance.android.live.network.response.d<Room>> {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((com.bytedance.android.live.network.response.d) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.network.response.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(com.bytedance.android.live.network.response.d<Room> dVar) {
            Room room = (Room) ZeusTransformUtils.preCheckCast(dVar.data, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (room == null) {
                room = null;
            }
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(OpenRoomHelper.a(OpenRoomHelper.a).get(this.a), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (copyOnWriteArraySet != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(copyOnWriteArraySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it.hasNext()) {
                    ((CallbackWrapper) ZeusTransformUtils.preCheckCast(it.next(), CallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(room);
                }
            }
            ((Map) ZeusTransformUtils.preCheckCast(OpenRoomHelper.b(OpenRoomHelper.a), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(this.a, room);
            OpenRoomHelper.a(OpenRoomHelper.a).remove(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OpenRoomHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b<T> implements Consumer<Throwable> {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(OpenRoomHelper.a(OpenRoomHelper.a).get(this.a), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (copyOnWriteArraySet != null) {
                Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(copyOnWriteArraySet, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it.hasNext()) {
                    ((CallbackWrapper) ZeusTransformUtils.preCheckCast(it.next(), CallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(th);
                }
            }
            OpenRoomHelper.b(OpenRoomHelper.a).remove(this.a);
            OpenRoomHelper.a(OpenRoomHelper.a).remove(this.a);
        }
    }

    private OpenRoomHelper() {
    }

    public static final /* synthetic */ LinkedHashMap a(OpenRoomHelper openRoomHelper) {
        return c;
    }

    public static final /* synthetic */ LinkedHashMap b(OpenRoomHelper openRoomHelper) {
        return b;
    }

    /* compiled from: OpenRoomHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010&\n\u0000*\u0001\u0000\b\n\u0018\u00002\"\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001j\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0003`\u0004J \u0010\u0005\u001a\u00020\u00062\u0016\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\bH\u0014¨\u0006\t"}, d2 = {"com/bytedance/android/livesdk/provider/OpenRoomHelper$cacheRoom$1", "Ljava/util/LinkedHashMap;", "", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "Lkotlin/collections/LinkedHashMap;", "removeEldestEntry", "", "eldest", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c extends LinkedHashMap<String, Room> {
        c(int i) {
            super(i);
        }

        public Room a(String str, Room room) {
            return (Room) ZeusTransformUtils.preCheckCast(super.getOrDefault(str, room), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Set a() {
            return super.entrySet();
        }

        public boolean a(Room room) {
            return super.containsValue(room);
        }

        public boolean a(String str) {
            return super.containsKey(str);
        }

        public Room b(String str) {
            return (Room) ZeusTransformUtils.preCheckCast(super.get(str), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Set b() {
            return super.keySet();
        }

        public boolean b(String str, Room room) {
            return super.remove(str, room);
        }

        public Room c(String str) {
            return (Room) ZeusTransformUtils.preCheckCast(super.remove(str), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public Collection c() {
            return super.values();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return false;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final boolean containsValue(Object obj) {
            if (obj != null ? ZeusTransformUtils.instanceOf(obj, Room.class) : true) {
                return a((Room) ZeusTransformUtils.preCheckCast(obj, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return false;
        }

        public int d() {
            return super.size();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Set<Map.Entry<String, Room>> entrySet() {
            return a();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object get(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return null;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
        public final Object getOrDefault(Object obj, Object obj2) {
            return ZeusTransformUtils.instanceOf(obj, String.class) ? a((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Room) ZeusTransformUtils.preCheckCast(obj2, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) : obj2;
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Set<String> keySet() {
            return b();
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Object remove(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                return c((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return null;
        }

        @Override // java.util.HashMap, java.util.Map
        public final boolean remove(Object obj, Object obj2) {
            if (!ZeusTransformUtils.instanceOf(obj, String.class)) {
                return false;
            }
            if (obj2 != null ? ZeusTransformUtils.instanceOf(obj2, Room.class) : true) {
                return b((String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Room) ZeusTransformUtils.preCheckCast(obj2, Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            return false;
        }

        @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final int size() {
            return d();
        }

        @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
        public final Collection<Room> values() {
            return c();
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<String, Room> eldest) {
            l.d((Map.Entry) ZeusTransformUtils.wrapperContextForParams(eldest, Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "eldest");
            return size() > 6;
        }
    }

    private final void a(String str) {
        ((LiveOpenApi) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.network.b_.a().a(LiveOpenApi.class), LiveOpenApi.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getRoomByOpenRoomId(str, "pre_enter").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new a(str), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(new b(str), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final void a(String str, CallbackWrapper<Object> callbackWrapper) {
        CallbackWrapper callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "openRoomId");
        l.d(callbackWrapper2, "callback");
        Room room = (Room) ZeusTransformUtils.preCheckCast(b.get(str), Room.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (room != null) {
            callbackWrapper2.invoke(room);
            return;
        }
        LinkedHashMap<String, CopyOnWriteArraySet<CallbackWrapper<Object>>> linkedHashMap = c;
        if (linkedHashMap.containsKey(str)) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ZeusTransformUtils.preCheckCast(linkedHashMap.get(str), CopyOnWriteArraySet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (copyOnWriteArraySet == null || copyOnWriteArraySet.contains(callbackWrapper2)) {
                return;
            }
            copyOnWriteArraySet.add(callbackWrapper2);
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        ((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, copyOnWriteArraySet2);
        copyOnWriteArraySet2.add(callbackWrapper2);
        a(str);
    }
}
