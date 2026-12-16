package com.ss.ugc.effectplatform.task.algorithm;

import c.a.e.b;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.f.c;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.algorithm.SingleAlgorithmModelResponse;
import com.ss.ugc.effectplatform.task.BaseTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import com.ss.ugc.effectplatform.util.NetworkUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.t;
import kotlin.text.n;

/* compiled from: FetchModelInfoByNameTask.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0014J\b\u0010\u000f\u001a\u00020\u000eH\u0014J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/ss/ugc/effectplatform/task/algorithm/FetchModelInfoByNameTask;", "Lcom/ss/ugc/effectplatform/task/BaseTask;", "config", "Lcom/ss/ugc/effectplatform/EffectConfig;", "modelName", "", "businessId", "", "bigVersion", "taskFlag", "(Lcom/ss/ugc/effectplatform/EffectConfig;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "buildEffectRequest", "Lcom/ss/ugc/effectplatform/bridge/network/NetRequest;", "execute", "", "onCancel", "onFail", "exceptionResult", "Lcom/ss/ugc/effectplatform/model/ExceptionResult;", "onSuccess", "response", "Lcom/ss/ugc/effectplatform/model/algorithm/SingleAlgorithmModelResponse;", "runDirectly", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.task.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class FetchModelInfoByNameTask extends BaseTask {
    private final EffectConfig a;
    private final String b;
    private final int c;

    /* renamed from: d, reason: collision with root package name */
    private final String f1157d;

    /* renamed from: e, reason: collision with root package name */
    private final String f1158e;

    private final void a(SingleAlgorithmModelResponse singleAlgorithmModelResponse) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchModelInfoByNameTask(EffectConfig config, String modelName, int i, String str, String str2) {
        super(str2, config.getL());
        l.d(config, "config");
        l.d(modelName, "modelName");
        this.a = config;
        this.b = modelName;
        this.c = i;
        this.f1157d = str;
        this.f1158e = str2;
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public void f() {
        c();
    }

    public final SingleAlgorithmModelResponse c() {
        NetRequest d2 = d();
        INetworkClient iNetworkClient = (INetworkClient) ZeusTransformUtils.preCheckCast(this.a.r().a(), INetworkClient.class, "com.byted.broadcast.lite");
        if (iNetworkClient == null) {
            a(new ExceptionResult(AbsEffect.OPTION_EFFECT_INT_ORDER));
            return null;
        }
        try {
            String a = c.a(iNetworkClient.a(d2).getB());
            if (((CharSequence) ZeusTransformUtils.preCheckCast(a, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
                a(new ExceptionResult(10002));
                return null;
            }
            IJsonConverter r = this.a.getR();
            SingleAlgorithmModelResponse singleAlgorithmModelResponse = r != null ? (SingleAlgorithmModelResponse) ZeusTransformUtils.preCheckCast(r.getA().a(a, SingleAlgorithmModelResponse.class), SingleAlgorithmModelResponse.class, "com.byted.broadcast.lite") : null;
            if (singleAlgorithmModelResponse == null) {
                a(new ExceptionResult(AbsEffect.OPTION_EFFECT_INT_VIEWPORT_X));
                return null;
            }
            a(singleAlgorithmModelResponse);
            return singleAlgorithmModelResponse;
        } catch (Exception e2) {
            b.a.a("FetchModelInfoByNameTask", "fetch single model info failed!", (Throwable) ZeusTransformUtils.preCheckCast(e2, Throwable.class, "com.byted.broadcast.lite"));
            a(new ExceptionResult(e2));
            return null;
        }
    }

    private final void a(ExceptionResult exceptionResult) {
        b.a(b.a, "FetchModelInfoByNameTask", "fetch single model info failed!, " + exceptionResult.getB(), (Throwable) null, 4, (Object) null);
    }

    private final NetRequest d() {
        Pair[] pairArr = new Pair[5];
        String f1070d = this.a.getF1070d();
        if (f1070d == null) {
            f1070d = "";
        }
        pairArr[0] = t.a("sdk_version", f1070d);
        String i = this.a.getI();
        pairArr[1] = t.a("device_type", i != null ? i : "");
        pairArr[2] = t.a("device_platform", "android");
        EffectConfig.c g2 = this.a.getG();
        pairArr[3] = t.a("status", String.valueOf(g2 != null ? Integer.valueOf(g2.ordinal()) : null));
        pairArr[4] = t.a("name", this.b);
        Map<String, String> b = ak.b(pairArr);
        int i2 = this.c;
        if (i2 > 0) {
            b.put("busi_id", String.valueOf(i2));
        }
        b.putAll((Map) ZeusTransformUtils.preCheckCast(EffectRequestUtil.a.a(this.a), Map.class, "com.byted.broadcast.lite"));
        String str = this.f1157d;
        if (str != null) {
            String str2 = true ^ n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")) ? str : null;
            if (str2 != null) {
                b.put("big_version", str2);
            }
        }
        String b2 = this.a.getB();
        return new NetRequest(NetworkUtils.a.a(b, b2 + "/model/api/model"), HTTPMethod.GET, null, null, null, false, 60, null);
    }
}
