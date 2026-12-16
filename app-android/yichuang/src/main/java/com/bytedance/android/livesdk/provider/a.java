package com.bytedance.android.livesdk.provider;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.android.live.base.api.IEventListenerWrapper;
import com.bytedance.android.live.base.api.callback.CallbackWrapper;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.message.model.ep;
import com.bytedance.android.livesdk.utils.LiveActivityHelper;
import com.bytedance.android.livesdkapi.service.IEventFilterService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: EventProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements IEventFilterService {
    private static final a d = new a();
    private final CopyOnWriteArrayList<IEventListenerWrapper> a = new CopyOnWriteArrayList<>();
    private final IEventListenerWrapper b = new IEventListenerWrapper() { // from class: com.bytedance.android.livesdk.provider.-$$Lambda$a$mQ0gCnN-eTymCKn3u5uDepcRmtQ
        public final void onEvent(IEventListenerWrapper.EventWrapper eventWrapper) {
            a.this.e(eventWrapper);
        }
    };
    private final Handler c = new Handler(Looper.getMainLooper());
    private final SparseArray<Set<CallbackWrapper<Object>>> e = new SparseArray<>();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(IEventListenerWrapper.EventWrapper eventWrapper) {
        Iterator<IEventListenerWrapper> it = this.a.iterator();
        while (it.hasNext()) {
            IEventListenerWrapper iEventListenerWrapper = (IEventListenerWrapper) ZeusTransformUtils.preCheckCast(it.next(), IEventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (iEventListenerWrapper != null) {
                iEventListenerWrapper.onEvent(eventWrapper);
            }
        }
    }

    private a() {
        e.a(IEventFilterService.class, this);
    }

    public static a a() {
        return d;
    }

    @Deprecated
    public void a(IEventListenerWrapper iEventListenerWrapper) {
        b((IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public void b(IEventListenerWrapper iEventListenerWrapper) {
        IEventListenerWrapper iEventListenerWrapper2 = (IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.a.contains(iEventListenerWrapper2)) {
            return;
        }
        this.a.add(iEventListenerWrapper2);
    }

    public void c(IEventListenerWrapper iEventListenerWrapper) {
        this.a.remove((IEventListenerWrapper) ZeusTransformUtils.wrapperContextForParams(iEventListenerWrapper, IEventListenerWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void a(final IEventListenerWrapper.EventWrapper eventWrapper) {
        if (eventWrapper == null) {
            return;
        }
        if (!c(eventWrapper) || ((Boolean) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.LIVE_ENABLE_ALL_EVENT_FILTER.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            b(eventWrapper);
            this.c.post(new Runnable() { // from class: com.bytedance.android.livesdk.provider.-$$Lambda$a$v6jwmAGnERjPZO5sZ_t-82yAdCs
                @Override // java.lang.Runnable
                public final void run() {
                    a.this.d(eventWrapper);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(IEventListenerWrapper.EventWrapper eventWrapper) {
        if (this.b == null || this.a.isEmpty()) {
            return;
        }
        this.b.onEvent(eventWrapper);
    }

    private void b(IEventListenerWrapper.EventWrapper eventWrapper) {
        if (eventWrapper == null) {
            return;
        }
        String a = LiveActivityHelper.a.a();
        if (TextUtils.isEmpty(a)) {
            return;
        }
        eventWrapper.getExtra().put("enter_from_tob", a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x006a. Please report as an issue. */
    private IEventListenerWrapper.EventWrapper b(String str, Map<String, String> map) {
        IEventListenerWrapper.EventWrapper eventWrapper;
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1914751671:
                if (str.equals("preview_layout_duration_v2")) {
                    c = 0;
                    break;
                }
                break;
            case 537638254:
                if (str.equals("tobsdk_livesdk_follow")) {
                    c = 1;
                    break;
                }
                break;
            case 706566890:
                if (str.equals("tobsdk_livesdk_order_submit_success")) {
                    c = 2;
                    break;
                }
                break;
            case 741777194:
                if (str.equals("tobsdk_livesdk_live_duration")) {
                    c = 3;
                    break;
                }
                break;
            case 966304632:
                if (str.equals("tobsdk_livesdk_page_view")) {
                    c = 4;
                    break;
                }
                break;
            case 1091246026:
                if (str.equals("tobsdk_livesdk_live_play")) {
                    c = 5;
                    break;
                }
                break;
            case 1680918194:
                if (str.equals("tobsdk_livesdk_audience_live_message")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                eventWrapper = new IEventListenerWrapper.EventWrapper(8, System.currentTimeMillis());
                if (map2 != null) {
                    if (map2.get(Api.KEY_DURATION) != null) {
                        eventWrapper.getExtra().put(Api.KEY_DURATION, map2.get(Api.KEY_DURATION));
                    }
                    if (map2.get("anchor_id") != null) {
                        eventWrapper.getExtra().put("sec_room_id", map2.get("anchor_id"));
                    }
                    if (map2.get("enter_from_tob") != null) {
                        eventWrapper.getExtra().put("enter_from_tob", map2.get("enter_from_tob"));
                    }
                }
                return eventWrapper;
            case 1:
                return new IEventListenerWrapper.EventWrapper(3, System.currentTimeMillis());
            case 2:
                return new IEventListenerWrapper.EventWrapper(5, System.currentTimeMillis());
            case 3:
                eventWrapper = new IEventListenerWrapper.EventWrapper(2, System.currentTimeMillis());
                if (map2 != null && map2.get(Api.KEY_DURATION) != null) {
                    eventWrapper.getExtra().put(Api.KEY_DURATION, map2.get(Api.KEY_DURATION));
                }
                return eventWrapper;
            case 4:
                if (map2 != null && "payment_success_page".equals(map2.get("page_name"))) {
                    return new IEventListenerWrapper.EventWrapper(6, System.currentTimeMillis());
                }
                return null;
            case 5:
                return new IEventListenerWrapper.EventWrapper(1, System.currentTimeMillis());
            case 6:
                return new IEventListenerWrapper.EventWrapper(4, System.currentTimeMillis());
            default:
                return null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IEventFilterService
    public void handle(String str, Map<String, String> map) {
        a(str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
    }

    public void a(String str, Map<String, String> map) {
        a(str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    public void a(ep epVar) {
        if (epVar != null && epVar.a() == 1) {
            IEventListenerWrapper.EventWrapper eventWrapper = new IEventListenerWrapper.EventWrapper(7, epVar.b());
            eventWrapper.getExtra().put("open_room_id", epVar.c());
            a(eventWrapper);
        }
    }

    private void a(String str, Map<String, String> map, boolean z) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.b == null || this.a.isEmpty()) {
            return;
        }
        if (!str.startsWith("tobsdk_") && z) {
            str = "tobsdk_" + str;
        }
        a(b(str, map2));
    }

    private boolean c(IEventListenerWrapper.EventWrapper eventWrapper) {
        return (eventWrapper.getType() == 1 || eventWrapper.getType() == 2) ? false : true;
    }

    public void a(int i, CallbackWrapper<Object> callbackWrapper, boolean z) {
        CallbackWrapper<Object> callbackWrapper2 = (CallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callbackWrapper, CallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (callbackWrapper2 == null) {
            return;
        }
        Set<CallbackWrapper<Object>> set = (Set) ZeusTransformUtils.preCheckCast(this.e.get(i), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (z) {
            if (set == null || set.isEmpty()) {
                return;
            }
            set.remove(callbackWrapper2);
            return;
        }
        if (set == null) {
            set = new CopyOnWriteArraySet<>();
            this.e.put(i, set);
        }
        set.add(callbackWrapper2);
    }

    public void a(int i, Object obj) {
        Set set = (Set) ZeusTransformUtils.preCheckCast(this.e.get(i), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (set == null || set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((CallbackWrapper) ZeusTransformUtils.preCheckCast(it.next(), CallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).invoke(obj);
        }
    }
}
