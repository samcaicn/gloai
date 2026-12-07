package com.yunke.helper.action;
public class ActionBackFromBrowserPictureInCircle implements com.yunke.helper.action.Action {

    public ActionBackFromBrowserPictureInCircle()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p4)
    {
        com.yunke.helper.action.WechatCurrentActivity v4_0 = com.yunke.helper.task.data.y0.v();
        if ((v4_0 == null) || ((com.yunke.helper.task.TaskId.assertTaskId(40)) || ((!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.MMNewPhotoEditUI")) && (!com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI"))))) {
            if (((v4_0 == null) && ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.plugin.sns.ui.SnsBrowseUI")) && ((com.yunke.helper.action.WechatCurrentActivity.p("com.tencent.mm.ui.MMNewPhotoEditUI")) || (com.yunke.helper.task.TaskId.assertTaskId(42))))) && (com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_SAVE_PHOTO_TAILOR) != null)) {
                com.yunke.helper.action.WechatCurrentActivity.j().C("com.tencent.mm.plugin.recordvideo.activity.MMRecordUI");
            }
        } else {
            if (!com.yunke.helper.accessibility.n.L0()) {
                com.yunke.helper.w0.g();
                com.yunke.helper.accessibility.n.L0();
                return;
            }
        }
        return;
    }
}
