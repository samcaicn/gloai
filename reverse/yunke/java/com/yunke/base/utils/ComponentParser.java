package com.yunke.base.utils;
public final class ComponentParser {
    public static final com.yunke.base.utils.ComponentParser a;

    static ComponentParser()
    {
        com.yunke.base.utils.ComponentParser.a = new com.yunke.base.utils.ComponentParser();
        return;
    }

    private ComponentParser()
    {
        return;
    }

    public final com.yunke.api.studio.model.StudioLiveConfig a(com.yunke.api.live.model.CurrentTaskResponse p35)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p35, "currentTaskResponse");
        com.yunke.api.live.model.RoomType v1_3 = p35.getRoom();
        if (v1_3 != null) {
            timber.log.Timber$a v3_1 = v1_3.getRoomConfigMap();
            if (v3_1 != null) {
                Exception v0_1 = 1080;
                try {
                    com.yunke.api.studio.model.StudioLiveConfig v4_0 = v3_1.getCanvasWidth();
                } catch (Exception) {
                    int v16 = v0_1;
                    Exception v0_11 = 1920;
                    try {
                        com.yunke.api.studio.model.StudioLiveConfig v4_2 = v3_1.getCanvasHeight();
                    } catch (Exception) {
                        int v17 = v0_11;
                        Exception v0_13 = 1;
                        try {
                            com.yunke.api.studio.model.StudioLiveConfig v4_5 = v3_1.isCoverEnabled();
                        } catch (Exception) {
                            int v13 = v0_13;
                            try {
                                Exception v0_14 = v3_1.getCoverSwitchMigrated();
                            } catch (Exception) {
                                String v14 = 0;
                                Exception v0_16 = v3_1.getCreateTime();
                                if (v0_16 == null) {
                                    String v5_8 = System.currentTimeMillis();
                                    long v18 = v5_8;
                                    Exception v0_17 = v3_1.getUpdateTime();
                                    if (v0_17 == null) {
                                        String v5_9 = System.currentTimeMillis();
                                        long v20 = v5_9;
                                        java.util.List v15 = this.d(v3_1.getComponents());
                                        try {
                                            Exception v0_19 = v3_1.getCustomDuration();
                                        } catch (Exception) {
                                            String v22 = 0;
                                            Exception v0_21 = v3_1.getCustomDuration();
                                            if (v0_21 == null) {
                                                String v23 = 0;
                                            } else {
                                                if (v0_21.length() <= 0) {
                                                } else {
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v0_21, "0")) {
                                                    } else {
                                                        v23 = v0_21;
                                                    }
                                                }
                                            }
                                            Exception v0_22 = v3_1.getCommentReplayItems();
                                            if (v0_22 == null) {
                                                Exception v0_23 = 0;
                                                int v27 = v0_23;
                                            } else {
                                                try {
                                                    v0_23 = ((java.util.List) this.b().fromJson(v0_22, new com.yunke.base.utils.ComponentParser$convertRoomToStudioLiveConfig$commentReplayItems$type$1().getType()));
                                                } catch (Exception v0_25) {
                                                    com.yunke.api.live.model.LivePlatform v7_0 = new Object[0];
                                                    timber.log.Timber.a.t(v0_25, "Failed to parse commentReplayItems", v7_0);
                                                    v27 = 0;
                                                }
                                            }
                                            try {
                                                Exception v0_2 = v3_1.isRemoteReply();
                                            } catch (Exception) {
                                                int v28 = 0;
                                                Exception v0_4 = 100;
                                                try {
                                                    String v5_0 = v3_1.getInteractionReplyVoiceRatio();
                                                } catch (Exception) {
                                                    int v29 = v0_4;
                                                    Exception v0_5 = 50;
                                                    try {
                                                        String v5_2 = v3_1.getUserActionReplyVoiceRatio();
                                                    } catch (Exception) {
                                                        int v30 = v0_5;
                                                        Exception v0_6 = v3_1.getRoomType();
                                                        if (v0_6 != null) {
                                                            Exception v0_7 = kotlin.text.s.l(v0_6);
                                                            if (v0_7 != null) {
                                                                Exception v0_8 = v0_7.intValue();
                                                                String v5_5 = com.yunke.api.live.model.RoomType.getEntries().iterator();
                                                            }
                                                        }
                                                        String v6_3 = com.yunke.api.live.model.RoomType.NORMAL;
                                                        com.yunke.api.live.model.RoomType v8 = v6_3;
                                                        Exception v0_9 = v3_1.getLiveScriptId();
                                                        if (v0_9 != null) {
                                                            kotlin.text.s.n(v0_9);
                                                        }
                                                        try {
                                                        } catch (Exception v0_10) {
                                                            com.yunke.api.live.model.RoomType v1_1 = 0;
                                                            com.yunke.api.live.model.RoomType v1_2 = new Object[v1_1];
                                                            timber.log.Timber.a.t(v0_10, "转换room为StudioLiveConfig失败", v1_2);
                                                            return 0;
                                                        }
                                                        String v5_7 = v1_3.getRoomId();
                                                        Exception v0_12 = v1_3.getName();
                                                        if (v0_12 == null) {
                                                            v0_12 = "";
                                                        }
                                                        v1_1 = 0;
                                                        try {
                                                            return new com.yunke.api.studio.model.StudioLiveConfig(v5_7, v0_12, com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(v1_3.getPlatform()), v8, 0, v1_3.getThumbnail(), v3_1.getBackgroundPath(), 0, v13, v14, v15, v16, v17, v18, v20, v22, v23, 0, 0, 0, v27, v28, v29, v30, 0, 17170432, 0);
                                                        } catch (Exception v0_10) {
                                                            v1_2 = new Object[v1_1];
                                                            timber.log.Timber.a.t(v0_10, "转换room为StudioLiveConfig失败", v1_2);
                                                            return 0;
                                                        }
                                                    }
                                                    if (v5_2 == null) {
                                                    } else {
                                                        String v5_3 = kotlin.text.s.l(v5_2);
                                                        if (v5_3 == null) {
                                                        } else {
                                                            v0_5 = v5_3.intValue();
                                                        }
                                                    }
                                                }
                                                if (v5_0 == null) {
                                                } else {
                                                    String v5_1 = kotlin.text.s.l(v5_0);
                                                    if (v5_1 == null) {
                                                    } else {
                                                        v0_4 = v5_1.intValue();
                                                    }
                                                }
                                            }
                                            if (v0_2 == null) {
                                                Exception v0_3 = 0;
                                            } else {
                                                v0_3 = Boolean.parseBoolean(v0_2);
                                            }
                                            v28 = v0_3;
                                        }
                                        if (v0_19 == null) {
                                            Exception v0_20 = 0;
                                        } else {
                                            v0_20 = Integer.parseInt(v0_19);
                                        }
                                        v22 = v0_20;
                                    } else {
                                        v5_9 = Long.parseLong(v0_17);
                                    }
                                } else {
                                    v5_8 = Long.parseLong(v0_16);
                                }
                            }
                            if (v0_14 == null) {
                                Exception v0_15 = 0;
                            } else {
                                v0_15 = Boolean.parseBoolean(v0_14);
                            }
                            v14 = v0_15;
                        }
                        if (v4_5 == null) {
                        } else {
                            v0_13 = Boolean.parseBoolean(v4_5);
                        }
                    }
                    if (v4_2 == null) {
                    } else {
                        v0_11 = Integer.parseInt(v4_2);
                    }
                }
                if (v4_0 == null) {
                } else {
                    v0_1 = Integer.parseInt(v4_0);
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final com.google.gson.Gson b()
    {
        this = com.android.sdk.net.core.json.GsonUtils.gson();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(this, "gson(...)");
        return this;
    }

    public final com.yunke.api.studio.model.BaseComponent c(com.google.gson.JsonObject p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "jsonObject");
        com.yunke.api.studio.model.BaseComponent v0_1 = 0;
        com.yunke.api.studio.model.DigitalPersonComponent v1_51;
        com.yunke.api.studio.model.DigitalPersonComponent v1_70 = p5.get("type");
        if ((v1_70 == null) || (v1_70.isJsonObject() != 1)) {
            try {
                if ((v1_70 != null) && (v1_70.isJsonPrimitive() == 1)) {
                    com.yunke.api.studio.model.DigitalPersonComponent v1_17 = v1_70.getAsJsonPrimitive();
                    if (!v1_17.isNumber()) {
                        if (v1_17.isString()) {
                            com.yunke.api.studio.model.DigitalPersonComponent v1_38 = v1_17.getAsString();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_38, "getAsString(...)");
                            v1_51 = com.yunke.api.studio.model.ComponentType.valueOf(v1_38);
                            if (v1_51 != null) {
                                com.yunke.api.studio.model.BaseComponent v4_1;
                                switch (com.yunke.base.utils.ComponentParser$a.a[v1_51.ordinal()]) {
                                    case 1:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.VideoComponent));
                                        break;
                                    case 2:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.CameraComponent));
                                        break;
                                    case 3:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.ImageComponent));
                                        break;
                                    case 4:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.BGMusicComponent));
                                        break;
                                    case 5:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.AudioComponent));
                                        break;
                                    case 6:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.ScriptComponent));
                                        break;
                                    case 7:
                                        v4_1 = ((com.yunke.api.studio.model.BaseComponent) this.b().fromJson(p5, com.yunke.api.studio.model.DigitalPersonComponent));
                                        break;
                                    default:
                                        com.yunke.api.studio.model.BaseComponent v4_2 = new kotlin.NoWhenBranchMatchedException;
                                        v4_2();
                                        throw v4_2;
                                }
                                if (v4_1 != null) {
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_1 = p5.get("x");
                                    if (v1_1 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1);
                                        if (!v1_1.isJsonNull()) {
                                            v4_1.setX(v1_1.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_4 = p5.get("y");
                                    if (v1_4 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_4);
                                        if (!v1_4.isJsonNull()) {
                                            v4_1.setY(v1_4.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_7 = p5.get("width");
                                    if (v1_7 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_7);
                                        if (!v1_7.isJsonNull()) {
                                            v4_1.setWidth(v1_7.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_10 = p5.get("height");
                                    if (v1_10 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_10);
                                        if (!v1_10.isJsonNull()) {
                                            v4_1.setHeight(v1_10.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_13 = p5.get("rotation");
                                    if (v1_13 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_13);
                                        if (!v1_13.isJsonNull()) {
                                            v4_1.setRotation(v1_13.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_16 = p5.get("zIndex");
                                    if (v1_16 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_16);
                                        if (!v1_16.isJsonNull()) {
                                            v4_1.setZIndex(v1_16.getAsInt());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_20 = p5.get("isVisible");
                                    if (v1_20 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_20);
                                        if (!v1_20.isJsonNull()) {
                                            v4_1.setVisible(v1_20.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_23 = p5.get("isLocked");
                                    if (v1_23 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_23);
                                        if (!v1_23.isJsonNull()) {
                                            v4_1.setLocked(v1_23.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_26 = p5.get("isGreenMattingEnabled");
                                    if (v1_26 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_26);
                                        if (!v1_26.isJsonNull()) {
                                            v4_1.setGreenMattingEnabled(v1_26.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_28 = com.yunke.base.utils.ComponentParser.a;
                                    v4_1.setGreenMattingLevel(v1_28.g(p5));
                                    v4_1.setMattingGreenMinThreshold(v1_28.i(p5));
                                    v4_1.setMattingGreenMaxThreshold(v1_28.h(p5));
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_31 = p5.get("alpha");
                                    if (v1_31 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_31);
                                        if (!v1_31.isJsonNull()) {
                                            v4_1.setAlpha(v1_31.getAsFloat());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_34 = p5.get("isFlipHorizontal");
                                    if (v1_34 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_34);
                                        if (!v1_34.isJsonNull()) {
                                            v4_1.setFlipHorizontal(v1_34.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_37 = p5.get("isFlipVertical");
                                    if (v1_37 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_37);
                                        if (!v1_37.isJsonNull()) {
                                            v4_1.setFlipVertical(v1_37.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_41 = p5.get("canvasWidth");
                                    if (v1_41 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_41);
                                        if (!v1_41.isJsonNull()) {
                                            v4_1.setCanvasWidth(v1_41.getAsInt());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_44 = p5.get("canvasHeight");
                                    if (v1_44 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_44);
                                        if (!v1_44.isJsonNull()) {
                                            v4_1.setCanvasHeight(v1_44.getAsInt());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_47 = p5.get("isFullScreen");
                                    if (v1_47 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_47);
                                        if (!v1_47.isJsonNull()) {
                                            v4_1.setFullScreen(v1_47.getAsBoolean());
                                        }
                                    }
                                    com.yunke.api.studio.model.DigitalPersonComponent v1_50 = p5.get("hasLayer");
                                    if (v1_50 != null) {
                                        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_50);
                                        if (!v1_50.isJsonNull()) {
                                            v4_1.setHasLayer(v1_50.getAsBoolean());
                                        }
                                    }
                                    if ((v4_1 instanceof com.yunke.api.studio.model.VideoComponent)) {
                                        com.yunke.api.studio.model.DigitalPersonComponent v1_55 = p5.get("isLandscapeOrientation");
                                        if (v1_55 != null) {
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_55);
                                            if (!v1_55.isJsonNull()) {
                                                ((com.yunke.api.studio.model.VideoComponent) v4_1).setLandscapeOrientation(v1_55.getAsBoolean());
                                            }
                                        }
                                    }
                                    if (((v4_1 instanceof com.yunke.api.studio.model.DigitalPersonComponent)) && (((com.yunke.api.studio.model.DigitalPersonComponent) v4_1).getPauseVideoList() == null)) {
                                        ((com.yunke.api.studio.model.DigitalPersonComponent) v4_1).setPauseVideoList(new java.util.ArrayList());
                                    }
                                }
                                v0_1 = v4_1;
                                return v0_1;
                            } else {
                                return 0;
                            }
                        }
                    } else {
                        v1_51 = com.yunke.api.studio.model.ComponentType.Companion.fromValue(v1_17.getAsInt());
                    }
                }
            } catch (IllegalArgumentException) {
            }
            v1_51 = 0;
        } else {
            com.yunke.api.studio.model.DigitalPersonComponent v1_68;
            com.yunke.api.studio.model.DigitalPersonComponent v1_67 = v1_70.getAsJsonObject().get("value");
            if (v1_67 == null) {
                v1_68 = 0;
            } else {
                v1_68 = Integer.valueOf(v1_67.getAsInt());
            }
            if (v1_68 == null) {
                return 0;
            } else {
                v1_51 = com.yunke.api.studio.model.ComponentType.Companion.fromValue(v1_68.intValue());
            }
        }
    }

    public final java.util.List d(String p5)
    {
        if ((p5 != null) && (!kotlin.text.StringsKt__StringsKt.W(p5))) {
            java.util.List v4_5 = com.google.gson.JsonParser.parseString(p5);
            if (v4_5.isJsonArray()) {
                java.util.List v4_0 = v4_5.getAsJsonArray();
                timber.log.Timber$a v0_1 = new java.util.ArrayList();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v4_0);
                java.util.List v4_1 = v4_0.iterator();
                while (v4_1.hasNext()) {
                    com.yunke.api.studio.model.BaseComponent v1_2 = ((com.google.gson.JsonElement) v4_1.next());
                    if (v1_2.isJsonObject()) {
                        com.yunke.api.studio.model.BaseComponent v1_3 = v1_2.getAsJsonObject();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getAsJsonObject(...)");
                        com.yunke.api.studio.model.BaseComponent v1_4 = com.yunke.base.utils.ComponentParser.a.c(v1_3);
                        if (v1_4 != null) {
                            v0_1.add(v1_4);
                        }
                    }
                }
                return v0_1;
            } else {
                return kotlin.collections.o.j();
            }
        } else {
            return kotlin.collections.o.j();
        }
    }

    public final com.yunke.api.studio.model.StudioLiveConfig e(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "json");
        com.google.gson.JsonObject v1_0;
        com.google.gson.JsonObject v1_4 = com.google.gson.JsonParser.parseString(p5);
        if ((!v1_4.isJsonPrimitive()) || (!v1_4.getAsJsonPrimitive().isString())) {
            v1_0 = p5;
        } else {
            v1_0 = v1_4.getAsString();
        }
        com.google.gson.JsonObject v1_2 = com.google.gson.JsonParser.parseString(v1_0).getAsJsonObject();
        com.google.gson.JsonObject v2_2 = v1_2.get("roomConfigMap");
        if ((v2_2 == null) || (!v2_2.isJsonObject())) {
            return 0;
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
            com.google.gson.JsonObject v2_7 = v2_2.getAsJsonObject();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "getAsJsonObject(...)");
            return this.f(v1_2, v2_7);
        }
    }

    public final com.yunke.api.studio.model.StudioLiveConfig f(com.google.gson.JsonObject p34, com.google.gson.JsonObject p35)
    {
        String v4_11 = com.yunke.base.utils.f.a(p34, "roomId");
        if (v4_11 != null) {
            com.yunke.api.studio.model.StudioLiveConfig v3_0 = com.yunke.base.utils.f.a(p34, "name");
            if (v3_0 == null) {
                v3_0 = "";
            }
            StringBuilder v5_1 = v3_0;
            String v6_0 = com.yunke.api.live.model.LivePlatformKt.stringToLivePlatform(com.yunke.base.utils.f.a(p34, "platform"));
            String v9 = com.yunke.base.utils.f.a(p34, "thumbnail");
            timber.log.Timber$a v0_29 = com.yunke.base.utils.f.a(p35, "canvasWidth");
            if (v0_29 == null) {
                v0_29 = "1080";
            }
            try {
                timber.log.Timber$a v0_30 = Integer.parseInt(v0_29);
            } catch (Exception) {
                v0_30 = 1080;
            }
            int v15 = v0_30;
            timber.log.Timber$a v0_34 = com.yunke.base.utils.f.a(p35, "canvasHeight");
            if (v0_34 == null) {
                v0_34 = "1920";
            }
            try {
                timber.log.Timber$a v0_35 = Integer.parseInt(v0_34);
            } catch (Exception) {
                v0_35 = 1920;
            }
            int v16 = v0_35;
            timber.log.Timber$a v0_37 = com.yunke.base.utils.f.a(p35, "isCoverEnabled");
            if (v0_37 == null) {
                v0_37 = "true";
            }
            try {
                timber.log.Timber$a v0_38 = Boolean.parseBoolean(v0_37);
            } catch (Exception) {
                v0_38 = 1;
            }
            int v12 = v0_38;
            try {
                timber.log.Timber$a v0_41;
                timber.log.Timber$a v0_40 = com.yunke.base.utils.f.a(p35, "coverSwitchMigrated");
            } catch (Exception) {
                String v13 = 0;
                com.yunke.api.live.model.RoomType v7_6;
                timber.log.Timber$a v0_43 = com.yunke.base.utils.f.a(p35, "createTime");
                try {
                    if (v0_43 == null) {
                        v7_6 = System.currentTimeMillis();
                    } else {
                        v7_6 = Long.parseLong(v0_43);
                    }
                } catch (Exception) {
                    v7_6 = System.currentTimeMillis();
                }
                com.yunke.api.live.model.RoomType v7_7;
                long v17 = v7_6;
                timber.log.Timber$a v0_45 = com.yunke.base.utils.f.a(p35, "updateTime");
                try {
                    if (v0_45 == null) {
                        v7_7 = System.currentTimeMillis();
                    } else {
                        v7_7 = Long.parseLong(v0_45);
                    }
                } catch (Exception) {
                    v7_7 = System.currentTimeMillis();
                }
                long v19 = v7_7;
                timber.log.Timber$a v0_47 = com.yunke.base.utils.f.a(p35, "components");
                com.yunke.api.live.model.RoomType v7_8 = com.google.gson.JsonParser.parseString(v0_47);
                if ((v7_8.isJsonPrimitive()) && (v7_8.getAsJsonPrimitive().isString())) {
                    v0_47 = v7_8.getAsString();
                }
                java.util.List v14 = this.d(v0_47);
                String v8_3 = com.yunke.base.utils.f.a(p35, "coverUrl");
                String v11 = com.yunke.base.utils.f.a(p35, "liveTitle");
                timber.log.Timber$a v0_3 = com.yunke.base.utils.f.a(p35, "customDuration");
                Integer v10_0 = "0";
                if (v0_3 == null) {
                    v0_3 = "0";
                }
                try {
                    String v2_0 = Integer.parseInt(v0_3);
                } catch (Exception) {
                    v2_0 = 0;
                }
                Object[] v22_0 = v4_11;
                String v4_1 = new StringBuilder();
                int v23_0 = v5_1;
                v4_1.append("解析customDuration: customDurationStr=");
                v4_1.append(v0_3);
                v4_1.append(", customDuration=");
                v4_1.append(v2_0);
                StringBuilder v5_2 = new Object[0];
                timber.log.Timber.a.a(v4_1.toString(), v5_2);
                try {
                    timber.log.Timber$a v0_9;
                    timber.log.Timber$a v0_7 = com.yunke.base.utils.f.a(p35, "liveRadio");
                } catch (Exception) {
                    String v4_3 = 0;
                    try {
                        timber.log.Timber$a v0_13;
                        timber.log.Timber$a v0_11 = com.yunke.base.utils.f.a(p35, "micVolume");
                    } catch (Exception) {
                        int v24 = 100;
                        StringBuilder v5_5;
                        timber.log.Timber$a v0_16 = com.yunke.base.utils.f.a(p35, "durationByComponentId");
                        if ((v0_16 == null) || (v0_16.length() <= 0)) {
                            v5_5 = 0;
                        } else {
                            v5_5 = v0_16;
                        }
                        timber.log.Timber$a v0_20;
                        com.yunke.api.studio.model.StudioLiveConfig v3_6 = new StringBuilder();
                        int v26_0 = v2_0;
                        v3_6.append("解析durationByComponentId: componentId=");
                        v3_6.append(v5_5);
                        int v27_0 = v4_3;
                        String v4_4 = new Object[0];
                        timber.log.Timber.a.a(v3_6.toString(), v4_4);
                        timber.log.Timber$a v0_19 = com.yunke.base.utils.f.a(p35, "shopCarRule");
                        if (v0_19 == null) {
                            v0_20 = 0;
                            int v28_0 = v5_5;
                            String v2_5 = v0_20;
                        } else {
                            try {
                                v0_20 = ((com.yunke.api.studio.model.NewShopCarRuleVO) this.b().fromJson(v0_19, com.yunke.api.studio.model.NewShopCarRuleVO));
                            } catch (timber.log.Timber$a v0_22) {
                                v28_0 = v5_5;
                                StringBuilder v5_6 = new Object[0];
                                timber.log.Timber.a.t(v0_22, "Failed to parse shopCarRule", v5_6);
                                v2_5 = 0;
                            }
                        }
                        timber.log.Timber$a v0_25;
                        timber.log.Timber$a v0_24 = com.yunke.base.utils.f.a(p35, "commentReplayItems");
                        if (v0_24 == null) {
                            v0_25 = 0;
                            StringBuilder v5_7 = 0;
                        } else {
                            try {
                                v0_25 = ((java.util.List) this.b().fromJson(v0_24, new com.yunke.base.utils.ComponentParser$parseNewFormatConfig$commentReplayItems$type$1().getType()));
                            } catch (timber.log.Timber$a v0_28) {
                                v5_7 = 0;
                                com.yunke.api.live.model.RoomType v7_0 = new Object[0];
                                timber.log.Timber.a.t(v0_28, "Failed to parse commentReplayItems", v7_0);
                                v0_25 = 0;
                            }
                        }
                        com.yunke.api.studio.model.StudioLiveConfig v3_16 = com.yunke.base.utils.f.a(p35, "isRemoteReply");
                        if (v3_16 == null) {
                            v3_16 = "false";
                        }
                        try {
                            String v4_8 = Boolean.parseBoolean(v3_16);
                            try {
                                com.yunke.api.studio.model.StudioLiveConfig v3_18 = com.yunke.base.utils.f.a(p35, "interactionReplyVoiceRatio");
                            } catch (Exception) {
                                com.yunke.api.studio.model.StudioLiveConfig v3_20 = 100;
                                com.yunke.api.live.model.RoomType v7_1 = 50;
                                try {
                                    StringBuilder v5_9 = com.yunke.base.utils.f.a(p35, "userActionReplyVoiceRatio");
                                } catch (Exception) {
                                    int v29 = v7_1;
                                    StringBuilder v5_12 = com.yunke.base.utils.f.a(p35, "backgroundPath");
                                    try {
                                        Object[] v1_1 = com.yunke.base.utils.f.a(p35, "roomType");
                                    } catch (Exception) {
                                        Object[] v1_4 = com.yunke.api.live.model.RoomType.getEntries().iterator();
                                    }
                                    if (v1_1 == null) {
                                    } else {
                                        Object[] v1_2 = kotlin.text.s.l(v1_1);
                                        if (v1_2 != null) {
                                            v10_0 = v1_2;
                                        } else {
                                        }
                                    }
                                }
                                if (v5_9 == null) {
                                } else {
                                    StringBuilder v5_10 = kotlin.text.s.l(v5_9);
                                    if (v5_10 == null) {
                                    } else {
                                        v7_1 = v5_10.intValue();
                                    }
                                }
                            }
                            if (v3_18 == null) {
                            } else {
                                com.yunke.api.studio.model.StudioLiveConfig v3_19 = kotlin.text.s.l(v3_18);
                                if (v3_19 == null) {
                                } else {
                                    v3_20 = v3_19.intValue();
                                }
                            }
                        } catch (Exception) {
                            v4_8 = v5_7;
                        }
                    }
                    if (v0_11 == null) {
                        v0_13 = 100;
                    } else {
                        timber.log.Timber$a v0_12 = kotlin.text.s.l(v0_11);
                        if (v0_12 == null) {
                        } else {
                            v0_13 = kotlin.ranges.a.l(v0_12.intValue(), 0, 100);
                        }
                    }
                    v24 = v0_13;
                }
                if (v0_7 == null) {
                    v0_9 = 0;
                } else {
                    timber.log.Timber$a v0_8 = kotlin.text.s.l(v0_7);
                    if (v0_8 == null) {
                    } else {
                        v0_9 = v0_8.intValue();
                    }
                }
                v4_3 = v0_9;
            }
            if (v0_40 == null) {
                v0_41 = 0;
            } else {
                v0_41 = Boolean.parseBoolean(v0_40);
            }
            v13 = v0_41;
        } else {
            return 0;
        }
    }

    public final int g(com.google.gson.JsonObject p1)
    {
        int v0_5 = p1.get("greenMattingLevel");
        if ((v0_5 != 0) && (!v0_5.isJsonNull())) {
            int v0_6 = v0_5.getAsInt();
            if ((v0_6 < 0) || (v0_6 >= 101)) {
                return com.yunke.api.studio.model.BaseComponent.Companion.defaultGreenMattingLevel();
            } else {
                return v0_6;
            }
        } else {
            return com.yunke.api.studio.model.BaseComponent.Companion.defaultGreenMattingLevel();
        }
    }

    public final int h(com.google.gson.JsonObject p4)
    {
        int v3_0 = com.yunke.api.studio.model.BaseComponent.Companion;
        int v0 = v3_0.mattingGreenMaxStart();
        int v1_1 = kotlin.ranges.a.d(v3_0.mattingGreenMaxEnd(), v0);
        int v4_2 = p4.get("mattingGreenMaxThreshold");
        if ((v4_2 != 0) && (!v4_2.isJsonNull())) {
            int v4_1 = v4_2.getAsInt();
            if ((v0 > v4_1) || (v4_1 > v1_1)) {
                return v3_0.defaultMattingGreenMaxThreshold();
            } else {
                return v4_1;
            }
        } else {
            return v3_0.defaultMattingGreenMaxThreshold();
        }
    }

    public final int i(com.google.gson.JsonObject p4)
    {
        int v3_0 = com.yunke.api.studio.model.BaseComponent.Companion;
        int v0 = v3_0.mattingGreenMinStart();
        int v1_1 = kotlin.ranges.a.d(v3_0.mattingGreenMinEnd(), v0);
        int v4_2 = p4.get("mattingGreenMinThreshold");
        if ((v4_2 != 0) && (!v4_2.isJsonNull())) {
            int v4_1 = v4_2.getAsInt();
            if ((v0 > v4_1) || (v4_1 > v1_1)) {
                return v3_0.defaultMattingGreenMinThreshold();
            } else {
                return v4_1;
            }
        } else {
            return v3_0.defaultMattingGreenMinThreshold();
        }
    }
}
