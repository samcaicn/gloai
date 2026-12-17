package com.bytedance.android.livesdk.provider.task;

import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.au;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.al;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveToBTaskConfig;
import com.bytedance.android.livesdk.ITobTaskMgrProxy;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.TobGoldBoxHelper;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData;
import com.bytedance.android.livesdkapi.model.SubscriberJsEvent;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.n;
import kotlin.t;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: LiveTobTaskManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u0006J\u0010\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u000f\u0010\u001f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010 J\r\u0010!\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010 J\u0006\u0010\"\u001a\u00020\u0007J\b\u0010#\u001a\u00020\u0007H\u0003J\u001a\u0010$\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0007H\u0002J\u0012\u0010&\u001a\u0004\u0018\u00010'2\b\b\u0002\u0010(\u001a\u00020\fJ\u0010\u0010)\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0006\u0010*\u001a\u00020\fJ\u000e\u0010+\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u0006J\u0006\u0010,\u001a\u00020\fJ\u0010\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0007J \u00100\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\b\u00102\u001a\u0004\u0018\u000103J\b\u00104\u001a\u00020.H\u0002J\b\u00105\u001a\u00020.H\u0002J\u0010\u00106\u001a\u00020.2\b\u00102\u001a\u0004\u0018\u00010\u0007J\u0010\u00107\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u000109J\u0010\u0010:\u001a\u00020.2\b\u0010%\u001a\u0004\u0018\u00010\u0007J\u0010\u0010;\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002J\u0010\u0010<\u001a\u00020.2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016R \u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006>"}, d2 = {"Lcom/bytedance/android/livesdk/provider/task/LiveTobTaskManager;", "Lcom/bytedance/android/livesdk/ITobTaskMgrProxy;", "()V", "LIVE_TASK_DIALOG_DATE_CONFIG", "Lcom/bytedance/android/livesdk/sharedpref/PluginProperty;", "Lkotlin/Pair;", "", "", "countDownFinish", "", "Ljava/lang/Long;", "hasCart", "", "isNew", "lastSubmitEventTime", "localExtra", "originCountDownTime", "getOriginCountDownTime", "()J", "setOriginCountDownTime", "(J)V", "taskKey", "taskList", "", "Lcom/bytedance/android/livesdk/provider/task/TobTask;", "today", "getToday", "()I", "checkNeedCloseDialog", "checkNeedShow", "type", "getAuthGoldCoinCount", "()Ljava/lang/Long;", "getCountDownFinish", "getLocalExtra", "getNowDate", "getTaskExtra", Api.KEY_ENCRYPT_RESP_KEY, "getTaskListResult", "Lcom/bytedance/android/livesdk/provider/task/JsbResult;", "updateNew", "getTaskNameBySettings", "hasTask", "hasTaskOf", "hasTaskToShow", "init", "", "data", "onReward", "status", "extra", "Lorg/json/JSONObject;", "registerOrderSubmit", "reset", "setLocalExtra", "setRoom", "room", "Lcom/bytedance/android/livesdkapi/depend/model/live/Room;", "setTaskKey", "updateCloseShow", "updateTask", "Companion", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.provider.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class LiveTobTaskManager implements e {
    public static final a a = new a(null);
    private static LiveTobTaskManager k;
    private List<TobTask> b;
    private long c;
    private String d;
    private String e;
    private boolean f;
    private Long g;
    private com.bytedance.android.livesdk.ao.c<n<Integer, String>> h;
    private volatile long i;
    private boolean j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveTobTaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", Api.KEY_V1, "Lcom/bytedance/android/livesdkapi/model/SubscriberJsEvent;", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c<T> implements Consumer<SubscriberJsEvent> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((SubscriberJsEvent) ZeusTransformUtils.preCheckCast(obj, SubscriberJsEvent.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(SubscriberJsEvent subscriberJsEvent) {
            l.d(subscriberJsEvent, Api.KEY_V1);
            boolean z = System.currentTimeMillis() - LiveTobTaskManager.this.i > ((long) 2000);
            LiveTobTaskManager.this.i = System.currentTimeMillis();
            if (z) {
                LiveTobTaskManager.this.a(10003);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveTobTaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "throwable", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.a.b$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class d<T> implements Consumer<Throwable> {
        public static final d a = new d();

        d() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(Throwable th) {
            l.d(th, "throwable");
            th.printStackTrace();
        }
    }

    /* compiled from: LiveTobTaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00068FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/provider/task/LiveTobTaskManager$Companion;", "", "()V", "TAG", "", "instance", "Lcom/bytedance/android/livesdk/provider/task/LiveTobTaskManager;", "getInstance", "()Lcom/bytedance/android/livesdk/provider/task/LiveTobTaskManager;", "setInstance", "(Lcom/bytedance/android/livesdk/provider/task/LiveTobTaskManager;)V", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final LiveTobTaskManager a() {
            if (LiveTobTaskManager.k == null) {
                LiveTobTaskManager.k = new LiveTobTaskManager(null);
            }
            return LiveTobTaskManager.k;
        }
    }

    private LiveTobTaskManager() {
        this.d = "";
        this.e = "";
        this.f = true;
        this.h = new com.bytedance.android.livesdk.ao.c<>("tob_pangle_task_close_dialog_config", new n(0, ""));
    }

    public /* synthetic */ LiveTobTaskManager(g gVar) {
        this();
    }

    public final void a(long j) {
        this.c = j;
    }

    private final void h() {
        this.b = (List) ZeusTransformUtils.preCheckCast((Object) null, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.g = (Long) ZeusTransformUtils.preCheckCast((Object) null, Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = true;
    }

    public final boolean b() {
        List<TobTask> list = this.b;
        return list != null && (list == null || list.size() != 0);
    }

    public final boolean c() {
        JsbResult a2;
        if (!b() || (a2 = a(false)) == null) {
            return false;
        }
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2.a(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return !(collection == null || collection.isEmpty());
    }

    /* renamed from: d, reason: from getter */
    public final Long getG() {
        return this.g;
    }

    public final boolean b(int i) {
        List<TobTask> list = this.b;
        Object obj = null;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((TobTask) ZeusTransformUtils.preCheckCast(next, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == i) {
                    obj = next;
                    break;
                }
            }
            obj = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return obj != null;
    }

    public final void a(String str) {
        Object obj;
        com.bytedance.android.live.room.IEnterConfigManager enterConfigManager;
        c.a a2;
        String str2;
        Long d2;
        Object obj2;
        String valueOf;
        String str3;
        Long d3;
        String str4;
        Long d4;
        HashMap<String, String> a3;
        String str5;
        HashMap<String, String> a4;
        String str6;
        Long d5;
        q.a.a((e) ZeusTransformUtils.preCheckCast(this, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        h();
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        try {
            List list = (List) ZeusTransformUtils.preCheckCast(new Gson().fromJson(str, new b().getType()), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (Object obj3 : iterable) {
                    if (((TobTask) ZeusTransformUtils.preCheckCast(obj3, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() > 0) {
                        collection.add(obj3);
                    }
                }
                this.b = (List) ZeusTransformUtils.preCheckCast(new ArrayList((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            List<TobTask> list2 = this.b;
            if (list2 != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (it.hasNext()) {
                    ((TobTask) ZeusTransformUtils.preCheckCast(it.next(), TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(this.d);
                }
            }
            List<TobTask> list3 = this.b;
            Object obj4 = null;
            if (list3 != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj2 = it2.next();
                        if (((TobTask) ZeusTransformUtils.preCheckCast(obj2, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10001) {
                            break;
                        }
                    } else {
                        obj2 = null;
                        break;
                    }
                }
                TobTask tobTask = (TobTask) ZeusTransformUtils.preCheckCast(obj2, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (tobTask != null) {
                    HashMap<String, String> a5 = tobTask.a();
                    long j = 1000;
                    if (((a5 == null || (str6 = (String) ZeusTransformUtils.preCheckCast(a5.get("count_down"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d5 = kotlin.e.n.d(str6)) == null) ? -1L : d5.longValue()) >= j && (a4 = tobTask.a()) != null) {
                        HashMap<String, String> a6 = tobTask.a();
                        if (a6 == null) {
                            l.a();
                        }
                        String str7 = a6.get("count_down");
                        if (str7 == null) {
                            l.a();
                        }
                        l.b(str7, "it.extra!![\"count_down\"]!!");
                    }
                    HashMap<String, String> a7 = tobTask.a();
                    if (((a7 == null || (str5 = (String) ZeusTransformUtils.preCheckCast(a7.get("count_down"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) ? null : kotlin.e.n.d(str5)) == null && (a3 = tobTask.a()) != null) {
                    }
                    HashMap<String, String> a8 = tobTask.a();
                    if (((a8 == null || (str4 = (String) ZeusTransformUtils.preCheckCast(a8.get("count_down"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d4 = kotlin.e.n.d(str4)) == null) ? 0L : d4.longValue()) <= 0) {
                        tobTask.a(1);
                    }
                    HashMap<String, String> a9 = tobTask.a();
                    this.g = (a9 == null || (str3 = (String) ZeusTransformUtils.preCheckCast(a9.get("count_down"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d3 = kotlin.e.n.d(str3)) == null) ? null : Long.valueOf((((Number) ZeusTransformUtils.preCheckCast(d3, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() * j) + System.currentTimeMillis());
                    HashMap<String, String> a10 = tobTask.a();
                    if (a10 != null) {
                        Long l = this.g;
                        if (l == null || (valueOf = String.valueOf(l.longValue())) == null) {
                            valueOf = String.valueOf(System.currentTimeMillis());
                        }
                    }
                }
            }
            List<TobTask> list4 = this.b;
            if (list4 != null) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (true) {
                    if (it3.hasNext()) {
                        obj = it3.next();
                        if (((TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10002) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                TobTask tobTask2 = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (tobTask2 != null) {
                    if (((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().d()) {
                        List<TobTask> list5 = this.b;
                        if (list5 != null) {
                            list5.remove(tobTask2);
                        }
                    } else {
                        HashMap<String, String> a11 = tobTask2.a();
                        if (((a11 == null || (str2 = (String) ZeusTransformUtils.preCheckCast(a11.get("amount"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || (d2 = kotlin.e.n.d(str2)) == null) ? 0L : d2.longValue()) <= 0 && tobTask2.getC() != 1) {
                            m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                            Long valueOf2 = (mVar == null || (enterConfigManager = mVar.getEnterConfigManager()) == null || (a2 = enterConfigManager.a()) == null) ? null : Long.valueOf(a2.u());
                            if (valueOf2 == null || valueOf2.longValue() <= 0) {
                                List<TobTask> list6 = this.b;
                                if (list6 != null) {
                                    list6.remove(tobTask2);
                                }
                            } else {
                                HashMap<String, String> a12 = tobTask2.a();
                                if (a12 != null) {
                                }
                            }
                        }
                    }
                }
            }
            List<TobTask> list7 = this.b;
            if (list7 != null) {
                Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast(list7, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next = it4.next();
                    if (((TobTask) ZeusTransformUtils.preCheckCast(next, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10003) {
                        obj4 = next;
                        break;
                    }
                }
                if (((TobTask) ZeusTransformUtils.preCheckCast(obj4, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                    k();
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* compiled from: LiveTobTaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/provider/task/LiveTobTaskManager$init$tokenType$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/bytedance/android/livesdk/provider/task/TobTask;", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.provider.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends TypeToken<List<? extends TobTask>> {
        b() {
        }
    }

    public final void b(String str) {
        if (str == null) {
            str = "";
        }
        this.d = str;
    }

    public final void c(String str) {
        if (str == null) {
            str = "";
        }
        this.e = str;
    }

    /* renamed from: e, reason: from getter */
    public final String getE() {
        return this.e;
    }

    private final String a(int i, String str) {
        Object obj;
        HashMap<String, String> a2;
        List<TobTask> list = this.b;
        if (list == null) {
            return null;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == i) {
                break;
            }
        }
        TobTask tobTask = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (tobTask == null || (a2 = tobTask.a()) == null) {
            return null;
        }
        return (String) ZeusTransformUtils.preCheckCast(a2.get(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(int i) {
        Map map;
        Object obj;
        String str;
        String str2;
        Room currentRoom;
        List<TobTask> list = this.b;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                map = null;
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                TobTask tobTask = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (tobTask.getA() == i && tobTask.getC() != 1) {
                    break;
                }
            }
            TobTask tobTask2 = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tobTask2 != null) {
                tobTask2.a(1);
                com.bytedance.android.livesdk.account.a.b bVar = (com.bytedance.android.livesdk.account.a.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.livesdk.account.a.b.class), com.bytedance.android.livesdk.account.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                HashMap<String, String> a2 = tobTask2.a();
                if (a2 != null) {
                    Map map2 = (Map) ZeusTransformUtils.preCheckCast(a2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Map map3 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Iterator it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (tobTask2.getA() != 10001 || ((l.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "finish_time") ^ true) && (l.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "count_down") ^ true))) {
                            map3.put(entry.getKey(), entry.getValue());
                        }
                    }
                    map = map3;
                }
                n[] nVarArr = new n[5];
                nVarArr[0] = t.a("type", String.valueOf(tobTask2.getA()));
                if (bVar == null || (str = bVar.getOpenId()) == null) {
                    str = "";
                }
                nVarArr[1] = t.a("open_uid", str);
                if (map == null || (str2 = com.bytedance.android.livesdk.jsbridge.methods.a.m.a(map)) == null) {
                    str2 = "";
                }
                nVarArr[2] = t.a("extra", str2);
                nVarArr[3] = t.a("task_key", this.d);
                nVarArr[4] = t.a("status", String.valueOf(1));
                Map b2 = ak.b(nVarArr);
                MethodChannelServiceWrapper methodChannelServiceWrapper = (MethodChannelServiceWrapper) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(MethodChannelServiceWrapper.class), MethodChannelServiceWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (methodChannelServiceWrapper != null) {
                    methodChannelServiceWrapper.invokeMethod("onTaskFinish", b2);
                }
                if (i == 10003) {
                    au.c("下单任务已完成");
                    h a3 = h.a();
                    Map<String, String> map4 = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    m mVar = (m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(m.class), m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (mVar != null && (currentRoom = mVar.getCurrentRoom()) != null) {
                        l.b(currentRoom, "room");
                        String idStr = currentRoom.getIdStr();
                        l.b(idStr, "room.idStr");
                        map4.put(IPerformanceManager.Params.room_id, idStr);
                        String ownerUserId = currentRoom.getOwnerUserId();
                        if (ownerUserId == null) {
                            ownerUserId = "";
                        }
                        map4.put("anchor_id", ownerUserId);
                        String requestId = currentRoom.getRequestId();
                        map4.put(ILiveRoomPlayFragment.EXTRA_ENTER_REQUEST_ID, requestId != null ? requestId : "");
                    }
                    map4.put("task_id", String.valueOf(i));
                    map4.put("task_name", c(i));
                    map4.put("task_status", "1");
                    a3.a("tobsdk_livesdk_live_order_mission_status", map4, s.class);
                }
            }
        }
    }

    private final String c(int i) {
        SettingKey settingKey = LiveConfigSettingKeys.LITE_LIVE_TOB_TASK_CENTER_CONFIG;
        l.b(settingKey, "LiveConfigSettingKeys.LI…VE_TOB_TASK_CENTER_CONFIG");
        at atVar = (at) ZeusTransformUtils.preCheckCast(settingKey.getValue(), at.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        String a2 = atVar != null ? atVar.a() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            return "";
        }
        try {
            JSONArray optJSONArray = new JSONObject(a2).optJSONArray("pangle_task_items");
            int length = optJSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                if (optJSONObject != null && optJSONObject.optInt("type", 0) == i) {
                    String optString = optJSONObject.optString("name", "");
                    l.b(optString, "optJSONObject.optString(\"name\", \"\")");
                    return optString;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return "";
    }

    private final int i() {
        return j().hashCode();
    }

    private final String j() {
        String format = new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
        l.b(format, "dateFormat.format(Date(S…tem.currentTimeMillis()))");
        return format;
    }

    private final boolean d(int i) {
        if (((Number) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(this.h.getValue(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != i()) {
            this.h.setValue(new n(Integer.valueOf(i()), ""));
        }
        return !kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(this.h.getValue(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{","}, false, 0, 6, (Object) null).contains(String.valueOf(i));
    }

    private final void e(int i) {
        String str;
        if (((Number) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(this.h.getValue(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() != i()) {
            this.h.setValue(new n(Integer.valueOf(i()), ""));
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(((n) ZeusTransformUtils.preCheckCast(this.h.getValue(), n.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.livesdk.ao.c<n<Integer, String>> cVar = this.h;
        Integer valueOf = Integer.valueOf(i());
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (charSequence == null || charSequence.length() == 0) {
            str = String.valueOf(i);
        } else {
            str = str2 + ',' + i;
        }
        cVar.setValue(new n(valueOf, str));
    }

    public final int f() {
        Object obj;
        Object obj2;
        Object obj3;
        List<TobTask> list = this.b;
        Object obj4 = null;
        if (list != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj3 = null;
                    break;
                }
                obj3 = it.next();
                if (((TobTask) ZeusTransformUtils.preCheckCast(obj3, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10001) {
                    break;
                }
            }
            TobTask tobTask = (TobTask) ZeusTransformUtils.preCheckCast(obj3, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tobTask != null) {
                if (!(tobTask.getC() != 1)) {
                    tobTask = null;
                }
                if (tobTask != null) {
                    return tobTask.getA();
                }
            }
        }
        List<TobTask> list2 = this.b;
        if (list2 != null) {
            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it2.next();
                if (((TobTask) ZeusTransformUtils.preCheckCast(obj2, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10002) {
                    break;
                }
            }
            TobTask tobTask2 = (TobTask) ZeusTransformUtils.preCheckCast(obj2, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tobTask2 != null) {
                if (!(tobTask2.getC() != 1 && d(tobTask2.getA()))) {
                    tobTask2 = null;
                }
                if (tobTask2 != null) {
                    e(tobTask2.getA());
                    return tobTask2.getA();
                }
            }
        }
        List<TobTask> list3 = this.b;
        if (list3 != null) {
            Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(list3, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (((TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() == 10003) {
                    break;
                }
            }
            TobTask tobTask3 = (TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tobTask3 != null) {
                if (!(tobTask3.getC() != 1 && d(tobTask3.getA()) && al.a().a(ToolbarButton.COMMERCE))) {
                    tobTask3 = null;
                }
                if (tobTask3 != null) {
                    SettingKey settingKey = LiveConfigSettingKeys.LIVE_TOB_SKIP_TASK_SHOW_COUNT;
                    l.b(settingKey, "LiveConfigSettingKeys.LI…_TOB_SKIP_TASK_SHOW_COUNT");
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
                        e(tobTask3.getA());
                    }
                    return tobTask3.getA();
                }
            }
        }
        List<TobTask> list4 = this.b;
        if (list4 == null) {
            return -1;
        }
        Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list4, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (Object obj5 : iterable) {
            TobTask tobTask4 = (TobTask) ZeusTransformUtils.preCheckCast(obj5, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(tobTask4.getA() == 10001 || tobTask4.getA() == 10002 || tobTask4.getA() == 10003)) {
                collection.add(obj5);
            }
        }
        Iterator it4 = ((Iterable) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            if (!it4.hasNext()) {
                break;
            }
            Object next = it4.next();
            TobTask tobTask5 = (TobTask) ZeusTransformUtils.preCheckCast(next, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (tobTask5.getA() != 1 && d(tobTask5.getA())) {
                obj4 = next;
                break;
            }
        }
        TobTask tobTask6 = (TobTask) ZeusTransformUtils.preCheckCast(obj4, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (tobTask6 == null) {
            return -1;
        }
        e(tobTask6.getA());
        return tobTask6.getA();
    }

    private final void k() {
        Observable registerJsEventSubscriber;
        Observable observeOn;
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iBrowserService == null || (registerJsEventSubscriber = iBrowserService.registerJsEventSubscriber("orderSubmitCompleted")) == null || (observeOn = registerJsEventSubscriber.observeOn(AndroidSchedulers.mainThread())) == null) {
            return;
        }
        observeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Consumer) ZeusTransformUtils.preCheckCast(d.a, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final JsbResult a(boolean z) {
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.b, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<TobTask> list = null;
        if (collection == null || collection.isEmpty()) {
            return null;
        }
        List<TobTask> list2 = this.b;
        if (!this.j) {
            if (list2 != null) {
                Iterable iterable = (Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Collection collection2 = (Collection) ZeusTransformUtils.preCheckCast(new ArrayList(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                for (Object obj : iterable) {
                    if (((TobTask) ZeusTransformUtils.preCheckCast(obj, TobTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getA() != 10003) {
                        collection2.add(obj);
                    }
                }
                list = kotlin.collections.s.d((Collection) ZeusTransformUtils.preCheckCast((List) ZeusTransformUtils.preCheckCast(collection2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            list2 = list;
        }
        boolean z2 = this.f;
        if (z2 && z) {
            this.f = false;
        }
        if (list2 == null) {
            l.a();
        }
        return new JsbResult(list2, z2);
    }

    public final void a(int i, int i2, JSONObject jSONObject) {
        if (i != 10001) {
            return;
        }
        a(i);
    }

    public Long a() {
        String a2 = a(10002, "amount");
        if (a2 != null) {
            return kotlin.e.n.d(a2);
        }
        return null;
    }

    public final void a(Room room) {
        List<ToolbarComponentData> list;
        if (room == null) {
            this.j = false;
            return;
        }
        LiveToolbarData liveToolbarData = room.toolbarData;
        Object obj = null;
        if (liveToolbarData != null && (list = liveToolbarData.toolbarDataList) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ToolbarComponentData) ZeusTransformUtils.preCheckCast(next, ToolbarComponentData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).id == 1) {
                    obj = next;
                    break;
                }
            }
            obj = (ToolbarComponentData) ZeusTransformUtils.preCheckCast(obj, ToolbarComponentData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        this.j = obj != null;
    }
}
