package com.yunke.helper.ui;
 class WindowAddFriendRepeatNotify$1 implements java.lang.Runnable {
    final synthetic java.util.List a;
    final synthetic boolean b;
    final synthetic com.yunke.helper.ui.WindowAddFriendRepeatNotify c;

    WindowAddFriendRepeatNotify$1(com.yunke.helper.ui.WindowAddFriendRepeatNotify p1, java.util.List p2, boolean p3)
    {
        this.c = p1;
        this.a = p2;
        this.b = p3;
        return;
    }

    public void run()
    {
        if (this.a.size() > 0) {
            int v1 = 0;
            while (v1 < this.a.size()) {
                boolean v2_2 = ((com.yunke.common.net.entity.AddFriendItemEntity) this.a.get(v1));
                // Both branches of the condition point to the same code.
                // if (v1 != (this.a.size() - 1)) {
                    int v11;
                    com.yunke.helper.a0$i v5 = com.yunke.helper.a0.n().p();
                    Integer v7 = v2_2.getAddFriendId();
                    String v8 = v2_2.getFriendKey();
                    String v9 = v2_2.getSecurityFriendKey();
                    if ((v1 != (this.a.size() - 1)) || (this.b)) {
                        v11 = 0;
                    } else {
                        v11 = 1;
                    }
                    v5.V(com.yunke.helper.task.TaskId.get().mTaskKey, v7, v8, v9, "6", v11, "", com.yunke.common.utils.b0.d());
                    v1++;
                // }
            }
        }
        return;
    }
}
