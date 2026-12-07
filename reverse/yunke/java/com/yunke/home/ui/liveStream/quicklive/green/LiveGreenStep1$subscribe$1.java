package com.yunke.home.ui.liveStream.quicklive.green;
final class LiveGreenStep1$subscribe$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 this$0;

    public LiveGreenStep1$subscribe$1(com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1 p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Integer) p1));
        return kotlin.l.a;
    }

    public final void invoke(Integer p7)
    {
        timber.log.Timber$a v0 = timber.log.Timber.a;
        java.io.File v1_38 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().r0();
        int v2_2 = new StringBuilder();
        v2_2.append("selectVideoCount:");
        v2_2.append(p7);
        v2_2.append("， isBackgroundVideoFromRemote：");
        v2_2.append(v1_38);
        String v3_3 = new Object[0];
        v0.a(v2_2.toString(), v3_3);
        String v3_2 = 0;
        boolean v4_0 = 1;
        if (!com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().r0()) {
            com.yunke.base.YKAppContext v5_7;
            java.io.File v1_26 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvLocalBackgroundVideo;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
            v1_26.b(p7.intValue());
            if (p7.intValue() < 0) {
                v5_7 = 0;
            } else {
                v5_7 = 1;
            }
            com.yunke.base.YKAppContext v5_9;
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvLocalBackgroundVideo.setEnabled(v5_7);
            if (p7.intValue() > 0) {
                v5_9 = 0;
            } else {
                v5_9 = 1;
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvRemoteBackgroundVideo.setEnabled(v5_9);
            if (p7.intValue() > 0) {
                v4_0 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvBackgroundImage.setEnabled(v4_0);
            java.io.File v1_41 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().H();
            if (v1_41 != null) {
                java.io.File v1_43 = ((com.yunke.home.model.response.VideoLibrary) kotlin.collections.CollectionsKt___CollectionsKt.d0(v1_41));
                if (v1_43 != null) {
                    v3_2 = v1_43.getUrl();
                }
            }
        } else {
            com.yunke.base.YKAppContext v5_13;
            java.io.File v1_46 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvRemoteBackgroundVideo;
            kotlin.jvm.internal.Intrinsics.checkNotNull(p7);
            v1_46.b(p7.intValue());
            if (p7.intValue() < 0) {
                v5_13 = 0;
            } else {
                v5_13 = 1;
            }
            com.yunke.base.YKAppContext v5_1;
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvRemoteBackgroundVideo.setEnabled(v5_13);
            if (p7.intValue() > 0) {
                v5_1 = 0;
            } else {
                v5_1 = 1;
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvLocalBackgroundVideo.setEnabled(v5_1);
            if (p7.intValue() > 0) {
                v4_0 = 0;
            }
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.d(this.this$0).cmvBackgroundImage.setEnabled(v4_0);
            java.io.File v1_10 = com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.e(this.this$0).T().H();
            if (v1_10 != null) {
                java.io.File v1_12 = ((com.yunke.home.model.response.VideoLibrary) kotlin.collections.CollectionsKt___CollectionsKt.d0(v1_10));
                if (v1_12 != null) {
                    v3_2 = v1_12.getUrl();
                }
            }
            if ((v3_2 != null) && (v3_2.length() != 0)) {
                java.io.File v1_15 = new java.io.File(com.yunke.base.utils.TaskFileDirUtil.a.a(com.yunke.base.YKAppContext.Companion.getContext(), v3_2));
                if (v1_15.exists()) {
                    v3_2 = v1_15.getAbsolutePath();
                }
            }
        }
        if (p7.intValue() <= 0) {
            com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.g(this.this$0);
            return;
        } else {
            int v7_3 = new StringBuilder();
            v7_3.append("url:");
            v7_3.append(v3_2);
            java.io.File v1_17 = new Object[0];
            v0.a(v7_3.toString(), v1_17);
            if ((v3_2 != null) && (v3_2.length() != 0)) {
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.c(this.this$0, v3_2);
                return;
            } else {
                com.yunke.home.ui.liveStream.quicklive.green.LiveGreenStep1.g(this.this$0);
                return;
            }
        }
    }
}
