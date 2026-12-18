package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.message.model.DailyRankMessage;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* compiled from: ToolbarMoreSecondRedDotManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000e\u001a\u00020\fH\u0002J0\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u001a\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006H\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fJ&\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0015\u001a\u00020\tH\u0002J\b\u0010\u0016\u001a\u00020\tH\u0002J\u0012\u0010\u0017\u001a\u00020\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0005H\u0002J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\fJ\b\u0010\u0019\u001a\u00020\tH\u0002R\"\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager;", "", "()V", "mAllSecondRedDotConfigList", "Ljava/util/ArrayList;", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager$RedDotSetting;", "Lkotlin/collections/ArrayList;", "mUsedRedDotConfigList", "checkMoreButtonRedDot", "", "keyList", "", "", "getRedDotSettingByKey", "key", "list", "hasRedDot", "", "hideRedDot", "initRedDotSetting", "config", "intRedDotSettingList", "saveRedDotSetting", "showRedDot", "setting", "updateMoreBarRedDot", "Companion", "RedDotSetting", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
/* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.an, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class ToolbarMoreSecondRedDotManager {
    public static final a a = new a(null);
    private static final kotlin.g d = kotlin.h.a(kotlin.k.a, (Function0) ZeusTransformUtils.preCheckCast(b.a, Function0.class, "com.byted.broadcast.lite"));
    private ArrayList<c> b;
    private ArrayList<c> c;

    private ToolbarMoreSecondRedDotManager() {
        c();
    }

    public /* synthetic */ ToolbarMoreSecondRedDotManager(kotlin.jvm.internal.g gVar) {
        this();
    }

    /* compiled from: ToolbarMoreSecondRedDotManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager$Companion;", "", "()V", "TAG", "", "instance", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager;", "getInstance", "()Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager;", "instance$delegate", "Lkotlin/Lazy;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.an$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a {
        public final ToolbarMoreSecondRedDotManager a() {
            kotlin.g gVar = ToolbarMoreSecondRedDotManager.d;
            a aVar = ToolbarMoreSecondRedDotManager.a;
            return (ToolbarMoreSecondRedDotManager) ZeusTransformUtils.preCheckCast(gVar.a(), ToolbarMoreSecondRedDotManager.class, "com.byted.broadcast.lite");
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    /* compiled from: ToolbarMoreSecondRedDotManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager;", "invoke"}, k = 3, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.an$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<ToolbarMoreSecondRedDotManager> {
        public static final b a = new b();

        b() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ToolbarMoreSecondRedDotManager invoke() {
            return new ToolbarMoreSecondRedDotManager(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ToolbarMoreSecondRedDotManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager$RedDotSetting;", "", "()V", "mKey", "", "getMKey", "()Ljava/lang/String;", "setMKey", "(Ljava/lang/String;)V", "mLocalShowedVersion", "", "getMLocalShowedVersion", "()I", "setMLocalShowedVersion", "(I)V", "mOnlineShowVersion", "getMOnlineShowVersion", "setMOnlineShowVersion", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.an$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class c {

        @SerializedName("key")
        private String a;

        @SerializedName("version")
        private int b;

        @SerializedName("local_version")
        private int c;

        /* renamed from: a, reason: from getter */
        public final String getA() {
            return this.a;
        }

        /* renamed from: b, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final void a(int i) {
            this.c = i;
        }

        /* renamed from: c, reason: from getter */
        public final int getC() {
            return this.c;
        }
    }

    private final void c() {
        SettingKey<String> settingKey = LiveSettingKeys.LIVE_GROUP_TOOLBAR_ADMIN_SECOND_REDDOT;
        kotlin.jvm.internal.l.b(settingKey, "LiveSettingKeys.LIVE_GRO…OLBAR_ADMIN_SECOND_REDDOT");
        String str = (String) ZeusTransformUtils.preCheckCast(settingKey.getValue(), String.class, "com.byted.broadcast.lite");
        if (str == null) {
            str = null;
        }
        com.bytedance.android.live.core.b_.a.e("ToolbarMoreSecondRedDotManager", "intSecondRedDotSettingList onlineRedDotStr: " + str);
        ArrayList<c> c2 = c(str);
        if (c2 != null) {
            com.bytedance.android.livesdk.ao.c<String> cVar = com.bytedance.android.livesdk.ao.b.cC;
            kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…COND_REDDOT_LOCAL_SETTING");
            String str2 = (String) ZeusTransformUtils.preCheckCast(cVar.getValue(), String.class, "com.byted.broadcast.lite");
            if (str2 == null) {
                str2 = null;
            }
            com.bytedance.android.live.core.b_.a.e("ToolbarMoreSecondRedDotManager", "intSecondRedDotSettingList localRedDotStr: " + str2);
            ArrayList<c> c3 = c(str2);
            if (c3 != null) {
                Iterator<c> it = c2.iterator();
                while (it.hasNext()) {
                    c cVar2 = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
                    c a2 = a(cVar2.getA(), c3);
                    if (a2 != null) {
                        cVar2.a(a2.getC());
                        c3.remove(a2);
                    }
                }
            }
            this.b = c2;
            this.c = new ArrayList<>();
        }
    }

    /* compiled from: ToolbarMoreSecondRedDotManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u0001¨\u0006\u0004"}, d2 = {"com/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager$initRedDotSetting$1$1", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/ToolbarMoreSecondRedDotManager$RedDotSetting;", "livesdk_release"}, k = 1, mv = {1, 1, DailyRankMessage.TYPE_LOCATION_V2})
    /* renamed from: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.an$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class d extends TypeToken<List<? extends c>> {
        d() {
        }
    }

    private final ArrayList<c> c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (ArrayList) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.al.h.k().a().fromJson(str, new d().getType()), ArrayList.class, "com.byted.broadcast.lite");
        } catch (Exception e) {
            e.printStackTrace();
            com.bytedance.android.live.core.b_.a.b("ToolbarMoreSecondRedDotManager", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            return null;
        }
    }

    public final void a(List<String> list) {
        ArrayList<c> arrayList;
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        Collection collection = (Collection) ZeusTransformUtils.preCheckCast(this.b, Collection.class, "com.byted.broadcast.lite");
        if (collection == null || collection.isEmpty()) {
            return;
        }
        ArrayList<c> arrayList2 = this.c;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (list2 != null) {
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                c a2 = a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), this.b);
                if (a2 != null && a(a2) && (arrayList = this.c) != null) {
                    arrayList.add(a2);
                }
            }
            if (a()) {
                com.bytedance.android.live.core.b_.a.e("ToolbarMoreSecondRedDotManager", "intSecondRedDotSettingList sendCommand true: ");
                al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(true), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
            }
        }
    }

    public final boolean a(String str) {
        kotlin.jvm.internal.l.d(str, "key");
        com.bytedance.android.live.core.b_.a.e("ToolbarMoreSecondRedDotManager", "showRedDot key: " + str);
        return a(d(str));
    }

    private final boolean a(c cVar) {
        return cVar != null && cVar.getC() < cVar.getB();
    }

    public final void b(String str) {
        kotlin.jvm.internal.l.d(str, "key");
        c d2 = d(str);
        if (d2 != null) {
            d2.a(d2.getB());
            e();
            d();
        }
    }

    private final void d() {
        if (a()) {
            return;
        }
        al.a().a(ToolbarButton.MORE, (com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.j(false), com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.a.class, "com.byted.broadcast.lite"));
    }

    private final c d(String str) {
        return a(str, this.c);
    }

    private final c a(String str, ArrayList<c> arrayList) {
        if (str != null && arrayList != null) {
            Iterator<c> it = arrayList.iterator();
            while (it.hasNext()) {
                c cVar = (c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite");
                if (kotlin.e.n.a(cVar.getA(), str, false, 2, (Object) null)) {
                    return cVar;
                }
            }
        }
        return null;
    }

    public final boolean a() {
        ArrayList<c> arrayList = this.c;
        if (arrayList == null) {
            return false;
        }
        if (arrayList == null) {
            kotlin.jvm.internal.l.a();
        }
        Iterator<c> it = arrayList.iterator();
        if (it.hasNext()) {
            return a((c) ZeusTransformUtils.preCheckCast(it.next(), c.class, "com.byted.broadcast.lite"));
        }
        return false;
    }

    private final void e() {
        if (this.b != null) {
            try {
                String json = GsonHelper.get().toJson(this.b);
                com.bytedance.android.live.core.b_.a.e("ToolbarMoreSecondRedDotManager", "saveRedDotSetting fullInfo: " + json);
                com.bytedance.android.livesdk.ao.c<String> cVar = com.bytedance.android.livesdk.ao.b.cC;
                kotlin.jvm.internal.l.b(cVar, "LivePluginProperties.LIV…COND_REDDOT_LOCAL_SETTING");
                cVar.setValue(json);
            } catch (Exception e) {
                com.bytedance.android.live.core.b_.a.b("ToolbarMoreSecondRedDotManager", (Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, "com.byted.broadcast.lite"));
            }
        }
    }
}
