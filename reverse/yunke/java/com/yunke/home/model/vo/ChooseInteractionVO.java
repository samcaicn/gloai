package com.yunke.home.model.vo;
public final class ChooseInteractionVO {
    private final com.yunke.api.live.model.InteractionAction interactionAction;
    private boolean isChoose;
    private final String name;
    private final int type;

    public ChooseInteractionVO(boolean p2, String p3, int p4, com.yunke.api.live.model.InteractionAction p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "interactionAction");
        this.isChoose = p2;
        this.name = p3;
        this.type = p4;
        this.interactionAction = p5;
        return;
    }

    public synthetic ChooseInteractionVO(boolean p1, String p2, int p3, com.yunke.api.live.model.InteractionAction p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 1) != 0) {
            p1 = 0;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic com.yunke.home.model.vo.ChooseInteractionVO copy$default(com.yunke.home.model.vo.ChooseInteractionVO p0, boolean p1, String p2, int p3, com.yunke.api.live.model.InteractionAction p4, int p5, Object p6)
    {
        if ((p5 & 1) != 0) {
            p1 = p0.isChoose;
        }
        if ((p5 & 2) != 0) {
            p2 = p0.name;
        }
        if ((p5 & 4) != 0) {
            p3 = p0.type;
        }
        if ((p5 & 8) != 0) {
            p4 = p0.interactionAction;
        }
        return p0.copy(p1, p2, p3, p4);
    }

    public final boolean component1()
    {
        return this.isChoose;
    }

    public final String component2()
    {
        return this.name;
    }

    public final int component3()
    {
        return this.type;
    }

    public final com.yunke.api.live.model.InteractionAction component4()
    {
        return this.interactionAction;
    }

    public final com.yunke.home.model.vo.ChooseInteractionVO copy(boolean p1, String p2, int p3, com.yunke.api.live.model.InteractionAction p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "interactionAction");
        com.yunke.home.model.vo.ChooseInteractionVO v0_2 = new com.yunke.home.model.vo.ChooseInteractionVO;
        v0_2(p1, p2, p3, p4);
        return v0_2;
    }

    public boolean equals(Object p3)
    {
        if (this != p3) {
            String v0_0;
            if (p3 == null) {
                v0_0 = 0;
            } else {
                v0_0 = p3.getClass();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.model.vo.ChooseInteractionVO, v0_0)) {
                kotlin.jvm.internal.Intrinsics.checkNotNull(p3, "null cannot be cast to non-null type com.yunke.home.model.vo.ChooseInteractionVO");
                return kotlin.jvm.internal.Intrinsics.areEqual(this.interactionAction.getId(), ((com.yunke.home.model.vo.ChooseInteractionVO) p3).interactionAction.getId());
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final com.yunke.api.live.model.InteractionAction getInteractionAction()
    {
        return this.interactionAction;
    }

    public final String getName()
    {
        return this.name;
    }

    public final int getType()
    {
        return this.type;
    }

    public int hashCode()
    {
        int v0_2 = this.interactionAction.getId();
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.hashCode();
        }
    }

    public final boolean isChoose()
    {
        return this.isChoose;
    }

    public final void setChoose(boolean p1)
    {
        this.isChoose = p1;
        return;
    }

    public String toString()
    {
        String v0_0 = this.isChoose;
        String v1 = this.name;
        int v2 = this.type;
        String v5_3 = this.interactionAction;
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("ChooseInteractionVO(isChoose=");
        v3_1.append(v0_0);
        v3_1.append(", name=");
        v3_1.append(v1);
        v3_1.append(", type=");
        v3_1.append(v2);
        v3_1.append(", interactionAction=");
        v3_1.append(v5_3);
        v3_1.append(")");
        return v3_1.toString();
    }
}
