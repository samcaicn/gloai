package com.bytedance.android.logsdk.format;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.logsdk.collect.LogCollector;
import com.bytedance.android.logsdk.report.api.LogPriority;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: Spm.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001J\u001a\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0003J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003J\u001a\u0010\u0006\u001a\u00020\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0003J\u0006\u0010\u001e\u001a\u00020\u0000J\u0006\u0010\u001f\u001a\u00020\u0000J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0003J\u0006\u0010 \u001a\u00020\u0000J\u0006\u0010!\u001a\u00020\u0003J\u0006\u0010\"\u001a\u00020\u0003J\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0003J\b\u0010#\u001a\u00020\u001bH\u0002J\u0006\u0010\f\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\nJ\u0018\u0010\f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u0003J\u0006\u0010$\u001a\u00020\u0000J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0003J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u0003J\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0003J\u0006\u0010(\u001a\u00020\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0004R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/bytedance/android/logsdk/format/Spm;", "", "spm", "", "(Ljava/lang/String;)V", "alias", "args", "", "fromSpm", "priority", "", "reason", "result", "getSpm", "()Ljava/lang/String;", "setSpm", "timestamp", "", "type", "addArg", Api.KEY_ENCRYPT_RESP_KEY, "value", "addArgs", "aliasAppend", "msg", "anchorId", "apply", "", "tagSuffix", "businessId", "d", "e", "i", AppConstants.API_HOST_LOG_PREFIX, "logAndRecycle", "recycle", "resultSuccess", "roleType", "roomId", "userId", "w", "Companion", "logsdk_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class Spm {
    private static final String ANCHOR_ID = "anchor_id";
    private static final String BUSINESS_ID = "business_id";
    public static final int ROLE_RESULT_SUCCESS = 0;
    public static final int ROLE_RESULT_UNKNOWN_FAILED = -1;
    private static final String ROLE_TYPE = "role_type";
    private static final String ROLE_TYPE_ANCHOR = "1";
    private static final String ROLE_TYPE_AUDIENCE = "0";
    private static final String ROOM_ID = "room_id";
    private static final String USER_ID = "user_id";
    private String alias;
    private Map<String, Object> args;
    private String fromSpm;
    private int priority;
    private String reason;
    private int result;
    private String spm;
    private long timestamp;
    private int type;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int LENGTH = LENGTH;
    private static final int LENGTH = LENGTH;
    private static ConcurrentLinkedQueue<SoftReference<Spm>> mSpmPools = new ConcurrentLinkedQueue<>();

    @JvmStatic
    public static final Spm obtain() {
        return INSTANCE.a();
    }

    @JvmStatic
    public static final Spm obtain(String str) {
        return INSTANCE.a(str);
    }

    @JvmStatic
    public static final Spm obtain(String str, int i) {
        return INSTANCE.a(str, i);
    }

    private Spm(String str) {
        this.spm = str;
        this.type = 19999;
        this.result = 200;
        this.alias = "";
        this.reason = "";
        this.timestamp = System.currentTimeMillis();
    }

    public /* synthetic */ Spm(String str, g gVar) {
        this(str);
    }

    public final String getSpm() {
        return this.spm;
    }

    public final void setSpm(String str) {
        l.d(str, "<set-?>");
        this.spm = str;
    }

    /* compiled from: Spm.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0007J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0004H\u0007J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0007H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/android/logsdk/format/Spm$Companion;", "", "()V", "ANCHOR_ID", "", "BUSINESS_ID", "LENGTH", "", "ROLE_RESULT_SUCCESS", "ROLE_RESULT_UNKNOWN_FAILED", "ROLE_TYPE", "ROLE_TYPE_ANCHOR", "ROLE_TYPE_AUDIENCE", "ROOM_ID", "USER_ID", "mSpmPools", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/lang/ref/SoftReference;", "Lcom/bytedance/android/logsdk/format/Spm;", "obtain", "spm", "type", "logsdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.logsdk.format.Spm$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        @JvmStatic
        public final Spm a(String str) {
            l.d(str, "spm");
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str, 19999);
        }

        @JvmStatic
        public final Spm a() {
            return ((Companion) ZeusTransformUtils.preCheckCast(this, Companion.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a("a100.b7000");
        }

        @JvmStatic
        public final Spm a(String str, int i) {
            Spm spm;
            l.d(str, "spm");
            SoftReference softReference = (SoftReference) ZeusTransformUtils.preCheckCast(Spm.mSpmPools.poll(), SoftReference.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (softReference == null || (spm = (Spm) ZeusTransformUtils.preCheckCast(softReference.get(), Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null) {
                spm = new Spm(str, null);
            }
            l.b(spm, "mSpmPools.poll()?.get() ?: Spm(spm)");
            spm.timestamp = System.currentTimeMillis();
            spm.setSpm(str);
            return spm.type(i);
        }
    }

    public final String log() {
        String json = com.bytedance.android.logsdk.c.a.a().toJson(this);
        l.b(json, "SpmGsonHelper.get().toJson(this)");
        return json;
    }

    public final String logAndRecycle() {
        String log = log();
        recycle();
        return log;
    }

    private final void recycle() {
        if (mSpmPools.size() > LENGTH) {
            return;
        }
        this.spm = "";
        this.type = 19999;
        this.fromSpm = "";
        this.result = 200;
        this.priority = 0;
        this.alias = "";
        this.reason = "";
        Map<String, Object> map = this.args;
        if (map != null) {
            map.clear();
        }
        mSpmPools.offer(new SoftReference<>(this));
    }

    public final Spm type(int type) {
        this.type = type;
        return this;
    }

    public final Spm fromSpm(String fromSpm) {
        l.d(fromSpm, "fromSpm");
        this.fromSpm = fromSpm;
        return this;
    }

    public final Spm result(int result) {
        this.result = result;
        return this;
    }

    public static /* synthetic */ Spm result$default(Spm spm, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        return spm.result(i, str);
    }

    public final Spm result(int result, String reason) {
        l.d(reason, "reason");
        this.result = result;
        this.reason = reason;
        return this;
    }

    public final Spm resultSuccess() {
        this.result = 0;
        return this;
    }

    /* renamed from: result, reason: from getter */
    public final int getResult() {
        return this.result;
    }

    public final Spm priority(int priority) {
        this.priority = priority;
        return this;
    }

    /* renamed from: priority, reason: from getter */
    public final int getPriority() {
        return this.priority;
    }

    public final Spm i() {
        ((Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).priority = LogPriority.a.c();
        return (Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Spm d() {
        ((Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).priority = LogPriority.a.b();
        return (Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Spm w() {
        ((Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).priority = LogPriority.a.d();
        return (Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Spm e() {
        ((Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).priority = LogPriority.a.e();
        return (Spm) ZeusTransformUtils.preCheckCast(this, Spm.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final Spm args(Map<String, Object> args) {
        Map<String, Object> map = (Map) ZeusTransformUtils.wrapperContextForParams(args, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map, "args");
        this.args = map;
        return this;
    }

    public final Spm addArg(String key, Object value) {
        l.d(key, Api.KEY_ENCRYPT_RESP_KEY);
        if (this.args == null) {
            this.args = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if (value != null) {
            Map<String, Object> map = this.args;
            if (map == null) {
                l.a();
            }
            map.put(key, value);
        }
        return this;
    }

    public final Spm addArgs(Map<String, Object> args) {
        Map<? extends String, ? extends Object> map = (Map) ZeusTransformUtils.wrapperContextForParams(args, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(map, "args");
        if (this.args == null) {
            this.args = (Map) ZeusTransformUtils.preCheckCast(new HashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        Map<String, Object> map2 = this.args;
        if (map2 != null) {
            map2.putAll(map);
        }
        return this;
    }

    public final Spm businessId(String businessId) {
        l.d(businessId, "businessId");
        return addArg(BUSINESS_ID, businessId);
    }

    public final Spm roomId(String roomId) {
        l.d(roomId, "roomId");
        return addArg("room_id", roomId);
    }

    public final Spm anchorId(String anchorId) {
        l.d(anchorId, "anchorId");
        return addArg("anchor_id", anchorId);
    }

    public final Spm userId(String userId) {
        l.d(userId, "userId");
        return addArg("user_id", userId);
    }

    public final Spm roleType(String roleType) {
        l.d(roleType, "roleType");
        return addArg(ROLE_TYPE, roleType);
    }

    public final Spm reason(String reason) {
        l.d(reason, "reason");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(reason, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
            if (((CharSequence) ZeusTransformUtils.preCheckCast(this.reason, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() == 0) {
                return this;
            }
        }
        this.reason = reason;
        return this;
    }

    public final Spm aliasAppend(String msg) {
        if (msg != null && this.alias.length() < 1024) {
            this.alias = this.alias + msg;
        }
        return this;
    }

    public final void apply(String tagSuffix) {
        LogCollector.a(this, tagSuffix);
    }

    public final void apply() {
        LogCollector.a(this, "");
    }
}
