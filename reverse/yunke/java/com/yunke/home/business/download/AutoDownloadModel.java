package com.yunke.home.business.download;
public final class AutoDownloadModel {
    public final kotlin.c a;

    public AutoDownloadModel()
    {
        this.a = kotlin.d.a(com.yunke.home.business.download.AutoDownloadModel$liveTaskDao$2.INSTANCE);
        return;
    }

    public static final synthetic void a(com.yunke.home.business.download.AutoDownloadModel p0, String p1, String p2)
    {
        p0.c(p1, p2);
        return;
    }

    public static final synthetic com.yunke.home.model.db.livetask.LiveTaskDao b(com.yunke.home.business.download.AutoDownloadModel p0)
    {
        return p0.e();
    }

    public final void c(String p3, String p4)
    {
        try {
            if (!kotlin.text.t.F(p4, "https://hlsflv-liveshow", 0, 2, 0)) {
                if (!kotlin.text.t.F(p4, "https://flv-digital", 0, 2, 0)) {
                    com.yunke.home.business.download.oss.OSSDownloadManager.Companion.getInstance().c(p4, new com.yunke.home.business.download.AutoDownloadModel$a());
                    Object[] v0_3 = new StringBuilder();
                    v0_3.append("添加下载任务:");
                    v0_3.append(p4);
                    Object[] v0_5 = new Object[0];
                    timber.log.Timber.a.a(v0_3.toString(), v0_5);
                    return;
                } else {
                }
            } else {
            }
        } catch (com.yunke.api.live.model.excetions.FileExistsException) {
        } catch (timber.log.Timber$a v3_5) {
            Object[] v2_2 = new Object[0];
            timber.log.Timber.a.t(v3_5, "onFailure", v2_2);
        } catch (Object[] v2_1) {
            timber.log.Timber.a.s(v2_1);
        }
        return;
    }

    public final Object d(kotlin.coroutines.c p4)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.business.download.AutoDownloadModel$downloadAllTask$2(this, 0), p4);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final com.yunke.home.model.db.livetask.LiveTaskDao e()
    {
        return ((com.yunke.home.model.db.livetask.LiveTaskDao) this.a.getValue());
    }

    public final void f(com.yunke.api.live.model.CurrentTaskResponse p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "currentTaskResponse");
        if ((p6.isLocalTask() != 1) && (p6.getEndTime() > System.currentTimeMillis())) {
            Object[] v0_3 = new java.util.HashSet();
            java.util.Iterator v1_0 = p6.getBackVideo();
            if (v1_0 != null) {
                java.util.Iterator v1_1 = v1_0.iterator();
                while (v1_1.hasNext()) {
                    String v2_8 = ((com.yunke.api.live.model.VideoInfo) v1_1.next());
                    if (v0_3.add(v2_8.getRealSourceUrl())) {
                        this.c(v2_8.getId(), v2_8.getRealSourceUrl());
                    }
                }
            }
            java.util.Iterator v1_2 = p6.getFrontVideo();
            if (v1_2 != null) {
                java.util.Iterator v1_3 = v1_2.iterator();
                while (v1_3.hasNext()) {
                    String v2_5 = ((com.yunke.api.live.model.VideoInfo) v1_3.next());
                    if (v0_3.add(v2_5.getRealSourceUrl())) {
                        this.c(v2_5.getId(), v2_5.getRealSourceUrl());
                    }
                }
            }
            java.util.Iterator v1_4 = p6.getMusicAudio();
            if (v1_4 != null) {
                java.util.Iterator v1_5 = v1_4.iterator();
                while (v1_5.hasNext()) {
                    String v2_2 = ((com.yunke.api.live.model.AudioInfo) v1_5.next());
                    if (v0_3.add(v2_2.getRealSourceUrl())) {
                        this.c(v2_2.getId(), v2_2.getRealSourceUrl());
                    }
                }
            }
            java.util.Iterator v1_6 = p6.getAudio();
            if (v1_6 != null) {
                java.util.Iterator v1_8 = v1_6.iterator();
                while (v1_8.hasNext()) {
                    String v2_21 = ((com.yunke.api.live.model.AudioInfo) v1_8.next());
                    if (v0_3.add(v2_21.getRealSourceUrl())) {
                        this.c(v2_21.getId(), v2_21.getRealSourceUrl());
                    }
                }
            }
            timber.log.Timber$a v6_1 = p6.getRoom();
            if (v6_1 != null) {
                timber.log.Timber$a v6_2 = v6_1.getRoomConfigMap();
                if (v6_2 != null) {
                    timber.log.Timber$a v6_3 = v6_2.getComponents();
                    if (v6_3 != null) {
                        try {
                            timber.log.Timber$a v6_5 = com.yunke.base.utils.ComponentParser.a.d(v6_3).iterator();
                        } catch (Exception v5_1) {
                            Object[] v0_7 = new Object[0];
                            timber.log.Timber.a.t(v5_1, "解析roomConfigMap中的视频组件失败", v0_7);
                        }
                        while (v6_5.hasNext()) {
                            java.util.Iterator v1_12 = ((com.yunke.api.studio.model.BaseComponent) v6_5.next());
                            if ((v1_12 instanceof com.yunke.api.studio.model.VideoComponent)) {
                                java.util.Iterator v1_15 = ((com.yunke.api.studio.model.VideoComponent) v1_12).getVideoList().iterator();
                                while (v1_15.hasNext()) {
                                    String v2_17 = ((com.yunke.api.live.model.VideoInfo) v1_15.next());
                                    String v3_10 = v2_17.getRealSourceUrl();
                                    if (v0_3.add(v3_10)) {
                                        this.c(v2_17.getId(), v3_10);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
