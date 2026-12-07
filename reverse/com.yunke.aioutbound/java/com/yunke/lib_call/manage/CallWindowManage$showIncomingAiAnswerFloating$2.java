package com.yunke.lib_call.manage;
public final class CallWindowManage$showIncomingAiAnswerFloating$2 implements com.yunke.lib_call.window.AICallFloatingWindow$OnClickListener {
    public final synthetic String a;

    public CallWindowManage$showIncomingAiAnswerFloating$2(String p1)
    {
        this.a = p1;
        return;
    }

    public final void onClick()
    {
        int v0_0 = j70.e;
        if (v0_0.length() == 0) {
            v0_0 = this.a;
        }
        int v2_0 = new StringBuilder("answerIncomingWithAi 手动AI接听 phone=");
        v2_0.append(v0_0);
        v2_0.append(" callStatus=");
        v2_0.append(hy.a);
        com.yunke.lib_common.util.LogUtil.w("BroadcastManage", v2_0.toString());
        if (hy.a == r60.c) {
            int v4_3 = hy.i;
            if (((hj4) v4_3.b) == hj4.b) {
                v4_3.b = hj4.c;
            }
            hy.h = 1;
            j70.j();
            if (v0_0 == 0) {
                v0_0 = p70.i;
            } else {
                if (v0_0.length() <= 0) {
                    v0_0 = 0;
                }
                if (v0_0 == 0) {
                }
            }
            q40.H(4, "action_incoming_call", v0_0, 0);
            return;
        } else {
            com.yunke.lib_common.util.LogUtil.w("BroadcastManage", "answerIncomingWithAi: 非来电响铃状态，忽略");
            return;
        }
    }
}
