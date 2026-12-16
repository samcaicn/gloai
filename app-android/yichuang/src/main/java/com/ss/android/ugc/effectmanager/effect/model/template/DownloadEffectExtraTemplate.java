package com.ss.android.ugc.effectmanager.effect.model.template;

import com.ss.ugc.effectplatform.model.DownloadEffectExtra;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* compiled from: DownloadEffectExtraTemplate.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/ss/android/ugc/effectmanager/effect/model/template/DownloadEffectExtraTemplate;", "Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;", "kDownloadEffect", "(Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;)V", "getKDownloadEffect", "()Lcom/ss/ugc/effectplatform/model/DownloadEffectExtra;", "effectmanager_release"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.ss.android.ugc.effectmanager.effect.model.a.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class DownloadEffectExtraTemplate extends DownloadEffectExtra {
    private final transient DownloadEffectExtra kDownloadEffect;

    /* JADX WARN: Multi-variable type inference failed */
    public DownloadEffectExtraTemplate() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public DownloadEffectExtraTemplate(DownloadEffectExtra downloadEffectExtra) {
        super(null, 1, null);
        this.kDownloadEffect = downloadEffectExtra;
    }

    public /* synthetic */ DownloadEffectExtraTemplate(DownloadEffectExtra downloadEffectExtra, int i, g gVar) {
        this((i & 1) != 0 ? (DownloadEffectExtra) ZeusTransformUtils.preCheckCast(null, DownloadEffectExtra.class, "com.byted.broadcast.lite") : downloadEffectExtra);
    }

    public DownloadEffectExtra getKDownloadEffect() {
        return this.kDownloadEffect;
    }
}
