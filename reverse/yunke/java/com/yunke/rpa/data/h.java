package com.yunke.rpa.data;
public final class h {
    public final kotlin.c a;

    public h()
    {
        this.a = kotlin.d.a(com.yunke.rpa.data.RoomInfoRepository$liveApi$2.INSTANCE);
        return;
    }

    public static com.yunke.rpa.model.KSWebSocketInfo a(String p5, String p6)
    {
        com.yunke.rpa.model.KSWebSocketInfo v5_8;
        Class v1_4 = com.android.sdk.net.NetContext.Companion.get().httpClient();
        com.yunke.base.utils.JsonUtils v6_1 = new okhttp3.i$a().h("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/128.0.0.0 Safari/537.36").h("host", "live.kuaishou.com").h("Cookie", p6);
        Object[] v2_3 = new StringBuilder();
        v2_3.append("https://live.kuaishou.com/live_api/liveroom/websocketinfo?liveStreamId=");
        v2_3.append(p5);
        com.yunke.rpa.model.KSWebSocketInfo v5_6 = v1_4.a(v6_1.n(v2_3.toString()).f().b()).execute();
        if (!v5_6.P()) {
            v5_8 = 0;
        } else {
            com.yunke.rpa.model.KSWebSocketInfo v5_7 = v5_6.h();
            if (v5_7 == null) {
            } else {
                v5_8 = v5_7.string();
            }
        }
        Class v1_3 = new StringBuilder();
        v1_3.append("httpResult:");
        v1_3.append(v5_8);
        Object[] v2_6 = new Object[0];
        timber.log.Timber.a.p(v1_3.toString(), v2_6);
        if (v5_8 != null) {
            if (v5_8.length() != 0) {
                com.yunke.rpa.model.KSWebSocketInfo v5_10 = ((com.yunke.rpa.model.KSResult) com.yunke.base.utils.JsonUtils.a.a(v5_8, com.yunke.rpa.model.KSResult));
                if (v5_10 != null) {
                    return v5_10.getData();
                }
            } else {
            }
        }
        return 0;
    }

    public static String n()
    {
        String v0_1 = new StringBuilder();
        int v2 = 0;
        while (v2 < 16) {
            v0_1.append("bjectSymhasOwnProp-0123456789ABCDEFGHIJKLMNQRTUVWXYZ_dfgiklquvxz".charAt(kotlin.random.Random.Default.nextInt(64)));
            v2++;
        }
        v0_1.append("_");
        v0_1.append(System.currentTimeMillis());
        String v0_2 = v0_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "toString(...)");
        return v0_2;
    }

    public static String r(String p15)
    {
        if ((p15 != null) && (p15.length() != 0)) {
            String v3_5 = kotlin.text.StringsKt__StringsKt.T0(p15).toString();
            CharSequence v0_11 = kotlin.collections.o.m(new String[] {"```json\n", "```json"})).iterator();
            while (v0_11.hasNext()) {
                String v4_6 = ((String) v0_11.next());
                String v5_3 = kotlin.text.StringsKt__StringsKt.U(v3_5, v4_6, 0, 0, 6, 0);
                if (v5_3 != -1) {
                    CharSequence v0_13 = v4_6.length();
                }
                if (v5_3 != -1) {
                    String v5_5 = (v5_3 + v0_13);
                    CharSequence v0_14 = kotlin.text.StringsKt__StringsKt.U(v3_5, "```", v5_5, 0, 4, 0);
                    if (v0_14 != -1) {
                        CharSequence v0_15 = v3_5.substring(v5_5, v0_14);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "substring(...)");
                        v3_5 = kotlin.text.StringsKt__StringsKt.T0(v0_15).toString();
                    }
                }
                return new org.json.JSONObject(kotlin.text.StringsKt__StringsKt.T0(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(kotlin.text.t.B(v3_5, "\\n", "", 0, 4, 0), "\\r", "", 0, 4, 0), "\\\"", "\"", 0, 4, 0), "\\\\", "\\", 0, 4, 0), "\n", "", 0, 4, 0), "\r", "", 0, 4, 0)).toString()).toString();
            }
            v0_13 = 0;
            v5_3 = -1;
        } else {
            return 0;
        }
    }

    public final Object b(com.yunke.rpa.model.EndLive p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$uploadEndLive$2(p4, this, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object c(com.yunke.rpa.model.LivingData p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$uploadLivingData$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object d(com.yunke.rpa.model.TaskReportRequest p4, kotlin.coroutines.jvm.internal.SuspendLambda p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$taskReport$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object e(com.yunke.rpa.model.TopPriorityRequest p4, kotlin.coroutines.jvm.internal.SuspendLambda p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$getTopPriority$2(this, p4, 0), p5);
    }

    public final Object f(com.yunke.rpa.model.UpdateLiveStatusRequest p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$updateLiveStatus$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object g(com.yunke.rpa.model.UpdateReplyStatusRequest p4, kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$updateReplyStatus$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object h(com.yunke.rpa.model.UploadDanmuReplyRequest p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$uploadDanmuReply$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object i(com.yunke.rpa.model.UploadMsgDataRequest p10, kotlin.coroutines.c p11)
    {
        kotlin.l v9_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallRetryNullable$default(1, 1000, 0, com.yunke.rpa.data.RoomInfoRepository$uploadBarrageList$2.INSTANCE, new com.yunke.rpa.data.RoomInfoRepository$uploadBarrageList$3(this, p10, 0), p11, 4, 0);
        if (v9_1 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v9_1;
        }
    }

    public final Object j(com.yunke.rpa.model.UploadMsgRequest p4, kotlin.coroutines.jvm.internal.ContinuationImpl p5)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$uploadMsg$2(this, p4, 0), p5);
    }

    public final Object k(String p4, android.graphics.Bitmap p5, kotlin.coroutines.jvm.internal.SuspendLambda p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$imageCompletions$2(p5, p4, this, 0), p6);
    }

    public final Object l(String p4, kotlin.coroutines.c p5)
    {
        kotlin.l v3_2 = kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$liveHeartbeat$2(this, p4, 0), p5);
        if (v3_2 != kotlin.coroutines.intrinsics.a.e()) {
            return kotlin.l.a;
        } else {
            return v3_2;
        }
    }

    public final Object m(kotlin.coroutines.jvm.internal.SuspendLambda p4)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$getNumberPerson$2(this, 0), p4);
    }

    public final kotlinx.coroutines.flow.c o(com.yunke.rpa.model.UploadUserDataRequest p3)
    {
        return kotlinx.coroutines.flow.e.x(new com.yunke.rpa.data.RoomInfoRepository$getLiveRoomId$2(this, p3, 0));
    }

    public final kotlinx.coroutines.flow.c p(String p3)
    {
        return kotlinx.coroutines.flow.e.x(new com.yunke.rpa.data.RoomInfoRepository$getDYWssInfo$2(this, p3, 0));
    }

    public final Object q(String p5, kotlin.coroutines.c p6)
    {
        return kotlinx.coroutines.g.e(kotlinx.coroutines.x0.b(), new com.yunke.rpa.data.RoomInfoRepository$submitRobotQuestion$2(this, "", p5, 0), p6);
    }

    public final kotlinx.coroutines.flow.c s(String p3)
    {
        return kotlinx.coroutines.flow.e.x(new com.yunke.rpa.data.RoomInfoRepository$startLive$2(this, p3, 0));
    }
}
