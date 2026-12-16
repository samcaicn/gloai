package com.bytedance.ies.xelement;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.behavior.q;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxPullRefreshView$$PropsSetter extends UIGroup$$PropsSetter {
    @Override // com.lynx.tasm.behavior.ui.UIGroup$$PropsSetter, com.lynx.tasm.behavior.ui.LynxUI$$PropsSetter, com.lynx.tasm.behavior.ui.LynxBaseUI$$PropsSetter, com.lynx.tasm.behavior.utils.LynxUISetter
    public void a(LynxBaseUI lynxBaseUI, String str, q qVar) {
        LynxPullRefreshView lynxPullRefreshView = (LynxPullRefreshView) ZeusTransformUtils.preCheckCast(lynxBaseUI, LynxPullRefreshView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        str.hashCode();
        if (str.equals("enable-loadmore")) {
            lynxPullRefreshView.setEnableLoadMore(qVar.a(str, true));
        } else if (str.equals("enable-refresh")) {
            lynxPullRefreshView.setEnableRefresh(qVar.a(str, true));
        } else {
            super.a(lynxBaseUI, str, qVar);
        }
    }
}
