package com.bytedance.pipeline;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.pipeline.RealInterceptorChain;
import com.bytedance.pipeline.exception.SerialException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SerialInterceptor extends Interceptor<List<?>, Object> {
    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Object> chain, List<?> list) throws Throwable {
        return intercept2((Chain<Object>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (List<?>) ZeusTransformUtils.preCheckCast(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Object> chain, List<?> list) throws Throwable {
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayList arrayList = new ArrayList(list2.size());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(chain2.proceed(it.next()));
            } catch (RealInterceptorChain.ChainException e) {
                arrayList2.add(e.getCause());
            } catch (Throwable th) {
                arrayList2.add(th);
            }
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        throw new SerialException(arrayList2);
    }
}
