package com.yunke.helper.action;
public class WwActionAutoChatting implements com.yunke.helper.action.Action {

    public WwActionAutoChatting()
    {
        return;
    }

    private void b()
    {
        com.yunke.helper.a0.n().p().c(com.yunke.helper.task.TaskId.get().mTaskKey, com.yunke.helper.task.data.a1.m().getQwFriendId(), "1");
        return;
    }

    private void c()
    {
        android.view.accessibility.AccessibilityNodeInfo v0_1 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WeworkUI.ID_CHATTING_BACK_BUTTON);
        if (v0_1 != null) {
            com.yunke.helper.accessibility.n.N0(v0_1);
        }
        return;
    }

    private void d(com.yunke.common.net.entity.MaterialGroupAllEntity$MaterialsBean p6)
    {
        if (p6 == null) {
            com.yunke.util.j.c("wxz", "WwActionAutoChatting:  发送完了返回");
            if (!com.yunke.helper.task.data.a1.s()) {
                com.yunke.helper.task.data.a1.x(1);
                this.b();
                com.yunke.helper.task.data.a1.z();
                com.yunke.helper.task.data.a1.B(0);
                this.c();
            }
        } else {
            int v2_1 = new StringBuilder();
            v2_1.append("WwActionAutoChatting:  休息时间：  ");
            v2_1.append(p6.getIntervalTime());
            com.yunke.util.j.c("wxz", v2_1.toString());
            p6.getIntervalTime();
            com.yunke.helper.w0.h(com.yunke.helper.task.data.a1.h(p6.getIntervalTime(), p6.getIntervalType()));
            int v2_6 = new StringBuilder();
            v2_6.append("WwActionAutoChatting:  materials.getType():  ");
            v2_6.append(p6.getType());
            com.yunke.util.j.c("wxz", v2_6.toString());
            p6.getType();
            int v2_8 = p6.getType();
            if (v2_8 != 1) {
                if ((v2_8 != 2) && (v2_8 != 3)) {
                    com.yunke.helper.w0.g();
                    this.d(com.yunke.helper.task.data.a1.i());
                    return;
                } else {
                    com.yunke.util.j.c("wxz", "WwActionAutoChatting:  WeWorkChattingPageUtil.sendPhotoOrVideo();");
                    if (b3.b.b()) {
                        com.yunke.helper.w0.i();
                        com.yunke.helper.task.data.a1.v();
                        return;
                    }
                }
            } else {
                b3.b.a(p6.getContent());
                com.yunke.helper.w0.g();
                this.d(com.yunke.helper.task.data.a1.i());
                return;
            }
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p3)
    {
        com.yunke.util.j.c("wxz", "WwActionAutoChatting:   进来了");
        com.yunke.helper.w0.i();
        String v3_6 = new StringBuilder();
        v3_6.append("WwActionAutoChatting:  ---WwAutoMassSendFriendSettingMem.ismBack()");
        v3_6.append(com.yunke.helper.task.data.a1.s());
        com.yunke.util.j.c("wxz", v3_6.toString());
        String v3_3 = new StringBuilder();
        v3_3.append("WwActionAutoChatting:  ---WwAutoMassSendFriendSettingMem.isSuccess()");
        v3_3.append(com.yunke.helper.task.data.a1.r());
        com.yunke.util.j.c("wxz", v3_3.toString());
        com.yunke.helper.task.data.a1.s();
        com.yunke.helper.task.data.a1.r();
        return;
    }
}
