package com.bytedance.geckox.model;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class DeploymentModel {

    @SerializedName("target_channels")
    protected List<CheckRequestBodyModel.TargetChannel> targetChannels;

    public abstract void addToGroupName(Object obj);

    public abstract List<?> getGroupName();

    public abstract String getSortString();

    public List<CheckRequestBodyModel.TargetChannel> getTargetChannels() {
        return this.targetChannels;
    }

    public void setTargetChannels(List<CheckRequestBodyModel.TargetChannel> list) {
        this.targetChannels = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public String getSortStringByChannels() {
        List<CheckRequestBodyModel.TargetChannel> list = this.targetChannels;
        if (list == null || list.isEmpty()) {
            return "";
        }
        Collections.sort(this.targetChannels, new Comparator<CheckRequestBodyModel.TargetChannel>() { // from class: com.bytedance.geckox.model.DeploymentModel.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(CheckRequestBodyModel.TargetChannel targetChannel, CheckRequestBodyModel.TargetChannel targetChannel2) {
                return compare2((CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(targetChannel, CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(targetChannel2, CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: compare, reason: avoid collision after fix types in other method */
            public int compare2(CheckRequestBodyModel.TargetChannel targetChannel, CheckRequestBodyModel.TargetChannel targetChannel2) {
                if (targetChannel == null && targetChannel2 == null) {
                    return 0;
                }
                if (targetChannel == null) {
                    return -1;
                }
                if (targetChannel2 == null) {
                    return 1;
                }
                return targetChannel.channelName.compareTo(targetChannel2.channelName);
            }
        });
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<CheckRequestBodyModel.TargetChannel> it = this.targetChannels.iterator();
        while (it.hasNext()) {
            CheckRequestBodyModel.TargetChannel targetChannel = (CheckRequestBodyModel.TargetChannel) ZeusTransformUtils.preCheckCast(it.next(), CheckRequestBodyModel.TargetChannel.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (targetChannel != null && !TextUtils.isEmpty(targetChannel.channelName)) {
                stringBuffer.append(targetChannel.channelName);
            }
        }
        return stringBuffer.toString();
    }
}
