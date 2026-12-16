package com.bytedance.ies.web.jsbridge2;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.List;

/* compiled from: TimeLineEventSummary.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ak {
    public List<TimeLineEvent> a;
    public List<TimeLineEvent> b;
    public List<TimeLineEvent> c;

    public ak(List<TimeLineEvent> list, List<TimeLineEvent> list2, List<TimeLineEvent> list3) {
        List<TimeLineEvent> list4 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<TimeLineEvent> list5 = (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List<TimeLineEvent> list6 = (List) ZeusTransformUtils.wrapperContextForParams(list3, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = list4;
        this.b = list5;
        this.c = list6;
    }
}
