package com.bytedance.android.live.browser.utils;

import android.app.Application;
import android.content.Context;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.b;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.config.LiveSettingKeys;
import com.bytedance.android.livesdk.config.bk;
import com.bytedance.android.livesdk.config.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: OnCreateContainerEvent.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0006\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0004H\u0007J\b\u0010\b\u001a\u00020\u0004H\u0002¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/utils/OnCreateContainerEvent;", "", "()V", "blockGC", "", "card", "dialog", "fullScreen", "startVBoost", "livehybrid-api_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.g.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class OnCreateContainerEvent {

    /* renamed from: a, reason: collision with root package name */
    public static final OnCreateContainerEvent f2497a = new OnCreateContainerEvent();

    private OnCreateContainerEvent() {
    }

    @JvmStatic
    public static final void a() {
        OnCreateContainerEvent onCreateContainerEvent = f2497a;
        onCreateContainerEvent.c();
        onCreateContainerEvent.d();
    }

    @JvmStatic
    public static final void b() {
        OnCreateContainerEvent onCreateContainerEvent = f2497a;
        onCreateContainerEvent.c();
        onCreateContainerEvent.d();
    }

    private final void c() {
        SettingKey settingKey = LiveSettingKeys.LIVE_VBOOST_OPT;
        l.b(settingKey, "LiveSettingKeys.LIVE_VBOOST_OPT");
        if (((bk) ZeusTransformUtils.preCheckCast(settingKey.getValue(), bk.class, "com.byted.broadcast.lite")).a) {
            IHostAction iHostAction = (IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite");
            SettingKey settingKey2 = LiveSettingKeys.LIVE_VBOOST_OPT;
            l.b(settingKey2, "LiveSettingKeys.LIVE_VBOOST_OPT");
            iHostAction.startVBoost(3, ((bk) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), bk.class, "com.byted.broadcast.lite")).f);
        }
    }

    private final void d() {
        SettingKey settingKey = LiveSettingKeys.LIVE_ENABLE_GC_INHIBITION;
        l.b(settingKey, "LiveSettingKeys.LIVE_ENABLE_GC_INHIBITION");
        int i = ((j) ZeusTransformUtils.preCheckCast(settingKey.getValue(), j.class, "com.byted.broadcast.lite")).c;
        if (i > 0) {
            ((IHostAction) ZeusTransformUtils.preCheckCast(e.a(IHostAction.class), IHostAction.class, "com.byted.broadcast.lite")).requestBlockGc((Context) ZeusTransformUtils.preCheckCast((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), i);
        }
    }
}
