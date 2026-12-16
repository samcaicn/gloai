package com.bytedance.android.live.effect.composer;

import com.bytedance.android.live.core.b.a;
import com.bytedance.android.live.core.monitor.f;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.j;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveEffectComposerMonitor.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J=\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0006J/\u0010\u0014\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u0015J=\u0010\u0016\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/live/effect/composer/LiveEffectComposerMonitor;", "", "()V", "SERVICE_NAME", "", "addComposerNodesMonitor", "", "changeList", "", "Lcom/bytedance/android/live/effect/composer/LiveComposerNode;", "pathList", "", "extraList", "result", "", "(Ljava/util/List;[Ljava/lang/String;[Ljava/lang/String;I)V", "filterChangeTimeMonitor", "changeTime", "", "filterResetMonitor", "removeComposerNodesMonitor", "(Ljava/util/List;[Ljava/lang/String;I)V", "setComposerNodesMonitor", "liveeffect_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.effect.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveEffectComposerMonitor {

    /* renamed from: a, reason: collision with root package name */
    public static final LiveEffectComposerMonitor f3964a = new LiveEffectComposerMonitor();

    private LiveEffectComposerMonitor() {
    }

    public final void a(List<LiveComposerNode> list, String[] strArr, int i) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "changeList");
        l.d(strArr, "pathList");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", "remove_composer_nodes");
            jSONObject.put("change_list", list2);
            jSONObject.put("path_list", j.j(strArr));
            jSONObject.put("result", i);
            f.b("ttlive_broadcast_live_effect_composer", 0, jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a.b("LiveComposerManagerB", "show sticker composer: remove  " + list2);
    }

    public final void a(long j) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", "filter_change_time");
            jSONObject.put("change_time", j);
            f.b("ttlive_broadcast_live_effect_composer", 0, jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a.b("LiveComposerManagerB", "show sticker composer: filter change time " + j);
    }

    public final void a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", "filter_reset");
            f.b("ttlive_broadcast_live_effect_composer", 0, jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a.b("LiveComposerManagerB", "show sticker composer: reset filter");
    }
}
