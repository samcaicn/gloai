package com.yunke.home.data;
public abstract class j {

    public static final com.yunke.api.live.model.TaskInfo a(com.yunke.api.live.model.CurrentTaskResponse p61, boolean p62)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p61, "<this>");
        String v2_9 = 0;
        if ((p61.isLiveTask()) || (kotlin.jvm.internal.Intrinsics.areEqual(p61.getPlatform(), com.yunke.api.live.model.LivePlatform.DY.getNameStr()))) {
            int v19_0 = com.yunke.api.live.model.LiveTypeKt.intToLiveType(p61.getType());
            timber.log.Timber$a v0_10 = p61.getBackVideo();
            com.yunke.api.live.model.TaskInfo v3_2 = 1000;
            if (v0_10 != null) {
                timber.log.Timber$a v0_14 = v0_10.iterator();
                while (v0_14.hasNext()) {
                    float v5_25 = ((com.yunke.api.live.model.VideoInfo) v0_14.next());
                    v5_25.setDuration((((long) p61.getDuration()) * 1000));
                    java.util.Iterator v6_25 = v5_25.getMaterialId();
                    if (v6_25 == null) {
                        v6_25 = v5_25.getId();
                    }
                    v5_25.setId(v6_25);
                }
            }
            timber.log.Timber$a v0_20 = p61.getFrontVideo();
            if (v0_20 != null) {
                timber.log.Timber$a v0_24 = v0_20.iterator();
                while (v0_24.hasNext()) {
                    float v5_23 = ((com.yunke.api.live.model.VideoInfo) v0_24.next());
                    v5_23.setDuration((((long) p61.getDuration()) * 1000));
                    java.util.Iterator v6_21 = v5_23.getMaterialId();
                    if (v6_21 == null) {
                        v6_21 = v5_23.getId();
                    }
                    v5_23.setId(v6_21);
                }
            }
            timber.log.Timber$a v0_32 = p61.getAudio();
            if (v0_32 != null) {
                timber.log.Timber$a v0_38 = v0_32.iterator();
                while (v0_38.hasNext()) {
                    float v5_21 = ((com.yunke.api.live.model.AudioInfo) v0_38.next());
                    v5_21.setDuration((((long) p61.getDuration()) * 1000));
                    java.util.Iterator v6_17 = v5_21.getMaterialId();
                    if (v6_17 == null) {
                        v6_17 = v5_21.getId();
                    }
                    v5_21.setId(v6_17);
                }
            }
            timber.log.Timber$a v0_42 = p61.getMusicAudio();
            if (v0_42 != null) {
                timber.log.Timber$a v0_45 = v0_42.iterator();
                while (v0_45.hasNext()) {
                    float v5_18 = ((com.yunke.api.live.model.AudioInfo) v0_45.next());
                    v5_18.setDuration((((long) p61.getDuration()) * 1000));
                    java.util.Iterator v6_13 = v5_18.getMaterialId();
                    if (v6_13 == null) {
                        v6_13 = v5_18.getId();
                    }
                    v5_18.setId(v6_13);
                }
            }
            timber.log.Timber$a v0_51 = com.yunke.api.live.model.AudioSourceType.BACK;
            float v5_16 = com.yunke.home.data.j$a.a[v19_0.ordinal()];
            String v9_8 = 1;
            if (v5_16 == 1) {
                float v5_20 = p61.getAudio();
                if ((v5_20 != 0) && (!v5_20.isEmpty())) {
                    v0_51 = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                }
            } else {
                if (v5_16 == 2) {
                    v0_51 = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                } else {
                    if ((v5_16 == 3) || (v5_16 == 4)) {
                        float v5_27 = p61.getAudio();
                        if ((v5_27 != 0) && (!v5_27.isEmpty())) {
                            v0_51 = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                        }
                    } else {
                        if (v5_16 == 5) {
                            float v5_29 = p61.getAudio();
                            if ((v5_29 != 0) && (!v5_29.isEmpty())) {
                                v0_51 = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                            } else {
                                float v5_31 = p61.getAudioSourceType();
                                if (v5_31 != 1) {
                                    if (v5_31 == 2) {
                                        v0_51 = com.yunke.api.live.model.AudioSourceType.FRONT;
                                    } else {
                                        if (v5_31 == 3) {
                                            v0_51 = com.yunke.api.live.model.AudioSourceType.CUSTOM;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            com.yunke.api.live.model.AudioSourceType v27 = v0_51;
            timber.log.Timber$a v0_1 = p61.getStart();
            float v5_0 = p61.getEnd();
            if ((v0_1 == null) || (v0_1.length() == 0)) {
                timber.log.Timber$a v0_2 = java.util.Calendar.getInstance();
                v0_2.add(11, 24);
                float v5_2 = com.yunke.api.live.model.TaskInfo.Companion;
                com.yunke.api.live.model.LiveLayerConfigCreator v10_3 = v5_2.getDateFormat().format(new java.util.Date());
                v5_0 = v5_2.getDateFormat().format(v0_2.getTime());
                v0_1 = v10_3;
            }
            com.yunke.api.live.model.MixWindowParam v11_2;
            if (p61.getRecordingVolume() == null) {
                v11_2 = 0;
            } else {
                com.yunke.api.live.model.LiveLayerConfigCreator v10_5 = p61.getRecordingVolume();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_5);
                v11_2 = Float.valueOf((((float) v10_5.intValue()) / 1120403456));
            }
            com.yunke.api.live.model.LiveLayerConfigCreator v10_11;
            com.yunke.api.live.model.LiveLayerConfigCreator v10_10 = p61.getFrameProportion();
            if (v10_10 == 1) {
                v10_11 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
            } else {
                if (v10_10 == 2) {
                    v10_11 = com.yunke.api.live.model.RatioType.RATIO_4_3;
                } else {
                    v10_11 = com.yunke.api.live.model.RatioType.RATIO_SOURCE;
                }
            }
            int v16_0;
            int v25_0;
            int v40_0;
            int v34_0 = v10_11;
            com.yunke.api.live.model.LiveLayerConfigCreator v10_13 = new java.util.HashMap();
            java.util.List v12_0 = p61.getTaskSceneDetails();
            if (v12_0 == null) {
                v25_0 = v0_1;
                v40_0 = 0;
                v16_0 = 1000;
            } else {
                java.util.List v12_1 = v12_0.iterator();
                while (v12_1.hasNext()) {
                    int v14_6 = ((com.yunke.api.live.model.PasterDetail) v12_1.next());
                    int v40_1 = v2_9;
                    String v2_11 = com.android.lib.base.utils.e.b(v14_6.getScene().getSceneConfig(), "screen_resolution_width");
                    int v16_5 = v3_2;
                    com.yunke.api.live.model.TaskInfo v3_6 = com.android.lib.base.utils.e.b(v14_6.getScene().getSceneConfig(), "screen_resolution_height");
                    String v4_13 = new java.util.ArrayList();
                    boolean v15_9 = v14_6.getScene().getContents();
                    if (v15_9.size() > v9_8) {
                        kotlin.collections.s.w(v15_9, new com.yunke.home.data.j$b());
                    }
                    float v13_10 = v14_6.getScene().getContents().iterator();
                    boolean v15_10 = 0;
                    while (v13_10.hasNext()) {
                        int v20_4 = ((com.yunke.api.live.model.SceneDetail) v13_10.next());
                        java.util.Iterator v6_5 = com.android.lib.base.utils.e.b(v20_4.getConfig(), "x");
                        com.yunke.api.live.model.VideoInfo v7_14 = com.android.lib.base.utils.e.b(v20_4.getConfig(), "y");
                        boolean v8_21 = com.android.lib.base.utils.e.b(v20_4.getConfig(), "width");
                        int v25_3 = v0_1;
                        timber.log.Timber$a v0_53 = com.android.lib.base.utils.e.b(v20_4.getConfig(), "height");
                        String v9_11 = ((float) v8_21);
                        float v48 = ((v9_11 / 1073741824) + ((float) v6_5));
                        java.util.Iterator v6_8 = ((float) v0_53);
                        float v49 = ((v6_8 / 1073741824) + ((float) v7_14));
                        int v47 = v0_53;
                        timber.log.Timber$a v0_55 = kotlin.text.t.s(v20_4.getImageUrl(), ".gif", 1);
                        com.yunke.api.live.model.VideoInfo v7_17 = (v15_10 + 1);
                        String v42 = String.valueOf(v15_10);
                        boolean v15_11 = v20_4.getName();
                        if (!v15_11) {
                            v15_11 = String.valueOf(v7_17);
                        }
                        timber.log.Timber$a v0_56;
                        if (v20_4.getType() != 1) {
                            if (v0_55 == null) {
                                v0_56 = "image";
                            } else {
                                v0_56 = "gif";
                            }
                        } else {
                            v0_56 = "background";
                        }
                        int v54;
                        if (v20_4.getType() != 1) {
                            v54 = 0;
                        } else {
                            v54 = 1;
                        }
                        int v58;
                        if (v20_4.getType() != 1) {
                            v58 = 0;
                        } else {
                            v58 = 1;
                        }
                        v4_13.add(new com.yunke.api.live.model.LayerConfigInfo(v42, v15_11, v0_56, v20_4.getImageUrl(), v8_21, v47, v48, v49, v9_11, v6_8, v20_4.getRotate(), 0, v54, 0, 0, 0, v58, 59392, 0));
                        v15_10 = v7_17;
                        v0_1 = v25_3;
                        com.yunke.api.live.model.VideoInfo v7 = 3;
                        String v9 = 1;
                    }
                    int v25_2 = v0_1;
                    timber.log.Timber$a v0_47 = new com.yunke.api.live.model.LayerConfigScene(v4_13, v2_11, v3_6, v14_6.getDuration());
                    Object[] v1_12 = ((java.util.List) v10_13.get(v14_6.getMaterialId()));
                    if (v1_12 == null) {
                        v10_13.put(v14_6.getMaterialId(), kotlin.collections.o.o(new com.yunke.api.live.model.LayerConfigScene[] {v0_47})));
                    } else {
                        v1_12.add(v0_47);
                    }
                    v3_2 = v16_5;
                    v0_1 = v25_2;
                    v2_9 = v40_1;
                    v7 = 3;
                    v9_8 = 1;
                }
                v25_0 = v0_1;
                v40_0 = v2_9;
                v16_0 = v3_2;
            }
            java.util.Iterator v6_0;
            timber.log.Timber$a v0_6 = v5_0;
            String v4_0 = p61.getTaskNumber();
            if (v25_0 != 0) {
                v6_0 = v25_0;
            } else {
                v6_0 = "";
            }
            com.yunke.api.live.model.VideoInfo v7_0;
            if (v0_6 != null) {
                v7_0 = v0_6;
            } else {
                v7_0 = "";
            }
            boolean v15_0;
            boolean v8_0 = (((long) p61.getDuration()) * v16_0);
            timber.log.Timber$a v0_9 = v10_13;
            com.yunke.api.live.model.LiveLayerConfigCreator v10_14 = p61.getLiveRadio();
            if (p61.isLocalTask() != 1) {
                v15_0 = 0;
            } else {
                v15_0 = 1;
            }
            java.util.List v30_0;
            int v17_0 = p61.getTitle();
            timber.log.Timber$a v18_0 = p61.getPortrait();
            int v16_1 = com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(p61.getPlatform());
            if (!v0_9.isEmpty()) {
                v30_0 = v0_9;
            } else {
                v30_0 = v40_0;
            }
            com.yunke.api.live.model.TaskInfo v3_1;
            timber.log.Timber$a v0_12;
            timber.log.Timber$a v0_11 = p61.getTimeFollow();
            if (v0_11 == 1) {
                v3_1 = 2;
                v0_12 = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
            } else {
                v3_1 = 2;
                if (v0_11 == 2) {
                    v0_12 = com.yunke.api.live.model.DurationUseType.USE_AUDIO_DURATION;
                } else {
                    if (v0_11 == 3) {
                        v0_12 = com.yunke.api.live.model.DurationUseType.CUSTOM;
                    } else {
                        if (v0_11 == 4) {
                            v0_12 = com.yunke.api.live.model.DurationUseType.USE_FRONT_VIDEO_DURATION;
                        } else {
                            v0_12 = com.yunke.api.live.model.DurationUseType.USE_BACK_VIDEO_DURATION;
                        }
                    }
                }
            }
            timber.log.Timber$a v0_13 = v3_1;
            com.yunke.api.live.model.TaskInfo v3_4 = new com.yunke.api.live.model.TaskInfo(v4_0, v6_0, v7_0, v8_0, v10_14, v11_2, 0, 0, "", v15_0, v16_1, v17_0, v18_0, v19_0, 0, 0, 0, 0, 0, 0, v0_12, v27, v34_0, 0, v30_0, 9420992, 0);
            if (p61.isLiveTask()) {
                if (!v3_4.isLiveVideo()) {
                    if (!v3_4.isLiveAction()) {
                        if (!v3_4.isLiveMix()) {
                            if (v3_4.isLiveGreen()) {
                                com.yunke.api.live.model.MixWindowParam v29_1;
                                String v4_6 = p61.getTaskPictureInPicture();
                                if (v4_6 == null) {
                                    v29_1 = v40_0;
                                } else {
                                    timber.log.Timber$a v0_17;
                                    if (v4_6.getGreenMatting() != 1) {
                                        v0_17 = com.yunke.api.live.model.GreenMattingType.NONE;
                                    } else {
                                        v0_17 = com.yunke.api.live.model.GreenMattingType.GREEN_MATTING;
                                    }
                                    v29_1 = new com.yunke.api.live.model.MixWindowParam(((float) v4_6.getWidth()), ((float) v4_6.getHeight()), (((float) v4_6.getPosY()) + ((float) (v4_6.getHeight() / v0_13))), ((((float) 1080) - ((float) v4_6.getPosX())) - ((float) (v4_6.getWidth() / v0_13))), ((float) v4_6.getRotation()), v0_17, kotlin.jvm.internal.Intrinsics.areEqual(v4_6.getCamera(), "back"), 1);
                                }
                                if (v29_1 == null) {
                                    if (p62) {
                                        Object[] v1_4 = new Object[0];
                                        timber.log.Timber.a.r("抠绿未配置画中画", v1_4);
                                    }
                                    return v40_0;
                                } else {
                                    timber.log.Timber$a v0_22;
                                    java.util.List v30_1 = p61.getFrontVideo();
                                    if (v30_1 == null) {
                                        v0_22 = v40_0;
                                    } else {
                                        v3_4.setLiveGreenLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildLiveGreenConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE, v29_1, v30_1, p61.getBackVideo(), p61.getAudio(), p61.getMusicAudio(), 0, p61.getTaskSceneDetail(), 0, v34_0, 160, 0));
                                        v0_22 = kotlin.l.a;
                                    }
                                    if (v0_22 == null) {
                                        if (p62) {
                                            Object[] v1_5 = new Object[0];
                                            timber.log.Timber.a.r("未配置绿幕视频", v1_5);
                                        }
                                        return v40_0;
                                    }
                                }
                            }
                        } else {
                            com.yunke.api.live.model.MixWindowParam v11_5;
                            String v4_7 = p61.getTaskPictureInPicture();
                            if (v4_7 == null) {
                                v11_5 = v40_0;
                            } else {
                                timber.log.Timber$a v0_28;
                                if (v4_7.getGreenMatting() != 1) {
                                    v0_28 = com.yunke.api.live.model.GreenMattingType.NONE;
                                } else {
                                    v0_28 = com.yunke.api.live.model.GreenMattingType.GREEN_MATTING;
                                }
                                v11_5 = new com.yunke.api.live.model.MixWindowParam(((float) v4_7.getWidth()), ((float) v4_7.getHeight()), (((float) v4_7.getPosY()) + ((float) (v4_7.getHeight() / v0_13))), ((((float) 1080) - ((float) v4_7.getPosX())) - ((float) (v4_7.getWidth() / v0_13))), ((float) v4_7.getRotation()), v0_28, kotlin.jvm.internal.Intrinsics.areEqual(v4_7.getCamera(), "back"), 1);
                            }
                            if (v11_5 == null) {
                                if (p62) {
                                    Object[] v1_6 = new Object[0];
                                    timber.log.Timber.a.r("未配置画中画", v1_6);
                                }
                                return v40_0;
                            } else {
                                timber.log.Timber$a v0_33;
                                java.util.List v12_7 = p61.getBackVideo();
                                if (v12_7 == null) {
                                    v0_33 = v40_0;
                                } else {
                                    timber.log.Timber$a v0_35 = new java.util.HashMap();
                                    String v2_7 = p61.getMaterialKeywords();
                                    if (v2_7 != null) {
                                        String v2_8 = v2_7.iterator();
                                        while (v2_8.hasNext()) {
                                            String v4_10 = ((com.yunke.api.live.model.PipKeyword) v2_8.next());
                                            java.util.Iterator v6_2 = v12_7.iterator();
                                            while (v6_2.hasNext()) {
                                                com.yunke.api.live.model.VideoInfo v7_9 = v6_2.next();
                                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.api.live.model.VideoInfo) v7_9).getMaterialId(), v4_10.getMaterialId())) {
                                                }
                                                com.yunke.api.live.model.VideoInfo v7_10 = ((com.yunke.api.live.model.VideoInfo) v7_9);
                                                if (v7_10 != null) {
                                                    v0_35.put(v4_10.getKeyword(), v7_10);
                                                }
                                                if (v0_33 == null) {
                                                    if (p62) {
                                                        Object[] v1_7 = new Object[0];
                                                        timber.log.Timber.a.r("未配置视频", v1_7);
                                                    }
                                                    return v40_0;
                                                }
                                                return v3_4;
                                            }
                                            v7_9 = v40_0;
                                        }
                                    }
                                    v3_4.setLiveMixLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildMixConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE, v11_5, v12_7, p61.getAudio(), 0, 0, p61.getTaskSceneDetail(), 0, v0_35, 0, 344, 0));
                                    v0_33 = kotlin.l.a;
                                }
                            }
                        }
                    } else {
                        v3_4.setLiveActionLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildLiveActionConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE, p61.getAudio(), p61.getMusicAudio(), 0, p61.getTaskSceneDetail(), 0, 20, 0));
                        return v3_4;
                    }
                } else {
                    timber.log.Timber$a v0_41;
                    com.yunke.api.live.model.MixWindowParam v29_2 = p61.getBackVideo();
                    if (v29_2 == null) {
                        v0_41 = v40_0;
                    } else {
                        v3_4.setLiveVideoLayerConfig(com.yunke.api.live.model.LiveLayerConfigCreator.buildLiveVideoConfig$default(com.yunke.api.live.model.LiveLayerConfigCreator.INSTANCE, v29_2, p61.getAudio(), p61.getMusicAudio(), 0, p61.getTaskSceneDetail(), v34_0, 0, 72, 0));
                        v0_41 = kotlin.l.a;
                    }
                    if (v0_41 == null) {
                        if (p62) {
                            Object[] v1_8 = new Object[0];
                            timber.log.Timber.a.r("未配置视频", v1_8);
                        }
                        return v40_0;
                    }
                }
            }
            return v3_4;
        } else {
            return 0;
        }
    }

    public static synthetic com.yunke.api.live.model.TaskInfo b(com.yunke.api.live.model.CurrentTaskResponse p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        return com.yunke.home.data.j.a(p0, p1);
    }
}
