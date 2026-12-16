package com.bytedance.geckox.policy.loop;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.CheckRequestParamModel;
import com.bytedance.geckox.model.DeploymentModelLoop;
import com.bytedance.geckox.model.RequestModel;
import com.bytedance.geckox.settings.model.GlobalConfigSettings;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LoopPolicy {
    private static final int INTERVAL_UNIT = 1000;
    private static final int MSG_LOOP = 3;
    private Handler handler;
    private int mInterval;
    private String mLoopLevel;
    private OnLoopCallback onLoopCallback;
    private AtomicBoolean isRunning = new AtomicBoolean(false);
    private Map<String, RequestModel> deployments = new ConcurrentHashMap();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface OnLoopCallback {
        void onLoop(int i, Map<String, RequestModel> map);
    }

    public LoopPolicy(String str, int i) {
        this.mLoopLevel = str;
        this.mInterval = i;
        HandlerThread handlerThread = new HandlerThread("combine", 3);
        handlerThread.start();
        this.handler = new Handler(handlerThread.getLooper()) { // from class: com.bytedance.geckox.policy.loop.LoopPolicy.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.arg1 == 3) {
                    GeckoLogger.d(GeckoClient.TAG, "[loop]loop msg.what:", Integer.valueOf(message.what), "interval:", Integer.valueOf(LoopPolicy.this.mInterval), "time:", Long.valueOf(System.currentTimeMillis()));
                    if (LoopPolicy.this.deployments == null || LoopPolicy.this.deployments.isEmpty()) {
                        return;
                    }
                    if (LoopPolicy.this.onLoopCallback != null) {
                        LoopPolicy.this.onLoopCallback.onLoop(LoopPolicy.this.mInterval, LoopPolicy.this.deployments);
                    }
                    LoopPolicy.this.sendLoopMessage();
                }
            }
        };
    }

    public void addLoopDeployments(String str, List<String> list, Map<String, List<CheckRequestBodyModel.TargetChannel>> map, Map<String, Map<String, Object>> map2) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map3 != null) {
            Iterator it = map3.keySet().iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                RequestModel deployment = getDeployment(str2);
                if (!TextUtils.isEmpty(str) && !Constants.DEFAULT_GROUP.equals(str) && !deployment.getDeployment().getGroupName().contains(str)) {
                    deployment.getDeployment().addToGroupName(str);
                }
                if (map4 != null && map4.get(str2) != null) {
                    deployment.getCustom().putAll((Map) ZeusTransformUtils.preCheckCast(map4.get(str2), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                List list3 = (List) ZeusTransformUtils.preCheckCast(map3.get(str2), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (list3 == null || list3.isEmpty()) {
                    this.deployments.put(str2, deployment);
                } else {
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it2.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Iterator<CheckRequestBodyModel.TargetChannel> it3 = deployment.getDeployment().getTargetChannels().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it3.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channelName.equals(targetChannel.channelName)) {
                                    break;
                                }
                            } else {
                                deployment.getDeployment().getTargetChannels().add(targetChannel);
                                break;
                            }
                        }
                    }
                    this.deployments.put(str2, deployment);
                }
            }
            return;
        }
        if (TextUtils.isEmpty(str) || Constants.DEFAULT_GROUP.equals(str) || list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it4 = list2.iterator();
        while (it4.hasNext()) {
            String str3 = (String) ZeusTransformUtils.preCheckCast(it4.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            RequestModel deployment2 = getDeployment(str3);
            if (!TextUtils.isEmpty(str) && !deployment2.getDeployment().getGroupName().contains(str)) {
                deployment2.getDeployment().addToGroupName(str);
            }
            if (map4 != null && map4.get(str3) != null) {
                deployment2.getCustom().putAll((Map) ZeusTransformUtils.preCheckCast(map4.get(str3), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
            this.deployments.put(str3, deployment2);
        }
    }

    public void addLoopDeployments(Map<String, CheckRequestParamModel> map, Map<String, Map<String, Object>> map2) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map3 == null) {
            return;
        }
        Iterator it = map3.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            CheckRequestParamModel checkRequestParamModel = (CheckRequestParamModel) ZeusTransformUtils.preCheckCast(entry.getValue(), CheckRequestParamModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (checkRequestParamModel != null) {
                RequestModel deployment = getDeployment(str);
                String group = checkRequestParamModel.getGroup();
                if (!TextUtils.isEmpty(group) && !deployment.getDeployment().getGroupName().contains(group)) {
                    deployment.getDeployment().addToGroupName(group);
                }
                if (map4 != null && map4.get(str) != null) {
                    deployment.getCustom().putAll((Map) ZeusTransformUtils.preCheckCast(map4.get(str), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                }
                List<CheckRequestBodyModel.TargetChannel> targetChannels = checkRequestParamModel.getTargetChannels();
                if (targetChannels == null || targetChannels.isEmpty()) {
                    this.deployments.put(str, deployment);
                } else {
                    Iterator<CheckRequestBodyModel.TargetChannel> it2 = targetChannels.iterator();
                    while (it2.hasNext()) {
                        CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it2.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        Iterator<CheckRequestBodyModel.TargetChannel> it3 = deployment.getDeployment().getTargetChannels().iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it3.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channelName.equals(targetChannel.channelName)) {
                                    break;
                                }
                            } else {
                                deployment.getDeployment().getTargetChannels().add(targetChannel);
                                break;
                            }
                        }
                    }
                    this.deployments.put(str, deployment);
                }
            }
        }
    }

    public void addLoopDeployments(List<GlobalConfigSettings.SyncItem> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            GlobalConfigSettings.SyncItem syncItem = (GlobalConfigSettings.SyncItem) ZeusTransformUtils.preCheckCast(it.next(), GlobalConfigSettings.SyncItem.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            groupChannelDeployment(syncItem.getAccessKey(), syncItem.getGroup(), syncItem.getTarget());
        }
    }

    private void groupChannelDeployment(String str, List<String> list, List<String> list2) {
        List list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RequestModel deployment = getDeployment(str);
        if (list3 != null) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (!TextUtils.isEmpty(str2) && !deployment.getDeployment().getGroupName().contains(str2)) {
                    deployment.getDeployment().addToGroupName(str2);
                }
            }
        }
        if (list4 != null) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Iterator<CheckRequestBodyModel.TargetChannel> it3 = deployment.getDeployment().getTargetChannels().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it3.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channelName.equals(str3)) {
                            break;
                        }
                    } else {
                        deployment.getDeployment().getTargetChannels().add(new CheckRequestBodyModel.TargetChannel(str3));
                        break;
                    }
                }
            }
        }
        this.deployments.put(str, deployment);
    }

    private RequestModel getDeployment(String str) {
        RequestModel requestModel = (RequestModel) ZeusTransformUtils.preCheckCast(this.deployments.get(str), RequestModel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (requestModel == null) {
            requestModel = new RequestModel(new HashMap(), new DeploymentModelLoop());
        }
        if (requestModel.getDeployment() == null) {
            requestModel.setDeployment(new DeploymentModelLoop());
        }
        return requestModel;
    }

    public void setInterval(int i) {
        if (this.mInterval == i) {
            return;
        }
        if (this.isRunning.get()) {
            this.handler.removeMessages(this.mInterval);
            this.isRunning.set(false);
        }
        this.mInterval = i;
        startLoop();
    }

    public void startLoop() {
        int i = this.mInterval;
        if (i == 0 || this.handler.hasMessages(i) || this.isRunning.get()) {
            return;
        }
        GeckoLogger.d(GeckoClient.TAG, "[loop]start loop,interval level:", this.mLoopLevel, ",combine deployments:", this.deployments);
        sendLoopMessage();
    }

    public void stopLoop() {
        this.isRunning.set(false);
        this.handler.removeMessages(this.mInterval);
        this.deployments.clear();
    }

    public void setOnLoopCallback(OnLoopCallback onLoopCallback) {
        this.onLoopCallback = (OnLoopCallback) ZeusTransformUtils.wrapperContextForParams(onLoopCallback, OnLoopCallback.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLoopMessage() {
        this.isRunning.set(true);
        Message obtainMessage = this.handler.obtainMessage();
        obtainMessage.what = this.mInterval;
        obtainMessage.arg1 = 3;
        this.handler.sendMessageDelayed(obtainMessage, this.mInterval * 1000);
    }
}
