package com.yunke.helper.ui.materialHome.frag;
public final class HomeTaskFragment$onClick$2 implements com.yunke.helper.dialog.AddTaskDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeTaskFragment a;

    HomeTaskFragment$onClick$2(com.yunke.helper.ui.materialHome.frag.HomeTaskFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity);
        int v1_3 = this.a;
        com.demon.core.DeMonActivityResult v2_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_3);
        if (v2_1 != null) {
            v2_1.c(v0_1, 0, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addSnsTask$$inlined$forActivityResult$default$1(v1_3));
            return;
        } else {
            return;
        }
    }

    public void b()
    {
        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity));
        return;
    }

    public void c()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity);
        int v1_3 = this.a;
        com.demon.core.DeMonActivityResult v2_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v1_3);
        if (v2_1 != null) {
            v2_1.c(v0_1, 0, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addNewsTask$$inlined$forActivityResult$default$1(v1_3));
            return;
        } else {
            return;
        }
    }

    public void d(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "type");
        if (com.yunke.helper.ui.materialHome.frag.HomeTaskFragment.u(this.a)) {
            switch (p8.hashCode()) {
                case -1941865580:
                    if (p8.equals("locality_tiktok_video_interaction_type")) {
                        android.content.Intent v0_23 = new android.content.Intent();
                        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v4_1 = this.a;
                        v0_23.putExtra("fromLocalityPage", 1);
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_wechat_video_interaction_type")) {
                            com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_9;
                            com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$2 v2_8 = v4_1.requireActivity();
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_tiktok_video_interaction_type")) {
                                v8_9 = com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity;
                            } else {
                                v8_9 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity;
                            }
                            v0_23.setClass(v2_8, v8_9);
                        } else {
                            v0_23.setClass(v4_1.requireActivity(), com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity);
                        }
                        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_1 = this.a;
                        com.demon.core.DeMonActivityResult v1_0 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v8_1);
                        if (v1_0 != null) {
                            v1_0.c(v0_23, 0, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$3(v8_1));
                            return;
                        } else {
                        }
                    } else {
                    }
                case -1668534646:
                    if (p8.equals("locality_tiktok_extension_guest_type")) {
                        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_6;
                        android.content.Intent v0_19 = new android.content.Intent();
                        com.demon.core.DeMonActivityResult v1_6 = this.a;
                        v0_19.putExtra("fromLocalityPage", 1);
                        com.demon.core.DeMonActivityResult v1_7 = v1_6.requireActivity();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "locality_tiktok_extension_guest_type")) {
                            v8_6 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity;
                        } else {
                            v8_6 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity;
                        }
                        v0_19.setClass(v1_7, v8_6);
                        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_7 = this.a;
                        com.demon.core.DeMonActivityResult v1_8 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v8_7);
                        if (v1_8 != null) {
                            v1_8.c(v0_19, 0, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$2(v8_7));
                            return;
                        } else {
                        }
                    } else {
                    }
                case -1249105629:
                    if (p8.equals("locality_xhs_video_interaction_type")) {
                    } else {
                    }
                    break;
                case -379223043:
                    if (p8.equals("locality_xhs_send_video_type")) {
                        android.content.Intent v0_13 = new android.content.Intent();
                        com.demon.core.DeMonActivityResult v1_3 = this.a;
                        v0_13.putExtra("sendType", p8);
                        v0_13.setClass(v1_3.requireActivity(), com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity);
                        com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_4 = this.a;
                        com.demon.core.DeMonActivityResult v1_5 = com.demon.corektx.ActivityResultApiKt.getActivityResult(v8_4);
                        if (v1_5 != null) {
                            v1_5.c(v0_13, 0, new com.yunke.helper.ui.materialHome.frag.HomeTaskFragment$onClick$2$addWeChatSendVideoTask$$inlined$forActivityResult$default$1(v8_4));
                            return;
                        } else {
                        }
                    } else {
                    }
                case 94269416:
                    if (p8.equals("locality_wechat_video_interaction_type")) {
                    } else {
                    }
                    break;
                case 141369560:
                    if (p8.equals("locality_wechat_send_video_type")) {
                    } else {
                    }
                    break;
                case 611513305:
                    if (p8.equals("locality_xhs_extension_guest_type")) {
                    } else {
                    }
                    break;
                case 1917623980:
                    if (p8.equals("locality_tiktok_send_video_type")) {
                    } else {
                    }
                    break;
                default:
            }
            return;
        } else {
            com.yunke.helper.ui.materialHome.frag.HomeTaskFragment v8_2 = this.a;
            android.content.Intent v0_1 = v8_2.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext()");
            v8_2.F(v0_1, 7);
            return;
        }
    }
}
