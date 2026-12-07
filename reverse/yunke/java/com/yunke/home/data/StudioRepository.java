package com.yunke.home.data;
public final class StudioRepository {
    public final kotlin.c a;

    public StudioRepository()
    {
        this.a = kotlin.d.a(com.yunke.home.data.StudioRepository$roomApi$2.INSTANCE);
        return;
    }

    public static final synthetic com.yunke.home.data.m a(com.yunke.home.data.StudioRepository p0)
    {
        return p0.k();
    }

    public static final synthetic com.yunke.home.model.request.AddRoomRequest b(com.yunke.home.data.StudioRepository p0, com.yunke.api.studio.model.StudioLiveConfig p1)
    {
        return p0.r(p1);
    }

    public static final synthetic com.yunke.home.model.request.UpdateRoomInfoRequest c(com.yunke.home.data.StudioRepository p0, com.yunke.api.studio.model.StudioLiveConfig p1)
    {
        return p0.t(p1);
    }

    public static final synthetic com.yunke.home.model.request.UpdateRoomConfigRequest d(com.yunke.home.data.StudioRepository p0, com.yunke.api.studio.model.StudioLiveConfig p1)
    {
        return p0.u(p1);
    }

    public static final synthetic Object e(com.yunke.home.data.StudioRepository p0, com.yunke.api.studio.model.StudioLiveConfig p1, kotlin.coroutines.c p2)
    {
        return p0.y(p1, p2);
    }

