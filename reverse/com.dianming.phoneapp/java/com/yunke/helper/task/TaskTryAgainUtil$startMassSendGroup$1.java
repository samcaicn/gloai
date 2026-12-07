package com.yunke.helper.task;
public final class TaskTryAgainUtil$startMassSendGroup$1 implements com.yunke.service.FilesCopyCallBack {
    final synthetic com.yunke.common.net.entity.OperationCacheEntity a;

    TaskTryAgainUtil$startMassSendGroup$1(com.yunke.common.net.entity.OperationCacheEntity p1)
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
        int v0_2;
        String v9 = this.a.getMessageType();
        String v4 = this.a.getLabelType();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v4)) {
            v0_2 = this.a.getSplit();
        } else {
            v0_2 = "";
        }
        String v3 = v0_2;
        int v0_4 = this.a.getAddStartIndex();
        int v1_1 = new java.util.ArrayList();
        java.util.Iterator v2_2 = new java.util.ArrayList();
        boolean v5_2 = this.a.getFilePath();
        if ((v5_2) && (v5_2.size() > 0)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", this.a.getMessageType())) {
                v2_2.clear();
            } else {
                v1_1.clear();
            }
            boolean v5_3 = v5_2.iterator();
            while (v5_3.hasNext()) {
                boolean v8_5 = new java.io.File(((String) v5_3.next()));
                if ((!v8_5.exists()) || (!v8_5.isFile())) {
                    break;
                }
                com.luck.picture.lib.entity.LocalMedia v7_2 = new com.luck.picture.lib.entity.LocalMedia();
                v7_2.setRealPath(v8_5.getPath());
                v7_2.setPath(v8_5.getPath());
                if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", this.a.getMessageType())) {
                    v2_2.add(v7_2);
                } else {
                    v1_1.add(v7_2);
                }
            }
        }
        boolean v5_5 = this.a.getMessage();
        com.luck.picture.lib.entity.LocalMedia v7_13 = this.a.getIntervalTime();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_13, "operationCacheEntity.intervalTime");
        com.luck.picture.lib.entity.LocalMedia v7_14 = Integer.parseInt(v7_13);
        String v10_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", v9)) {
            if (v2_2.size() > 0) {
                v10_1 = 1;
            }
        } else {
            if (v1_1.size() > 0) {
            }
        }
        int v1_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "addStartIndex");
        int v0_7 = Integer.parseInt(v0_4);
        boolean v8_12 = this.a.isFirstPhoto();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("图片", v9)) {
            v1_2 = v2_2.size();
        } else {
            v1_2 = v1_1.size();
        }
        com.yunke.helper.task.m4.V3(0, v5_5, v3, v4, v7_14, v10_1, v0_7, v8_12, v9, v1_2, 1, 0, this.a.getmSendList(), com.yunke.helper.task.TaskTryAgainUtil.a.o());
        return;
    }
}
