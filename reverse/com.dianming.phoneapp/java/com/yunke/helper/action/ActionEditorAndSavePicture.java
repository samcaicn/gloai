package com.yunke.helper.action;
public class ActionEditorAndSavePicture implements com.yunke.helper.action.Action {

    public ActionEditorAndSavePicture()
    {
        return;
    }

    private void b()
    {
        com.yunke.util.j.c("克隆", "--SavePhotoClick---");
        com.yunke.helper.w0.g();
        com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE);
        com.yunke.helper.w0.j();
        com.yunke.helper.action.WechatCurrentActivity v0_1 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_SAVE_PHOTO_LIST_VIEW), "保存图片");
        com.yunke.util.j.c("克隆", "--SavePhotoClick---111");
        if (v0_1 == null) {
            com.yunke.util.j.c("克隆", "--SavePhotoClick---333");
            com.yunke.helper.w0.g();
            com.yunke.helper.action.WechatCurrentActivity v0_5 = com.yunke.helper.accessibility.n.S(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_SAVE_PHOTO_LIST_VIEW), "保存图片");
            if (v0_5 != null) {
                com.yunke.util.j.c("克隆", "--SavePhotoClick---444");
                com.yunke.helper.accessibility.n.N0(v0_5);
                com.yunke.helper.task.data.y0.E0(1);
                com.yunke.helper.w0.i();
                com.yunke.helper.accessibility.n.L0();
                com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
            }
        } else {
            com.yunke.util.j.c("克隆", "--SavePhotoClick---222");
            com.yunke.helper.accessibility.n.N0(v0_1);
            com.yunke.helper.task.data.y0.E0(1);
            com.yunke.helper.w0.i();
            com.yunke.helper.accessibility.n.L0();
            com.yunke.helper.action.WechatCurrentActivity.j().A("com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        }
        com.yunke.util.j.c("克隆", "--SavePhotoClick---555");
        return;
    }

    private void c()
    {
        long v0_1 = com.yunke.helper.accessibility.n.T("正在处理...");
        if ((com.yunke.helper.accessibility.n.I("android.widget.ProgressBar") == null) && (v0_1 == 0)) {
            return;
        } else {
            com.yunke.helper.w0.h(2000);
            this.c();
            return;
        }
    }

    private void d()
    {
        com.yunke.helper.w0.g();
        com.yunke.util.j.c("克隆", "--ActionSendVideoNews---");
        String v0_3 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE);
        if ((v0_3 != null) && (v0_3.isEnabled())) {
            com.yunke.util.j.c("克隆", "--ActionSendVideoNews---111");
            if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                com.yunke.helper.accessibility.n.N0(v0_3);
                com.yunke.util.j.c("克隆", "AccessibilityHelper.performClick(completeBtn);   ");
                com.yunke.helper.w0.i();
                this.c();
            }
        }
        return;
    }

    private void e(android.view.accessibility.AccessibilityNodeInfo p2)
    {
        if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI")) || (p2 != null)) {
            com.yunke.helper.accessibility.n.N0(p2);
            return;
        } else {
            com.yunke.helper.w0.g();
            this.e(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_PHOTO_TAILOR));
            return;
        }
    }

    private void f()
    {
        if (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_FRIEND_CIRCLE_LONG_CLICK_COMPLETE) == null) {
            com.yunke.helper.w0.j();
            this.f();
        }
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p6)
    {
        com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture111");
        String v6_11 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_PUSH_VIDEO_MORE_BTN);
        String v1_4 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_CUT_LONG_VIDEO);
        if ((!com.yunke.helper.task.TaskId.assertTaskId(40)) || ((v6_11 == null) && (v1_4 == null))) {
            com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture444");
            if ((com.yunke.helper.task.data.y0.v()) && ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.MMNewPhotoEditUI")) || (com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI")))) {
                com.yunke.helper.accessibility.n.L0();
            }
            com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture555");
            String v6_8 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_EDITOR_IMAGE);
            if ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.MMNewPhotoEditUI")) && ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI")) && (v6_8 == null)))) {
                com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture888");
                return;
            } else {
                this.e(com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_PHOTO_TAILOR));
                com.yunke.helper.w0.g();
                com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture666");
                String v6_15 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_TAILOR_TRUE);
                if (v6_15 == null) {
                    if (com.yunke.helper.task.TaskId.assertTaskId(40)) {
                        this.d();
                    }
                    return;
                } else {
                    com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture777");
                    com.yunke.helper.accessibility.n.N0(v6_15);
                    this.b();
                    return;
                }
            }
        } else {
            com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture222");
            if (v1_4 != null) {
                com.yunke.util.j.c("克隆", "--ActionEditorAndSavePicture333");
                com.yunke.helper.a0.n().p().c0("请截取视频");
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                com.yunke.helper.w0.j();
                this.f();
                com.yunke.helper.a0.n().p().c0(0);
                com.yunke.helper.w0.h(1000);
            }
            this.d();
            return;
        }
    }
}
