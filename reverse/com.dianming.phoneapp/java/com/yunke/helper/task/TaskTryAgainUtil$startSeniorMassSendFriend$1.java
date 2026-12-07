package com.yunke.helper.task;
public final class TaskTryAgainUtil$startSeniorMassSendFriend$1 implements com.yunke.service.FilesCopyCallBack {
    final synthetic com.yunke.common.net.entity.OperationCacheEntity a;

    TaskTryAgainUtil$startSeniorMassSendFriend$1(com.yunke.common.net.entity.OperationCacheEntity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.util.j.a("startSeniorMassSendFriend===", "重试失败");
        return;
    }

    public void b()
    {
        com.yunke.helper.task.TaskTryAgainUtil v1_5 = this.a.getAddStartIndex();
        String v2_1 = this.a.getRemark();
        String v15 = this.a.getMessageType();
        String v10 = this.a.getLabelType();
        java.util.ArrayList v3_2 = new java.util.ArrayList();
        int v4_2 = new java.util.ArrayList();
        int v5_2 = this.a.getFilePath();
        if ((v5_2 != 0) && (v5_2.size() > 0)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", this.a.getMessageType())) {
                v4_2.clear();
            } else {
                v3_2.clear();
            }
            int v5_3 = v5_2.iterator();
            while (v5_3.hasNext()) {
                boolean v8_5 = new java.io.File(((String) v5_3.next()));
                if ((!v8_5.exists()) || (!v8_5.isFile())) {
                    break;
                }
                String v7_2 = new com.luck.picture.lib.entity.LocalMedia();
                v7_2.setRealPath(v8_5.getPath());
                v7_2.setPath(v8_5.getPath());
                if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", this.a.getMessageType())) {
                    v4_2.add(v7_2);
                } else {
                    v3_2.add(v7_2);
                }
            }
        }
        boolean v8_6;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v10)) {
            v8_6 = this.a.getSplit();
        } else {
            v8_6 = "";
        }
        boolean v13;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("1", v10)) {
            v13 = "";
        } else {
            v13 = this.a.getSplit();
        }
        int v5_13 = this.a.getMessage();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "addStartIndex");
        String v9_2 = Integer.parseInt(v1_5);
        com.yunke.helper.task.TaskTryAgainUtil v1_7 = this.a.getIntervalTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "operationCacheEntity.intervalTime");
        int v11_1 = Integer.parseInt(v1_7);
        int v12 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", v15)) {
            if (v4_2.size() > 0) {
                v12 = 1;
            }
        } else {
            if (v3_2.size() > 0) {
            }
        }
        com.yunke.helper.task.TaskTryAgainUtil v1_1;
        boolean v14_1 = this.a.isFirstPhoto();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", v15)) {
            v1_1 = v4_2.size();
        } else {
            v1_1 = v3_2.size();
        }
        String v19;
        if (!android.text.TextUtils.isEmpty(v2_1)) {
            v19 = v2_1;
        } else {
            v19 = "";
        }
        com.yunke.helper.task.m4.C4(0, 0, 0, v5_13, v8_6, v9_2, v10, v11_1, v12, v13, v14_1, v15, v1_1, 1, 0, v19, this.a.getmSendList(), com.yunke.helper.task.TaskTryAgainUtil.a.o());
        return;
    }
}
