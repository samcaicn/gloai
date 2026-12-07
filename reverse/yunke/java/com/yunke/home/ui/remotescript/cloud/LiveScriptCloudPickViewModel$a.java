package com.yunke.home.ui.remotescript.cloud;
public final class LiveScriptCloudPickViewModel$a {
    public final String a;
    public final String b;

    public LiveScriptCloudPickViewModel$a(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "roomIdForResult");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "firstSentence");
        this.a = p2;
        this.b = p3;
        return;
    }

    public final String a()
    {
        return this.b;
    }

    public final String b()
    {
        return this.a;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.a, ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a) p5).a)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.b, ((com.yunke.home.ui.remotescript.cloud.LiveScriptCloudPickViewModel$a) p5).b)) {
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

    public int hashCode()
    {
        return ((this.a.hashCode() * 31) + this.b.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.a;
        String v3_1 = this.b;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("ImportDone(roomIdForResult=");
        v1_1.append(v0_0);
        v1_1.append(", firstSentence=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }
}
