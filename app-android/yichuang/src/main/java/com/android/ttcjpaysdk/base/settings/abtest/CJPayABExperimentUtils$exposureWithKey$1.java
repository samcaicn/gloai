package com.android.ttcjpaysdk.base.settings.abtest;

import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;

/* compiled from: CJPayABExperimentUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
final class CJPayABExperimentUtils$exposureWithKey$1 extends m implements Function0<Object> {
    final /* synthetic */ String $key;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJPayABExperimentUtils$exposureWithKey$1(String str) {
        super(0);
        this.$key = str;
    }

    public final Object invoke() {
        Setting setting = Setting.INSTANCE;
        Object obj = ExperimentEntityUtiilKt.setting(this.$key, (Type) ZeusTransformUtils.preCheckCast(Object.class, Type.class, "com.byted.broadcast.lite"), new Object(), setting.isSticky());
        if (obj == null) {
            l.a();
        }
        return obj;
    }
}
