package com.bytedance.android.livesdk.preview;

import android.util.LongSparseArray;
import android.view.View;
import com.bytedance.android.live.core.rxutils.autodispose.y;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.PreviewAutoEnterConfig;
import com.bytedance.android.livesdk.preview.c;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.date.DateDef;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* compiled from: AutoEnterLiveManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c {
    private static volatile c b;
    private final LongSparseArray<Boolean> a = new LongSparseArray<>();
    private Disposable c = null;
    private Disposable d = null;
    private a e;

    /* compiled from: AutoEnterLiveManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        void a(int i);

        long getRoomId();

        View getView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Long l) throws Exception {
    }

    private c() {
    }

    public static c a() {
        if (b == null) {
            synchronized (c.class) {
                if (b == null) {
                    b = new c();
                }
            }
        }
        return b;
    }

    public boolean a(long j) {
        if (j > 0 && !((Boolean) ZeusTransformUtils.preCheckCast(this.a.get(j, false), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue()) {
            if (((Set) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.fL.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).contains(j + "") || ((Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gD.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue() > System.currentTimeMillis()) {
                return false;
            }
            Long l = (Long) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gB.getValue(), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return l.longValue() <= 0 || System.currentTimeMillis() - l.longValue() >= ((long) ((PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PREVIEW_AUTO_ENTER_CONFIG.getValue(), PreviewAutoEnterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNoAutoEnterHours()) * DateDef.HOUR;
        }
        return false;
    }

    private void d(long j) {
        if (j > 0) {
            this.a.put(j, true);
        }
    }

    public void b(long j) {
        if (j <= 0) {
            return;
        }
        com.bytedance.android.livesdk.ao.b.gB.setValue(Long.valueOf(System.currentTimeMillis()));
        Integer num = (Integer) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.ao.b.gC.getValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (num.intValue() + 1 >= ((PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PREVIEW_AUTO_ENTER_CONFIG.getValue(), PreviewAutoEnterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getFrequencyCount()) {
            com.bytedance.android.livesdk.ao.b.gD.setValue(Long.valueOf(System.currentTimeMillis() + (((PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PREVIEW_AUTO_ENTER_CONFIG.getValue(), PreviewAutoEnterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getNoAutoEnterDays() * DateDef.DAY)));
            com.bytedance.android.livesdk.ao.b.gC.setValue(0);
            return;
        }
        com.bytedance.android.livesdk.ao.b.gC.setValue(Integer.valueOf(num.intValue() + 1));
    }

    public void a(a aVar) {
        final a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null || aVar2.getRoomId() <= 0 || !a(aVar2.getRoomId())) {
            return;
        }
        this.e = aVar2;
        this.c = ((y) ZeusTransformUtils.preCheckCast(Observable.intervalRange(0L, ((PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PREVIEW_AUTO_ENTER_CONFIG.getValue(), PreviewAutoEnterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getPlayTimeSeconds() + 1, 0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new Action() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$c$RG__zh79Hqj9CSjI40v2v1Y1dSA
            public final void run() {
                c.this.c(aVar2);
            }
        }).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(aVar2.getView())), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$c$r0VyIPdpZxVnIp1KJjELZU9vByE
            public final void accept(Object obj) {
                c.a((Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(a aVar) throws Exception {
        b((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void b(a aVar) {
        final a aVar2 = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 == null || aVar2.getRoomId() <= 0) {
            return;
        }
        d(aVar2.getRoomId());
        final int countDownSeconds = ((PreviewAutoEnterConfig) ZeusTransformUtils.preCheckCast(LiveConfigSettingKeys.PREVIEW_AUTO_ENTER_CONFIG.getValue(), PreviewAutoEnterConfig.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getCountDownSeconds();
        this.d = ((y) ZeusTransformUtils.preCheckCast(Observable.intervalRange(0L, countDownSeconds + 1, 0L, 1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(com.bytedance.android.live.core.rxutils.autodispose.d.a(aVar2.getView())), y.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new Consumer() { // from class: com.bytedance.android.livesdk.preview.-$$Lambda$c$l95pFgztUUqWOoEc0fEQi1PAeX4
            public final void accept(Object obj) {
                c.a(c.a.this, countDownSeconds, (Long) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, int i, Long l) throws Exception {
        ((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a((int) (i - l.longValue()));
    }

    public void c(long j) {
        a aVar = this.e;
        if (aVar == null || aVar.getRoomId() != j || j <= 0) {
            return;
        }
        Disposable disposable = this.c;
        if (disposable != null && !disposable.isDisposed()) {
            this.c.dispose();
        }
        Disposable disposable2 = this.d;
        if (disposable2 == null || disposable2.isDisposed()) {
            return;
        }
        this.d.dispose();
    }
}
