package com.yunke.helper.action;
public class ActionMyCard implements com.yunke.helper.action.Action {

    public ActionMyCard()
    {
        return;
    }

    public void a(android.view.accessibility.AccessibilityEvent p22)
    {
        retrofit2.Call v0_6 = com.yunke.helper.accessibility.n.O(com.yunke.helper.util.WechatUI.ID_ANDROID_LIST_VIEW);
        String v4_3 = 0;
        int v5_0 = 0;
        if (!com.yunke.helper.task.TaskId.assertTaskId(76)) {
            com.yunke.common.net.entity.FileEntity v1_2 = 0;
            while (v1_2 < v0_6.getChildCount()) {
                android.view.accessibility.AccessibilityNodeInfo v7_2 = v0_6.getChild(v1_2);
                boolean v8_4 = com.yunke.helper.accessibility.n.S(v7_2, "昵称");
                String v9_1 = com.yunke.helper.accessibility.n.S(v7_2, "微信号");
                com.yunke.common.net.request.UpWeCard v10_2 = com.yunke.helper.accessibility.n.S(v7_2, "更多");
                if (!v8_4) {
                    if (v9_1 != null) {
                        android.view.accessibility.AccessibilityNodeInfo v7_4 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v7_2, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT));
                        if (!android.text.TextUtils.isEmpty(v7_4)) {
                            com.yunke.helper.a0.n().O(v7_4);
                            if (!android.text.TextUtils.equals(v7_4, com.yunke.common.utils.b0.h("current_wechat_id", 0))) {
                                com.yunke.common.utils.b0.q("kry_backup_copy", 0);
                            }
                            com.yunke.common.utils.b0.s("current_wechat_id", v7_4);
                            com.yunke.helper.task.data.x0.s(v7_4);
                            v1_2++;
                        }
                    }
                    if (v10_2 != null) {
                        com.yunke.helper.accessibility.n.N0(v10_2);
                        return;
                    }
                } else {
                    boolean v8_9 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v7_2, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT));
                    if (android.text.TextUtils.isEmpty(v8_9)) {
                    } else {
                        com.yunke.helper.task.data.x0.o(v8_9);
                    }
                }
            }
        } else {
            com.yunke.common.net.entity.FileEntity v1_42 = new java.io.File("/storage/emulated/0/Pictures/WeiXin");
            v1_42.getParent();
            com.yunke.helper.action.ActionMyCard v6_11 = com.yunke.helper.task.data.x0.c();
            if (v6_11 == null) {
                com.yunke.helper.accessibility.n.O0(com.yunke.helper.util.WechatUI.ID_MY_HEAD_PICTURE);
                com.yunke.helper.task.data.x0.n();
            } else {
                if (v6_11 == 1) {
                    if (v1_42.exists()) {
                        com.yunke.common.net.entity.FileEntity v1_43 = v1_42.listFiles();
                        String v4_4 = 0;
                        while (v4_4 < v1_43.length) {
                            String v9_6 = v1_43[v4_4];
                            if (com.yunke.helper.task.data.x0.j(v9_6.getAbsolutePath())) {
                                v4_4++;
                            } else {
                                v9_6.getAbsolutePath();
                                com.yunke.helper.task.data.x0.m("head", v9_6.getAbsolutePath());
                                com.yunke.helper.task.data.x0.a(v9_6.getAbsolutePath());
                                break;
                            }
                        }
                    }
                    while ((v0_6 != null) && (v5_0 < v0_6.getChildCount())) {
                        com.yunke.common.net.entity.FileEntity v1_1 = v0_6.getChild(v5_0);
                        String v3_0 = com.yunke.helper.accessibility.n.S(v1_1, "微信号");
                        String v4_1 = com.yunke.helper.accessibility.n.S(v1_1, "二维码名片");
                        if (v3_0 == null) {
                            if (v4_1 != null) {
                                com.yunke.helper.accessibility.n.N0(v1_1);
                                com.yunke.helper.task.data.x0.n();
                                break;
                            }
                        } else {
                            String v3_3 = com.yunke.helper.accessibility.n.g0(com.yunke.helper.accessibility.n.N(v1_1, com.yunke.helper.util.WechatUI.ID_ADDRESS_TEXT));
                            if (android.text.TextUtils.isEmpty(v3_3)) {
                            } else {
                                com.yunke.helper.task.data.x0.m("wxCode", v3_3);
                            }
                        }
                        v5_0++;
                    }
                } else {
                    if (v6_11 == 2) {
                        if ((v1_42.exists()) && (v1_42.listFiles() != null)) {
                            com.yunke.common.net.entity.FileEntity v1_3 = v1_42.listFiles();
                            String v4_2 = 0;
                            while (v4_2 < v1_3.length) {
                                android.view.accessibility.AccessibilityNodeInfo v7_0 = v1_3[v4_2];
                                if (com.yunke.helper.task.data.x0.j(v7_0.getAbsolutePath())) {
                                    v4_2++;
                                } else {
                                    v7_0.getAbsolutePath();
                                    com.yunke.helper.task.data.x0.m("qr", v7_0.getAbsolutePath());
                                    com.yunke.helper.task.data.x0.a(v7_0.getAbsolutePath());
                                    break;
                                }
                            }
                        }
                        while ((v0_6 != null) && (v5_0 < v0_6.getChildCount())) {
                            com.yunke.common.net.entity.FileEntity v1_7 = v0_6.getChild(v5_0);
                            if (com.yunke.helper.accessibility.n.S(v1_7, "更多") == null) {
                                v5_0++;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v1_7);
                                com.yunke.helper.task.data.x0.n();
                                break;
                            }
                        }
                    } else {
                        if (v6_11 != 3) {
                            if (v6_11 == 4) {
                                String v17;
                                com.yunke.helper.w0.g();
                                com.yunke.helper.a0.n().p().c0("正在上传名片，请稍等");
                                com.yunke.helper.action.H.getInstance().updateOpreateTimeForward(20000);
                                retrofit2.Call v0_5 = com.yunke.helper.task.data.x0.b();
                                com.yunke.common.net.entity.FileEntity v1_14 = ((String) v0_5.get("head"));
                                try {
                                    if (v1_14 == null) {
                                        v17 = 0;
                                    } else {
                                        com.yunke.common.net.entity.FileEntity v1_22;
                                        com.yunke.helper.action.ActionMyCard v6_1 = new java.io.File(v1_14);
                                        com.yunke.common.net.entity.FileEntity v1_21 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).Y(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v6_1.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v6_1))).execute().body());
                                        if ((v1_21 == null) || (v1_21.getData() == null)) {
                                            v1_22 = 0;
                                        } else {
                                            v1_22 = ((com.yunke.common.net.entity.FileEntity) v1_21.getData()).getFilePath();
                                        }
                                        v17 = v1_22;
                                    }
                                } catch (Exception) {
                                }
                                com.yunke.common.net.entity.FileEntity v1_26 = ((String) v0_5.get("qr"));
                                try {
                                    if (v1_26 != null) {
                                        com.yunke.helper.action.ActionMyCard v6_8 = new java.io.File(v1_26);
                                        com.yunke.common.net.entity.FileEntity v1_33 = ((com.yunke.entity.YunkeDataEntity) ((com.yunke.common.net.g) com.yunke.common.module.update.NewVersionApkDownloadService.e().create(com.yunke.common.net.g)).Y(com.yunke.common.i.d().getUserId(), com.yunke.common.i.d().getToken(), okhttp3.MultipartBody$Part.createFormData("file", v6_8.getName(), okhttp3.RequestBody.create(okhttp3.MediaType.parse("*/*"), v6_8))).execute().body());
                                        if ((v1_33 != null) && (v1_33.getData() != null)) {
                                            v4_3 = ((com.yunke.common.net.entity.FileEntity) v1_33.getData()).getFilePath();
                                        }
                                    }
                                } catch (Exception) {
                                }
                                com.yunke.common.net.d.with().g0(new com.yunke.common.net.request.UpWeCard("", ((String) v0_5.get("wxCode")), ((String) v0_5.get("phone")), "", "", ((String) v0_5.get("message")), v17, v4_3, com.yunke.common.i.d().getUserId(), "")).enqueue(new com.yunke.helper.action.ActionMyCard$1(this));
                            }
                            return;
                        }
                        while ((v0_6 != null) && (v5_0 < v0_6.getChildCount())) {
                            com.yunke.common.net.entity.FileEntity v1_10 = v0_6.getChild(v5_0);
                            if (com.yunke.helper.accessibility.n.S(v1_10, "我的地址") == null) {
                                v5_0++;
                            } else {
                                com.yunke.helper.accessibility.n.N0(v1_10);
                                com.yunke.helper.task.data.x0.n();
                                break;
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
