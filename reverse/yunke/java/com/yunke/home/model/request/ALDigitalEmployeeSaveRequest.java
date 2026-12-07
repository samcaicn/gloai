package com.yunke.home.model.request;
public final class ALDigitalEmployeeSaveRequest {
    private final String description;
    private final Long id;
    private final java.util.List indexIds;
    private final String model;
    private final String name;
    private final String prompt;

    public ALDigitalEmployeeSaveRequest(Long p2, String p3, String p4, String p5, java.util.List p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        this.id = p2;
        this.name = p3;
        this.model = p4;
        this.prompt = p5;
        this.indexIds = p6;
        this.description = p7;
        return;
    }

    public synthetic ALDigitalEmployeeSaveRequest(Long p2, String p3, String p4, String p5, java.util.List p6, String p7, int p8, kotlin.jvm.internal.DefaultConstructorMarker p9)
    {
        if ((p8 & 1) != 0) {
            p2 = 0;
        }
        if ((p8 & 8) != 0) {
            p5 = 0;
        }
        if ((p8 & 16) != 0) {
            p6 = 0;
        }
        if ((p8 & 32) != 0) {
            p7 = 0;
        }
        this(p2, p3, p4, p5, p6, p7);
        return;
    }

    public final String getDescription()
    {
        return this.description;
    }

    public final Long getId()
    {
        return this.id;
    }

    public final java.util.List getIndexIds()
    {
        return this.indexIds;
    }

    public final String getModel()
    {
        return this.model;
    }

    public final String getName()
    {
        return this.name;
    }

    public final String getPrompt()
    {
        return this.prompt;
    }
}