    public static synthetic Object i(com.yunke.home.data.StudioRepository p0, String p1, Integer p2, kotlin.coroutines.c p3, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 0;
        }
        return p0.h(p1, p2, p3);
    }

    public final String f(java.util.List p1, boolean p2, com.yunke.api.live.model.RoomType p3)
    {
        if ((p1 != null) && (!p1.isEmpty())) {
            return com.yunke.base.utils.JsonUtils.a.d(com.yunke.home.data.h.a.a(p1, p2, p3));
        } else {
            return 0;
        }
    }

    public final Object g(com.yunke.home.model.request.RoomInfo p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.StudioRepository$deleteRoom$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.StudioRepository$deleteRoom$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$deleteRoom$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$deleteRoom$1) p7);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$deleteRoom$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$deleteRoom$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$deleteRoom$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.Result v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$deleteRoom$2 v2_2 = new com.yunke.home.data.StudioRepository$deleteRoom$2(this, p6, 0);
                v0_2.label = 1;
                v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v7_1).unbox-impl();
    }

    public final Object h(String p4, Integer p5, kotlin.coroutines.c p6)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.StudioRepository$deleteScript$2(this, p5, p4, 0), p6);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object j(String p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.StudioRepository$getLiveConfigById$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.StudioRepository$getLiveConfigById$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$getLiveConfigById$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$getLiveConfigById$1) p7);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$getLiveConfigById$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$getLiveConfigById$1) p7).label = (v1_2 - -2147483648);
            }
        }
        String v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$getLiveConfigById$2 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v7_1);
            String v7_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.data.StudioRepository$getLiveConfigById$2 v2_2 = new com.yunke.home.data.StudioRepository$getLiveConfigById$2(this, p6, 0);
            v0_2.label = 1;
            v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
            if (v7_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(v7_1);
            }
        }
        return ((String) v7_1);
    }

    public final com.yunke.home.data.m k()
    {
        return ((com.yunke.home.data.m) this.a.getValue());
    }

    public final Object l(String p4, int p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.StudioRepository$getScript$2(this, p4, p5, 0), p6);
    }

    public final Object m(String p4, kotlin.coroutines.c p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.StudioRepository$getScriptList$2(this, p4, 0), p5);
    }

    public final Object n(int p6, int p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1 v0_2;
        if (!(p8 instanceof com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1(this, p8);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1) p8);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$1) p8).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                java.util.List v8_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$2 v2_2 = new com.yunke.home.data.StudioRepository$loadMoreRoomInfoListFromServer$2(p6, p7, this, 0);
                v0_2.label = 1;
                v8_1 = kotlinx.coroutines.g.e(v8_2, v2_2, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Exception v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (Exception v5_2) {
            Object[] v7_2 = new Object[0];
            timber.log.Timber.a.f(v5_2, "加载更多直播间信息失败", v7_2);
            throw v5_2;
        }
        return ((java.util.List) v8_1);
    }

    public final Object o(kotlin.coroutines.c p6)
    {
        com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1 v0_2;
        if (!(p6 instanceof com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1(this, p6);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1) p6);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1) p6).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$1) p6).label = (v1_2 - -2147483648);
            }
        }
        java.util.List v6_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2 v2_0 = v0_2.label;
        if (v2_0 == null) {
            kotlin.e.b(v6_1);
            java.util.List v6_2 = kotlinx.coroutines.x0.b();
            com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2 v2_2 = new com.yunke.home.data.StudioRepository$refreshRoomInfoListFromServer$2(this, 0);
            v0_2.label = 1;
            v6_1 = kotlinx.coroutines.g.e(v6_2, v2_2, v0_2);
            if (v6_1 == v1_1) {
                return v1_1;
            }
        } else {
            if (v2_0 != 1) {
                IllegalStateException v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(v6_1);
            }
        }
        return ((java.util.List) v6_1);
    }

    public final Object p(com.yunke.api.studio.model.StudioLiveConfig p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.StudioRepository$saveLiveConfig$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.StudioRepository$saveLiveConfig$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$saveLiveConfig$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$saveLiveConfig$1) p7);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$saveLiveConfig$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$saveLiveConfig$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$saveLiveConfig$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.Result v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$saveLiveConfig$2 v2_2 = new com.yunke.home.data.StudioRepository$saveLiveConfig$2(this, p6, 0);
                v0_2.label = 1;
                v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v7_1).unbox-impl();
    }

    public final Object q(String p11, String p12, Long p13, kotlin.coroutines.c p14)
    {
        Exception v0_2;
        if (!(p14 instanceof com.yunke.home.data.StudioRepository$saveRoomScript$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$saveRoomScript$1(this, p14);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$saveRoomScript$1) p14);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$saveRoomScript$1) p14).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$saveRoomScript$1) p14).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v14_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        int v2_0 = v0_2.label;
        try {
            if (v2_0 == 0) {
                kotlin.e.b(v14_1);
                kotlin.Result v14_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$saveRoomScript$2 v4_1 = new com.yunke.home.data.StudioRepository$saveRoomScript$2(p11, p12, p13, this, 0);
                v0_2.label = 1;
                v14_1 = kotlinx.coroutines.g.e(v14_2, v4_1, v0_2);
                if (v14_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v10_1 = new IllegalStateException;
                    v10_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v10_1;
                } else {
                    kotlin.e.b(v14_1);
                }
            }
        } catch (Exception v0_3) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v0_3));
        }
        return ((kotlin.Result) v14_1).unbox-impl();
    }

    public final com.yunke.home.model.request.AddRoomRequest r(com.yunke.api.studio.model.StudioLiveConfig p8)
    {
        return new com.yunke.home.model.request.AddRoomRequest(new com.yunke.home.model.request.AddRoomInfo(0, p8.getName(), p8.getLivePlatform().getNameStr(), p8.getThumbnail(), 1, 0), this.s(p8));
    }

    public final java.util.Map s(com.yunke.api.studio.model.StudioLiveConfig p20)
    {
        Integer v0_1 = new com.google.gson.Gson();
        java.util.Map v1_10 = p20.getCoverUrl();
        String v2_10 = "";
        if (v1_10 == null) {
            v1_10 = "";
        }
        String v4_2 = kotlin.f.a("coverUrl", v1_10);
        java.util.Map v1_3 = p20.getLiveTitle();
        if (v1_3 == null) {
            v1_3 = "";
        }
        kotlin.f.a("liveTitle", v1_3);
        kotlin.f.a("isCoverEnabled", Boolean.valueOf(p20.isCoverEnabled()));
        kotlin.f.a("coverSwitchMigrated", Boolean.valueOf(p20.getCoverSwitchMigrated()));
        kotlin.f.a("components", com.yunke.base.utils.JsonUtils.a.d(p20.getComponents()));
        kotlin.f.a("canvasWidth", Integer.valueOf(p20.getCanvasWidth()));
        kotlin.f.a("canvasHeight", Integer.valueOf(p20.getCanvasHeight()));
        kotlin.f.a("createTime", Long.valueOf(p20.getCreateTime()));
        kotlin.f.a("updateTime", Long.valueOf(p20.getUpdateTime()));
        kotlin.f.a("customDuration", Integer.valueOf(p20.getCustomDuration()));
        java.util.Map v1_21 = p20.getDurationByComponentId();
        if (v1_21 == null) {
            v1_21 = "";
        }
        kotlin.f.a("durationByComponentId", v1_21);
        kotlin.f.a("liveRadio", Integer.valueOf(p20.getLiveRadio()));
        kotlin.f.a("micVolume", Integer.valueOf(p20.getMicVolume()));
        java.util.Map v1_26 = p20.getBackgroundPath();
        if (v1_26 != null) {
            v2_10 = v1_26;
        }
        kotlin.f.a("backgroundPath", v2_10);
        java.util.Map v1_5 = kotlin.collections.e0.k(new kotlin.Pair[] {v4_2, kotlin.f.a("roomType", Integer.valueOf(p20.getRoomType().getValue()))}));
        String v2_1 = p20.getCommentReplayItems();
        if (v2_1 != null) {
            String v2_2 = this.f(v2_1, p20.isRemoteReply(), p20.getRoomType());
            if (v2_2 != null) {
                v1_5.put("replyRules", v2_2);
            }
        }
        String v2_3 = p20.getShopCarRule();
        if (v2_3 != null) {
            String v2_4 = v0_1.toJson(v2_3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "toJson(...)");
            v1_5.put("shopCarRule", v2_4);
        }
        String v2_5 = p20.getCommentReplayItems();
        if (v2_5 != null) {
            Integer v0_2 = v0_1.toJson(v2_5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toJson(...)");
            v1_5.put("commentReplayItems", v0_2);
        }
        v1_5.put("isRemoteReply", Boolean.valueOf(p20.isRemoteReply()));
        v1_5.put("interactionReplyVoiceRatio", Integer.valueOf(p20.getInteractionReplyVoiceRatio()));
        v1_5.put("userActionReplyVoiceRatio", Integer.valueOf(p20.getUserActionReplyVoiceRatio()));
        return v1_5;
    }

    public final com.yunke.home.model.request.UpdateRoomInfoRequest t(com.yunke.api.studio.model.StudioLiveConfig p4)
    {
        this = new com.yunke.home.model.request.UpdateRoomInfoRequest;
        String v0 = p4.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        this(v0, p4.getName(), p4.getLivePlatform().getNameStr(), p4.getThumbnail());
        return this;
    }

    public final com.yunke.home.model.request.UpdateRoomConfigRequest u(com.yunke.api.studio.model.StudioLiveConfig p3)
    {
        String v1 = p3.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1);
        return new com.yunke.home.model.request.UpdateRoomConfigRequest(v1, this.s(p3));
    }

    public final Object v(com.yunke.api.studio.model.StudioLiveConfig p6, kotlin.coroutines.c p7)
    {
        com.yunke.home.data.StudioRepository$updateLiveConfig$1 v0_2;
        if (!(p7 instanceof com.yunke.home.data.StudioRepository$updateLiveConfig$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$updateLiveConfig$1(this, p7);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$updateLiveConfig$1) p7);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$updateLiveConfig$1) p7).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$updateLiveConfig$1) p7).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v7_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$updateLiveConfig$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v7_1);
                kotlin.Result v7_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$updateLiveConfig$2 v2_2 = new com.yunke.home.data.StudioRepository$updateLiveConfig$2(this, p6, 0);
                v0_2.label = 1;
                v7_1 = kotlinx.coroutines.g.e(v7_2, v2_2, v0_2);
                if (v7_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v7_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v7_1).unbox-impl();
    }

    public final Object w(com.yunke.home.model.request.RoomInfo p6, String p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.StudioRepository$updateRoomName$1 v0_2;
        if (!(p8 instanceof com.yunke.home.data.StudioRepository$updateRoomName$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$updateRoomName$1(this, p8);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$updateRoomName$1) p8);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$updateRoomName$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$updateRoomName$1) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$updateRoomName$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                kotlin.Result v8_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$updateRoomName$2 v2_2 = new com.yunke.home.data.StudioRepository$updateRoomName$2(p6, p7, this, 0);
                v0_2.label = 1;
                v8_1 = kotlinx.coroutines.g.e(v8_2, v2_2, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v8_1).unbox-impl();
    }

    public final Object x(com.yunke.home.model.request.RoomInfo p6, int p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.StudioRepository$updateRoomStatus$1 v0_2;
        if (!(p8 instanceof com.yunke.home.data.StudioRepository$updateRoomStatus$1)) {
            v0_2 = new com.yunke.home.data.StudioRepository$updateRoomStatus$1(this, p8);
        } else {
            v0_2 = ((com.yunke.home.data.StudioRepository$updateRoomStatus$1) p8);
            Object v1_2 = ((com.yunke.home.data.StudioRepository$updateRoomStatus$1) p8).label;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.home.data.StudioRepository$updateRoomStatus$1) p8).label = (v1_2 - -2147483648);
            }
        }
        kotlin.Result v8_1 = v0_2.result;
        Object v1_1 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.StudioRepository$updateRoomStatus$2 v2_0 = v0_2.label;
        try {
            if (v2_0 == null) {
                kotlin.e.b(v8_1);
                kotlin.Result v8_2 = kotlinx.coroutines.x0.b();
                com.yunke.home.data.StudioRepository$updateRoomStatus$2 v2_2 = new com.yunke.home.data.StudioRepository$updateRoomStatus$2(p6, p7, this, 0);
                v0_2.label = 1;
                v8_1 = kotlinx.coroutines.g.e(v8_2, v2_2, v0_2);
                if (v8_1 == v1_1) {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    Object v5_1 = new IllegalStateException;
                    v5_1("call to \'resume\' before \'invoke\' with coroutine");
                    throw v5_1;
                } else {
                    kotlin.e.b(v8_1);
                }
            }
        } catch (Object v5_2) {
            return kotlin.Result.constructor-impl(kotlin.e.a(v5_2));
        }
        return ((kotlin.Result) v8_1).unbox-impl();
    }

    public final Object y(com.yunke.api.studio.model.StudioLiveConfig p3, kotlin.coroutines.c p4)
    {
        kotlin.l v2_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.home.data.StudioRepository$uploadLocalImages$2(p3, 0), p4);
        if (v2_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v2_2;
        }
    }
}
