package com.bytedance.android.livesdk.utils;

import android.content.Context;
import androidx.collection.LongSparseArray;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: MessageManagerProvider.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ba {
    private static LongSparseArray<com.ss.ugc.live.b.a.c_.d> a = new LongSparseArray<>(2);
    private static LongSparseArray<com.bytedance.android.livesdk.message.b.c> b = new LongSparseArray<>(2);
    private static long c;
    private static com.bytedance.android.livesdk.message.c d;

    public static com.ss.ugc.live.b.a.c_.d a(long j, boolean z, Context context) {
        return a(j, z, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, null);
    }

    public static com.ss.ugc.live.b.a.c_.d a(long j, boolean z, Context context, boolean z2) {
        return a(j, z, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z2, null);
    }

    public static com.ss.ugc.live.b.a.c_.d a(long j, boolean z, Context context, boolean z2, String str) {
        com.bytedance.android.livesdk.message.c cVar;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c = j;
        com.bytedance.android.livesdk.message.a.a aVar = new com.bytedance.android.livesdk.message.a.a(z, ((com.bytedance.android.live.user.IUserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.IUserService.class), com.bytedance.android.live.user.IUserService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).user().b());
        ((com.bytedance.android.livesdk.message.a.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.message.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(j, context2);
        ((com.bytedance.android.livesdk.message.a.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.message.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(str);
        ((com.bytedance.android.livesdk.message.a.a) ZeusTransformUtils.preCheckCast(aVar, com.bytedance.android.livesdk.message.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z2);
        if (com.bytedance.android.live.m.e.a(IGiftCoreService.class) != null) {
            cVar = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getGiftInterceptor(j, z);
            d = ((IGiftCoreService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IGiftCoreService.class), IGiftCoreService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getAssetsInterceptor(z);
        } else {
            cVar = null;
        }
        com.bytedance.android.livesdk.message.b.c cVar2 = new com.bytedance.android.livesdk.message.b.c();
        b.put(j, cVar2);
        com.ss.ugc.live.b.a.a_.a b2 = new com.ss.ugc.live.b.a.a_.a().a(aVar).a(new com.bytedance.android.livesdk.message.a.b()).a(cVar2).a(new com.bytedance.android.livesdk.message.b.b(j)).a(new com.bytedance.android.livesdk.message.b.d()).a(new com.bytedance.android.livesdk.message.b.a()).c(z).a(false).b(true);
        if (cVar != null) {
            b2.a(cVar).a(d);
        }
        com.ss.ugc.live.b.a.c_.d a2 = com.ss.ugc.live.b.a.b_.a(b2);
        a.put(j, a2);
        if (cVar != null) {
            cVar.a(a2);
            d.a(a2);
        }
        return a2;
    }

    @Deprecated
    public static com.ss.ugc.live.b.a.c_.d a() {
        return (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(a.get(c), com.ss.ugc.live.b.a.c_.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(long j) {
        com.ss.ugc.live.b.a.c_.d dVar = (com.ss.ugc.live.b.a.c_.d) ZeusTransformUtils.preCheckCast(a.get(j), com.ss.ugc.live.b.a.c_.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar == null) {
            return;
        }
        dVar.b();
        com.bytedance.android.livesdk.message.c cVar = d;
        if (cVar != null) {
            cVar.a();
        }
        com.bytedance.android.livesdk.message.b.c cVar2 = (com.bytedance.android.livesdk.message.b.c) ZeusTransformUtils.preCheckCast(b.get(j), com.bytedance.android.livesdk.message.b.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (cVar2 != null) {
            cVar2.a();
        }
        a.remove(j);
    }
}
