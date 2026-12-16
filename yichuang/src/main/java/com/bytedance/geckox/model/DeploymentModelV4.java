package com.bytedance.geckox.model;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.Constants;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.google.gson.annotations.SerializedName;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DeploymentModelV4 extends DeploymentModel {

    @SerializedName("group_name")
    private List<V4Group> groupName;

    public DeploymentModelV4() {
        this.groupName = new ArrayList();
        this.targetChannels = new ArrayList();
    }

    public DeploymentModelV4(List<V4Group> list, List<CheckRequestBodyModel.TargetChannel> list2) {
        List<V4Group> list3 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<CheckRequestBodyModel.TargetChannel> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.groupName = list3;
        this.targetChannels = list4;
    }

    private String getSortStringByV4Group() {
        List<V4Group> list = this.groupName;
        if (list == null || list.isEmpty()) {
            return "";
        }
        Collections.sort(this.groupName, new Comparator<V4Group>() { // from class: com.bytedance.geckox.model.DeploymentModelV4.1
            @Override // java.util.Comparator
            public /* synthetic */ int compare(V4Group v4Group, V4Group v4Group2) {
                return compare2((V4Group) ZeusTransformUtils.preCheckCast(v4Group, V4Group.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (V4Group) ZeusTransformUtils.preCheckCast(v4Group2, V4Group.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            /* renamed from: compare, reason: avoid collision after fix types in other method */
            public int compare2(V4Group v4Group, V4Group v4Group2) {
                if (v4Group == null && v4Group2 == null) {
                    return 0;
                }
                if (v4Group == null) {
                    return -1;
                }
                if (v4Group2 == null) {
                    return 1;
                }
                return v4Group.getName().compareTo(v4Group2.getName());
            }
        });
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<V4Group> it = this.groupName.iterator();
        while (it.hasNext()) {
            V4Group v4Group = (V4Group) ZeusTransformUtils.preCheckCast(it.next(), V4Group.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (v4Group != null && !TextUtils.isEmpty(v4Group.getName())) {
                stringBuffer.append(v4Group.getName());
            }
        }
        return stringBuffer.toString();
    }

    @Override // com.bytedance.geckox.model.DeploymentModel
    public List<V4Group> getGroupName() {
        return this.groupName;
    }

    @Override // com.bytedance.geckox.model.DeploymentModel
    public void addToGroupName(Object obj) {
        this.groupName.add((V4Group) ZeusTransformUtils.preCheckCast(obj, V4Group.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.bytedance.geckox.model.DeploymentModel
    public String getSortString() {
        return getSortStringByV4Group() + Constants.KEY_SEPARATOR + getSortStringByChannels();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class V4Group {

        @SerializedName("from")
        private String from;

        @SerializedName("name")
        private String name;

        public V4Group() {
        }

        public V4Group(String str) {
            this.name = str;
        }

        public V4Group(String str, String str2) {
            this.name = str;
            this.from = str2;
        }

        public String getName() {
            return this.name;
        }

        public void setName(String str) {
            this.name = str;
        }

        public String getFrom() {
            return this.from;
        }

        public void setFrom(String str) {
            this.from = str;
        }
    }
}
