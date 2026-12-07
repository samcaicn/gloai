package com.yunke.base.model.account;
public final class SmsSendCodeRequest {
    private final String phone;
    private final String scene;

    public SmsSendCodeRequest(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "scene");
        this.phone = p2;
        this.scene = p3;
        return;
    }

    public static synthetic com.yunke.base.model.account.SmsSendCodeRequest copy$default(com.yunke.base.model.account.SmsSendCodeRequest p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.phone;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.scene;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.phone;
    }

    public final String component2()
    {
        return this.scene;
    }

    public final com.yunke.base.model.account.SmsSendCodeRequest copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "scene");
        com.yunke.base.model.account.SmsSendCodeRequest v0_2 = new com.yunke.base.model.account.SmsSendCodeRequest;
        v0_2(p1, p2);
        return v0_2;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.base.model.account.SmsSendCodeRequest)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.phone, ((com.yunke.base.model.account.SmsSendCodeRequest) p5).phone)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.scene, ((com.yunke.base.model.account.SmsSendCodeRequest) p5).scene)) {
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
            return 1;
        }
    }

    public final String getPhone()
    {
        return this.phone;
    }

    public final String getScene()
    {
        return this.scene;
    }

    public int hashCode()
    {
        return ((this.phone.hashCode() * 31) + this.scene.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.phone;
        String v3_1 = this.scene;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("SmsSendCodeRequest(phone=");
        v1_1.append(v0_0);
        v1_1.append(", scene=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
