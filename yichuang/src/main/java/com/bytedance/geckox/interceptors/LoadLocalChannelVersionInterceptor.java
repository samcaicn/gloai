package com.bytedance.geckox.interceptors;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.ResVersionUtils;
import com.bytedance.pipeline.Chain;
import com.bytedance.pipeline.Interceptor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoadLocalChannelVersionInterceptor extends Interceptor<String, Map<String, List<Pair<String, Long>>>> {
    private boolean requestByUser;

    @Override // com.bytedance.pipeline.Interceptor
    public /* synthetic */ Object intercept(Chain<Map<String, List<Pair<String, Long>>>> chain, String str) throws Throwable {
        return intercept2((Chain<Map<String, List<Pair<String, Long>>>>) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.pipeline.Interceptor
    public void initWithArgs(Object... objArr) {
        super.initWithArgs(objArr);
        this.requestByUser = ((Boolean) ZeusTransformUtils.preCheckCast(objArr[0], Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    /* renamed from: intercept, reason: avoid collision after fix types in other method */
    public Object intercept2(Chain<Map<String, List<Pair<String, Long>>>> chain, String str) throws Exception {
        Long latestChannelVersion;
        Chain chain2 = (Chain) ZeusTransformUtils.wrapperContextForParams(chain, Chain.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        GeckoLogger.d(GeckoClient.TAG, "get local channel version");
        Map<String, String> accessKeyDirs = GeckoGlobalManager.inst().getAccessKeyDirs();
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<String, String>> it = accessKeyDirs.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            File file = new File((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str2);
            String[] list = file.list();
            ArrayList arrayList = new ArrayList();
            if (list != null && list.length > 0) {
                for (String str3 : list) {
                    File file2 = new File(file, str3);
                    if (file2.isDirectory() && (latestChannelVersion = ResVersionUtils.getLatestChannelVersion(file2)) != null) {
                        arrayList.add(new Pair(str3, latestChannelVersion));
                    }
                }
            }
            List list2 = (List) ZeusTransformUtils.preCheckCast(hashMap.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (list2 != null) {
                list2.addAll(arrayList);
            } else {
                hashMap.put(str2, arrayList);
            }
        }
        return chain2.proceed(hashMap);
    }
}
