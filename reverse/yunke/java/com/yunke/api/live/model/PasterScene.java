package com.yunke.api.live.model;
public final class PasterScene implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator CREATOR;
    private final String sceneName;
    private final String url;

    static PasterScene()
    {
        com.yunke.api.live.model.PasterScene.CREATOR = new com.yunke.api.live.model.PasterScene$Creator();
        return;
    }

    public PasterScene(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sceneName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        this.sceneName = p2;
        this.url = p3;
        return;
    }

    public static synthetic com.yunke.api.live.model.PasterScene copy$default(com.yunke.api.live.model.PasterScene p0, String p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = p0.sceneName;
        }
        if ((p3 & 2) != 0) {
            p2 = p0.url;
        }
        return p0.copy(p1, p2);
    }

    public final String component1()
    {
        return this.sceneName;
    }

    public final String component2()
    {
        return this.url;
    }

    public final com.yunke.api.live.model.PasterScene copy(String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "sceneName");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "url");
        com.yunke.api.live.model.PasterScene v0_2 = new com.yunke.api.live.model.PasterScene;
        v0_2(p1, p2);
        return v0_2;
    }

    public int describeContents()
    {
        return 0;
    }

    public boolean equals(Object p5)
    {
        if (this != p5) {
            if ((p5 instanceof com.yunke.api.live.model.PasterScene)) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.sceneName, ((com.yunke.api.live.model.PasterScene) p5).sceneName)) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.url, ((com.yunke.api.live.model.PasterScene) p5).url)) {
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

    public final String getSceneName()
    {
        return this.sceneName;
    }

    public final String getUrl()
    {
        return this.url;
    }

    public int hashCode()
    {
        return ((this.sceneName.hashCode() * 31) + this.url.hashCode());
    }

    public String toString()
    {
        String v0_0 = this.sceneName;
        String v3_1 = this.url;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("PasterScene(sceneName=");
        v1_1.append(v0_0);
        v1_1.append(", url=");
        v1_1.append(v3_1);
        v1_1.append(")");
        return v1_1.toString();
    }

    public void writeToParcel(android.os.Parcel p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "out");
        p1.writeString(this.sceneName);
        p1.writeString(this.url);
        return;
    }
}
