package com.yunke.lib_call.manage;
public final class CallWindowManage$showDialWindow$1 implements com.yunke.lib_call.window.DialWindow$OnClickListener {
    public final synthetic android.content.Context a;

    public CallWindowManage$showDialWindow$1(android.content.Context p1)
    {
        this.a = p1;
        return;
    }

    public final void onClick()
    {
        Class v4_1 = this.a;
        v4_1.getClass();
        ec4.o("显示AI通话悬浮球 phoneNumber=", j70.e, " isShow=false", "CallingManage");
        com.yunke.lib_call.remote.RemoteSessionManager.a.getClass();
        if (!com.yunke.lib_call.remote.RemoteSessionManager.d()) {
            if (!v2.b()) {
                if ((!g2.K()) && ((!g2.G()) || (p70.j(0) == null))) {
                    j70.z(0);
                    hy.s("去电页面直接返回人工    设置为普通电话", 1);
                    com.yunke.lib_common.util.LogUtil.w("StartServiceManage", "msg=去电页返回人工立即停音频");
                    android.content.Context v0_9 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
                    if (v0_9 != null) {
                        android.content.Intent v2_3 = new android.content.Intent();
                        v2_3.setAction("action_stop_ai_audio");
                        v2_3.putExtra("intent_long", 0);
                        v2_3.putExtra("intent_boolean", 0);
                        v2_3.setClass(v0_9, com.yunke.lib_call.service.CallingService);
                        v0_9.startForegroundService(v2_3);
                    }
                    return;
                } else {
                    com.yunke.lib_common.util.LogUtil.w("CallingManage", "showAICallFloating(false) 命中 AI 外呼 → 改走 cutByHand，避免普通电话旁路");
                    j70.c(v4_1);
                    return;
                }
            } else {
                com.yunke.lib_common.util.LogUtil.w("CallingManage", "基础版   不显示");
                return;
            }
        } else {
            com.yunke.lib_common.util.LogUtil.w("CallingManage", "PC远程接管模式，跳过显示AI悬浮球");
            return;
        }
    }
}
