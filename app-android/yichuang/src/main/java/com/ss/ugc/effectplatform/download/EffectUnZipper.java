package com.ss.ugc.effectplatform.download;

import com.ss.android.socialbase.downloader.constants.MonitorConstants;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.EffectFetcherArguments;
import com.ss.ugc.effectplatform.model.Effect;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EffectUnZipper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0012H\u0002R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/ss/ugc/effectplatform/download/EffectUnZipper;", "Lcom/ss/ugc/effectplatform/download/IUnZipper;", "arguments", "Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;Lcom/ss/ugc/effectplatform/EffectConfig;)V", "getArguments", "()Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;", "setArguments", "(Lcom/ss/ugc/effectplatform/bridge/EffectFetcherArguments;)V", "effect", "Lcom/ss/ugc/effectplatform/model/Effect;", "getEffectConfig", "()Lcom/ss/ugc/effectplatform/EffectConfig;", "execUnZip", "", "zipFilePath", "", "uploadDirDiff", "", "dirPath", "zipPath", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.d.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectUnZipper implements IUnZipper {
    private final Effect a;
    private EffectFetcherArguments b;
    private final EffectConfig c;

    public EffectUnZipper(EffectFetcherArguments arguments, EffectConfig effectConfig) {
        l.d(arguments, "arguments");
        l.d(effectConfig, "effectConfig");
        this.b = arguments;
        this.c = effectConfig;
        this.a = arguments.getEffect();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ff A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:14:0x00af, B:16:0x00c9, B:18:0x00cf, B:23:0x00f8, B:25:0x00ff, B:27:0x010b, B:29:0x0120, B:32:0x012e, B:34:0x0142, B:36:0x00de, B:38:0x00ee), top: B:13:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010b A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:14:0x00af, B:16:0x00c9, B:18:0x00cf, B:23:0x00f8, B:25:0x00ff, B:27:0x010b, B:29:0x0120, B:32:0x012e, B:34:0x0142, B:36:0x00de, B:38:0x00ee), top: B:13:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012e A[Catch: Exception -> 0x014d, TryCatch #0 {Exception -> 0x014d, blocks: (B:14:0x00af, B:16:0x00c9, B:18:0x00cf, B:23:0x00f8, B:25:0x00ff, B:27:0x010b, B:29:0x0120, B:32:0x012e, B:34:0x0142, B:36:0x00de, B:38:0x00ee), top: B:13:0x00af }] */
    @Override // com.ss.ugc.effectplatform.download.IUnZipper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.download.EffectUnZipper.a(java.lang.String):boolean");
    }

    private final void a(String str, String str2) {
        IMonitorReport iMonitorReport;
        if (!(!l.a((Object) str, (Object) str2)) || (iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.c.s().a(), IMonitorReport.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String l = this.c.getL();
        if (l == null) {
            l = "";
        }
        hashMap.put(MonitorConstants.EXTRA_APP_ID, l);
        String c = this.c.getC();
        hashMap.put("access_key", c != null ? c : "");
        hashMap.put("effect_id", this.a.getEffect_id());
        hashMap.put("EffectDir", str);
        hashMap.put("zippath", str2);
        iMonitorReport.a("effect_download_error", 1, (Map) ZeusTransformUtils.preCheckCast(hashMap, Map.class, "com.byted.broadcast.lite"));
    }
}
