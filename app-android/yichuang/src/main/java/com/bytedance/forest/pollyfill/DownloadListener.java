package com.bytedance.forest.pollyfill;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import java.util.Map;
import kotlin.Metadata;

/* compiled from: DownloadDepender.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u001c\u0010\u0007\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\tH&¨\u0006\u000b"}, d2 = {"Lcom/bytedance/forest/pollyfill/DownloadListener;", "", "onCanceled", "", "onFailure", PlayerMonitorEvent.LEVEL_ERROR, "", "onSuccess", "map", "", "", "forest_noasanRelease"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.forest.c.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface DownloadListener {
    void a();

    void a(Throwable th);

    void a(Map<String, ? extends Object> map);
}
