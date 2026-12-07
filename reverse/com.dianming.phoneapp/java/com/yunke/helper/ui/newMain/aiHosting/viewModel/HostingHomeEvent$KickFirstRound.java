package com.yunke.helper.ui.newMain.aiHosting.viewModel;
public final class HostingHomeEvent$KickFirstRound implements com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent {
    public static final int b = 8;
    private final com.yunke.repository.model.GetEnterpriseBodyDetailsModel a;

    static HostingHomeEvent$KickFirstRound()
    {
        return;
    }

    public HostingHomeEvent$KickFirstRound(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        this.a = p2;
        return;
    }

    public static synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound c(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound p0, com.yunke.repository.model.GetEnterpriseBodyDetailsModel p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = p0.a;
        }
        return p0.b(p1);
    }

    public final com.yunke.repository.model.GetEnterpriseBodyDetailsModel a()
    {
        return this.a;
    }

    public final com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound b(com.yunke.repository.model.GetEnterpriseBodyDetailsModel p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "config");
        return new com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound(p2);
    }

    public final com.yunke.repository.model.GetEnterpriseBodyDetailsModel d()
    {
        return this.a;
    }

    public boolean equals(Object p4)
    {
        if (this != p4) {
            if ((p4 instanceof com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeEvent$KickFirstRound) p4).a)) {
                    return 1;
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

    public int hashCode()
    {
        return this.a.hashCode();
    }

    public String toString()
    {
        String v0_0 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("KickFirstRound(config=");
        v1_1.append(v0_0);
        v1_1.append(")");
        return v1_1.toString();
    }
}
