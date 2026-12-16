package com.bytedance.retrofit2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.retrofit2.CallAdapter;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class DefaultCallAdapterFactory extends CallAdapter.Factory {
    static final CallAdapter.Factory INSTANCE = new DefaultCallAdapterFactory();

    DefaultCallAdapterFactory() {
    }

    @Override // com.bytedance.retrofit2.CallAdapter.Factory
    public CallAdapter<?> get(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (getRawType(type2) != Call.class) {
            return null;
        }
        return new CallAdapter<Call<?>>(this, Utils.getCallResponseType(type2)) { // from class: com.bytedance.retrofit2.DefaultCallAdapterFactory.1
            final /* synthetic */ DefaultCallAdapterFactory this$0;
            final /* synthetic */ Type val$responseType;

            @Override // com.bytedance.retrofit2.CallAdapter
            public <R> Call<?> adapt(Call<R> call) {
                return (Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            {
                Type type3 = (Type) ZeusTransformUtils.wrapperContextForParams(r4, Type.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.this$0 = this;
                this.val$responseType = type3;
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            /* renamed from: adapt, reason: avoid collision after fix types in other method */
            public /* synthetic */ Call<?> adapt2(Call call) {
                return adapt((Call) ZeusTransformUtils.wrapperContextForParams(call, Call.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.bytedance.retrofit2.CallAdapter
            public Type responseType() {
                return this.val$responseType;
            }
        };
    }
}
