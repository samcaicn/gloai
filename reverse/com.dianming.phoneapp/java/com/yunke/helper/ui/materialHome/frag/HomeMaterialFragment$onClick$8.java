package com.yunke.helper.ui.materialHome.frag;
public final class HomeMaterialFragment$onClick$8 implements com.yunke.helper.dialog.AddTaskDialog$OnClickListener {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$onClick$8(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity));
        return;
    }

    public void b()
    {
        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewAddFriendTaskActivity));
        return;
    }

    public void c()
    {
        this.a.startActivity(new android.content.Intent(this.a.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewGroupTaskActivity));
        return;
    }

    public void d(String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "type");
        if (com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.C(this.a)) {
            switch (p7.hashCode()) {
                case -1941865580:
                    if (p7.equals("locality_tiktok_video_interaction_type")) {
                        android.content.Intent v0_22 = new android.content.Intent();
                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v4_1 = this.a;
                        v0_22.putExtra("fromLocalityPage", 1);
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "locality_wechat_video_interaction_type")) {
                            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v7_7;
                            androidx.fragment.app.FragmentActivity v2_2 = v4_1.requireActivity();
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "locality_tiktok_video_interaction_type")) {
                                v7_7 = com.yunke.helper.ui.materialHome.aiWork.AiXHSVideoCommentSettingActivity;
                            } else {
                                v7_7 = com.yunke.helper.ui.materialHome.aiWork.AiTiktokVideoCommentSettingActivity;
                            }
                            v0_22.setClass(v2_2, v7_7);
                        } else {
                            v0_22.setClass(v4_1.requireActivity(), com.yunke.helper.ui.materialHome.aiWork.AiWechatVideoCommentSettingActivity);
                        }
                        this.a.startActivity(v0_22);
                        return;
                    } else {
                    }
                case -1668534646:
                    if (p7.equals("locality_tiktok_extension_guest_type")) {
                        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v7_4;
                        android.content.Intent v0_18 = new android.content.Intent();
                        Class v1_2 = this.a;
                        v0_18.putExtra("fromLocalityPage", 1);
                        Class v1_3 = v1_2.requireActivity();
                        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7, "locality_tiktok_extension_guest_type")) {
                            v7_4 = com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity;
                        } else {
                            v7_4 = com.yunke.helper.ui.tiktok.TiktokTokerVideoActivity;
                        }
                        v0_18.setClass(v1_3, v7_4);
                        this.a.startActivity(v0_18);
                        return;
                    } else {
                    }
                case -1249105629:
                    if (p7.equals("locality_xhs_video_interaction_type")) {
                    } else {
                    }
                    break;
                case -379223043:
                    if (p7.equals("locality_xhs_send_video_type")) {
                        android.content.Intent v0_12 = new android.content.Intent();
                        Class v1_0 = this.a;
                        v0_12.putExtra("sendType", p7);
                        v0_12.setClass(v1_0.requireActivity(), com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity);
                        this.a.startActivity(v0_12);
                        return;
                    } else {
                    }
                case 94269416:
                    if (p7.equals("locality_wechat_video_interaction_type")) {
                    } else {
                    }
                    break;
                case 141369560:
                    if (p7.equals("locality_wechat_send_video_type")) {
                        v0_12 = new android.content.Intent();
                        v1_0 = this.a;
                        v0_12.putExtra("sendType", p7);
                        v0_12.setClass(v1_0.requireActivity(), com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity);
                        this.a.startActivity(v0_12);
                        return;
                    } else {
                    }
                case 611513305:
                    if (p7.equals("locality_xhs_extension_guest_type")) {
                    } else {
                    }
                    break;
                case 1917623980:
                    if (p7.equals("locality_tiktok_send_video_type")) {
                        v0_12 = new android.content.Intent();
                        v1_0 = this.a;
                        v0_12.putExtra("sendType", p7);
                        v0_12.setClass(v1_0.requireActivity(), com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity);
                        this.a.startActivity(v0_12);
                        return;
                    } else {
                    }
                default:
            }
            return;
        } else {
            com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v7_10 = this.a;
            android.content.Intent v0_23 = v7_10.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "requireContext()");
            v7_10.g0(v0_23, 7);
            return;
        }
    }
}
