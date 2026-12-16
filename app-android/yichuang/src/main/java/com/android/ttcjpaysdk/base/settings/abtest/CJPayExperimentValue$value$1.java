package com.android.ttcjpaysdk.base.settings.abtest;

import com.bytedance.dataplatform.config.ExperimentKey;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: CJPayExperimentValue.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class CJPayExperimentValue$value$1<T> extends m implements Function0<T> {
    final /* synthetic */ boolean $isExposure;
    final /* synthetic */ CJPayExperimentValue this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayExperimentValue$value$1(CJPayExperimentValue cJPayExperimentValue, boolean z) {
        super(0);
        this.this$0 = cJPayExperimentValue;
        this.$isExposure = z;
    }

    public final T invoke() {
        return (T) new ExperimentKey(this.this$0.getKey(), (Type) ZeusTransformUtils.preCheckCast(this.this$0.getType(), Type.class, "com.byted.broadcast.lite"), this.this$0.getDefaultValue1()).setSticky(false).getValue(this.$isExposure);
    }
}
