package com.bytedance.android.livesdk.preview.audio;

import android.util.LruCache;
import com.bytedance.android.live.liveinteract.plantform.model.i;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: AudioLinkInfoCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u0007J\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/livesdk/preview/audio/AudioLinkInfoCache;", "", "()V", "MAX_CACHE_SIZE", "", "linkInfoMap", "Landroid/util/LruCache;", "", "Lcom/bytedance/android/live/liveinteract/plantform/model/PlayerInfoListData;", "clearCache", "", "getLinkInfo", "roomId", "putLinkInfo", "data", "livesdk_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.livesdk.preview.audio.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class AudioLinkInfoCache {
    public static final AudioLinkInfoCache a = new AudioLinkInfoCache();
    private static final LruCache<Long, i> b = new LruCache<>(20);

    private AudioLinkInfoCache() {
    }

    public final i a(long j) {
        return (i) ZeusTransformUtils.preCheckCast(b.get(Long.valueOf(j)), i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final void a(long j, i iVar) {
        l.d(iVar, "data");
        b.put(Long.valueOf(j), iVar);
    }
}
