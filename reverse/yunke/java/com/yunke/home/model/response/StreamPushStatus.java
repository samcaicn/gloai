package com.yunke.home.model.response;
public final class StreamPushStatus {
    public static final int CLOSED = 255;
    public static final int COMPOSING = 0;
    public static final com.yunke.home.model.response.StreamPushStatus INSTANCE = None;
    public static final String NOT_STARTED = "未开启";
    public static final int PUSH_ERROR = 253;
    public static final int ROOM_ERROR = 254;
    public static final int STARTING = 2;
    public static final int STREAMING = 3;
    public static final int STREAM_ERROR = 252;
    public static final int WAITING = 1;

    static StreamPushStatus()
    {
        com.yunke.home.model.response.StreamPushStatus.INSTANCE = new com.yunke.home.model.response.StreamPushStatus();
        return;
    }

    private StreamPushStatus()
    {
        return;
    }

    public static synthetic String getCardStatus$default(com.yunke.home.model.response.StreamPushStatus p0, int p1, int p2, boolean p3, int p4, Object p5)
    {
        if ((p4 & 4) != 0) {
            p3 = 0;
        }
        return p0.getCardStatus(p1, p2, p3);
    }

    public final boolean canSelect(int p1, int p2)
    {
        if ((p1 == 0) || (p2 != 3)) {
            return 0;
        } else {
            return 1;
        }
    }

    public final int getCardColor(android.content.Context p2, int p3, int p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        return androidx.core.content.ContextCompat.getColor(p2, this.getCardColorRes(p3, p4, p5));
    }

    public final int getCardColorRes(int p1, int p2, boolean p3)
    {
        if (!this.isNotStartedDisplay(p1, p2, p3)) {
            return this.getStatusColorRes(p1);
        } else {
            return com.yunke.home.R$color.color_99;
        }
    }

    public final String getCardStatus(int p1, int p2, boolean p3)
    {
        if (!this.isNotStartedDisplay(p1, p2, p3)) {
            return this.getStatusLabel(p1);
        } else {
            return "未开启";
        }
    }

    public final int getColor(android.content.Context p2, int p3, int p4)
    {
        int v1_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        if ((p3 != 0) || (p4 != 0)) {
            v1_1 = this.getStatusColorRes(p3);
        } else {
            v1_1 = com.yunke.home.R$color.color_99;
        }
        return androidx.core.content.ContextCompat.getColor(p2, v1_1);
    }

    public final int getStatusColorRes(int p1)
    {
        switch (p1) {
            case -4:
            case -3:
            case -2:
            case -1:
                return 17170455;
            case 0:
                return 17170457;
            case 1:
                return com.yunke.home.R$color.status_ready;
            case 2:
            case 3:
                return com.yunke.home.R$color.status_live;
            default:
                return 17170432;
        }
    }

    public final String getStatusDescription(int p7, int p8)
    {
        return com.yunke.home.model.response.StreamPushStatus.getCardStatus$default(this, p7, p8, 0, 4, 0);
    }

    public final String getStatusLabel(int p2)
    {
        switch (p2) {
            case -4:
                return "流渲染异常";
            case -3:
                return "推流异常";
            case -2:
                return "直播间异常";
            case -1:
                return "关播";
            case 0:
                return "合成中";
            case 1:
                return "待直播";
            case 2:
                return "启动推流";
            case 3:
                return "推流中";
            default:
                String v1_4 = new StringBuilder;
                v1_4();
                v1_4.append("未知(");
                v1_4.append(p2);
                v1_4.append(")");
                return v1_4.toString();
        }
    }

    public final boolean isErrorStatus(int p1)
    {
        if (p1 >= 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public final boolean isNormalStatus(int p2)
    {
        this = 0;
        if ((p2 >= 0) && (p2 < 4)) {
            this = 1;
        }
        return this;
    }

    public final boolean isNotStartedDisplay(int p1, int p2, boolean p3)
    {
        if ((p1 != 0) || ((p2 != 0) || (p3))) {
            return 0;
        } else {
            return 1;
        }
    }
}
