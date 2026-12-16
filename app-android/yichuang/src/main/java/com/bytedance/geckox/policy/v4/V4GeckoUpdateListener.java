package com.bytedance.geckox.policy.v4;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class V4GeckoUpdateListener extends GeckoUpdateListener {
    private Map<String, Integer> counter;
    private Map<GeckoUpdateListener, Set<String>> mGeckoUpdateListeners;

    public V4GeckoUpdateListener(Map<GeckoUpdateListener, Set<String>> map) {
        Map<GeckoUpdateListener, Set<String>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.counter = new HashMap();
        this.mGeckoUpdateListeners = map2;
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
        Map<String, List<Pair<String, Long>>> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map<String, List<UpdatePackage>> map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onCheckServerVersionSuccess(map3, map4);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Set set = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String[] split = str.split(Constants.KEY_SEPARATOR);
                String str2 = split[0];
                String str3 = split[1];
                hashMap.put(str2, map3.get(str2));
                List list = (List) ZeusTransformUtils.preCheckCast(map4.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list == null || list.isEmpty()) {
                    hashMap2.put(str2, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        UpdatePackage updatePackage = (UpdatePackage) ZeusTransformUtils.preCheckCast(it3.next(), UpdatePackage.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        if (updatePackage.getFrom() != null && updatePackage.getFrom().contains(str3)) {
                            arrayList.add(updatePackage);
                            if (this.counter.containsKey(str)) {
                                this.counter.put(str, Integer.valueOf(((Integer) ZeusTransformUtils.preCheckCast(this.counter.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() + 1));
                            } else {
                                this.counter.put(str, 1);
                            }
                        }
                    }
                    List list2 = (List) ZeusTransformUtils.preCheckCast(hashMap2.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (list2 != null) {
                        list2.addAll(arrayList);
                    } else {
                        hashMap2.put(str2, arrayList);
                    }
                }
            }
            ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onCheckServerVersionSuccess(hashMap, hashMap2);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
        Map<String, List<Pair<String, Long>>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onCheckServerVersionFail(map2, th);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Set set = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR)[0];
                hashMap.put(str, map2.get(str));
            }
            ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onCheckServerVersionFail(hashMap, th);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onCheckRequestIntercept(int i, Map<String, List<Pair<String, Long>>> map, Throwable th) {
        Map<String, List<Pair<String, Long>>> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        super.onCheckRequestIntercept(i, map2, th);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Set set = (Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            HashMap hashMap = new HashMap();
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String str = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR)[0];
                hashMap.put(str, map2.get(str));
            }
            ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onCheckRequestIntercept(i, hashMap, th);
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateStart(UpdatePackage updatePackage) {
        super.onUpdateStart(updatePackage);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR);
                String str = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateStart(updatePackage);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onDownloadSuccess(UpdatePackage updatePackage) {
        super.onDownloadSuccess(updatePackage);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR);
                String str = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDownloadSuccess(updatePackage);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
        super.onDownloadFail(updatePackage, th);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR);
                String str = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onDownloadFail(updatePackage, th);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onActivateSuccess(UpdatePackage updatePackage) {
        super.onActivateSuccess(updatePackage);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR);
                String str = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivateSuccess(updatePackage);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onActivateFail(UpdatePackage updatePackage, Throwable th) {
        super.onActivateFail(updatePackage, th);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String[] split = ((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).split(Constants.KEY_SEPARATOR);
                String str = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onActivateFail(updatePackage, th);
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateSuccess(UpdatePackage updatePackage, long j) {
        super.onUpdateSuccess(updatePackage, j);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String[] split = str.split(Constants.KEY_SEPARATOR);
                String str2 = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str2)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateSuccess(updatePackage, j);
                    if (isUpdateFinish(str)) {
                        ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateFinish();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
        super.onUpdateFailed(updatePackage, th);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Iterator it2 = ((Set) ZeusTransformUtils.preCheckCast(entry.getValue(), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it2.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                String[] split = str.split(Constants.KEY_SEPARATOR);
                String str2 = split[0];
                if (updatePackage.getFrom().contains(split[1]) && updatePackage.getAccessKey().equals(str2)) {
                    ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateFailed(updatePackage, th);
                    if (isUpdateFinish(str)) {
                        ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(entry.getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateFinish();
                    }
                }
            }
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onUpdateFinish() {
        super.onUpdateFinish();
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onUpdateFinish();
        }
    }

    @Override // com.bytedance.geckox.listener.GeckoUpdateListener
    public void onClean(String str) {
        super.onClean(str);
        Iterator<Map.Entry<GeckoUpdateListener, Set<String>>> it = this.mGeckoUpdateListeners.entrySet().iterator();
        while (it.hasNext()) {
            ((GeckoUpdateListener) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getKey(), GeckoUpdateListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onClean(str);
        }
    }

    private boolean isUpdateFinish(String str) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(this.counter.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue() - 1;
        this.counter.put(str, Integer.valueOf(intValue));
        return intValue == 0;
    }
}
