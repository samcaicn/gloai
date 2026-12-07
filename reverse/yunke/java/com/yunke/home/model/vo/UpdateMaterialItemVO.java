package com.yunke.home.model.vo;
public final class UpdateMaterialItemVO {
    private final String id;
    private final com.yunke.api.live.model.LivePlatform livePlatform;
    private final int progress;
    private final com.yunke.home.view.MaterialState state;

    public UpdateMaterialItemVO(String p2, com.yunke.api.live.model.LivePlatform p3, com.yunke.home.view.MaterialState p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "state");
        this.id = p2;
        this.livePlatform = p3;
        this.state = p4;
        this.progress = p5;
        return;
    }

    public synthetic UpdateMaterialItemVO(String p1, com.yunke.api.live.model.LivePlatform p2, com.yunke.home.view.MaterialState p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 100;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.UpdateMaterialItemVO copy$default(com.yunke.home.model.vo.UpdateMaterialItemVO p0, String p1, com.yunke.api.live.model.LivePlatform p2, com.yunke.home.view.MaterialState p3, int p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.id;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.livePlatform;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.state;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.progress;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final String component1()
    {
        return this.id;
    }

    public final com.yunke.api.live.model.LivePlatform component2()
    {
        return this.livePlatform;
    }

    public final com.yunke.home.view.MaterialState component3()
    {
        return this.state;
    }

    public final int component4()
    {
        return this.progress;
    }

    public final com.yunke.home.model.vo.UpdateMaterialItemVO copy(String p1, com.yunke.api.live.model.LivePlatform p2, com.yunke.home.view.MaterialState p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "livePlatform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "state");
        com.yunke.home.model.vo.UpdateMaterialItemVO v0_3 = new com.yunke.home.model.vo.UpdateMaterialItemVO;
        v0_3(p1, p2, p3, p4);
        return v0_3;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.model.vo.UpdateMaterialItemVO)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.id, ((com.yunke.home.model.vo.UpdateMaterialItemVO) p5).id)) {
                    if (this.livePlatform == ((com.yunke.home.model.vo.UpdateMaterialItemVO) p5).livePlatform) {
                        if (this.state == ((com.yunke.home.model.vo.UpdateMaterialItemVO) p5).state) {
                            if (this.progress == ((com.yunke.home.model.vo.UpdateMaterialItemVO) p5).progress) {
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
            return 1;
        }
    }

    public final String getId()
    {
        return this.id;
    }

    public final com.yunke.api.live.model.LivePlatform getLivePlatform()
    {
        return this.livePlatform;
    }

    public final int getProgress()
    {
        return this.progress;
    }

    public final com.yunke.home.view.MaterialState getState()
    {
        return this.state;
    }

    public int hashCode()
    {
        return ((((((this.id.hashCode() * 31) + this.livePlatform.hashCode()) * 31) + this.state.hashCode()) * 31) + Integer.hashCode(this.progress));
    }

    public String toString()
    {
        String v0_0 = this.id;
        com.yunke.api.live.model.LivePlatform v1 = this.livePlatform;
        com.yunke.home.view.MaterialState v2 = this.state;
        String v5_3 = this.progress;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("UpdateMaterialItemVO(id=");
        v3_1.append(v0_0);
        v3_1.append(", livePlatform=");
        v3_1.append(v1);
        v3_1.append(", state=");
        v3_1.append(v2);
        v3_1.append(", progress=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
