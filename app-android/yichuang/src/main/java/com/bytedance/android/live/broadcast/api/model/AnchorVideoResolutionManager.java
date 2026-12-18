package com.bytedance.android.live.broadcast.api.model;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.broadcast.a.a.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.livesdk.utils.LiveTypeUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.ak;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.t;

/* compiled from: AnchorVideoResolutionManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\AnchorVideoResolutionManager\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\\AnchorVideoResolutionManager\u0007\n\u0002\u0018\u0002\n\u0002\\AnchorVideoResolutionManager\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\\AnchorVideoResolutionManager\n\u0002\\AnchorVideoResolutionManager\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\AnchorVideoResolutionManager\u0003\n\u0002\u0018\u0002\n\u0002\\AnchorVideoResolutionManager\u0007\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\\AnchorVideoResolutionManager\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u0005J\u0012\u0010\u001b\u001a\u00020\u001c2\\AnchorVideoResolutionManager\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0007J\u001c\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u00052\n\\AnchorVideoResolutionManager\u0002\u0010!\u001a\u0004\u0018\u00010\"H\u0007J(\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u00052\n\\AnchorVideoResolutionManager\u0002\u0010!\u001a\u0004\u0018\u00010\"2\n\\AnchorVideoResolutionManager\u0002\u0010%\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u00052\\AnchorVideoResolutionManager\u0010!\u001a\u0004\u0018\u00010\"H\u0002J\u001c\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020*2\n\\AnchorVideoResolutionManager\u0002\u0010!\u001a\u0004\u0018\u00010\"H\u0007R\u0016\u0010\u0003\u001a\\AnchorVideoResolutionManager\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\AnchorVideoResolutionManager\\AnchorVideoResolutionManager\u0010\t\"\u0004\\AnchorVideoResolutionManager\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\r@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\AnchorVideoResolutionManager\u000f\u0010\u0010\"\u0004\\AnchorVideoResolutionManager\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\\AnchorVideoResolutionManager\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/bytedance/android/live/broadcast/api/model/AnchorVideoResolutionManager;", "", "()V", "currentResolution", "Landroidx/lifecycle/MutableLiveData;", "", "value", "currentResolutionKey", "getCurrentResolutionKey", "()Ljava/lang/String;", "setCurrentResolutionKey", "(Ljava/lang/String;)V", "defaultResolutionKey", "Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "liveMode", "getLiveMode", "()Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;", "setLiveMode", "(Lcom/bytedance/android/livesdkapi/depend/model/live/LiveMode;)V", "resolutionList", "", "Lcom/bytedance/android/live/broadcast/base/model/RoomCreateInfo$PushStreamInfo$Resolution;", "getCurrentResolutionIconIconRes", "", "getResolutionKey", "getResolutionName", "key", "loadResolutionList", "", "info", "Lcom/bytedance/android/live/broadcast/base/model/RoomCreateInfo;", "logDefinitionMonitor", "reason", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "logEvent", "eventName", "definition", "selectedResolutionCallback", "resolution", "showResolutionPicker", "context", "Landroid/content/Context;", "livebroadcast-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnchorVideoResolutionManager {

    /* renamed from: AnchorVideoResolutionManager, reason: collision with root package name */
    public static final AnchorVideoResolutionManager f2340b = new AnchorVideoResolutionManager();

    /* renamed from: c, reason: collision with root package name */
    private static List<? extends AnchorVideoResolutionManager.d.a> f2341c = kotlin.collections.s.a();
    private static String d = "";
    private static String e = "";

    /* renamed from: a, reason: collision with root package name */
    public static final MutableLiveData<String> f2339a = new MutableLiveData<>();
    private static LiveMode f = LiveMode.VIDEO;

    /* compiled from: AnchorVideoResolutionManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\\AnchorVideoResolutionManager\u0004"}, d2 = {"<anonymous>", "", "selectedItem", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends kotlin.jvm.internal.m implements Function1<String, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Room f2342a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Room room) {
            super(1);
            this.f2342a = room;
        }

        public /* synthetic */ Object invoke(Object obj) {
            a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.l.d(str, "selectedItem");
            if (kotlin.jvm.internal.l.a((String) ZeusTransformUtils.preCheckCast(AnchorVideoResolutionManager.f2339a.getValue(), String.class, "com.byted.broadcast.lite"), str)) {
                return;
            }
            AnchorVideoResolutionManager.f2340b.a("livesdk_anchor_definition_setting", this.f2342a, str);
            if (this.f2342a != null && (!kotlin.jvm.internal.l.a((String) ZeusTransformUtils.preCheckCast(AnchorVideoResolutionManager.f2339a.getValue(), String.class, "com.byted.broadcast.lite"), str))) {
                au.a("已切换到" + ((String) ZeusTransformUtils.preCheckCast(kotlin.collections.s.h(kotlin.e.n.AnchorVideoResolutionManager((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new String[]{" "}, false, 0, 6, (Object) null)), String.class, "com.byted.broadcast.lite")));
            }
            AnchorVideoResolutionManager.f2340b.AnchorVideoResolutionManager(str, this.f2342a);
        }
    }

    private AnchorVideoResolutionManager() {
    }

    public final void a(String str) {
        Object obj;
        kotlin.jvm.internal.l.d(str, "value");
        e = str;
        com.bytedance.android.livesdk.ao.c cVar = com.bytedance.android.livesdk.ao.AnchorVideoResolutionManager.fC;
        kotlin.jvm.internal.l.AnchorVideoResolutionManager(cVar, "LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY");
        com.bytedance.android.livesdk.ao.c cVar2 = com.bytedance.android.livesdk.ao.AnchorVideoResolutionManager.fC;
        kotlin.jvm.internal.l.AnchorVideoResolutionManager(cVar2, "LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY");
        Object value = cVar2.getValue();
        Map map = (Map) ZeusTransformUtils.preCheckCast(value, Map.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.AnchorVideoResolutionManager(map, "it");
        map.put(glide.name(), str);
        cVar.setValue(value);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f2341c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (kotlin.jvm.internal.l.a(((AnchorVideoResolutionManager.d.a) ZeusTransformUtils.preCheckCast(obj, AnchorVideoResolutionManager.d.a_.class, "com.byted.broadcast.lite")).f2314b, str)) {
                    break;
                }
            }
        }
        AnchorVideoResolutionManager.d.a aVar = (AnchorVideoResolutionManager.d.a) ZeusTransformUtils.preCheckCast(obj, AnchorVideoResolutionManager.d.a_.class, "com.byted.broadcast.lite");
        if (aVar != null) {
            f2339a.setValue(aVar.f2313a);
        }
    }

    @JvmStatic
    public static final void a(Context context, Room room) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        if (f2341c.isEmpty()) {
            return;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(f2341c, Iterable.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(kotlin.collections.s.a(iterable, 10)), Collection.class, "com.byted.broadcast.lite");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            AnchorVideoResolutionManager.d.a aVar = (AnchorVideoResolutionManager.d.a) ZeusTransformUtils.preCheckCast(it.next(), AnchorVideoResolutionManager.d.a_.class, "com.byted.broadcast.lite");
            boolean a2 = kotlin.jvm.internal.l.a(aVar.f2314b, e);
            String str = aVar.f2313a;
            kotlin.jvm.internal.l.AnchorVideoResolutionManager(str, "it.text");
            collection.add(new com.bytedance.android.livesdk.chatroom.ui.d(str, a2 ? "selected" : "unselected"));
        }
        new com.bytedance.android.livesdk.chatroom.ui.e(context2, (List) ZeusTransformUtils.preCheckCast(collection, List.class, "com.byted.broadcast.lite"), (Function1) ZeusTransformUtils.preCheckCast(new a(room), Function1.class, "com.byted.broadcast.lite")).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void AnchorVideoResolutionManager(String str, Room room) {
        Object obj;
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(f2341c, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (kotlin.jvm.internal.l.a(((AnchorVideoResolutionManager.d.a) ZeusTransformUtils.preCheckCast(obj, AnchorVideoResolutionManager.d.a_.class, "com.byted.broadcast.lite")).f2313a, str)) {
                    break;
                }
            }
        }
        AnchorVideoResolutionManager.d.a aVar = (AnchorVideoResolutionManager.d.a) ZeusTransformUtils.preCheckCast(obj, AnchorVideoResolutionManager.d.a_.class, "com.byted.broadcast.lite");
        if (aVar == null || kotlin.jvm.internal.l.a(aVar.f2314b, e)) {
            return;
        }
        AnchorVideoResolutionManager anchorVideoResolutionManager = f2340b;
        String str2 = aVar.f2314b;
        kotlin.jvm.internal.l.AnchorVideoResolutionManager(str2, "key");
        anchorVideoResolutionManager.a(str2);
        a("anchor_change", room);
    }

    public final int a() {
        String str = e;
        int hashCode = str.hashCode();
        if (hashCode != 3324) {
            if (hashCode != 3448) {
                if (hashCode != 3665) {
                    if (hashCode == 115761) {
                        if (str.equals("uhd")) {
                            return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_uhd, "drawable", "ttlive_icon_toolbar_resolution_uhd");
                        }
                    } else if (hashCode == 3005871 && str.equals("auto")) {
                        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_auto, "drawable", "ttlive_icon_toolbar_resolution_auto");
                    }
                } else if (str.equals("sd")) {
                    return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_sd, "drawable", "ttlive_icon_toolbar_resolution_sd");
                }
            } else if (str.equals("ld")) {
                return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_ld, "drawable", "ttlive_icon_toolbar_resolution_ld");
            }
        } else if (str.equals("hd")) {
            return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_hd, "drawable", "ttlive_icon_toolbar_resolution_hd");
        }
        return ZeusTransformUtils.mapRes(R.drawable.ttlive_icon_toolbar_resolution_sd, "drawable", "ttlive_icon_toolbar_resolution_sd");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, Room room, String str2) {
        com.bytedance.android.livesdk.user.f user;
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        kotlin.n[] nVarArr = new kotlin.n[5];
        nVarArr[0] = t.a("live_type", ar.a.a(f));
        com.bytedance.android.live.user.AnchorVideoResolutionManager bVar = (com.bytedance.android.live.user.AnchorVideoResolutionManager) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.AnchorVideoResolutionManager.class), com.bytedance.android.live.user.AnchorVideoResolutionManager.class, "com.byted.broadcast.lite");
        nVarArr[1] = t.a("anchor_id", (bVar == null || (user = bVar.user()) == null) ? null : user.AnchorVideoResolutionManager());
        nVarArr[2] = t.a("event_page", room != null ? "live_take_detail" : "live_take_page");
        nVarArr[3] = t.a("show_type", "icon");
        nVarArr[4] = t.a("definition", str2);
        a2.a(str, ak.a(nVarArr), new Object[]{Room.class});
    }

    @JvmStatic
    public static final void a(String str, Room room) {
        StreamUrl streamUrl;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.PushData pushData;
        Map map;
        LiveCoreSDKData.ResolutionParams resolutionParams;
        StreamUrlExtra extra;
        kotlin.jvm.internal.l.d(str, "reason");
        if (room == null || (streamUrl = room.getStreamUrl()) == null || (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) == null || (pushData = liveCoreSDKData.pushData) == null || (map = pushData.resolutionParams) == null || (resolutionParams = (LiveCoreSDKData.ResolutionParams) ZeusTransformUtils.preCheckCast(map.get(e), LiveCoreSDKData.ResolutionParams.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        com.bytedance.android.livesdk.log.h a2 = com.bytedance.android.livesdk.log.h.a();
        kotlin.n[] nVarArr = new kotlin.n[7];
        nVarArr[0] = t.a("definition", f2339a.getValue());
        nVarArr[1] = t.a("definition_reason", str);
        StringBuilder sb = new StringBuilder();
        sb.append(resolutionParams.width);
        sb.append('*');
        sb.append(resolutionParams.height);
        nVarArr[2] = t.a("resolution", sb.toString());
        StreamUrl streamUrl2 = room.getStreamUrl();
        nVarArr[3] = t.a("encoding_format", (streamUrl2 == null || (extra = streamUrl2.getExtra()) == null || !extra.isEnableH265()) ? "264" : "265");
        nVarArr[4] = t.a("live_type", ar.a.a(room.getStreamType()));
        nVarArr[5] = t.a("is_anchor", "1");
        nVarArr[6] = t.a("anchor_id", room.getOwnerUserId());
        a2.a("performance_definition_monitor", ak.a(nVarArr), new Object[]{Room.class});
    }
}
