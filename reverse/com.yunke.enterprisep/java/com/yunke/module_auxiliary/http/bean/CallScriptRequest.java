package com.yunke.module_auxiliary.http.bean;
public final class CallScriptRequest implements java.io.Serializable {
    private final java.util.List conversationContext;
    private final String openingScript;
    private final String query;
    private final String requestId;
    private final String scene;

    public CallScriptRequest(String p2, String p3, java.util.List p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "query");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scene");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "conversationContext");
        this.query = p2;
        this.scene = p3;
        this.conversationContext = p4;
        this.openingScript = p5;
        this.requestId = p6;
        return;
    }

    public synthetic CallScriptRequest(String p8, String p9, java.util.List p10, String p11, String p12, int p13, kotlin.jvm.internal.DefaultConstructorMarker p14)
    {
        String v5;
        if ((p13 & 8) == 0) {
            v5 = p11;
        } else {
            v5 = 0;
        }
        String v6;
        if ((p13 & 16) == 0) {
            v6 = p12;
        } else {
            v6 = 0;
        }
        this(p8, p9, p10, v5, v6);
        return;
    }

    public static synthetic com.yunke.module_auxiliary.http.bean.CallScriptRequest copy$default(com.yunke.module_auxiliary.http.bean.CallScriptRequest p3, String p4, String p5, java.util.List p6, String p7, String p8, int p9, Object p10)
    {
        if ((p9 & 1) != 0) {
            p4 = p3.query;
        }
        if ((p9 & 2) != 0) {
            p5 = p3.scene;
        }
        if ((p9 & 4) != 0) {
            p6 = p3.conversationContext;
        }
        if ((p9 & 8) != 0) {
            p7 = p3.openingScript;
        }
        if ((p9 & 16) != 0) {
            p8 = p3.requestId;
        }
        return p3.copy(p4, p5, p6, p7, p8);
    }

    public final String component1()
    {
        return this.query;
    }

    public final String component2()
    {
        return this.scene;
    }

    public final java.util.List component3()
    {
        return this.conversationContext;
    }

    public final String component4()
    {
        return this.openingScript;
    }

    public final String component5()
    {
        return this.requestId;
    }

    public final com.yunke.module_auxiliary.http.bean.CallScriptRequest copy(String p8, String p9, java.util.List p10, String p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "query");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "scene");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "conversationContext");
        com.yunke.module_auxiliary.http.bean.CallScriptRequest v0_3 = new com.yunke.module_auxiliary.http.bean.CallScriptRequest;
        v0_3(p8, p9, p10, p11, p12);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.module_auxiliary.http.bean.CallScriptRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.query, ((com.yunke.module_auxiliary.http.bean.CallScriptRequest) p5).query)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scene, ((com.yunke.module_auxiliary.http.bean.CallScriptRequest) p5).scene)) {
                        if (kotlin.jvm.internal.Intrinsics.areEqual(this.conversationContext, ((com.yunke.module_auxiliary.http.bean.CallScriptRequest) p5).conversationContext)) {
                            if (kotlin.jvm.internal.Intrinsics.areEqual(this.openingScript, ((com.yunke.module_auxiliary.http.bean.CallScriptRequest) p5).openingScript)) {
                                if (kotlin.jvm.internal.Intrinsics.areEqual(this.requestId, ((com.yunke.module_auxiliary.http.bean.CallScriptRequest) p5).requestId)) {
                                    return 1;
                                } else {
                                    return 0;
                                }
                            } else {
                                return 0;
                            }
                        } else {
                            return 0;
                        }
                    } else {
                        return 0;
                    }
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final java.util.List getConversationContext()
    {
        return this.conversationContext;
    }

    public final String getOpeningScript()
    {
        return this.openingScript;
    }

    public final String getQuery()
    {
        return this.query;
    }

    public final String getRequestId()
    {
        return this.requestId;
    }

    public final String getScene()
    {
        return this.scene;
    }

    public int hashCode()
    {
        String v0_2;
        int v1_2 = ((this.conversationContext.hashCode() + androidx.constraintlayout.core.motion.utils.a.d(this.scene, (this.query.hashCode() * 31), 31)) * 31);
        String v0_1 = this.openingScript;
        int v2_0 = 0;
        if (v0_1 != null) {
            v0_2 = v0_1.hashCode();
        } else {
            v0_2 = 0;
        }
        int v1_4 = ((v1_2 + v0_2) * 31);
        String v0_4 = this.requestId;
        if (v0_4 != null) {
            v2_0 = v0_4.hashCode();
        }
        return (v1_4 + v2_0);
    }

    public String toString()
    {
        java.util.List v2 = this.conversationContext;
        String v3 = this.openingScript;
        String v4 = this.requestId;
        String v0_2 = androidx.constraintlayout.core.motion.utils.a.u("CallScriptRequest(query=", this.query, ", scene=", this.scene, ", conversationContext=");
        v0_2.append(v2);
        v0_2.append(", openingScript=");
        v0_2.append(v3);
        v0_2.append(", requestId=");
        return g.q(v0_2, v4, ")");
    }
}
