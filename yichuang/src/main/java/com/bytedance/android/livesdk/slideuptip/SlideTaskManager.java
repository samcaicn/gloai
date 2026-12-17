package com.bytedance.android.livesdk.slideuptip;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.room.IEnterConfigManager;
import com.bytedance.android.live.room.m;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.log.h;
import com.bytedance.android.livesdk.log.model.s;
import com.bytedance.android.livesdk.provider.task.LiveTobTaskManager;
import com.bytedance.android.livesdk.slideuptip.b;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.applog.throttle.CongestionController;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: SlideTaskManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u00011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020\"J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0017J\u000e\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0015J$\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020\u00152\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0015\u0018\u00010*J\u000e\u0010+\u001a\u00020%2\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010,\u001a\u00020%J\u0006\u0010-\u001a\u00020%J\u000e\u0010.\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0017J\u0006\u0010/\u001a\u00020\u0006J\u0006\u00100\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\u001a\u0010\u0011\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\nR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00062"}, d2 = {"Lcom/bytedance/android/livesdk/slideuptip/SlideTaskManager;", "", "()V", "csjCutTimeConfig", "Lcom/bytedance/android/livesdk/slideuptip/SlideTaskManager$CSJBoxCutTimeConfig;", "hasCutTimeInSingleContainer", "", "getHasCutTimeInSingleContainer", "()Z", "setHasCutTimeInSingleContainer", "(Z)V", "hasShownInSinglePass", "getHasShownInSinglePass", "setHasShownInSinglePass", "hasShownSlideUpGuideInSingleContainer", "getHasShownSlideUpGuideInSingleContainer", "setHasShownSlideUpGuideInSingleContainer", "hasSlideUpToSecondRoom", "getHasSlideUpToSecondRoom", "setHasSlideUpToSecondRoom", "sLastSlideTimeKey", "", "showSlideCutTimeTipAction", "Lcom/bytedance/android/livesdk/slideuptip/SlideUpTipABUtilV2$ShowSlideTipAction;", "showSlideTipAction", "getShowSlideTipAction", "()Lcom/bytedance/android/livesdk/slideuptip/SlideUpTipABUtilV2$ShowSlideTipAction;", "setShowSlideTipAction", "(Lcom/bytedance/android/livesdk/slideuptip/SlideUpTipABUtilV2$ShowSlideTipAction;)V", "getCSJBoxCutTimeConfig", "getSlideTaskGuideDelayTime", "", "getSlideTaskGuideDuration", "getSlideTaskGuideMaxShowTime", "", "getSlideTaskRemainMaxShowTime", "init", "", "action", "logCSJCutTimeGuide", Api.KEY_ENCRYPT_RESP_KEY, "map", "", "logDrawGuide", "recordLastSlideUpTime", "reset", "setSlideCutTimeTipAction", "showSlideCutTimeTipsIfNeeded", "showSlideUpTipsIfNeeded", "CSJBoxCutTimeConfig", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.slideuptip.SlideTaskManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class SlideTaskManager {
    private static boolean b;
    private static boolean c;
    private static b.SlideTaskManager d;
    private static b.SlideTaskManager e;
    private static CSJBoxCutTimeConfig f;
    private static boolean h;
    private static boolean i;
    public static final SlideTaskManager SlideTaskManager = new SlideTaskManager();
    private static String g = "live.pref.last_slide_time";

    private SlideTaskManager() {
    }

    public static final /* synthetic */ String SlideTaskManager(SlideTaskManager slideTaskManager) {
        return g;
    }

    public final void SlideTaskManager(boolean z) {
        b = z;
    }

    public final boolean SlideTaskManager() {
        return b;
    }

    public final void b(boolean z) {
        c = z;
    }

    public final boolean b() {
        return c;
    }

    public final void c(boolean z) {
        h = z;
    }

    public final boolean c() {
        return h;
    }

    public final void d(boolean z) {
        i = z;
    }

    public final boolean d() {
        return i;
    }

    /* compiled from: SlideTaskManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0006\u0010\u0018\u001a\u00020\u0014J\u0006\u0010\u0019\u001a\u00020\u0014J\u0006\u0010\u001a\u001a\u00020\u0014J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/livesdk/slideuptip/SlideTaskManager$CSJBoxCutTimeConfig;", "", "noSlideDays", "", "slideDelayShowTime", "slideCutTime", "(JJJ)V", "getNoSlideDays", "()J", "setNoSlideDays", "(J)V", "getSlideCutTime", "setSlideCutTime", "getSlideDelayShowTime", "setSlideDelayShowTime", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "isLegal", "isLegalV2", "satisfyNoSlideDays", "toString", "", "livesdk_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.livesdk.slideuptip.SlideTaskManager$SlideTaskManager, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class CSJBoxCutTimeConfig {

        /* renamed from: SlideTaskManager, reason: from toString */
        private long noSlideDays;

        /* renamed from: b, reason: from toString */
        private long slideDelayShowTime;

        /* renamed from: c, reason: from toString */
        private long slideCutTime;

        public CSJBoxCutTimeConfig() {
            this(0L, 0L, 0L, 7, null);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, CSJBoxCutTimeConfig.class)) {
                return false;
            }
            CSJBoxCutTimeConfig cSJBoxCutTimeConfig = (CSJBoxCutTimeConfig) ZeusTransformUtils.preCheckCast(other, CSJBoxCutTimeConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this.noSlideDays == cSJBoxCutTimeConfig.noSlideDays && this.slideDelayShowTime == cSJBoxCutTimeConfig.slideDelayShowTime && this.slideCutTime == cSJBoxCutTimeConfig.slideCutTime;
        }

        public int hashCode() {
            return (((hashCode.hashCode(this.noSlideDays) * 31) + hashCode.hashCode(this.slideDelayShowTime)) * 31) + hashCode.hashCode(this.slideCutTime);
        }

        public String toString() {
            return "CSJBoxCutTimeConfig(noSlideDays=" + this.noSlideDays + ", slideDelayShowTime=" + this.slideDelayShowTime + ", slideCutTime=" + this.slideCutTime + ")";
        }

        public CSJBoxCutTimeConfig(long j, long j2, long j3) {
            this.noSlideDays = j;
            this.slideDelayShowTime = j2;
            this.slideCutTime = j3;
        }

        public final void SlideTaskManager(long j) {
            this.noSlideDays = j;
        }

        public final void b(long j) {
            this.slideDelayShowTime = j;
        }

        /* renamed from: d, reason: from getter */
        public final long getSlideDelayShowTime() {
            return this.slideDelayShowTime;
        }

        public /* synthetic */ CSJBoxCutTimeConfig(long j, long j2, long j3, int i, g gVar) {
            this((i & 1) != 0 ? -1L : j, (i & 2) != 0 ? -1L : j2, (i & 4) != 0 ? -1L : j3);
        }

        public final void c(long j) {
            this.slideCutTime = j;
        }

        /* renamed from: e, reason: from getter */
        public final long getSlideCutTime() {
            return this.slideCutTime;
        }

        public final boolean SlideTaskManager() {
            LiveTobTaskManager SlideTaskManager;
            return this.noSlideDays >= 0 && this.slideDelayShowTime >= 0 && this.slideCutTime > 0 && (SlideTaskManager = LiveTobTaskManager.SlideTaskManager.SlideTaskManager()) != null && !SlideTaskManager.b(10001);
        }

        public final boolean b() {
            return this.noSlideDays >= 0 && this.slideDelayShowTime >= 0 && this.slideCutTime > 0;
        }

        public final boolean c() {
            long SlideTaskManager = com.bytedance.ies.e.SlideTaskManager.SlideTaskManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).SlideTaskManager(SlideTaskManager.SlideTaskManager(SlideTaskManager.SlideTaskManager), -1L);
            if (SlideTaskManager < 0) {
                return true;
            }
            long j = 60;
            return SystemClock.elapsedRealtime() - SlideTaskManager > (((this.noSlideDays * ((long) 24)) * j) * j) * ((long) 1000);
        }
    }

    public final void SlideTaskManager(b.SlideTaskManager aVar) {
        b.SlideTaskManager aVar2 = (b.SlideTaskManager) ZeusTransformUtils.wrapperContextForParams(aVar, b.SlideTaskManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "action");
        d = aVar2;
        b = false;
        c = false;
        h = false;
        i = false;
        f = (CSJBoxCutTimeConfig) ZeusTransformUtils.preCheckCast((Object) null, CSJBoxCutTimeConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IService a2 = e.SlideTaskManager(m.class);
        l.b(a2, "ServiceManager.getServic…IRoomService::class.java)");
        c.SlideTaskManager a3 = ((m) ZeusTransformUtils.preCheckCast(a2, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEnterConfigManager().SlideTaskManager();
        if (a3 != null) {
            String i2 = a3.i();
            if (((CharSequence) ZeusTransformUtils.preCheckCast(i2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).length() > 0) {
                try {
                    JSONObject optJSONObject = new JSONObject(i2).optJSONObject("reward_slide_optimize_control");
                    if (f == null) {
                        CSJBoxCutTimeConfig cSJBoxCutTimeConfig = new CSJBoxCutTimeConfig(0L, 0L, 0L, 7, null);
                        f = cSJBoxCutTimeConfig;
                        if (cSJBoxCutTimeConfig != null) {
                            cSJBoxCutTimeConfig.SlideTaskManager(optJSONObject.optLong("reward_slide_no_slide_days"));
                        }
                        CSJBoxCutTimeConfig cSJBoxCutTimeConfig2 = f;
                        if (cSJBoxCutTimeConfig2 != null) {
                            cSJBoxCutTimeConfig2.b(optJSONObject.optLong("reward_slide_show_time"));
                        }
                        CSJBoxCutTimeConfig cSJBoxCutTimeConfig3 = f;
                        if (cSJBoxCutTimeConfig3 != null) {
                            cSJBoxCutTimeConfig3.c(optJSONObject.optLong("reward_slide_cut_time"));
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    public final void b(b.SlideTaskManager aVar) {
        b.SlideTaskManager aVar2 = (b.SlideTaskManager) ZeusTransformUtils.wrapperContextForParams(aVar, b.SlideTaskManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(aVar2, "action");
        e = aVar2;
    }

    public final void e() {
        CSJBoxCutTimeConfig cSJBoxCutTimeConfig = f;
        if (cSJBoxCutTimeConfig == null || !cSJBoxCutTimeConfig.SlideTaskManager()) {
            return;
        }
        com.bytedance.ies.e.SlideTaskManager.SlideTaskManager((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(an.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).SlideTaskManager(g, Long.valueOf(SystemClock.elapsedRealtime())).c();
    }

    public final CSJBoxCutTimeConfig f() {
        return f;
    }

    public final boolean g() {
        b.SlideTaskManager aVar = e;
        return aVar != null && aVar.show(true);
    }

    public final void h() {
        d = (b.SlideTaskManager) ZeusTransformUtils.preCheckCast((Object) null, b.SlideTaskManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        f = (CSJBoxCutTimeConfig) ZeusTransformUtils.preCheckCast((Object) null, CSJBoxCutTimeConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        b = false;
        c = false;
        h = false;
        i = false;
    }

    public final boolean i() {
        b.SlideTaskManager aVar = d;
        return aVar != null && aVar.show(true);
    }

    public final long j() {
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_DISAPPEAR;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_DISAPPEAR");
        return ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() * 1000;
    }

    public final long k() {
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_TIME;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_TIME");
        return ((Number) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() * 1000;
    }

    public final int l() {
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_COUNT;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_COUNT");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num != null && num.intValue() == -1) {
            return CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.GLIDE_TASK_GUIDE_COUNT;
        l.b(settingKey2, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_COUNT");
        Object value = settingKey2.getValue();
        l.b(value, "LiveConfigSettingKeys.GLIDE_TASK_GUIDE_COUNT.value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final int m() {
        SettingKey settingKey = LiveConfigSettingKeys.GLIDE_TASK_REMAIN_COUNT;
        l.b(settingKey, "LiveConfigSettingKeys.GLIDE_TASK_REMAIN_COUNT");
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num != null && num.intValue() == -1) {
            return CongestionController.MAX_REQUEST_FREQUENCY_REALTIME;
        }
        SettingKey settingKey2 = LiveConfigSettingKeys.GLIDE_TASK_REMAIN_COUNT;
        l.b(settingKey2, "LiveConfigSettingKeys.GLIDE_TASK_REMAIN_COUNT");
        Object value = settingKey2.getValue();
        l.b(value, "LiveConfigSettingKeys.GL…E_TASK_REMAIN_COUNT.value");
        return ((Number) ZeusTransformUtils.preCheckCast(value, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue();
    }

    public final void SlideTaskManager(String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        h.SlideTaskManager().SlideTaskManager(str, s.class, Room.class);
    }

    public final void b(String str) {
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        h.SlideTaskManager().SlideTaskManager(str, s.class, Room.class);
    }

    public final void SlideTaskManager(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        h.SlideTaskManager().SlideTaskManager(str, map2, s.class, Room.class);
    }
}
